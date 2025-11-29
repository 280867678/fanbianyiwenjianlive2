package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.google.android.material.progressindicator.AbstractC4905b;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.progressindicator.h */
/* loaded from: classes.dex */
public abstract class AbstractC4919h<S extends AbstractC4905b> {

    /* renamed from: a */
    S f19045a;

    /* renamed from: b */
    protected AbstractC4915g f19046b;

    public AbstractC4919h(S s) {
        this.f19045a = s;
    }

    /* renamed from: a */
    abstract void mo9174a(Canvas canvas, float f);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public abstract void mo9173b(Canvas canvas, Paint paint, float f, float f2, int i);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public abstract void mo9172c(Canvas canvas, Paint paint);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public abstract int mo9171d();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public abstract int mo9170e();

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: f */
    public void m9191f(AbstractC4915g abstractC4915g) {
        this.f19046b = abstractC4915g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public void m9190g(Canvas canvas, float f) {
        this.f19045a.mo9133e();
        mo9174a(canvas, f);
    }
}
