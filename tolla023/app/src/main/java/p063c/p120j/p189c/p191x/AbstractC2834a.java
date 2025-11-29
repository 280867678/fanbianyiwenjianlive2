package p063c.p120j.p189c.p191x;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.FIELD})
@Documented
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: c.j.c.x.a */
/* loaded from: classes.dex */
public @interface AbstractC2834a {
    boolean deserialize() default true;

    boolean serialize() default true;
}
