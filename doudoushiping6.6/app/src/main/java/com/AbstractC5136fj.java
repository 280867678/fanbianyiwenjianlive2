package com;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* compiled from: ۖۢۢۖۖۢۢۢۖۢۢۢۢۢۖۖۢۢۖۢۢۢۢۖۖۢۢۢۖۢ */
@Target({ElementType.TYPE, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: com.fj */
/* loaded from: classes6.dex */
public @interface AbstractC5136fj {
    boolean nullSafe() default true;

    Class<?> value();
}
