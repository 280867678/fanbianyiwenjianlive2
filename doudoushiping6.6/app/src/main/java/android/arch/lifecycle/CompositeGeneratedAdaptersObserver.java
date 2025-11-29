package android.arch.lifecycle;

import android.arch.lifecycle.Lifecycle;
import android.support.annotation.RestrictTo;

@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes3.dex */
public class CompositeGeneratedAdaptersObserver implements GenericLifecycleObserver {

    /* renamed from: a */
    private final AbstractC0032c[] f42a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CompositeGeneratedAdaptersObserver(AbstractC0032c[] cVarArr) {
        this.f42a = cVarArr;
    }

    @Override // android.arch.lifecycle.GenericLifecycleObserver
    /* renamed from: a */
    public void mo72545a(AbstractC0034e eVar, Lifecycle.Event event) {
        C0042j jVar = new C0042j();
        for (AbstractC0032c cVar : this.f42a) {
            cVar.m72529a(eVar, event, false, jVar);
        }
        for (AbstractC0032c cVar2 : this.f42a) {
            cVar2.m72529a(eVar, event, true, jVar);
        }
    }
}
