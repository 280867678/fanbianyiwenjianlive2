package com.mobsandgeeks.saripaar.rule;

import com.mobsandgeeks.saripaar.AnnotationRule;
import com.mobsandgeeks.saripaar.annotation.Select;

public class SelectRule extends AnnotationRule<Select, Integer> {
    protected SelectRule(Select select) {
        super(select);
    }

    public boolean isValid(Integer num) {
        if (num != null) {
            return ((Select) this.mRuleAnnotation).defaultSelection() != num.intValue() ? true : null;
        } else {
            throw new IllegalArgumentException("'index' cannot be null.");
        }
    }
}
