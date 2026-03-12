package example.exercise0104.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class StudentDTO {
    // Bài 1
    @NotBlank(message = "Họ và tên không được để trống")
    @Size(min = 5, max = 100, message = "Độ dài phải từ 5 đến 100 ký tự")
    private String fullName;

    @NotBlank(message = "Chuyên ngành không được để trống")
    private String major;

    // Bài 2
    @Min(value = 18,message = "Tuổi sinh viên phải từ 18 tuổi trở lên")
    private Integer age;

    @Min(value = 0,message = "Điển trung bình phải nằm trong thang điểm từ 0-10")
    @Max(value = 10,message = "Điển trung bình phải nằm trong thang điểm từ 0-10")
    private Double gpa;

    // Bài 3
    @Pattern(regexp = "^SV\\d{4}$",message = "Mã sinh viên phải bắt đầu bằng chứ 'SV', và theo sau là 4 chữ số(VD: SV0001)")
    private String studentCode;

    // Bài 5
    @NotNull(message = "Thông tin phụ huynh là bắt buộc")
    @Valid
    private ParentDTO parent;

}
