package com.fasterxml.jackson.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@AbstractC4736a
@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: com.fasterxml.jackson.annotation.v */
/* loaded from: classes3.dex */
public @interface AbstractC4760v {

    /* renamed from: com.fasterxml.jackson.annotation.v$a */
    /* loaded from: classes3.dex */
    public @interface AbstractC4761a {
        /* renamed from: a */
        Class<?> m54841a();

        /* renamed from: b */
        String m54840b() default "";
    }

    /* renamed from: a */
    AbstractC4761a[] m54842a();
}
