package cd;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD, ElementType.PARAMETER, ElementType.FIELD, ElementType.LOCAL_VARIABLE, ElementType.ANNOTATION_TYPE})
@Retention(RetentionPolicy.CLASS)
/* renamed from: cd.̖̗̗̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public @interface AbstractC22468 {
    /* renamed from: ̖̖̗  reason: not valid java name and contains not printable characters */
    boolean m72865() default true;

    /* renamed from: ̖̖̙  reason: not valid java name and contains not printable characters */
    boolean m72866() default true;

    /* renamed from: ̗̗̖  reason: not valid java name and contains not printable characters */
    double m72867() default Double.POSITIVE_INFINITY;

    /* renamed from: ̗̙̖  reason: not valid java name and contains not printable characters */
    double m72868() default Double.NEGATIVE_INFINITY;
}
