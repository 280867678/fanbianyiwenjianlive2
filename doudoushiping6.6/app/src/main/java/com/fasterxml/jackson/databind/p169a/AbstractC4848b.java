package com.fasterxml.jackson.databind.p169a;

import com.fasterxml.jackson.annotation.AbstractC4736a;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@AbstractC4736a
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: com.fasterxml.jackson.databind.a.b */
/* loaded from: classes3.dex */
public @interface AbstractC4848b {

    /* renamed from: a */
    public static final String f14515a = "##irrelevant";

    /* renamed from: a */
    String m53862a() default "";

    /* renamed from: b */
    String m53861b() default "any";

    @Deprecated
    /* renamed from: c */
    String m53860c() default "##irrelevant";

    @Deprecated
    /* renamed from: d */
    String m53859d() default "##irrelevant";
}
