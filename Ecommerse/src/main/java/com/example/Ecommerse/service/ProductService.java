package com.example.Ecommerse.service;



import com.itextpdf.kernel.pdf.PdfWriter;
import com.example.Ecommerse.entity.Product;
import com.example.Ecommerse.repository.ProductRepository;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product saveProduct(Product product, MultipartFile imageFile) throws IOException {
        if (imageFile != null && !imageFile.isEmpty()) {
            product.setImage(imageFile.getBytes());
        }
        return productRepository.save(product);
    }

    // ✅ Get All Products
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // ✅ Get Product By ID
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    // ✅ Delete Product By ID
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    // ✅ Generate PDF for all products
    public byte[] generatePdfReport() throws IOException {
        List<Product> products = getAllProducts();

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PdfWriter writer = new PdfWriter(baos);
        PdfDocument pdfDocument = new PdfDocument(writer);
        Document document = new Document(pdfDocument);

        document.add(new Paragraph("Product List").setBold().setFontSize(18));

        for (Product product : products) {
            document.add(new Paragraph("ID: " + product.getId()));
            document.add(new Paragraph("Name: " + product.getName()));
            document.add(new Paragraph("Description: " + product.getDescription()));
            document.add(new Paragraph("Price: $" + product.getPrice()));
            document.add(new Paragraph("-----------------------------"));
        }

        document.close();
        return baos.toByteArray(); // Return PDF data as byte array
    }
} 