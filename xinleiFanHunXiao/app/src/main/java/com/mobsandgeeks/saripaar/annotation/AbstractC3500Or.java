package com.mobsandgeeks.saripaar.annotation;

import androidx.annotation.StringRes;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: com.mobsandgeeks.saripaar.annotation.Or */
/* loaded from: classes.dex */
public @interface AbstractC3500Or {
    String message() default "One of the rules must be valid";

    @StringRes
    int messageResId() default -1;
}
