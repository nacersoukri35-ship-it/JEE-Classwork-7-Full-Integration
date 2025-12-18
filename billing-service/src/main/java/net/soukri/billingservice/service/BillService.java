package net.soukri.billingservice.service;

import net.soukri.billingservice.dto.ProductItemRequest;
import net.soukri.billingservice.entities.Bill;
import net.soukri.billingservice.entities.ProductItem;
import net.soukri.billingservice.exception.CustomerNotFoundException;
import net.soukri.billingservice.exception.ProductNotFoundException;
import net.soukri.billingservice.feign.CustomerServiceClient;
import net.soukri.billingservice.feign.InventoryServiceClient;
import net.soukri.billingservice.model.Customer;
import net.soukri.billingservice.model.Product;
import net.soukri.billingservice.repositories.BillRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BillService {
    private final BillRepository billRepository;
    private final CustomerServiceClient customerServiceClient;
    private final InventoryServiceClient inventoryServiceClient;

    public BillService(BillRepository billRepository, CustomerServiceClient customerServiceClient,
            InventoryServiceClient inventoryServiceClient) {
        this.billRepository = billRepository;
        this.customerServiceClient = customerServiceClient;
        this.inventoryServiceClient = inventoryServiceClient;
    }

    public Bill createBill(Long customerId, List<ProductItemRequest> productItemRequests) {
        Customer customer = customerServiceClient.getCustomer(customerId);
        if (customer == null) {
            throw new CustomerNotFoundException(customerId);
        }

        List<ProductItem> productItems = productItemRequests.stream().map(req -> {
            Product product = inventoryServiceClient.getProduct(req.getProductId());
            if (product == null) {
                throw new ProductNotFoundException(req.getProductId());
            }
            double total = product.getPrice() * req.getQuantity();
            return new ProductItem(req.getProductId(), req.getQuantity(), product.getPrice(), total, product.getName());
        }).collect(Collectors.toList());

        double total = productItems.stream().mapToDouble(ProductItem::getTotal).sum();

        Bill bill = Bill.builder()
                .customerId(customerId)
                .productItems(productItems)
                .total(total)
                .date(LocalDate.now())
                .build();

        return billRepository.save(bill);
    }

    public Bill getBill(Long id) {
        Bill bill = billRepository.findById(id).orElse(null);
        if (bill != null) {
            Customer customer = customerServiceClient.getCustomer(bill.getCustomerId());
            bill.setCustomer(customer);
            bill.getProductItems().forEach(pi -> {
                Product product = inventoryServiceClient.getProduct(pi.getProductId());
                if (product != null) {
                    pi.setProductName(product.getName());
                }
            });
        }
        return bill;
    }

    public List<Bill> getBillsByCustomerId(Long customerId) {
        return billRepository.findByCustomerId(customerId);
    }
}
