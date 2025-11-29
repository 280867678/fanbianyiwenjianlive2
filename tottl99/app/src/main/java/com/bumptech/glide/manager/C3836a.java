package com.bumptech.glide.manager;

import com.bumptech.glide.p296t.C3939k;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.manager.a */
/* loaded from: classes.dex */
public class C3836a implements AbstractC3849l {

    /* renamed from: a */
    private final Set<AbstractC3850m> f14705a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b */
    private boolean f14706b;

    /* renamed from: c */
    private boolean f14707c;

    @Override // com.bumptech.glide.manager.AbstractC3849l
    /* renamed from: a */
    public void mo13502a(AbstractC3850m abstractC3850m) {
        this.f14705a.add(abstractC3850m);
        if (this.f14707c) {
            abstractC3850m.onDestroy();
        } else if (this.f14706b) {
            abstractC3850m.mo12913a();
        } else {
            abstractC3850m.mo12914b();
        }
    }

    @Override // com.bumptech.glide.manager.AbstractC3849l
    /* renamed from: b */
    public void mo13503b(AbstractC3850m abstractC3850m) {
        this.f14705a.remove(abstractC3850m);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void mo13504c() {
        this.f14707c = true;
        for (AbstractC3850m abstractC3850m : C3939k.m17450j(this.f14705a)) {
            abstractC3850m.onDestroy();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void mo13505d() {
        this.f14706b = true;
        for (AbstractC3850m abstractC3850m : C3939k.m17450j(this.f14705a)) {
            abstractC3850m.mo12913a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void mo13506e() {
        this.f14706b = false;
        for (AbstractC3850m abstractC3850m : C3939k.m17450j(this.f14705a)) {
            abstractC3850m.mo12914b();
        }
    }
}
