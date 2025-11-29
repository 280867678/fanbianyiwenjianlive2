package org.jetbrains.annotations;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD, ElementType.CONSTRUCTOR})
@Documented
@Retention(RetentionPolicy.CLASS)
/* renamed from: org.jetbrains.annotations.b */
/* loaded from: classes3.dex */
public @interface AbstractC21184b {
    /* renamed from: a */
    String m2572a() default "";

    /* renamed from: b */
    boolean m2571b() default false;

    /* renamed from: c */
    String m2570c() default "";
}
