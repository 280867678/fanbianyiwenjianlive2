package com.mobsandgeeks.saripaar.annotation;

import androidx.annotation.StringRes;
import com.mobsandgeeks.saripaar.rule.DomainRule;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.FIELD})
@ValidateUsing(DomainRule.class)
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes.dex */
public @interface Domain {
    boolean allowLocal() default false;

    String message() default "Invalid domain name";

    @StringRes
    int messageResId() default -1;

    int sequence() default -1;
}
