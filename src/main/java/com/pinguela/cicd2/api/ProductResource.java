package com.pinguela.cicd2.api;

import java.util.List;

import com.pinguela.cicd2.model.Product;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/products")
public class ProductResource {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Product> getProducts() {
        return List.of(
            new Product(1, "Laptop", 999.99),
            new Product(2, "Keyboard", 79.50),
            new Product(3, "Mouse", 39.00),
            new Product(4, "Tablet", 499.00)
        );
    }
}