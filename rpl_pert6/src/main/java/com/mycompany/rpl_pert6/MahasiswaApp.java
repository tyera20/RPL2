package com.mycompany.rpl_pert6;

import com.mycompany.rpl_pert6.controller.MahasiswaController; // PERBAIKAN: controller bukan contrroller
import com.mycompany.rpl_pert6.service.MahasiswaService;
import com.mycompany.rpl_pert6.view.MahasiswaView;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

/**
 *
 * @author roula
 */
@SpringBootApplication
public class MahasiswaApp implements ApplicationRunner {
    
    @Autowired
    private MahasiswaService mahasiswaService;
    
    public static void main(String[] args) {
        System.setProperty("java.awt.headless", "false");
        
        // Start the Spring application and get the application context
        ApplicationContext context = SpringApplication.run(MahasiswaApp.class, args);
        
        // Instantiate the view and inject the controller manually
        MahasiswaController controller = context.getBean(MahasiswaController.class);
        MahasiswaView mahasiswaView = new MahasiswaView(controller);
        mahasiswaView.setVisible(true);
    }
    
    @Override
    public void run(ApplicationArguments args) throws Exception {
        // Optional: Add startup logic here if needed
    }
}