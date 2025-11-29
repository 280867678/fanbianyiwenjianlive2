package org.jetbrains.annotations;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD, ElementType.FIELD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
@Documented
@Retention(RetentionPolicy.CLASS)
/* renamed from: org.jetbrains.annotations.d */
/* loaded from: classes3.dex */
public @interface AbstractC21186d {
    /* renamed from: a */
    String m2569a() default "";

    /* renamed from: b */
    Class<? extends Exception> m2568b() default Exception.class;
}
