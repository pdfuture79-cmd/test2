package kr.or.kdissw.admin;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.ImportResource;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
//@RestController
//@ComponentScan(basePackages = "kr.or.kdissw.admin")
 
//@ImportResource({
//        "classpath:spring/idgen-context.xml"
//})
//@ImportResource("classpath:spring/applicationContext-mybatis.xml")
//@MapperScan("kr.or.kdissw.admin.mapper")
@MapperScan(basePackages = "kr.or.kdissw.admin.mapper")
public class AdminApplication {

    public static void main(String[] args) {
        SpringApplication.run(AdminApplication.class, args);

    }

}