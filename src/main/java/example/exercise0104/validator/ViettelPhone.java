package example.exercise0104.validator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented

@Constraint(validatedBy = ViettelPhoneValidator.class)

@Target({ElementType.METHOD,ElementType.FIELD,ElementType.ANNOTATION_TYPE,ElementType.CONSTRUCTOR,ElementType.PARAMETER,ElementType.TYPE_USE})

@Retention(RetentionPolicy.RUNTIME)

public @interface ViettelPhone {
    String message() default "Số điện thoại phải thuộc nhà mạng Viettel";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
