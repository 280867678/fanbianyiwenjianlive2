package com.mobsandgeeks.saripaar.rule;

import com.mobsandgeeks.saripaar.AnnotationRule;
import com.mobsandgeeks.saripaar.annotation.Checked;

public class CheckedRule extends AnnotationRule<Checked, Boolean> {
    protected CheckedRule(Checked checked) {
        super(checked);
    }

    public boolean isValid(Boolean bool) {
        if (bool != null) {
            return ((Checked) this.mRuleAnnotation).value() == bool.booleanValue() ? true : null;
        } else {
            throw new IllegalArgumentException("'data' cannot be null.");
        }
    }
}
