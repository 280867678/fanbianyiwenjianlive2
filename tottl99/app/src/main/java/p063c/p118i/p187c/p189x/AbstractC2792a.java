package p063c.p118i.p187c.p189x;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.FIELD})
@Documented
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: c.i.c.x.a */
/* loaded from: classes.dex */
public @interface AbstractC2792a {
    boolean deserialize() default true;

    boolean serialize() default true;
}
