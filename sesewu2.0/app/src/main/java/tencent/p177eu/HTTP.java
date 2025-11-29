package tencent.p177eu;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD})
@Documented
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: tencent.eu.h */
/* loaded from: classes.dex */
public @interface HTTP {
    boolean hasBody() default false;

    String method();

    String path() default "";
}
