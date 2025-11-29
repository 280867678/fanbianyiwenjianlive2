package android.support.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.ANNOTATION_TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.CLASS)
/* renamed from: android.support.annotation.am */
/* loaded from: classes3.dex */
public @interface AbstractC0215am {

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER})
    /* renamed from: android.support.annotation.am$a */
    /* loaded from: classes3.dex */
    public @interface AbstractC0216a {
        /* renamed from: a */
        AbstractC0215am m72221a() default @AbstractC0215am;
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER})
    /* renamed from: android.support.annotation.am$b */
    /* loaded from: classes3.dex */
    public @interface AbstractC0217b {
        /* renamed from: a */
        AbstractC0215am m72220a() default @AbstractC0215am;
    }

    /* renamed from: a */
    String m72225a() default "";

    /* renamed from: b */
    String[] m72224b() default {};

    /* renamed from: c */
    String[] m72223c() default {};

    /* renamed from: d */
    boolean m72222d() default false;
}
