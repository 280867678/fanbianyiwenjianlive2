package com.fasterxml.jackson.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@AbstractC4736a
@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: com.fasterxml.jackson.annotation.s */
/* loaded from: classes3.dex */
public @interface AbstractC4757s {
    /* renamed from: a */
    String[] m54847a() default {};

    /* renamed from: b */
    boolean m54846b() default false;
}
