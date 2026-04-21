package ra.edu.session12_ex01;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Session12Ex01Application {
    public static void main(String[] args) {
//        spring-boot-starter-web được gọi là "Starter" vì nó là một gói dependency tổng hợp
//        đã bao gồm sẵn các thư viện cần thiết để xây dựng ứng dụng Web với Spring Boot.
//
//        Khi sử dụng starter này, lập trình viên không cần phải khai báo riêng lẻ nhiều
//        thư viện nhỏ như Spring MVC, Jackson (xử lý JSON), Servlet API, Logging
//        và Embedded Tomcat. Spring Boot sẽ tự động thêm các thư viện cần thiết
//        thông qua cơ chế dependency management và auto-configuration.
//
//                Nhờ đó, việc khởi tạo và chạy ứng dụng Web trở nên đơn giản hơn, không cần
//        cấu hình XML phức tạp và cũng không cần cài đặt server Tomcat rời.
        SpringApplication.run(Session12Ex01Application.class, args);
        System.out.println("Hospital Web Service is ready on Embedded Tomcat!");
    }
}
