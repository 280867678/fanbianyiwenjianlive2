package p063c.p120j.p189c.p191x;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.TYPE, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: c.j.c.x.b */
/* loaded from: classes.dex */
public @interface AbstractC2835b {
    boolean nullSafe() default true;

    Class<?> value();
}
