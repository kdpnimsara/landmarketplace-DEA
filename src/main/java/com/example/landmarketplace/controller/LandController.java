package com.example.landmarketplace.controller;

import com.example.landmarketplace.entity.Land;
//import com.example.landmarketplace.service.LandService;




/*
@Controller
@RequestMapping
public class LandController {

    private final LandService landService;

    public LandController(LandService landService) {
        this.landService = landService;
    }
*/

/*
 @GetMapping("/")
    public String getAllLands(
            @RequestParam(required = false) String location,
            @RequestParam(required = false) String landType,
            @RequestParam(required = false) String status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id,desc") String[] sort,
            Model model) {

        Sort.Direction direction = sort[1].equalsIgnoreCase("desc") ? Sort.Direction.DESC : Sort.Direction.ASC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sort[0]));

        Page<Land> landPage = landService.findAll(Pageable.unpaged());
        List<Land> filtered = landPage.getContent().stream()
                .filter(l -> location == null || location.isBlank() || (l.getLocation() != null && l.getLocation().toLowerCase().contains(location.toLowerCase())))
                .filter(l -> landType == null || landType.isBlank() || (l.getLandType() != null && l.getLandType().equalsIgnoreCase(landType)))
                .filter(l -> status == null || status.isBlank() || (l.getStatus() != null && l.getStatus().equals(status)))
                .collect(Collectors.toList());

        if ("price".equalsIgnoreCase(sort[0])) {
            Comparator<Land> cmp = Comparator.comparing(l -> l.getPrice() == null ? 0.0 : l.getPrice());
            if (direction == Sort.Direction.DESC) {
                cmp = cmp.reversed();
            }
            filtered.sort(cmp);
        }

        int start = Math.min((int) pageable.getOffset(), filtered.size());
        int end = Math.min(start + pageable.getPageSize(), filtered.size());
        List<Land> pageContent = start >= end ? Collections.emptyList() : filtered.subList(start, end);
        Page<Land> resultPage = new PageImpl<>(pageContent, pageable, filtered.size());

        model.addAttribute("lands", resultPage.getContent());
        return "index";
    }

    @GetMapping("/lands/add")
    public String showAddLandForm(Model model) {
        model.addAttribute("land", new Land());
        return "add-land";
    }

   @GetMapping("/lands/add")
    public String showAddLandForm(Model model) {
        model.addAttribute("land", new Land());
        return "add-land";
    }

    @PostMapping("/lands/add")
    public String addLand(@Valid @ModelAttribute("land") Land land,
                          BindingResult result,
                          @AuthenticationPrincipal UserDetails userDetails,
                          Model model) {
        if (result.hasErrors()) {
            return "add-land";
        }
        landService.save(land);
        return "redirect:/?success=true";
    }

 */