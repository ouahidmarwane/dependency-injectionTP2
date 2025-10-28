package ma.ouahidm.tp2jee;

import ma.ouahidm.tp2jee.Repository.ProductRepository;
import ma.ouahidm.tp2jee.entities.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

@SpringBootApplication
public class Tp2JeeApplication implements CommandLineRunner {
    @Autowired
    private ProductRepository productRepository;
    public static void main(String[] args) {
        SpringApplication.run(Tp2JeeApplication.class, args);
    }
    @Override
    public void run(String... args) throws Exception {
        productRepository.save(new Product(null,"computer",4000,12));
        productRepository.save(new Product(null,"Printer",1200,5));
        productRepository.save(new Product(null,"Smartphone",3200,20));
        List<Product> products = productRepository.findAll();
        products.forEach(p ->{
            System.out.println(p.toString());
        });
        Product product = productRepository.findById(Long.valueOf(1)).get();
        System.out.println("*******");
        System.out.println(product.getId());
        System.out.println(product.getName());
        System.out.println(product.getPrice());
        System.out.println(product.getQuantity());
        System.out.println("********");
        System.out.println("--------------------");
        List<Product> productList = productRepository.findByNameContains("c");
        productList.forEach(p->{
            System.out.println(p);
        });
        System.out.println("----------------");
        List<Product> productList2 = productRepository.search("%c%");
        productList.forEach(p->{
            System.out.println(p);
        });
        System.out.println("----------------");
        List<Product> productList3 = productRepository.searchByPrice(3000);
        productList.forEach(p->{
            System.out.println(p);
        });
    }
}
