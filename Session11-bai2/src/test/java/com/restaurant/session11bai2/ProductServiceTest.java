package com.restaurant.session11bai2;

import com.restaurant.session11bai2.ProductService.Product;
import com.restaurant.session11bai2.ProductService.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import java.util.Optional;
import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    private Product product;

    @BeforeEach
    void setUp() {
        product = new Product("P001", 10);
    }

    @Test
    void shouldIncreaseStockSuccessfully() {

        when(productRepository.findById("P001")).thenReturn(Optional.of(product));

        int result = productService.updateStock("P001", 5);

        assertThat(result).isEqualTo(15);
        assertThat(product.getStockQuantity()).isEqualTo(15);

        verify(productRepository).save(product);
    }

    @Test
    void shouldDecreaseStockSuccessfully() {

        when(productRepository.findById("P001")).thenReturn(Optional.of(product));

        int result = productService.updateStock("P001", -3);

        assertThat(result).isEqualTo(7);
        assertThat(product.getStockQuantity()).isEqualTo(7);

        verify(productRepository).save(product);
    }

    @Test
    void shouldThrowException_WhenStockBecomesNegative() {

        when(productRepository.findById("P001")).thenReturn(Optional.of(product));

        assertThatThrownBy(() -> productService.updateStock("P001", -20)).isInstanceOf(IllegalArgumentException.class).hasMessage("Resulting stock would be negative");

        verify(productRepository, never()).save(any());
    }

    @Test
    void shouldThrowException_WhenProductNotFound() {

        when(productRepository.findById("P999")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> productService.updateStock("P999", 5)).isInstanceOf(IllegalArgumentException.class).hasMessage("Product not found with ID: P999");

        verify(productRepository, never()).save(any());
    }

    @Test
    void shouldCallSaveAfterUpdatingStock() {

        when(productRepository.findById("P001")).thenReturn(Optional.of(product));

        productService.updateStock("P001", 2);

        verify(productRepository, times(1)).save(product);
    }
}