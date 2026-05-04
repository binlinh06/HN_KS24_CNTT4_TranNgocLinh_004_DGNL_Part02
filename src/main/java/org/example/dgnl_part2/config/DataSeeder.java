package org.example.dgnl_part2.config;

import org.example.dgnl_part2.model.ComponentCategory;
import org.example.dgnl_part2.model.KeyboardPart;
import org.example.dgnl_part2.repository.IComponentCategoryRepository;
import org.example.dgnl_part2.repository.IKeyboardPartRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.util.List;

@Configuration
public class DataSeeder {

    @Bean
    public CommandLineRunner seedData(
            IKeyboardPartRepository partRepo,
            IComponentCategoryRepository cateRepo
    ){
        return args -> {

            if(partRepo.count() == 0){

                ComponentCategory switchCate = new ComponentCategory();
                switchCate.setName("Switch");

                ComponentCategory keycapCate = new ComponentCategory();
                keycapCate.setName("Keycap");

                ComponentCategory pcbCate = new ComponentCategory();
                pcbCate.setName("PCB Board");

                cateRepo.saveAll(List.of(switchCate, keycapCate, pcbCate));

                for (int i = 1; i <= 12; i++) {

                    KeyboardPart k = new KeyboardPart();
                    k.setPartName("Part " + i);
                    k.setManufacturer("Manufacturer");
                    k.setPrice(2000.0 + i);
                    k.setReleaseDate(LocalDate.now().minusDays(i));
                    k.setPartImage("image" + i);
                    k.setInStock(true);

                    if(i <= 4){
                        k.setCategory(switchCate);
                    } else if(i <= 8){
                        k.setCategory(keycapCate);
                    } else {
                        k.setCategory(pcbCate);
                    }

                    partRepo.save(k);
                }
            }
        };
    }
}