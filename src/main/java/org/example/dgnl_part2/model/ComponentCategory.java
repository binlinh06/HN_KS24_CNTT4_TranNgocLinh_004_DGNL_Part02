package org.example.dgnl_part2.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "componentcategorys")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ComponentCategory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Tên hiển thị ko được để trống")
    @Size(min = 5,max = 100 , message = "Tên hiển thị phải từ 5 đến 100 ký tự")
    private String name;

    private String description;

    @OneToMany(mappedBy = "category",cascade = CascadeType.ALL)
    private List<KeyboardPart> parts = new ArrayList<>();
}
