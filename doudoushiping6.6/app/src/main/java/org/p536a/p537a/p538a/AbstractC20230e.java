package org.p536a.p537a.p538a;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.FIELD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.ANNOTATION_TYPE, ElementType.METHOD})
@Retention(RetentionPolicy.SOURCE)
/* renamed from: org.a.a.a.e */
/* loaded from: classes3.dex */
public @interface AbstractC20230e {
    /* renamed from: a */
    long[] m7288a() default {};

    /* renamed from: b */
    String[] m7287b() default {};

    /* renamed from: c */
    long[] m7286c() default {};

    /* renamed from: d */
    Class m7285d() default void.class;

    /* renamed from: e */
    Class m7284e() default void.class;
}
