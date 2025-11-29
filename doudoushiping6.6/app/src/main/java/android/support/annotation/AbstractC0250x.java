package android.support.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD, ElementType.PARAMETER, ElementType.FIELD, ElementType.LOCAL_VARIABLE, ElementType.ANNOTATION_TYPE})
@Retention(RetentionPolicy.CLASS)
/* renamed from: android.support.annotation.x */
/* loaded from: classes3.dex */
public @interface AbstractC0250x {
    /* renamed from: a */
    long m72204a() default Long.MIN_VALUE;

    /* renamed from: b */
    long m72203b() default Long.MAX_VALUE;
}
