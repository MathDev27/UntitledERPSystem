package com.mathdev.erp;
import com.mathdev.erp.product.model.Product;
import java.math.BigDecimal;

public class Main {
    public static void main(String[] args){
        Product product = new Product(
                "Arroz 5kg",
                "Alimentos",
                new BigDecimal("35.00"),
                new BigDecimal("20.00"),
                null,
                "Arroz tradicional branco tipo 1"
        );

        System.out.println(product);

        product.setSalePrice(new BigDecimal("40.00"));

        product.setName("Arroz Premium 5kg");

        product.deactivate();

        System.out.println(product);

        product.activate();

        System.out.println(product.isActive());

        // Tentando valor de sale price invalido (negativo)
        try{
            product.setSalePrice(new BigDecimal("-10.00"));
        } catch (IllegalArgumentException e){
            System.out.println("Erro: " + e.getMessage());
        };

        System.out.println(product.getSalePrice());

        // Tentando name invalido
        try{
            product.setName("");
        } catch (IllegalArgumentException e){
            System.out.println("Erro: " + e.getMessage());
        };

        // Tentando barcode invalido
        try{
            product.setBarcode("123456789");
        } catch (IllegalArgumentException e){
            System.out.println("Erro: " + e.getMessage());
        };

        // Criando novo produto

        Product product2 = new Product(
                "Feijao Kicaldo 1kg",
                "Alimentos",
                new BigDecimal("8.99"),
                new BigDecimal("2.99"),
                null,
                "Feijao Carioca Kicaldo 1kg"
        );

        product.deactivate();

        System.out.println(product.isActive());
        System.out.println(product2.isActive());
    }
}
