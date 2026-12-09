package com.example.tourism;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TourController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("tours", List.of(
                new Tour("Coastal Escape", "Goa, India", "3 days", "₹12,499",
                        "Relax on sunlit beaches and explore the colorful streets of Goa.",
                        "https://images.unsplash.com/photo-1512343879784-a960bf40e7f2?auto=format&fit=crop&w=900&q=80"),
                new Tour("Mountain Trails", "Manali, India", "5 days", "₹18,999",
                        "Find alpine views, pine forests, and welcoming mountain villages.",
                        "https://images.unsplash.com/photo-1519681393784-d120267933ba?auto=format&fit=crop&w=900&q=80"),
                new Tour("Royal Rajasthan", "Jaipur, India", "4 days", "₹15,499",
                        "Discover grand forts, lively bazaars, and Rajasthani cuisine.",
                        "https://images.unsplash.com/photo-1477587458883-47145ed94245?auto=format&fit=crop&w=900&q=80")
        ));
        return "index";
    }

    public record Tour(String name, String destination, String duration, String price,
                       String description, String imageUrl) {
    }
}
