package android.arch.lifecycle;

import android.arch.lifecycle.Lifecycle;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
/* renamed from: android.arch.lifecycle.l */
/* loaded from: classes.dex */
public @interface OnLifecycleEvent {
    /* renamed from: a */
    Lifecycle.EnumC0015a m26192a();
}
