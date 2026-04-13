package app.product.demo_session07.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.Arrays;
import java.util.List;

/**
 * PHIÊN BẢN CŨ - VI PHẠM NGUYÊN TẮC DRY
 * 
 * Đoạn code lấy danh sách categories bị LẶP LẠI ở 3 methods khác nhau
 * Đây là antipattern khiến:
 * 1. Controller bị phình to
 * 2. Rất khó bảo trì (nếu thay đổi danh sách cần sửa 3 chỗ)
 * 3. Dễ gây lỗi do inconsistency
 */
@Controller
@RequestMapping("/merchant/dish")
public class DishController_BeforeFix {

    // API 1: Hiển thị form thêm món mới
    @GetMapping("/add")
    public String showAddForm(Model model) {
        // LẶP CODE #1
        List<String> categories = Arrays.asList("Món chính", "Đồ uống", "Tráng miệng", "Topping");
        model.addAttribute("categories", categories);
        
        return "dish-add";
    }

    // API 2: Hiển thị form chỉnh sửa món ăn
    @GetMapping("/edit")
    public String showEditForm(Model model) {
        // LẶP CODE #2 (Giống hệt với showAddForm)
        List<String> categories = Arrays.asList("Món chính", "Đồ uống", "Tráng miệng", "Topping");
        model.addAttribute("categories", categories);
        
        return "dish-edit";
    }

    // API 3: Hiển thị trang tìm kiếm món ăn
    @GetMapping("/search")
    public String showSearchPage(Model model) {
        // LẶP CODE #3 (Giống hệt với showAddForm và showEditForm)
        List<String> categories = Arrays.asList("Món chính", "Đồ uống", "Tráng miệng", "Topping");
        model.addAttribute("categories", categories);
        
        return "dish-search";
    }
}
