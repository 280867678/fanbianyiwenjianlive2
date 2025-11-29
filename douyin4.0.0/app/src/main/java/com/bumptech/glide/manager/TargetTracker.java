package com.bumptech.glide.manager;

import androidx.annotation.NonNull;
import com.bumptech.glide.request.p155a.Target;
import com.bumptech.glide.util.C2281l;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* renamed from: com.bumptech.glide.manager.o */
/* loaded from: classes.dex */
public final class TargetTracker implements LifecycleListener {

    /* renamed from: a */
    private final Set<Target<?>> f14120a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: a */
    public void m27589a(@NonNull Target<?> pVar) {
        this.f14120a.add(pVar);
    }

    /* renamed from: b */
    public void m27588b(@NonNull Target<?> pVar) {
        this.f14120a.remove(pVar);
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: b */
    public void mo27458b() {
        for (Target pVar : C2281l.m27307a(this.f14120a)) {
            pVar.mo27458b();
        }
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: c */
    public void mo27456c() {
        for (Target pVar : C2281l.m27307a(this.f14120a)) {
            pVar.mo27456c();
        }
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: d */
    public void mo27454d() {
        for (Target pVar : C2281l.m27307a(this.f14120a)) {
            pVar.mo27454d();
        }
    }

    @NonNull
    /* renamed from: a */
    public List<Target<?>> m27590a() {
        return C2281l.m27307a(this.f14120a);
    }

    /* renamed from: e */
    public void m27587e() {
        this.f14120a.clear();
    }
}
