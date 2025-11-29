package androidx.savedstate;

import android.os.Bundle;
import androidx.lifecycle.AbstractC0618e;

/* renamed from: androidx.savedstate.a */
/* loaded from: classes.dex */
public final class C0792a {

    /* renamed from: a */
    private final AbstractC0793b f3934a;

    /* renamed from: b */
    private final SavedStateRegistry f3935b = new SavedStateRegistry();

    private C0792a(AbstractC0793b abstractC0793b) {
        this.f3934a = abstractC0793b;
    }

    /* renamed from: a */
    public static C0792a m24040a(AbstractC0793b abstractC0793b) {
        return new C0792a(abstractC0793b);
    }

    /* renamed from: b */
    public SavedStateRegistry m24039b() {
        return this.f3935b;
    }

    /* renamed from: c */
    public void m24038c(Bundle bundle) {
        AbstractC0618e lifecycle = this.f3934a.getLifecycle();
        if (lifecycle.mo24996b() == AbstractC0618e.EnumC0620b.INITIALIZED) {
            lifecycle.mo24997a(new Recreator(this.f3934a));
            this.f3935b.m24046b(lifecycle, bundle);
            return;
        }
        throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
    }

    /* renamed from: d */
    public void m24037d(Bundle bundle) {
        this.f3935b.m24045c(bundle);
    }
}
