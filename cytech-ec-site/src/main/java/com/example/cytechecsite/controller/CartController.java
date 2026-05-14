package com.example.cytechecsite.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.cytechecsite.entity.Cart;
import com.example.cytechecsite.entity.Product;
import com.example.cytechecsite.entity.User;
import com.example.cytechecsite.repository.CartRepository;
import com.example.cytechecsite.repository.ProductRepository;
import com.example.cytechecsite.repository.UserRepository;

@Controller
public class CartController {
    @Autowired
    private CartRepository cartRepository;
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private UserRepository userRepository;
    @PostMapping("/cart/add")
    public String addToCart(@RequestParam Integer productId) {
        Integer userId = getLoginUserId();
        List<Cart> carts = cartRepository.findByUserIdAndProduct_ProductId(userId, productId);
        if (!carts.isEmpty()) {
            Cart cart = carts.get(0);
            cart.setQuantity(cart.getQuantity() + 1);
            cartRepository.save(cart);
        } else {
            Cart cart = new Cart();
            cart.setUserId(userId);
            Product product = productRepository.findById(productId).get();
            cart.setProduct(product);
            cart.setQuantity(1);
            cartRepository.save(cart);
        }
        return "redirect:/cart";
    }

    @GetMapping("/cart")
    public String showCart(Model model) {
        Integer userId = getLoginUserId();
        List<Cart> carts = cartRepository.findByUserId(userId);
        int totalPrice = 0;
        int totalTaxPrice = 0;
        for (Cart cart : carts) {
            totalPrice += cart.getProduct().getPrice() * cart.getQuantity();
            totalTaxPrice += cart.getProduct().getTaxPrice() * cart.getQuantity();
        }
        model.addAttribute("carts", carts);
        model.addAttribute("totalPrice", totalPrice);
        model.addAttribute("totalTaxPrice", totalTaxPrice);
        return "cart_list";
    }
   
    
    @PostMapping("/cart/decrease")
    public String decrease(@RequestParam Integer cartId) {
        Cart cart = cartRepository.findById(cartId).get();
        if (cart.getQuantity() > 1) {
            cart.setQuantity(cart.getQuantity() - 1);
            cartRepository.save(cart);
        } else {
            cartRepository.deleteById(cartId);
        }
        return "redirect:/cart";
    }

    @GetMapping("/cart/purchase")
    public String goToPurchaseInput() {
        return "purchase_input";
    }
  
    private Integer getLoginUserId() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();
        User user = userRepository.findByEmail(email).get();
        return user.getUserId();
    }
    @PostMapping("/cart/increase")
    public String increase(@RequestParam Integer cartId) {
        Cart cart = cartRepository.findById(cartId).get();
        Product product = cart.getProduct();

        if (cart.getQuantity() < product.getStock()) {
            cart.setQuantity(cart.getQuantity() + 1);
            cartRepository.save(cart);
        }

        return "redirect:/cart";
    }
    @PostMapping("/cart/delete")
    public String deleteCart(@RequestParam Integer cartId) {

        cartRepository.deleteById(cartId);
        

        return "redirect:/cart";
    }
}