package com.fasterxml.jackson.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@AbstractC4736a
@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: com.fasterxml.jackson.annotation.l */
/* loaded from: classes3.dex */
public @interface AbstractC4750l {
    /* renamed from: a */
    String m54857a() default "@id";

    /* renamed from: b */
    Class<? extends ObjectIdGenerator<?>> m54856b();

    /* renamed from: c */
    Class<? extends AbstractC4738ab> m54855c() default C4739ac.class;

    /* renamed from: d */
    Class<?> m54854d() default Object.class;
}
