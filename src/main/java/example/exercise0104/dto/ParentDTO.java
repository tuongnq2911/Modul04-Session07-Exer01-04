package example.exercise0104.dto;

import example.exercise0104.validator.ViettelPhone;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class ParentDTO {
    @NotBlank(message = "Tên không được để trống")
    @Pattern(regexp = "^[A-Z].*",message = "Tên phải viết hoa chữ cái đầu")
    private String name;

    @NotBlank(message = "Số điện thoại không được để trống")
    @ViettelPhone(message = "Số điện thoại phải là đầu số Viettel")
    private String phone;
}
