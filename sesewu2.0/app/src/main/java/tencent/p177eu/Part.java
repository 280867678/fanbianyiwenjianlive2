package tencent.p177eu;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.PARAMETER})
@Documented
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: tencent.eu.q */
/* loaded from: classes.dex */
public @interface Part {
    String encoding() default "binary";

    String value() default "";
}
