package com.p168a.p169a.p170a;

import com.p168a.p169a.p172c.Feature;
import com.p168a.p169a.p174d.SerializerFeature;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: com.a.a.a.d */
/* loaded from: classes.dex */
public @interface JSONType {
    /* renamed from: a */
    boolean m17417a() default true;

    /* renamed from: b */
    String[] m17416b() default {};

    /* renamed from: c */
    String[] m17415c() default {};

    /* renamed from: d */
    String[] m17414d() default {};

    /* renamed from: e */
    SerializerFeature[] m17413e() default {};

    /* renamed from: f */
    Feature[] m17412f() default {};

    /* renamed from: g */
    boolean m17411g() default true;

    /* renamed from: h */
    Class<?> m17410h() default Void.class;

    /* renamed from: i */
    Class<?> m17409i() default Void.class;

    /* renamed from: j */
    String m17408j() default "";

    /* renamed from: k */
    String m17407k() default "";

    /* renamed from: l */
    Class<?>[] m17406l() default {};

    /* renamed from: m */
    Class<?> m17405m() default Void.class;

    /* renamed from: n */
    Class<?> m17404n() default Void.class;

    /* renamed from: o */
    boolean m17403o() default false;
}
