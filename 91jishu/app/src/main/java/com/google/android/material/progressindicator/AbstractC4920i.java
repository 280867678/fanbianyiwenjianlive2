package com.google.android.material.progressindicator;

import android.animation.Animator;
import p006b.p059r.p060a.p061a.AbstractC1343b;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.progressindicator.i */
/* loaded from: classes.dex */
public abstract class AbstractC4920i<T extends Animator> {

    /* renamed from: a */
    protected C4921j f19047a;

    /* renamed from: b */
    protected final float[] f19048b;

    /* renamed from: c */
    protected final int[] f19049c;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC4920i(int i) {
        this.f19048b = new float[i * 2];
        this.f19049c = new int[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public abstract void mo9155a();

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public float m9189b(int i, int i2, int i3) {
        return (i - i2) / i3;
    }

    /* renamed from: c */
    public abstract void mo9154c();

    /* renamed from: d */
    public abstract void mo9153d(AbstractC1343b abstractC1343b);

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public void m9188e(C4921j c4921j) {
        this.f19047a = c4921j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public abstract void mo9152f();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public abstract void mo9151g();

    /* renamed from: h */
    public abstract void mo9150h();
}
