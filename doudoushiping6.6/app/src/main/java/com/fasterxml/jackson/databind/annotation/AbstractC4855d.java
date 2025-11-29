package com.fasterxml.jackson.databind.annotation;

import com.fasterxml.jackson.annotation.AbstractC4736a;
import com.fasterxml.jackson.databind.PropertyNamingStrategy;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@AbstractC4736a
@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: com.fasterxml.jackson.databind.annotation.d */
/* loaded from: classes3.dex */
public @interface AbstractC4855d {
    /* renamed from: a */
    Class<? extends PropertyNamingStrategy> m53824a() default PropertyNamingStrategy.class;
}
