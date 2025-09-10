package bvn;

public class CategoryManagement implements ICRUD {
    private Category[] categories;
    private int currentIndex;
    private int nextId;

    public CategoryManagement() {
        this.categories = categories;
        this.currentIndex = 0;
        this.nextId = 0;
    }

    @Override
    public Category[] findAll() {
        Category[] currentCategories = new Category[currentIndex];
        for (int i = 0; i < currentIndex; i++) {
            currentCategories[i] = categories[i];
        }
        return currentCategories;
    }

    @Override
    public void addCategory(Category category) {
        categories[currentIndex++] = category;
        currentIndex++;
        System.out.println("Thêm danh mục thành công!");
    }

    @Override
    public void updateCategory(Category category) {
        for (int i = 0; i < currentIndex; i++) {
            if (categories[i] == category) {
                categories[i].setDescription(category.getDescription());
                categories[i].setName(category.getName());
                currentIndex = i;
                System.out.println("Cập nhật danh mục thành công!");
                break;
            }
        }

    }

    @Override
    public void deleteById(int id) {
        for (int i = 0; i < currentIndex; i++) {
            if (categories[i].getId() == id) {
                categories[id] = null;
                currentIndex--;
                System.out.println("Xóa danh mục thành công!");
                return;
            }
        }
        System.out.println("Không tìm thấy danh mục để xóa.");

    }

    public Category findById(int updateId, int id) {
        for (int i = 0; i < currentIndex; i++) {
            if (categories[i].getId() == id) {
                return categories[i];
            }
        }
        return null;
    }
}


