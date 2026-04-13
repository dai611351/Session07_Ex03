package app.product.demo_session07.model.entity;

/**
 * POJO Entity: Đại diện cho một món ăn trong hệ thống
 * 
 * Thuộc tính:
 * - id: Mã định danh duy nhất (auto-increment)
 * - name: Tên món ăn
 * - category: Danh mục (Khai vị, Món chính, Đồ uống...)
 * - price: Giá tiền (>= 0)
 * - description: Mô tả chi tiết
 * - imageUrl: Đường dẫn ảnh (lưu trên server)
 * - createdAt: Thời gian tạo
 */
public class Food {
    private static long nextId = 1;
    
    private Long id;
    private String name;
    private String category;
    private Double price;
    private String description;
    private String imageUrl;
    private Long createdAt;

    // Constructor không tham số
    public Food() {
        this.id = nextId++;
        this.createdAt = System.currentTimeMillis();
    }

    // Constructor đầy đủ
    public Food(String name, String category, Double price, String description, String imageUrl) {
        this();
        this.name = name;
        this.category = category;
        this.price = price;
        this.description = description;
        this.imageUrl = imageUrl;
    }

    // Getters & Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public Long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Long createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "Food{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", category='" + category + '\'' +
                ", price=" + price +
                ", description='" + description + '\'' +
                ", imageUrl='" + imageUrl + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}
