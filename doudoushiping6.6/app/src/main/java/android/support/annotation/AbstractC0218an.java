package android.support.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.METHOD, ElementType.FIELD, ElementType.ANNOTATION_TYPE})
@Retention(RetentionPolicy.CLASS)
/* renamed from: android.support.annotation.an */
/* loaded from: classes3.dex */
public @interface AbstractC0218an {
    /* renamed from: a */
    long m72219a() default -1;

    /* renamed from: b */
    long m72218b() default Long.MIN_VALUE;

    /* renamed from: c */
    long m72217c() default Long.MAX_VALUE;

    /* renamed from: d */
    long m72216d() default 1;
}
