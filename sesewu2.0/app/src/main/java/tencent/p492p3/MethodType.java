package tencent.p492p3;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD, ElementType.TYPE})
@Documented
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: tencent.p3.d */
/* loaded from: classes.dex */
public @interface MethodType {
    MethodSource value() default MethodSource.HOME;
}
