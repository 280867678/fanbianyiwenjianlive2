package p469k.p472b0;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD})
@Documented
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: k.b0.h */
/* loaded from: classes2.dex */
public @interface AbstractC7661h {
    boolean hasBody() default false;

    String method();

    String path() default "";
}
