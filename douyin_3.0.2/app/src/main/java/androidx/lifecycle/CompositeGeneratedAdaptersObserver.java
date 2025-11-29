package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class CompositeGeneratedAdaptersObserver implements LifecycleEventObserver {

    /* renamed from: a */
    private final GeneratedAdapter[] f5485a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CompositeGeneratedAdaptersObserver(GeneratedAdapter[] fVarArr) {
        this.f5485a = fVarArr;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    /* renamed from: a */
    public void mo31869a(LifecycleOwner kVar, Lifecycle.Event event) {
        MethodCallsLogger pVar = new MethodCallsLogger();
        for (GeneratedAdapter fVar : this.f5485a) {
            fVar.m33480a(kVar, event, false, pVar);
        }
        for (GeneratedAdapter fVar2 : this.f5485a) {
            fVar2.m33480a(kVar, event, true, pVar);
        }
    }
}
