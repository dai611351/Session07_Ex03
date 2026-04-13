package app.product.demo_session07.service;

import app.product.demo_session07.model.entity.Food;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Service quản lý Món Ăn (Food)
 * 
 * Chức năng:
 * - Lấy danh sách các danh mục (categories)
 * - Quản lý danh sách Food tĩnh (in-memory)
 * - Thêm Food mới
 * - Lấy tất cả Foods
 */
@Service
public class DishService {
    
    // Static list - lưu tạm trong bộ nhớ (khi restart sẽ mất dữ liệu)
    private static final List<Food> foods = new ArrayList<>();

    /**
     * Lấy danh sách tất cả các danh mục món ăn
     * @return List các danh mục
     */
    public List<String> getAllCategories() {
        return Arrays.asList("Khai vị", "Món chính", "Đồ uống", "Tráng miệng", "Topping");
    }

    /**
     * Thêm một Food mới vào danh sách
     * @param food Đối tượng Food cần thêm
     * @return true nếu thêm thành công
     */
    public boolean addFood(Food food) {
        if (food != null) {
            foods.add(food);
            System.out.println("Thêm Food thành công: " + food);
            System.out.println("Tổng số Food hiện tại: " + foods.size());
            return true;
        }
        return false;
    }

    /**
     * Lấy tất cả Foods từ static list
     * @return List tất cả Foods
     */
    public List<Food> getAllFoods() {
        return new ArrayList<>(foods);
    }

    /**
     * Lấy Food theo ID
     * @param id ID của Food
     * @return Food nếu tìm thấy, null nếu không
     */
    public Food getFoodById(Long id) {
        return foods.stream()
                .filter(f -> f.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    /**
     * Lấy số lượng Foods hiện tại
     * @return Số lượng Foods
     */
    public int getFoodCount() {
        return foods.size();
    }
}
