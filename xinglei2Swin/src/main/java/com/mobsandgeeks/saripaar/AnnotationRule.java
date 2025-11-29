package com.mobsandgeeks.saripaar;

import android.content.Context;
import com.seven.movie.commonsdk.core.EventBusHub.RED;
import java.lang.annotation.Annotation;

public abstract class AnnotationRule<RULE_ANNOTATION extends Annotation, DATA_TYPE> extends Rule<DATA_TYPE> {
    protected final RULE_ANNOTATION mRuleAnnotation;

    protected AnnotationRule(RULE_ANNOTATION rule_annotation) {
        int intValue;
        if (rule_annotation != null) {
            intValue = ((Integer) Reflector.getAttributeValue(rule_annotation, "sequence", Integer.TYPE)).intValue();
        } else {
            intValue = -1;
        }
        super(intValue);
        if (rule_annotation != null) {
            this.mRuleAnnotation = rule_annotation;
            return;
        }
        throw new IllegalArgumentException("'ruleAnnotation' cannot be null.");
    }

    public String getMessage(Context context) {
        int intValue = ((Integer) Reflector.getAttributeValue(this.mRuleAnnotation, "messageResId", Integer.class)).intValue();
        if (intValue != -1) {
            return context.getString(intValue);
        }
        return (String) Reflector.getAttributeValue(this.mRuleAnnotation, RED.MESSAGE, String.class);
    }
}
