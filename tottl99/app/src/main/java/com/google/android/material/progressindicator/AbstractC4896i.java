package com.google.android.material.progressindicator;

import android.animation.Animator;
import p006b.p059r.p060a.p061a.AbstractC1325b;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.progressindicator.i */
/* loaded from: classes.dex */
public abstract class AbstractC4896i<T extends Animator> {

    /* renamed from: a */
    protected C4897j f19034a;

    /* renamed from: b */
    protected final float[] f19035b;

    /* renamed from: c */
    protected final int[] f19036c;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC4896i(int i) {
        this.f19035b = new float[i * 2];
        this.f19036c = new int[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public abstract void mo17691a();

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public float mo17744b(int i, int i2, int i3) {
        return (i - i2) / i3;
    }

    /* renamed from: c */
    public abstract void mo17692c();

    /* renamed from: d */
    public abstract void mo17693d(AbstractC1325b abstractC1325b);

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public void mo17745e(C4897j c4897j) {
        this.f19034a = c4897j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public abstract void mo17694f();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public abstract void mo17695g();

    /* renamed from: h */
    public abstract void mo17696h();
}
