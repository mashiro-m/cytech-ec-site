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
public class PurchaseController {

	@PostMapping("/purchase/confirm")
	public String confirm(
	    @RequestParam String addressType,
	    @RequestParam(required = false) String name,
	    @RequestParam(required = false) String address,
	    @RequestParam(required = false) String apartment,

	    @RequestParam(required = false) String name2,
	    @RequestParam(required = false) String address2,
	    @RequestParam(required = false) String apartment2,

	    @RequestParam String cardNumber,
	    Model model
	) {
	    String finalName = addressType.equals("home") ? name : name2;
	    String finalAddress = addressType.equals("home") ? address : address2;
	    String finalApartment = addressType.equals("home") ? apartment : apartment2;
	    Integer userId = getLoginUserId();
	    List<Cart> carts = cartRepository.findByUserId(userId);

	    int totalPrice = 0;

	    for (Cart cart : carts) {
	        totalPrice += cart.getProduct().getPrice() * cart.getQuantity();
	    }
	    model.addAttribute("name", finalName);
	    model.addAttribute("address", finalAddress);
	    model.addAttribute("apartment", finalApartment);
	    model.addAttribute("cardNumber", cardNumber);
	    model.addAttribute("carts", carts);
	    model.addAttribute("totalPrice", totalPrice);
	    return "purchase_confirm";
	}
    @GetMapping("/purchase/input")
    public String input() {
        return "purchase_input";
    }
    
    @Autowired
    private CartRepository cartRepository;
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private UserRepository userRepository;
    @PostMapping("/purchase/complete")
    public String complete(
            @RequestParam String name,
            @RequestParam String address,
            @RequestParam(required = false) String apartment,
            Model model) {
        Integer userId = getLoginUserId();
        List<Cart> carts = cartRepository.findByUserId(userId);
        for (Cart cart : carts) {
            Product product = cart.getProduct();
            System.out.println("stock=" + product.getStock());
            System.out.println("qty=" + cart.getQuantity());
            if (product.getStock() < cart.getQuantity()) {
                model.addAttribute("error", "在庫が足りない商品があります");
                return "purchase_confirm";
            }
        }
        for (Cart cart : carts) {
            Product product = cart.getProduct();
            product.setStock(product.getStock() - cart.getQuantity());
            productRepository.save(product);
        }
        Cart firstCart = carts.get(0);
        model.addAttribute(
                "productName",
                firstCart.getProduct().getProductName());
        model.addAttribute(
                "quantity",
                firstCart.getQuantity());
        model.addAttribute(
                "taxPrice",
                firstCart.getProduct().getTaxPrice()
                * firstCart.getQuantity());
        model.addAttribute(
                "address",
                address);
        model.addAttribute(
                "apartment",
                apartment);
        model.addAttribute(
                "name",
                name);
        cartRepository.deleteAll(carts);
        return "purchase_complete";
    }
    
    private Integer getLoginUserId() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();
        User user = userRepository.findByEmail(email).get();
        return user.getUserId();
    }
    
    

}