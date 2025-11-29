package com.p168a.p169a.p170a;

import com.p168a.p169a.p172c.Feature;
import com.p168a.p169a.p174d.SerializerFeature;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD, ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: com.a.a.a.b */
/* loaded from: classes.dex */
public @interface JSONField {
    /* renamed from: a */
    int m17432a() default 0;

    /* renamed from: b */
    String m17431b() default "";

    /* renamed from: c */
    String m17430c() default "";

    /* renamed from: d */
    boolean m17429d() default true;

    /* renamed from: e */
    boolean m17428e() default true;

    /* renamed from: f */
    SerializerFeature[] m17427f() default {};

    /* renamed from: g */
    Feature[] m17426g() default {};

    /* renamed from: h */
    String m17425h() default "";

    /* renamed from: i */
    boolean m17424i() default false;

    /* renamed from: j */
    Class<?> m17423j() default Void.class;

    /* renamed from: k */
    Class<?> m17422k() default Void.class;

    /* renamed from: l */
    String[] m17421l() default {};

    /* renamed from: m */
    boolean m17420m() default false;
}
