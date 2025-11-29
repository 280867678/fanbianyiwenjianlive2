package com.mobsandgeeks.saripaar.rule;

import com.mobsandgeeks.saripaar.AnnotationRule;
import com.mobsandgeeks.saripaar.annotation.Length;

public class LengthRule extends AnnotationRule<Length, String> {
    protected LengthRule(Length length) {
        super(length);
    }

    public boolean isValid(String str) {
        if (str != null) {
            Object obj;
            int min = ((Length) this.mRuleAnnotation).min();
            int max = ((Length) this.mRuleAnnotation).max();
            assertMinMax(min, max);
            if (((Length) this.mRuleAnnotation).trim()) {
                str = str.trim();
            }
            str = str.length();
            if (min != Integer.MIN_VALUE) {
                if (str < min) {
                    obj = null;
                    if (max != Integer.MAX_VALUE) {
                        if (str <= max) {
                            str = null;
                            return obj == null && str != null;
                        }
                    }
                    str = true;
                    if (obj == null) {
                        return false;
                    }
                }
            }
            obj = 1;
            if (max != Integer.MAX_VALUE) {
                if (str <= max) {
                    str = null;
                    if (obj == null) {
                        return false;
                    }
                }
            }
            str = true;
            if (obj == null) {
                return false;
            }
        }
        throw new IllegalArgumentException("'text' cannot be null.");
    }

    private void assertMinMax(int i, int i2) {
        if (i > i2) {
            throw new IllegalStateException(String.format("'min' (%d) should be less than or equal to 'max' (%d).", new Object[]{Integer.valueOf(i), Integer.valueOf(i2)}));
        }
    }
}
