package com.fasterxml.jackson.databind.annotation;

import com.fasterxml.jackson.annotation.AbstractC4736a;
import com.fasterxml.jackson.databind.AbstractC4869d;
import com.fasterxml.jackson.databind.AbstractC4928h;
import com.fasterxml.jackson.databind.util.AbstractC5109i;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@AbstractC4736a
@Target({ElementType.ANNOTATION_TYPE, ElementType.METHOD, ElementType.FIELD, ElementType.TYPE, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: com.fasterxml.jackson.databind.annotation.c */
/* loaded from: classes3.dex */
public @interface AbstractC4854c {
    /* renamed from: a */
    Class<? extends AbstractC4869d> m53833a() default AbstractC4869d.AbstractC4870a.class;

    /* renamed from: b */
    Class<? extends AbstractC4869d> m53832b() default AbstractC4869d.AbstractC4870a.class;

    /* renamed from: c */
    Class<? extends AbstractC4928h> m53831c() default AbstractC4928h.AbstractC4929a.class;

    /* renamed from: d */
    Class<?> m53830d() default Void.class;

    /* renamed from: e */
    Class<? extends AbstractC5109i> m53829e() default AbstractC5109i.AbstractC5110a.class;

    /* renamed from: f */
    Class<? extends AbstractC5109i> m53828f() default AbstractC5109i.AbstractC5110a.class;

    /* renamed from: g */
    Class<?> m53827g() default Void.class;

    /* renamed from: h */
    Class<?> m53826h() default Void.class;

    /* renamed from: i */
    Class<?> m53825i() default Void.class;
}
