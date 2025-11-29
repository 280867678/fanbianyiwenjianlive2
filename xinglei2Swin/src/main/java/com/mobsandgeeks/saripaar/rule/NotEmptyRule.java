package com.mobsandgeeks.saripaar.rule;

import android.content.Context;
import com.mobsandgeeks.saripaar.ContextualAnnotationRule;
import com.mobsandgeeks.saripaar.ValidationContext;
import com.mobsandgeeks.saripaar.annotation.NotEmpty;

public class NotEmptyRule extends ContextualAnnotationRule<NotEmpty, String> {
    protected NotEmptyRule(NotEmpty notEmpty, ValidationContext validationContext) {
        super(notEmpty, validationContext);
    }

    public boolean isValid(String str) {
        int i = 0;
        if (str != null) {
            String string;
            if (((NotEmpty) this.mRuleAnnotation).trim()) {
                str = str.trim();
            }
            Context context = this.mValidationContext.getContext();
            if (((NotEmpty) this.mRuleAnnotation).emptyTextResId() != -1) {
                string = context.getString(((NotEmpty) this.mRuleAnnotation).emptyTextResId());
            } else {
                string = ((NotEmpty) this.mRuleAnnotation).emptyText();
            }
            if (string.equals(str) || "".equals(str) != null) {
                i = 1;
            }
        }
        return i ^ 1;
    }
}
