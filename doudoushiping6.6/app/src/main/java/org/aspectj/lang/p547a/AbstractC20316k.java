package org.aspectj.lang.p547a;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: org.aspectj.lang.a.k */
/* loaded from: classes3.dex */
public @interface AbstractC20316k {
    /* renamed from: a */
    String m7077a();

    /* renamed from: b */
    Class m7076b() default AbstractC20316k.class;
}
