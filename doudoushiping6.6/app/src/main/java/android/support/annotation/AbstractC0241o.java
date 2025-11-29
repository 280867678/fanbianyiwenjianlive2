package android.support.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD, ElementType.PARAMETER, ElementType.FIELD, ElementType.LOCAL_VARIABLE, ElementType.ANNOTATION_TYPE})
@Documented
@Retention(RetentionPolicy.CLASS)
/* renamed from: android.support.annotation.o */
/* loaded from: classes3.dex */
public @interface AbstractC0241o {

    /* renamed from: a */
    public static final int f228a = 0;

    /* renamed from: b */
    public static final int f229b = 1;

    /* renamed from: c */
    public static final int f230c = 2;

    /* renamed from: a */
    int m72212a() default 1;
}
