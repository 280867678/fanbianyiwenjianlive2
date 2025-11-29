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
    private LifecycleRegistry f5240a = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m33777a() {
        if (this.f5240a == null) {
            this.f5240a = new LifecycleRegistry(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m33775b() {
        return this.f5240a != null;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        m33777a();
        return this.f5240a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m33776a(@NonNull Lifecycle.Event event) {
        this.f5240a.m33477a(event);
    }
}
