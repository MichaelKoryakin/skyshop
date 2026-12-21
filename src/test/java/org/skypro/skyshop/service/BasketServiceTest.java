package org.skypro.skyshop.service;

import org.junit.jupiter.api.BeforeEach;
import org.skypro.skyshop.model.basket.ProductBasket;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.skypro.skyshop.model.product.Product;
import java.util.Collections;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BasketServiceTest {
    private ProductBasket productBasket;
    private StorageService storageService;
    private BasketService basketService;

    @BeforeEach
    void setUp() {
        productBasket = mock(ProductBasket.class);
        storageService = mock(StorageService.class);
        basketService = new BasketService(productBasket, storageService);
    }

    @Test
    void addNonExistentProduct_throwsException() {
        when(storageService.getProducts()).thenReturn(Collections.emptyList());
        assertThrows(RuntimeException.class, () -> basketService.addProduct("not_found"));
    }

    @Test
    void addExistentProduct_callsAddProductOnBasket() {
        Product product = mock(Product.class);
        when(product.getName()).thenReturn("Book");
        when(storageService.getProducts()).thenReturn(List.of(product));
        basketService.addProduct("Book");
        verify(productBasket, times(1)).addProduct(product);
    }

    @Test
    void getUserBasket_emptyBasket_returnsEmptyList() {
        when(productBasket.getProducts()).thenReturn(Collections.emptyList());
        List result = basketService.getUserBasket();
        assertTrue(result.isEmpty());
    }

    @Test
    void getUserBasket_filledBasket_returnsList() {
        Product product = mock(Product.class);
        when(productBasket.getProducts()).thenReturn(List.of(product));
        List result = basketService.getUserBasket();
        assertEquals(1, result.size());
        assertEquals(product, result.get(0));
    }
}
