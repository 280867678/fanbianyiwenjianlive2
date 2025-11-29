package com.google.android.material.progressindicator;

import android.animation.Animator;
import p006b.p059r.p060a.p061a.AbstractC1351b;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.progressindicator.i */
/* loaded from: classes.dex */
public abstract class AbstractC4993i<T extends Animator> {

    /* renamed from: a */
    protected C4994j f19220a;

    /* renamed from: b */
    protected final float[] f19221b;

    /* renamed from: c */
    protected final int[] f19222c;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC4993i(int i) {
        this.f19221b = new float[i * 2];
        this.f19222c = new int[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public abstract void mo10065a();

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public float m10099b(int i, int i2, int i3) {
        return (i - i2) / i3;
    }

    /* renamed from: c */
    public abstract void mo10064c();

    /* renamed from: d */
    public abstract void mo10063d(AbstractC1351b abstractC1351b);

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public void m10098e(C4994j c4994j) {
        this.f19220a = c4994j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public abstract void mo10062f();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public abstract void mo10061g();

    /* renamed from: h */
    public abstract void mo10060h();
}
