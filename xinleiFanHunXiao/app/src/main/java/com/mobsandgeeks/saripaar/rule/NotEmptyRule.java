package com.mobsandgeeks.saripaar.rule;

import android.content.Context;
import com.mobsandgeeks.saripaar.ContextualAnnotationRule;
import com.mobsandgeeks.saripaar.ValidationContext;
import com.mobsandgeeks.saripaar.annotation.NotEmpty;

/* loaded from: classes.dex */
public class NotEmptyRule extends ContextualAnnotationRule<NotEmpty, String> {
    protected NotEmptyRule(NotEmpty notEmpty, ValidationContext validationContext) {
        super(notEmpty, validationContext);
    }

    public boolean isValid(String str) {
        String str2;
        boolean z = false;
        if (str != null) {
            if (((NotEmpty) this.mRuleAnnotation).trim()) {
                str = str.trim();
            }
            Context context = this.mValidationContext.getContext();
            if (((NotEmpty) this.mRuleAnnotation).emptyTextResId() != -1) {
                str2 = context.getString(((NotEmpty) this.mRuleAnnotation).emptyTextResId());
            } else {
                str2 = ((NotEmpty) this.mRuleAnnotation).emptyText();
            }
            if (str2.equals(str) || "".equals(str)) {
                z = true;
            }
        }
        return !z;
    }
}
