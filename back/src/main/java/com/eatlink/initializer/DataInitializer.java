package com.eatlink.initializer;

import com.eatlink.entity.MenuItem;
import com.eatlink.repository.MenuItemRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final MenuItemRepository menuItemRepository;

    public DataInitializer(MenuItemRepository menuItemRepository) {
        this.menuItemRepository = menuItemRepository;
    }

    @Override
    public void run(String... args) {
        if (menuItemRepository.count() > 0)
            return;

        menuItemRepository.save(new MenuItem("Burger", 12.50, 10));
        menuItemRepository.save(new MenuItem("Frites", 4.00, 20));
        menuItemRepository.save(new MenuItem("Salade César", 9.50, 15));
        menuItemRepository.save(new MenuItem("Coca", 3.00, 30));
        menuItemRepository.save(new MenuItem("Eau", 2.00, 50));
    }
}
