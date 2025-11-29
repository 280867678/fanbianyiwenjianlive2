package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class CompositeGeneratedAdaptersObserver implements LifecycleEventObserver {

    /* renamed from: a */
    private final GeneratedAdapter[] f6940a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CompositeGeneratedAdaptersObserver(GeneratedAdapter[] eVarArr) {
        this.f6940a = eVarArr;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner iVar, Lifecycle.Event event) {
        MethodCallsLogger nVar = new MethodCallsLogger();
        for (GeneratedAdapter eVar : this.f6940a) {
            eVar.m37160a(iVar, event, false, nVar);
        }
        for (GeneratedAdapter eVar2 : this.f6940a) {
            eVar2.m37160a(iVar, event, true, nVar);
        }
    }
}
