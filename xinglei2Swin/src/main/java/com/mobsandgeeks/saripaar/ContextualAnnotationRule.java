package com.mobsandgeeks.saripaar;

import java.lang.annotation.Annotation;

public abstract class ContextualAnnotationRule<RULE_ANNOTATION extends Annotation, DATA_TYPE> extends AnnotationRule<RULE_ANNOTATION, DATA_TYPE> {
    protected ValidationContext mValidationContext;

    protected ContextualAnnotationRule(RULE_ANNOTATION rule_annotation, ValidationContext validationContext) {
        super(rule_annotation);
        if (validationContext != null) {
            this.mValidationContext = validationContext;
            return;
        }
        throw new IllegalArgumentException("'validationContext' cannot be null.");
    }
}
