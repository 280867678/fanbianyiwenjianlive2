package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.google.android.material.progressindicator.AbstractC4881b;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.progressindicator.h */
/* loaded from: classes.dex */
public abstract class AbstractC4895h<S extends AbstractC4881b> {

    /* renamed from: a */
    S f19032a;

    /* renamed from: b */
    protected AbstractC4891g f19033b;

    public AbstractC4895h(S s) {
        this.f19032a = s;
    }

    /* renamed from: a */
    abstract void mo17686a(Canvas canvas, float f);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public abstract void mo17687b(Canvas canvas, Paint paint, float f, float f2, int i);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public abstract void mo17688c(Canvas canvas, Paint paint);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public abstract int mo17689d();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public abstract int mo17690e();

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: f */
    public void mo17742f(AbstractC4891g abstractC4891g) {
        this.f19033b = abstractC4891g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public void mo17743g(Canvas canvas, float f) {
        this.f19032a.mo17685e();
        mo17686a(canvas, f);
    }
}
