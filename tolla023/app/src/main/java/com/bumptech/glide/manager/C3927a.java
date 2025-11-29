package com.bumptech.glide.manager;

import com.bumptech.glide.p300t.C4030k;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.manager.a */
/* loaded from: classes.dex */
public class C3927a implements AbstractC3940l {

    /* renamed from: a */
    private final Set<AbstractC3941m> f14884a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b */
    private boolean f14885b;

    /* renamed from: c */
    private boolean f14886c;

    @Override // com.bumptech.glide.manager.AbstractC3940l
    /* renamed from: a */
    public void mo14216a(AbstractC3941m abstractC3941m) {
        this.f14884a.add(abstractC3941m);
        if (this.f14886c) {
            abstractC3941m.onDestroy();
        } else if (this.f14885b) {
            abstractC3941m.mo13952b();
        } else {
            abstractC3941m.mo13953a();
        }
    }

    @Override // com.bumptech.glide.manager.AbstractC3940l
    /* renamed from: b */
    public void mo14215b(AbstractC3941m abstractC3941m) {
        this.f14884a.remove(abstractC3941m);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m14225c() {
        this.f14886c = true;
        for (AbstractC3941m abstractC3941m : C4030k.m13861j(this.f14884a)) {
            abstractC3941m.onDestroy();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m14224d() {
        this.f14885b = true;
        for (AbstractC3941m abstractC3941m : C4030k.m13861j(this.f14884a)) {
            abstractC3941m.mo13952b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m14223e() {
        this.f14885b = false;
        for (AbstractC3941m abstractC3941m : C4030k.m13861j(this.f14884a)) {
            abstractC3941m.mo13953a();
        }
    }
}
