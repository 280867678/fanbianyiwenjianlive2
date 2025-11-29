package com.fasterxml.jackson.databind.annotation;

import com.fasterxml.jackson.annotation.AbstractC4736a;
import com.fasterxml.jackson.databind.AbstractC4926g;
import com.fasterxml.jackson.databind.util.AbstractC5109i;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@AbstractC4736a
@Target({ElementType.ANNOTATION_TYPE, ElementType.METHOD, ElementType.FIELD, ElementType.TYPE, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes3.dex */
public @interface JsonSerialize {

    @Deprecated
    /* loaded from: classes3.dex */
    public enum Inclusion {
        ALWAYS,
        NON_NULL,
        NON_DEFAULT,
        NON_EMPTY,
        DEFAULT_INCLUSION
    }

    /* loaded from: classes3.dex */
    public enum Typing {
        DYNAMIC,
        STATIC,
        DEFAULT_TYPING
    }

    /* renamed from: a */
    Class<? extends AbstractC4926g> m53858a() default AbstractC4926g.AbstractC4927a.class;

    /* renamed from: b */
    Class<? extends AbstractC4926g> m53857b() default AbstractC4926g.AbstractC4927a.class;

    /* renamed from: c */
    Class<? extends AbstractC4926g> m53856c() default AbstractC4926g.AbstractC4927a.class;

    /* renamed from: d */
    Class<? extends AbstractC4926g> m53855d() default AbstractC4926g.AbstractC4927a.class;

    /* renamed from: e */
    Class<?> m53854e() default Void.class;

    /* renamed from: f */
    Class<?> m53853f() default Void.class;

    /* renamed from: g */
    Class<?> m53852g() default Void.class;

    /* renamed from: h */
    Typing m53851h() default Typing.DEFAULT_TYPING;

    /* renamed from: i */
    Class<? extends AbstractC5109i> m53850i() default AbstractC5109i.AbstractC5110a.class;

    /* renamed from: j */
    Class<? extends AbstractC5109i> m53849j() default AbstractC5109i.AbstractC5110a.class;

    @Deprecated
    /* renamed from: k */
    Inclusion m53848k() default Inclusion.DEFAULT_INCLUSION;
}
