package tencent.p052b1;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import tencent.p052b1.Lifecycle;

@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: tencent.b1.n */
/* loaded from: classes.dex */
public @interface OnLifecycleEvent {
    Lifecycle.EnumC0983a value();
}
