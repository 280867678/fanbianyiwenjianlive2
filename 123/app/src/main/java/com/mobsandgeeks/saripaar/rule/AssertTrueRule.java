package com.mobsandgeeks.saripaar.rule;

import com.mobsandgeeks.saripaar.AnnotationRule;
import com.mobsandgeeks.saripaar.annotation.AssertTrue;

/* loaded from: classes.dex */
public class AssertTrueRule extends AnnotationRule<AssertTrue, Boolean> {
    protected AssertTrueRule(AssertTrue assertTrue) {
        super(assertTrue);
    }

    public boolean isValid(Boolean bool) {
        if (bool != null) {
            return bool.booleanValue();
        }
        throw new IllegalArgumentException("'data' cannot be null.");
    }
}
