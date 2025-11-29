package org.p536a.p537a.p538a;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.PARAMETER, ElementType.METHOD})
@Retention(RetentionPolicy.CLASS)
/* renamed from: org.a.a.a.a */
/* loaded from: classes3.dex */
public @interface AbstractC20209a {

    /* renamed from: a */
    public static final String f62477a = "The method argument (if parameter was annotated) or this container (if instance method was annotated)";

    /* renamed from: b */
    public static final String f62478b = "this";

    /* renamed from: c */
    public static final String f62479c = "This container (if the parameter was annotated) or the return value (if instance method was annotated)";

    /* renamed from: d */
    public static final String f62480d = "The return value of this method";

    /* renamed from: e */
    public static final String f62481e = "this";

    /* renamed from: a */
    String m7295a() default "The method argument (if parameter was annotated) or this container (if instance method was annotated)";

    /* renamed from: b */
    boolean m7294b() default false;

    /* renamed from: c */
    String m7293c() default "This container (if the parameter was annotated) or the return value (if instance method was annotated)";

    /* renamed from: d */
    boolean m7292d() default false;
}
