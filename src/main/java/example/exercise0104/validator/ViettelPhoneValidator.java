package example.exercise0104.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.stereotype.Component;

@Component
public class ViettelPhoneValidator implements ConstraintValidator<ViettelPhone, String> {
    @Override
    public boolean isValid(String phone, ConstraintValidatorContext context) {
        System.out.println("Kiểm tra ViettelPhone: "+phone);
        if (phone ==null){
            return true;
        }
        return phone.matches("^(086|096|097|098|032|033|034|035|036|037|038|039)[0-9]{7}$");
    }
}

