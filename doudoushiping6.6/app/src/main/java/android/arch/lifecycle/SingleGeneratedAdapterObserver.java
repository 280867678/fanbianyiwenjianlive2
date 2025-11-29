package android.arch.lifecycle;

import android.arch.lifecycle.Lifecycle;
import android.support.annotation.RestrictTo;

@RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes3.dex */
public class SingleGeneratedAdapterObserver implements GenericLifecycleObserver {

    /* renamed from: a */
    private final AbstractC0032c f58a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SingleGeneratedAdapterObserver(AbstractC0032c cVar) {
        this.f58a = cVar;
    }

    @Override // android.arch.lifecycle.GenericLifecycleObserver
    /* renamed from: a */
    public void mo72545a(AbstractC0034e eVar, Lifecycle.Event event) {
        this.f58a.m72529a(eVar, event, false, null);
        this.f58a.m72529a(eVar, event, true, null);
    }
}
