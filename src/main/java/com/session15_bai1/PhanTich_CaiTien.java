package com.session15_bai1;


// Phân tích lỗi bài toán đang có

//Hàm `findByCategoryAndPriceLessThan` hiện tại đang mắc 2 lỗi so với quy tắc nghiệp vụ:
//
//        1) Sai điều kiện giá
//- Dùng từ khóa `LessThan` sẽ sinh query với điều kiện: `price < maxPrice`.
//        - Trong khi nghiệp vụ yêu cầu: "giá nhỏ hơn hoặc bằng" (`<=`).
//        - Hệ quả: sản phẩm có giá đúng bằng mức khách nhập sẽ bị loại.
//        - Cách đúng: dùng `LessThanEqual`.
//
//        2) Thiếu điều kiện tồn kho
//- Hàm hiện tại không có điều kiện lọc `stockQuantity > 0`.
//        - Hệ quả: database trả về cả sản phẩm đã hết hàng.
//
//Ví dụ dữ liệu (test case) chứng minh lỗi:
//
//Giả sử database có 2 sản phẩm:
//        - Sản phẩm A: Category = "Điện thoại" | Price = 10.000.000 | StockQuantity = 5
//        - Sản phẩm B: Category = "Điện thoại" | Price = 8.000.000  | StockQuantity = 0
//
//Khi khách hàng lọc:
//        - Category: "Điện thoại"
//        - Max Price: 10.000.000
//
//Kết quả mong muốn:
//        - Chỉ trả về Sản phẩm A.
//
//Kết quả của hàm cũ:
//        - Chỉ trả về Sản phẩm B.
//        - Lý do:
//        + Sản phẩm A bị loại vì `10.000.000` không nhỏ hơn `10.000.000` (do dùng `<` thay vì `<=`).
//        + Sản phẩm B vẫn lọt vào vì thỏa mãn `price < 10.000.000`, nhưng không bị chặn bởi điều kiện tồn kho.


import org.aspectj.weaver.ast.And;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public class PhanTich_CaiTien {
    // thực thi sửa code
    //tên hàm cần bổ sung từ khóa LessThanEqual và GreaterThan nối với nhau bằng And
//    import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.stereotype.Repository;
//import java.util.List;
//
//    @Repository
//    public interface ProductRepository extends JpaRepository<Product, Long> {
//
//        List<Product> findByCategoryAndPriceLessThanEqualAndStockQuantityGreaterThan(String category, Double maxPrice, Integer stockQuantity);
//
//    }
}
