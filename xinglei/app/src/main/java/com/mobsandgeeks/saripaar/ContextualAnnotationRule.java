package com.mobsandgeeks.saripaar;

import java.lang.annotation.Annotation;

/* loaded from: classes.dex */
public abstract class ContextualAnnotationRule<RULE_ANNOTATION extends Annotation, DATA_TYPE> extends AnnotationRule<RULE_ANNOTATION, DATA_TYPE> {
    protected ValidationContext mValidationContext;

    /* JADX INFO: Access modifiers changed from: protected */
    public ContextualAnnotationRule(RULE_ANNOTATION rule_annotation, ValidationContext validationContext) {
        super(rule_annotation);
        if (validationContext != null) {
            this.mValidationContext = validationContext;
            return;
        }
        throw new IllegalArgumentException("'validationContext' cannot be null.");
    }
}
