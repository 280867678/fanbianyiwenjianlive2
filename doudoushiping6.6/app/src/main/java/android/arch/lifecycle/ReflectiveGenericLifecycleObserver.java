package android.arch.lifecycle;

import android.arch.lifecycle.C0022a;
import android.arch.lifecycle.Lifecycle;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class ReflectiveGenericLifecycleObserver implements GenericLifecycleObserver {

    /* renamed from: a */
    private final Object f54a;

    /* renamed from: b */
    private final C0022a.C0023a f55b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ReflectiveGenericLifecycleObserver(Object obj) {
        this.f54a = obj;
        this.f55b = C0022a.f59a.m72541b(this.f54a.getClass());
    }

    @Override // android.arch.lifecycle.GenericLifecycleObserver
    /* renamed from: a */
    public void mo72545a(AbstractC0034e eVar, Lifecycle.Event event) {
        this.f55b.m72539a(eVar, event, this.f54a);
    }
}
