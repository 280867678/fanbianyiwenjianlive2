package androidx.lifecycle;

import androidx.annotation.NonNull;
import androidx.lifecycle.ClassesInfoCache;
import androidx.lifecycle.Lifecycle;

/* loaded from: classes.dex */
public class ReflectiveGenericLifecycleObserver implements LifecycleEventObserver {

    /* renamed from: a */
    public final Object f4650a;

    /* renamed from: b */
    public final ClassesInfoCache.CallbackInfo f4651b;

    public ReflectiveGenericLifecycleObserver(Object obj) {
        this.f4650a = obj;
        this.f4651b = ClassesInfoCache.f4591a.m38261b(this.f4650a.getClass());
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    /* renamed from: a */
    public void mo36196a(@NonNull LifecycleOwner lifecycleOwner, @NonNull Lifecycle.Event event) {
        this.f4651b.m38259a(lifecycleOwner, event, this.f4650a);
    }
}
