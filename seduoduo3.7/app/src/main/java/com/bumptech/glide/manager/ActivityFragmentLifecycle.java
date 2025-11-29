package com.bumptech.glide.manager;

import androidx.annotation.NonNull;
import com.bumptech.glide.util.Util;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class ActivityFragmentLifecycle implements Lifecycle {

    /* renamed from: a */
    public final Set<LifecycleListener> f12119a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b */
    public boolean f12120b;

    /* renamed from: c */
    public boolean f12121c;

    @Override // com.bumptech.glide.manager.Lifecycle
    /* renamed from: a */
    public void mo32354a(@NonNull LifecycleListener lifecycleListener) {
        this.f12119a.remove(lifecycleListener);
    }

    @Override // com.bumptech.glide.manager.Lifecycle
    /* renamed from: b */
    public void mo32353b(@NonNull LifecycleListener lifecycleListener) {
        this.f12119a.add(lifecycleListener);
        if (this.f12121c) {
            lifecycleListener.onDestroy();
        } else if (this.f12120b) {
            lifecycleListener.mo32161a();
        } else {
            lifecycleListener.mo32160b();
        }
    }

    /* renamed from: c */
    public void m32361c() {
        this.f12120b = false;
        for (LifecycleListener lifecycleListener : Util.m32065a(this.f12119a)) {
            lifecycleListener.mo32160b();
        }
    }

    /* renamed from: a */
    public void m32363a() {
        this.f12121c = true;
        for (LifecycleListener lifecycleListener : Util.m32065a(this.f12119a)) {
            lifecycleListener.onDestroy();
        }
    }

    /* renamed from: b */
    public void m32362b() {
        this.f12120b = true;
        for (LifecycleListener lifecycleListener : Util.m32065a(this.f12119a)) {
            lifecycleListener.mo32161a();
        }
    }
}
