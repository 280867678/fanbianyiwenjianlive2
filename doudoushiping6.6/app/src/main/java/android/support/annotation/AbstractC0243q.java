package android.support.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD, ElementType.PARAMETER, ElementType.FIELD, ElementType.LOCAL_VARIABLE, ElementType.ANNOTATION_TYPE})
@Retention(RetentionPolicy.CLASS)
/* renamed from: android.support.annotation.q */
/* loaded from: classes3.dex */
public @interface AbstractC0243q {
    /* renamed from: a */
    double m72211a() default Double.NEGATIVE_INFINITY;

    /* renamed from: b */
    double m72210b() default Double.POSITIVE_INFINITY;

    /* renamed from: c */
    boolean m72209c() default true;

    /* renamed from: d */
    boolean m72208d() default true;
}
