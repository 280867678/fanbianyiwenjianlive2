package androidx.lifecycle;

import androidx.lifecycle.ClassesInfoCache;
import androidx.lifecycle.Lifecycle;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class ReflectiveGenericLifecycleObserver implements LifecycleEventObserver {

    /* renamed from: a */
    private final Object f6967a;

    /* renamed from: b */
    private final ClassesInfoCache.C0808a f6968b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ReflectiveGenericLifecycleObserver(Object obj) {
        this.f6967a = obj;
        this.f6968b = ClassesInfoCache.f6973a.m37171b(this.f6967a.getClass());
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner iVar, Lifecycle.Event event) {
        this.f6968b.m37169a(iVar, event, this.f6967a);
    }
}
