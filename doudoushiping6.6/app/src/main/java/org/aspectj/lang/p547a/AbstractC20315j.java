package org.aspectj.lang.p547a;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: org.aspectj.lang.a.j */
/* loaded from: classes3.dex */
public @interface AbstractC20315j {
    /* renamed from: a */
    String m7079a();

    /* renamed from: b */
    Class[] m7078b() default {Object.class};
}
