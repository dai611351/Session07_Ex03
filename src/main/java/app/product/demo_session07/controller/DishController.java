package app.product.demo_session07.controller;

import app.product.demo_session07.model.entity.Food;
import app.product.demo_session07.service.DishService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.File;
import java.util.List;
import java.util.Objects;

/**
 * PHIÊN BẢN MỚI - ÁP DỤNG @ModelAttribute METHOD-LEVEL
 * 
 * Giải pháp:
 * - Sử dụng @ModelAttribute trên một method riêng biệt (populateCategories)
 * - Method này sẽ tự động được gọi trước bất kỳ handler method nào
 * - Danh sách categories được thêm vào model một lần duy nhất
 * - Cả 3 method GET (add, edit, search) tự động nhận được categories
 * - Không cần lặp code ở 3 nơi khác nhau
 */
@Controller
    @RequestMapping("/merchant/dish")
public class DishController {

    @Autowired
    private DishService dishService;

    // Thư mục lưu file upload
    private static final String UPLOAD_DIR = "C:/RikkeiFood_Temp/";
    
    // Các định dạng file được phép
    private static final String[] ALLOWED_EXTENSIONS = {"jpg", "jpeg", "png"};

    /**
     * @ModelAttribute method-level
     * 
     * Tự động được gọi TRƯỚC mọi handler method (@GetMapping, @PostMapping)
     * trong class này, và kết quả được thêm vào Model
     * 
     * Lợi ích:
     * 1. Viết code 1 lần ở đây
     * 2. Cả 3 method (add, edit, search) đều nhận được categories
     * 3. Dễ dàng bảo trì: thay đổi chỉ cần 1 nơi
     * 4. Không cần sửa 3 chỗ khác nhau
     */
    @ModelAttribute("categories")
    public List<String> populateCategories() {
        return dishService.getAllCategories();
    }

    // API 1: Hiển thị form thêm món mới
    // Đã xóa bỏ code lặp - chỉ còn business logic riêng
    @GetMapping("/add")
    public String showAddForm(Model model) {
        // categories đã được thêm vào model tự động bởi @ModelAttribute
        return "dish-add";
    }

    // API 2: Xử lý form POST thêm món ăn mới
    // Xử lý upload file + validation + lưu vào list
    @PostMapping("/add")
    public String addFood(
            @RequestParam("name") String name,
            @RequestParam("category") String category,
            @RequestParam("price") Double price,
            @RequestParam("description") String description,
            @RequestParam("image") MultipartFile imageFile,
            RedirectAttributes redirectAttributes) {
        
        // Validation 1: Kiểm tra file không được rỗng
        if (imageFile.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Vui lòng chọn ảnh");
            return "redirect:/merchant/dish/add";
        }

        // Validation 2: Kiểm tra phần mở rộng file
        String originalFilename = imageFile.getOriginalFilename();
        if (!isValidFileExtension(originalFilename)) {
            redirectAttributes.addFlashAttribute("error", "Định dạng ảnh không hợp lệ. Chỉ chấp nhận: jpg, jpeg, png");
            return "redirect:/merchant/dish/add";
        }

        // Validation 3: Kiểm tra giá tiền >= 0
        if (price < 0) {
            redirectAttributes.addFlashAttribute("error", "Giá tiền phải >= 0");
            return "redirect:/merchant/dish/add";
        }

        // Lưu file
        String savedFileName = System.currentTimeMillis() + "_" + originalFilename;
        String filePath = UPLOAD_DIR + savedFileName;
        
        try {
            // Tạo thư mục nếu không tồn tại
            File uploadDir = new File(UPLOAD_DIR);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }

            // Lưu file vào disk
            File destFile = new File(filePath);
            imageFile.transferTo(destFile);

            // Tạo đối tượng Food
            Food food = new Food(name, category, price, description, filePath);

            // Thêm Food vào service
            dishService.addFood(food);

            // In thông tin ra console
            System.out.println("=== THÊM FOOD THÀNH CÔNG ===");
            System.out.println(food);
            System.out.println("Tệp được lưu tại: " + filePath);
            System.out.println("Tổng số Food: " + dishService.getFoodCount());
            System.out.println("=============================");

            redirectAttributes.addFlashAttribute("success", "Thêm Food thành công!");
            return "redirect:/merchant/dish/add";

        } catch (Exception e) {
            System.err.println("Lỗi khi lưu file: " + e.getMessage());
            e.printStackTrace();
            redirectAttributes.addFlashAttribute("error", "Lỗi khi lưu file: " + e.getMessage());
            return "redirect:/merchant/dish/add";
        }
    }

    /**
     * Kiểm tra xem file có định dạng hợp lệ không (chỉ chấp nhận ảnh)
     * @param filename Tên file
     * @return true nếu hợp lệ, false nếu không
     */
    private boolean isValidFileExtension(String filename) {
        if (filename == null || filename.isEmpty()) {
            return false;
        }

        String extension = filename.substring(filename.lastIndexOf(".") + 1).toLowerCase();
        
        for (String allowed : ALLOWED_EXTENSIONS) {
            if (extension.equals(allowed)) {
                return true;
            }
        }
        return false;
    }

    // API 3: Hiển thị form chỉnh sửa món ăn
    // Đã xóa bỏ code lặp - chỉ còn business logic riêng
    @GetMapping("/edit")
    public String showEditForm(Model model) {
        // categories đã được thêm vào model tự động bởi @ModelAttribute
        return "dish-edit";
    }

    // API 4: Hiển thị trang tìm kiếm món ăn
    // Đã xóa bỏ code lặp - chỉ còn business logic riêng
    @GetMapping("/search")
    public String showSearchPage(Model model) {
        // categories đã được thêm vào model tự động bởi @ModelAttribute
        return "dish-search";
    }
}
