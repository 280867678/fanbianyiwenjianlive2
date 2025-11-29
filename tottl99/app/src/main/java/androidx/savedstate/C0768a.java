package androidx.savedstate;

import android.os.Bundle;
import androidx.lifecycle.AbstractC0605e;

/* renamed from: androidx.savedstate.a */
/* loaded from: classes.dex */
public final class C0768a {

    /* renamed from: a */
    private final AbstractC0769b f3883a;

    /* renamed from: b */
    private final SavedStateRegistry f3884b = new SavedStateRegistry();

    private C0768a(AbstractC0769b abstractC0769b) {
        this.f3883a = abstractC0769b;
    }

    /* renamed from: a */
    public static C0768a m4477a(AbstractC0769b abstractC0769b) {
        return new C0768a(abstractC0769b);
    }

    /* renamed from: b */
    public SavedStateRegistry mo4608b() {
        return this.f3884b;
    }

    /* renamed from: c */
    public void mo4609c(Bundle bundle) {
        AbstractC0605e lifecycle = this.f3883a.getLifecycle();
        if (lifecycle.mo3579b() == AbstractC0605e.EnumC0607b.INITIALIZED) {
            lifecycle.mo3578a(new Recreator(this.f3883a));
            this.f3884b.mo4604b(lifecycle, bundle);
            return;
        }
        throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
    }

    /* renamed from: d */
    public void mo4610d(Bundle bundle) {
        this.f3884b.mo4605c(bundle);
    }
}
