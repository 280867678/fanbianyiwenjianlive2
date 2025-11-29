package com.bumptech.glide.manager;

import androidx.annotation.NonNull;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.util.Util;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class TargetTracker implements LifecycleListener {

    /* renamed from: a */
    public final Set<Target<?>> f12152a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: a */
    public void m32303a(@NonNull Target<?> target) {
        this.f12152a.add(target);
    }

    /* renamed from: b */
    public void m32302b(@NonNull Target<?> target) {
        this.f12152a.remove(target);
    }

    /* renamed from: d */
    public void m32301d() {
        this.f12152a.clear();
    }

    @NonNull
    /* renamed from: e */
    public List<Target<?>> m32300e() {
        return Util.m32065a(this.f12152a);
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void onDestroy() {
        for (Target target : Util.m32065a(this.f12152a)) {
            target.onDestroy();
        }
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: a */
    public void mo32161a() {
        for (Target target : Util.m32065a(this.f12152a)) {
            target.mo32161a();
        }
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    /* renamed from: b */
    public void mo32160b() {
        for (Target target : Util.m32065a(this.f12152a)) {
            target.mo32160b();
        }
    }
}
