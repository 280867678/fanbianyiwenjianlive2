package com.mobsandgeeks.saripaar.rule;

import android.content.Context;
import com.mobsandgeeks.saripaar.ContextualAnnotationRule;
import com.mobsandgeeks.saripaar.ValidationContext;
import com.mobsandgeeks.saripaar.annotation.Future;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

public class FutureRule extends ContextualAnnotationRule<Future, String> {
    protected FutureRule(Future future, ValidationContext validationContext) {
        super(future, validationContext);
    }

    public boolean isValid(java.lang.String r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r0 = r1.getDateFormat();
        r2 = r0.parse(r2);	 Catch:{ ParseException -> 0x0009 }
        goto L_0x000a;
    L_0x0009:
        r2 = 0;
    L_0x000a:
        r0 = new java.util.Date;
        r0.<init>();
        if (r2 == 0) goto L_0x0019;
    L_0x0011:
        r2 = r2.after(r0);
        if (r2 == 0) goto L_0x0019;
    L_0x0017:
        r2 = 1;
        goto L_0x001a;
    L_0x0019:
        r2 = 0;
    L_0x001a:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mobsandgeeks.saripaar.rule.FutureRule.isValid(java.lang.String):boolean");
    }

    private DateFormat getDateFormat() {
        Context context = this.mValidationContext.getContext();
        int dateFormatResId = ((Future) this.mRuleAnnotation).dateFormatResId();
        return new SimpleDateFormat(dateFormatResId != -1 ? context.getString(dateFormatResId) : ((Future) this.mRuleAnnotation).dateFormat());
    }
}
