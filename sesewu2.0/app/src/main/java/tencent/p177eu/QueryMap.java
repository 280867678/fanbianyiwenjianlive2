package tencent.p177eu;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.PARAMETER})
@Documented
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: tencent.eu.u */
/* loaded from: classes.dex */
public @interface QueryMap {
    boolean encoded() default false;
}
