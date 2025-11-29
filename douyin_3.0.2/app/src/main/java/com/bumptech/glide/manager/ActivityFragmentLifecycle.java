package com.bumptech.glide.manager;

import androidx.annotation.NonNull;
import com.bumptech.glide.util.C1996l;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* renamed from: com.bumptech.glide.manager.a */
/* loaded from: classes.dex */
class ActivityFragmentLifecycle implements Lifecycle {

    /* renamed from: a */
    private final Set<LifecycleListener> f12338a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b */
    private boolean f12339b;

    /* renamed from: c */
    private boolean f12340c;

    @Override // com.bumptech.glide.manager.Lifecycle
    /* renamed from: a */
    public void mo24504a(@NonNull LifecycleListener iVar) {
        this.f12338a.add(iVar);
        if (this.f12340c) {
            iVar.mo24321d();
        } else if (this.f12339b) {
            iVar.mo24325b();
        } else {
            iVar.mo24323c();
        }
    }

    @Override // com.bumptech.glide.manager.Lifecycle
    /* renamed from: b */
    public void mo24503b(@NonNull LifecycleListener iVar) {
        this.f12338a.remove(iVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m24512a() {
        this.f12339b = true;
        for (LifecycleListener iVar : C1996l.m24174a(this.f12338a)) {
            iVar.mo24325b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m24511b() {
        this.f12339b = false;
        for (LifecycleListener iVar : C1996l.m24174a(this.f12338a)) {
            iVar.mo24323c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m24510c() {
        this.f12340c = true;
        for (LifecycleListener iVar : C1996l.m24174a(this.f12338a)) {
            iVar.mo24321d();
        }
    }
}
