package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class CompositeGeneratedAdaptersObserver implements g {
    private final e[] o0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CompositeGeneratedAdaptersObserver(e[] eVarArr) {
        this.o0 = eVarArr;
    }

    @Override // androidx.lifecycle.g
    public void onStateChanged(i iVar, Lifecycle.Event event) {
        m mVar = new m();
        for (e eVar : this.o0) {
            eVar.a(iVar, event, false, mVar);
        }
        for (e eVar2 : this.o0) {
            eVar2.a(iVar, event, true, mVar);
        }
    }
}
