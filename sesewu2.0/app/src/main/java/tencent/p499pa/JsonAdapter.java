package tencent.p499pa;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.TYPE, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: tencent.pa.a */
/* loaded from: classes.dex */
public @interface JsonAdapter {
    boolean nullSafe() default true;

    Class<?> value();
}
