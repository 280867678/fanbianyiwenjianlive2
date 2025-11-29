package android.arch.lifecycle;

import android.arch.lifecycle.Lifecycle;

/* loaded from: classes.dex */
public class SingleGeneratedAdapterObserver implements GenericLifecycleObserver {

    /* renamed from: a */
    private final GeneratedAdapter f49a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SingleGeneratedAdapterObserver(GeneratedAdapter bVar) {
        this.f49a = bVar;
    }

    @Override // android.arch.lifecycle.GenericLifecycleObserver
    /* renamed from: a */
    public void mo26230a(LifecycleOwner eVar, Lifecycle.EnumC0015a aVar) {
        this.f49a.m26221a(eVar, aVar, false, null);
        this.f49a.m26221a(eVar, aVar, true, null);
    }
}
