package org.skypro.skyshop.service;

import org.skypro.skyshop.exception.NoSuchProductException;
import org.skypro.skyshop.model.basket.BasketItem;
import org.skypro.skyshop.model.basket.ProductBasket;
import org.skypro.skyshop.model.basket.UserBasket;
import org.skypro.skyshop.model.product.Product;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class BasketService {
    private final ProductBasket productBasket;
    private final StorageService storageService;

    public BasketService(ProductBasket productBasket, StorageService storageService) {
        this.productBasket = productBasket;
        this.storageService = storageService;
    }

    public void addProduct(UUID id) {
        // вместо IllegalArgumentException — наше новое исключение
        Product product = storageService.getProductById(id)
                .orElseThrow(() -> new NoSuchProductException(id));
        productBasket.add(product.getId());
    }

    public UserBasket getUserBasket() {
        Map<UUID, Integer> basketProducts = productBasket.getProducts();

        List<BasketItem> items = basketProducts.entrySet().stream()
                .map(entry -> storageService.getProductById(entry.getKey())
                        // если товар удалён из каталога — просто пропускаем его в корзине,
                        // чтобы открытие /basket не падало с 404
                        .map(product -> new BasketItem(product, entry.getValue()))
                        .orElse(null))
                .filter(item -> item != null)
                .collect(Collectors.toList());

        return new UserBasket(items);
    }
}