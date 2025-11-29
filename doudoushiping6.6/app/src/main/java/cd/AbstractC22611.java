package cd;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD, ElementType.PARAMETER, ElementType.FIELD, ElementType.LOCAL_VARIABLE, ElementType.ANNOTATION_TYPE})
@Retention(RetentionPolicy.CLASS)
/* renamed from: cd.̖̙̗̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public @interface AbstractC22611 {
    /* renamed from: ̖̙̗  reason: not valid java name and contains not printable characters */
    long m72965() default Long.MAX_VALUE;

    /* renamed from: ̙̖̖  reason: not valid java name and contains not printable characters */
    long m72966() default Long.MIN_VALUE;
}
