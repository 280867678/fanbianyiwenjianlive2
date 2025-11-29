package tencent.p499pa;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.FIELD, ElementType.METHOD})
@Documented
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: tencent.pa.b */
/* loaded from: classes.dex */
public @interface SerializedName {
    String[] alternate() default {};

    String value();
}
