package com.p168a.p169a.p170a;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: com.a.a.a.c */
/* loaded from: classes.dex */
public @interface JSONPOJOBuilder {
    /* renamed from: a */
    String m17419a() default "build";

    /* renamed from: b */
    String m17418b() default "with";
}
