package com.example.DGNL_001.controller;

import com.example.DGNL_001.model.Artwork;
import com.example.DGNL_001.service.ArtworkService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/artworks")
@RequiredArgsConstructor
public class ArtworkController {

    private static final int PAGE_SIZE = 5;
    private final ArtworkService artworkService;

    @GetMapping
    public String listArtworks(
            @RequestParam(defaultValue = "0") int page,
            Model model
    ) {
        Page<Artwork> artworkPage = artworkService.findPaginated(page, PAGE_SIZE);
        model.addAttribute("artworkPage", artworkPage);
        model.addAttribute("currentPage", page);
        if (!model.containsAttribute("artwork")) {
            model.addAttribute("artwork", new Artwork());
        }
        return "artworks";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("artwork", new Artwork());
        model.addAttribute("isEdit", false);
        return "artwork-form";
    }

    @PostMapping("/create")
    public String createArtwork(
            @Valid @ModelAttribute("artwork") Artwork artwork,
            BindingResult bindingResult,
            Model model,
            RedirectAttributes redirectAttributes
    ) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("isEdit", false);
            return "artwork-form";
        }
        artworkService.save(artwork);
        redirectAttributes.addFlashAttribute("successMessage", "Artwork created successfully.");
        return "redirect:/artworks";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        return artworkService.findById(id)
                .map(existing -> {
                    model.addAttribute("artwork", existing);
                    model.addAttribute("isEdit", true);
                    return "artwork-form";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("errorMessage", "Artwork not found.");
                    return "redirect:/artworks";
                });
    }

    @PostMapping("/edit/{id}")
    public String updateArtwork(
            @PathVariable Long id,
            @Valid @ModelAttribute("artwork") Artwork artwork,
            BindingResult bindingResult,
            Model model,
            RedirectAttributes redirectAttributes
    ) {
        if (bindingResult.hasErrors()) {
            artwork.setId(id);
            model.addAttribute("isEdit", true);
            return "artwork-form";
        }

        if (artworkService.findById(id).isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Artwork not found.");
            return "redirect:/artworks";
        }

        artwork.setId(id);
        artworkService.save(artwork);
        redirectAttributes.addFlashAttribute("successMessage", "Artwork updated successfully.");
        return "redirect:/artworks";
    }

    @PostMapping("/delete/{id}")
    public String deleteArtwork(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        if (artworkService.findById(id).isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Artwork not found.");
            return "redirect:/artworks";
        }
        artworkService.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Artwork deleted successfully.");
        return "redirect:/artworks";
    }

}
