package cd;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.FIELD})
@Retention(RetentionPolicy.CLASS)
/* renamed from: cd.̗̙̖̙̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public @interface AbstractC22935 {
    @AbstractC22611(m72966 = 1)
    int value() default 1;

    @AbstractC22611(m72966 = 1)
    /* renamed from: ̙̗̙  reason: not valid java name and contains not printable characters */
    int m73408() default 1;
}
