package p063c.p118i.p187c.p189x;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.TYPE, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: c.i.c.x.b */
/* loaded from: classes.dex */
public @interface AbstractC2811b {
    boolean nullSafe() default true;

    Class<?> value();
}
