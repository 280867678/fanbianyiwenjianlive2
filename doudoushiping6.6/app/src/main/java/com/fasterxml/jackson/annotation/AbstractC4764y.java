package com.fasterxml.jackson.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@AbstractC4736a
@Target({ElementType.ANNOTATION_TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: com.fasterxml.jackson.annotation.y */
/* loaded from: classes3.dex */
public @interface AbstractC4764y {
    /* renamed from: a */
    boolean m54838a() default true;

    /* renamed from: b */
    String m54837b() default "";

    /* renamed from: c */
    String m54836c() default "";
}
