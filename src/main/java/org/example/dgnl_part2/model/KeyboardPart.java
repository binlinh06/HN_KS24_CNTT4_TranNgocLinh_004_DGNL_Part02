package org.example.dgnl_part2.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import jdk.jfr.Category;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "keyboardparts")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class KeyboardPart {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Tên hiển thị ko được để trống")
    @Size(min = 5,max = 150 , message = "Tên hiển thị phải từ 5 đến 150 ký tự")
    private String partName;

    @NotBlank(message = "Tên hiển thị ko được để trống")
    private String manufacturer;

    private Double price;

    @NotNull(message = "Ko được để trống")
    @PastOrPresent(message = "Ko được là ngày trong tương lai")
    private LocalDate releaseDate;

    private String partImage;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private ComponentCategory category;

    private boolean inStock;
}

/*
2.Thêm mới và file Upload
Xây dựng thêm mới CC và KBP với các yêu cầu
 */