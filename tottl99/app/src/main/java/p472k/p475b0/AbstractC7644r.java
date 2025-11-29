package p472k.p475b0;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.PARAMETER})
@Documented
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: k.b0.r */
/* loaded from: classes2.dex */
public @interface AbstractC7644r {
    String encoding() default "binary";
}
