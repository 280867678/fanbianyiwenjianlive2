package androidx.fragment.app;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.fragment.app.q */
/* loaded from: classes.dex */
public class FragmentViewLifecycleOwner implements LifecycleOwner {

    /* renamed from: a */
    private LifecycleRegistry f6687a = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m37455a() {
        if (this.f6687a == null) {
            this.f6687a = new LifecycleRegistry(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m37453b() {
        return this.f6687a != null;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        m37455a();
        return this.f6687a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m37454a(@NonNull Lifecycle.Event event) {
        this.f6687a.m37158a(event);
    }
}
