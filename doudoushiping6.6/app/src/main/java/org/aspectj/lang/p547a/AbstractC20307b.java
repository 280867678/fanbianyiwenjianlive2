package org.aspectj.lang.p547a;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: org.aspectj.lang.a.b */
/* loaded from: classes3.dex */
public @interface AbstractC20307b {
    /* renamed from: a */
    String m7096a();

    /* renamed from: b */
    String m7095b() default "";
}
