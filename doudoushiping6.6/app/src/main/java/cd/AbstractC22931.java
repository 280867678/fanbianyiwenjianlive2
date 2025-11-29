package cd;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.ANNOTATION_TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.CLASS)
/* renamed from: cd.̗̙̖̙̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public @interface AbstractC22931 {
    /* renamed from: ̖̗̙  reason: not valid java name and contains not printable characters */
    String[] m73404() default {};

    /* renamed from: ̖̙̙  reason: not valid java name and contains not printable characters */
    String m73405() default "";

    /* renamed from: ̙̗̗  reason: not valid java name and contains not printable characters */
    boolean m73406() default false;

    /* renamed from: ̙̙̙  reason: not valid java name and contains not printable characters */
    String[] m73407() default {};
}
