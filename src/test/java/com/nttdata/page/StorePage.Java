package com.nttdata.page;

import org.openqa.selenium.By;

public class StorePage {
    // Categorías
    public static By clothesCategory = By.cssSelector("a[data-depth='0'][href*='category/3']");
    public static By menSubcategory = By.cssSelector("a[data-depth='1'][href*='category/4']");
    public static By mensCategory = By.cssSelector("a[href*='category/4']");

    // Productos
    public static By firstProduct = By.cssSelector(".products .product:first-child a.thumbnail.product-thumbnail");
    public static By productPrice = By.cssSelector(".current-price span");
    public static By quantityInput = By.cssSelector("input#quantity_wanted");
    public static By addToCartButton = By.cssSelector("button.btn.btn-primary.add-to-cart");

    // Popup del carrito
    public static By cartPopup = By.cssSelector("div#blockcart-modal");
    public static By popupProductConfirm = By.cssSelector("div#blockcart-modal .product-name");
    public static By popupProductPrice = By.cssSelector("div#blockcart-modal .product-price");
    public static By popupTotalPrice = By.cssSelector("div#blockcart-modal .cart-content p");
    public static By checkoutButton = By.cssSelector("div#blockcart-modal a.btn-primary");

    // Página del carrito
    public static By cartTitle = By.cssSelector(".cart-title");
    public static By cartTotalValue = By.cssSelector(".cart-total .value");
    public static By cartProducts = By.cssSelector(".cart-items .cart-item");
}