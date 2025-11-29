package android.arch.lifecycle;

import android.arch.lifecycle.Lifecycle;

/* loaded from: classes.dex */
public class CompositeGeneratedAdaptersObserver implements GenericLifecycleObserver {

    /* renamed from: a */
    private final GeneratedAdapter[] f26a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CompositeGeneratedAdaptersObserver(GeneratedAdapter[] bVarArr) {
        this.f26a = bVarArr;
    }

    @Override // android.arch.lifecycle.GenericLifecycleObserver
    /* renamed from: a */
    public void mo26230a(LifecycleOwner eVar, Lifecycle.EnumC0015a aVar) {
        MethodCallsLogger iVar = new MethodCallsLogger();
        for (GeneratedAdapter bVar : this.f26a) {
            bVar.m26221a(eVar, aVar, false, iVar);
        }
        for (GeneratedAdapter bVar2 : this.f26a) {
            bVar2.m26221a(eVar, aVar, true, iVar);
        }
    }
}
