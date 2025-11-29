package com.fasterxml.jackson.databind.annotation;

import com.fasterxml.jackson.annotation.AbstractC4736a;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.ser.VirtualBeanPropertyWriter;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@AbstractC4736a
@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: com.fasterxml.jackson.databind.annotation.b */
/* loaded from: classes3.dex */
public @interface AbstractC4851b {

    /* renamed from: com.fasterxml.jackson.databind.annotation.b$a */
    /* loaded from: classes2.dex */
    public @interface AbstractC4852a {
        /* renamed from: a */
        String m53844a();

        /* renamed from: b */
        String m53843b() default "";

        /* renamed from: c */
        String m53842c() default "";

        /* renamed from: d */
        JsonInclude.Include m53841d() default JsonInclude.Include.NON_NULL;

        /* renamed from: e */
        boolean m53840e() default false;
    }

    /* renamed from: com.fasterxml.jackson.databind.annotation.b$b */
    /* loaded from: classes2.dex */
    public @interface AbstractC4853b {
        /* renamed from: a */
        Class<? extends VirtualBeanPropertyWriter> m53839a();

        /* renamed from: b */
        String m53838b() default "";

        /* renamed from: c */
        String m53837c() default "";

        /* renamed from: d */
        JsonInclude.Include m53836d() default JsonInclude.Include.NON_NULL;

        /* renamed from: e */
        boolean m53835e() default false;

        /* renamed from: f */
        Class<?> m53834f() default Object.class;
    }

    /* renamed from: a */
    AbstractC4852a[] m53847a() default {};

    /* renamed from: b */
    AbstractC4853b[] m53846b() default {};

    /* renamed from: c */
    boolean m53845c() default false;
}
