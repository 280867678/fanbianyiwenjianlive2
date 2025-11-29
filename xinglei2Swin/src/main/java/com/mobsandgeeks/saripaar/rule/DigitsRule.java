package com.mobsandgeeks.saripaar.rule;

import com.mobsandgeeks.saripaar.AnnotationRule;
import com.mobsandgeeks.saripaar.annotation.Digits;
import java.util.Locale;

public class DigitsRule extends AnnotationRule<Digits, String> {
    protected DigitsRule(Digits digits) {
        super(digits);
    }

    public boolean isValid(String str) {
        int integer = ((Digits) this.mRuleAnnotation).integer();
        int fraction = ((Digits) this.mRuleAnnotation).fraction();
        return str.matches(String.format(Locale.US, "(\\d{0,%d})(\\.\\d{1,%d})?", new Object[]{Integer.valueOf(integer), Integer.valueOf(fraction)}));
    }
}
