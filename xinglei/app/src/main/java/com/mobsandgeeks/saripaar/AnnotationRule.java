package com.mobsandgeeks.saripaar;

import android.content.Context;
import com.seven.movie.commonsdk.core.EventBusHub;
import java.lang.annotation.Annotation;

/* loaded from: classes.dex */
public abstract class AnnotationRule<RULE_ANNOTATION extends Annotation, DATA_TYPE> extends Rule<DATA_TYPE> {
    protected final RULE_ANNOTATION mRuleAnnotation;

    /* JADX INFO: Access modifiers changed from: protected */
    public AnnotationRule(RULE_ANNOTATION rule_annotation) {
        super(rule_annotation != null ? ((Integer) Reflector.getAttributeValue(rule_annotation, "sequence", Integer.TYPE)).intValue() : -1);
        if (rule_annotation != null) {
            this.mRuleAnnotation = rule_annotation;
            return;
        }
        throw new IllegalArgumentException("'ruleAnnotation' cannot be null.");
    }

    @Override // com.mobsandgeeks.saripaar.Rule
    public String getMessage(Context context) {
        int intValue = ((Integer) Reflector.getAttributeValue(this.mRuleAnnotation, "messageResId", Integer.class)).intValue();
        if (intValue != -1) {
            return context.getString(intValue);
        }
        return (String) Reflector.getAttributeValue(this.mRuleAnnotation, EventBusHub.RED.MESSAGE, String.class);
    }
}
