package com.bumptech.glide.manager;

import androidx.annotation.NonNull;
import com.bumptech.glide.request.p148a.Target;
import com.bumptech.glide.util.C1996l;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* renamed from: com.bumptech.glide.manager.o */
/* loaded from: classes.dex */
public final class TargetTracker implements LifecycleListener {

    /* renamed from: a */
    private final Set<Target<?>> f12376a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: a */
    public void m24456a(@NonNull Target<?> pVar) {
        this.f12376a.add(pVar);
    }

    /* renamed from: b */
    public void m24455b(@NonNull Target<?> pVar) {
        this.f12376a.remove(pVar);
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: b */
    public void mo24325b() {
        for (Target pVar : C1996l.m24174a(this.f12376a)) {
            pVar.mo24325b();
        }
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: c */
    public void mo24323c() {
        for (Target pVar : C1996l.m24174a(this.f12376a)) {
            pVar.mo24323c();
        }
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: d */
    public void mo24321d() {
        for (Target pVar : C1996l.m24174a(this.f12376a)) {
            pVar.mo24321d();
        }
    }

    @NonNull
    /* renamed from: a */
    public List<Target<?>> m24457a() {
        return C1996l.m24174a(this.f12376a);
    }

    /* renamed from: e */
    public void m24454e() {
        this.f12376a.clear();
    }
}
