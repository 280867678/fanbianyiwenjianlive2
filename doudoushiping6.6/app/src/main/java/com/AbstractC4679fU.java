package com;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* compiled from: ۢۖۢۢۢۖۖۢۢۖۢۖۖۢۢۖۢۢۢۖۖۢۢۖۖۢۢۢۖۖ */
@Target({ElementType.FIELD, ElementType.METHOD})
@Documented
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: com.fU */
/* loaded from: classes6.dex */
public @interface AbstractC4679fU {
    String[] alternate() default {};

    String value();
}
