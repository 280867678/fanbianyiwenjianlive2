package cd;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.METHOD, ElementType.FIELD, ElementType.ANNOTATION_TYPE})
@Retention(RetentionPolicy.CLASS)
/* renamed from: cd.̗̙̗̖̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public @interface AbstractC22945 {
    /* renamed from: ̖̗̖  reason: not valid java name and contains not printable characters */
    long m73413() default Long.MAX_VALUE;

    /* renamed from: ̖̗̗  reason: not valid java name and contains not printable characters */
    long m73414() default Long.MIN_VALUE;

    /* renamed from: ̙̙̖  reason: not valid java name and contains not printable characters */
    long m73415() default 1;

    /* renamed from: ̙̙̗  reason: not valid java name and contains not printable characters */
    long m73416() default -1;
}
