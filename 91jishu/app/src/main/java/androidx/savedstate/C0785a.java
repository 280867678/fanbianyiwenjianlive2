package androidx.savedstate;

import android.os.Bundle;
import androidx.lifecycle.AbstractC0618e;

/* renamed from: androidx.savedstate.a */
/* loaded from: classes.dex */
public final class C0785a {

    /* renamed from: a */
    private final AbstractC0786b f3889a;

    /* renamed from: b */
    private final SavedStateRegistry f3890b = new SavedStateRegistry();

    private C0785a(AbstractC0786b abstractC0786b) {
        this.f3889a = abstractC0786b;
    }

    /* renamed from: a */
    public static C0785a m23038a(AbstractC0786b abstractC0786b) {
        return new C0785a(abstractC0786b);
    }

    /* renamed from: b */
    public SavedStateRegistry m23037b() {
        return this.f3890b;
    }

    /* renamed from: c */
    public void m23036c(Bundle bundle) {
        AbstractC0618e lifecycle = this.f3889a.getLifecycle();
        if (lifecycle.mo23961b() == AbstractC0618e.EnumC0620b.INITIALIZED) {
            lifecycle.mo23962a(new Recreator(this.f3889a));
            this.f3890b.m23044b(lifecycle, bundle);
            return;
        }
        throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
    }

    /* renamed from: d */
    public void m23035d(Bundle bundle) {
        this.f3890b.m23043c(bundle);
    }
}
