package com.bumptech.glide.manager;

import androidx.annotation.NonNull;
import com.bumptech.glide.util.C2281l;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* renamed from: com.bumptech.glide.manager.a */
/* loaded from: classes.dex */
class ActivityFragmentLifecycle implements Lifecycle {

    /* renamed from: a */
    private final Set<LifecycleListener> f14082a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b */
    private boolean f14083b;

    /* renamed from: c */
    private boolean f14084c;

    @Override // com.bumptech.glide.manager.Lifecycle
    /* renamed from: a */
    public void mo27637a(@NonNull LifecycleListener iVar) {
        this.f14082a.add(iVar);
        if (this.f14084c) {
            iVar.mo27454d();
        } else if (this.f14083b) {
            iVar.mo27458b();
        } else {
            iVar.mo27456c();
        }
    }

    @Override // com.bumptech.glide.manager.Lifecycle
    /* renamed from: b */
    public void mo27636b(@NonNull LifecycleListener iVar) {
        this.f14082a.remove(iVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m27645a() {
        this.f14083b = true;
        for (LifecycleListener iVar : C2281l.m27307a(this.f14082a)) {
            iVar.mo27458b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m27644b() {
        this.f14083b = false;
        for (LifecycleListener iVar : C2281l.m27307a(this.f14082a)) {
            iVar.mo27456c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m27643c() {
        this.f14084c = true;
        for (LifecycleListener iVar : C2281l.m27307a(this.f14082a)) {
            iVar.mo27454d();
        }
    }
}
