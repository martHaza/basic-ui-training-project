package lv.bootcamp.shelter.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lv.bootcamp.shelter.dto.AnimalResponse;
import lv.bootcamp.shelter.form.AnimalForm;
import lv.bootcamp.shelter.model.AnimalType;
import lv.bootcamp.shelter.service.AnimalService;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.server.ResponseStatusException;

@Controller
@RequiredArgsConstructor
public class AnimalPageController {

    private final AnimalService animalService;

    @GetMapping("/")
    public String index(Model model, Authentication authentication) {
        addRoleAttributes(model, authentication);
        return "index";
    }

    @GetMapping("/animals")
    public String animals(Model model, Authentication authentication) {
        model.addAttribute("animals", animalService.findAll());
        addRoleAttributes(model, authentication);
        return "animals";
    }

    @GetMapping("/animals/new")
    public String newAnimalForm(Model model, Authentication authentication) {
        if (!isAdmin(authentication)) {
            return "redirect:/animals";
        }
        if (!model.containsAttribute("form")) {
            model.addAttribute("form", new AnimalForm(null, null, null, null, null, null));
        }
        model.addAttribute("types", AnimalType.values());
        addRoleAttributes(model, authentication);
        return "animals-new";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @PostMapping("/animals")
    public String create(@Valid @ModelAttribute("form") AnimalForm form,
                         BindingResult bindingResult,
                         Model model,
                         Authentication authentication) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("types", AnimalType.values());
            addRoleAttributes(model, authentication);
            return "animals-new";
        }
        animalService.createFromForm(form);
        return "redirect:/animals";
    }

    private void addRoleAttributes(Model model, Authentication authentication) {
        model.addAttribute("isAdmin", isAdmin(authentication));
        model.addAttribute("isUser", isUser(authentication));
    }

    private boolean isAdmin(Authentication authentication) {
        return hasRole(authentication, "ROLE_ADMIN");
    }

    private boolean isUser(Authentication authentication) {
        return hasRole(authentication, "ROLE_USER");
    }

    private boolean hasRole(Authentication authentication, String role) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return false;
        }
        return authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .anyMatch(role::equals);
    }
}
