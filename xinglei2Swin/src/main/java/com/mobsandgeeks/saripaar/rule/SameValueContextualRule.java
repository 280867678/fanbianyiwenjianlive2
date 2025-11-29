package com.mobsandgeeks.saripaar.rule;

import android.view.View;
import com.mobsandgeeks.saripaar.ContextualAnnotationRule;
import com.mobsandgeeks.saripaar.ValidationContext;
import java.lang.annotation.Annotation;
import java.util.List;

class SameValueContextualRule<CONFIRM extends Annotation, SOURCE extends Annotation, DATA_TYPE> extends ContextualAnnotationRule<CONFIRM, DATA_TYPE> {
    private Class<CONFIRM> mConfirmClass;
    private Class<SOURCE> mSourceClass;

    protected SameValueContextualRule(CONFIRM confirm, Class<SOURCE> cls, ValidationContext validationContext) {
        super(confirm, validationContext);
        this.mConfirmClass = confirm.annotationType();
        this.mSourceClass = cls;
    }

    public boolean isValid(DATA_TYPE data_type) {
        List annotatedViews = this.mValidationContext.getAnnotatedViews(this.mSourceClass);
        int size = annotatedViews.size();
        if (size == 0) {
            throw new IllegalStateException(String.format("You should have a view annotated with '%s' to use '%s'.", new Object[]{this.mSourceClass.getName(), this.mConfirmClass.getName()}));
        } else if (size <= 1) {
            return data_type.equals(this.mValidationContext.getData((View) annotatedViews.get(0), this.mSourceClass));
        } else {
            throw new IllegalStateException(String.format("More than 1 field annotated with '%s'.", new Object[]{this.mSourceClass.getName()}));
        }
    }
}
