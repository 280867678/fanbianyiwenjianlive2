package android.support.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.FIELD, ElementType.PACKAGE})
@Retention(RetentionPolicy.CLASS)
/* renamed from: android.support.annotation.ak */
/* loaded from: classes3.dex */
public @interface AbstractC0213ak {
    @AbstractC0250x(m72204a = 1)
    /* renamed from: a */
    int m72229a() default 1;

    @AbstractC0250x(m72204a = 1)
    /* renamed from: b */
    int m72228b() default 1;
}
