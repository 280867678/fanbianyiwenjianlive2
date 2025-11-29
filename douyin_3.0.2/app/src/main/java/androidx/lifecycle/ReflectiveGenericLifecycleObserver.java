package androidx.lifecycle;

import androidx.lifecycle.ClassesInfoCache;
import androidx.lifecycle.Lifecycle;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class ReflectiveGenericLifecycleObserver implements LifecycleEventObserver {

    /* renamed from: a */
    private final Object f5512a;

    /* renamed from: b */
    private final ClassesInfoCache.C0673a f5513b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ReflectiveGenericLifecycleObserver(Object obj) {
        this.f5512a = obj;
        this.f5513b = ClassesInfoCache.f5518a.m33491b(this.f5512a.getClass());
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    /* renamed from: a */
    public void mo31869a(LifecycleOwner kVar, Lifecycle.Event event) {
        this.f5513b.m33489a(kVar, event, this.f5512a);
    }
}
