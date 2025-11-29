package cd;

import android.arch.lifecycle.GenericLifecycleObserver;
import android.arch.lifecycle.Lifecycle;

/* renamed from: cd.̗̖̖̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22677 {

    /* renamed from: ̗̖̙̗  reason: not valid java name and contains not printable characters */
    Lifecycle.State f68620;

    /* renamed from: ̗̙̗̙  reason: not valid java name and contains not printable characters */
    GenericLifecycleObserver f68621;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22677(AbstractC23051 r1, Lifecycle.State state) {
        this.f68621 = C22730.m69142(r1);
        this.f68620 = state;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̖ */
    public void m69221(AbstractC23050 r3, Lifecycle.Event event) {
        Lifecycle.State state = C23049.m68657(event);
        this.f68620 = C23049.m68649(this.f68620, state);
        this.f68621.̗(r3, event);
        this.f68620 = state;
    }
}
