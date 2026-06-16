package ma.ens.security.spring_jwt_api.web;

import org.springframework.web.bind.annotation.*;

@RestController
public class TestController {

    @GetMapping("/api/user/profile")
    public String userProfile() {
        return "Profil utilisateur accessible !";
    }

    @GetMapping("/api/admin/dashboard")
    public String adminDashboard() {
        return "Dashboard admin accessible !";
    }
}