package org.skypro.skyshop.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.basket.ProductBasket;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BasketServiceTest {
    @Mock
    ProductBasket productBasket;
    @Mock
    StorageService storageService;
    @InjectMocks
    BasketService basketService;

    @Test
    void addNonExistentProduct_throwsException() {
        String productId = "not_found";
        when(storageService.findById(productId)).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> basketService.addProduct(productId));
    }

    @Test
    void addExistentProduct_callsAddProductOnBasket() {
        String productId = "book1";
        Product product = mock(Product.class);
        when(storageService.findById(productId)).thenReturn(Optional.of(product));
        basketService.addProduct(productId);
        verify(productBasket, times(1)).addProduct(product);
    }

    @Test
    void getUserBasket_emptyBasket_returnsEmptyList() {
        when(productBasket.getItems()).thenReturn(Collections.emptyMap());
        List result = basketService.getUserBasket();
        assertTrue(result.isEmpty());
        assertEquals(0, result.size());
    }

    @Test
    void getUserBasket_filledBasket_returnsList() {
        Product product = mock(Product.class);
        when(productBasket.getItems()).thenReturn(Map.of(product, 2));
        List result = basketService.getUserBasket();
        assertEquals(2, result.size());
        assertTrue(result.contains(product));
    }

    @Test
    void getTotal_returnsCorrectSum() {
        Product product = mock(Product.class);
        when(product.getPrice()).thenReturn(100);
        when(productBasket.getItems()).thenReturn(Map.of(product, 3));
        int total = basketService.getTotal();
        assertEquals(300, total);
    }
}
