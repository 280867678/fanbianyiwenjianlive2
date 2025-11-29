package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.google.android.material.progressindicator.AbstractC4978b;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.material.progressindicator.h */
/* loaded from: classes.dex */
public abstract class AbstractC4992h<S extends AbstractC4978b> {

    /* renamed from: a */
    S f19218a;

    /* renamed from: b */
    protected AbstractC4988g f19219b;

    public AbstractC4992h(S s) {
        this.f19218a = s;
    }

    /* renamed from: a */
    abstract void mo10084a(Canvas canvas, float f);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public abstract void mo10083b(Canvas canvas, Paint paint, float f, float f2, int i);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public abstract void mo10082c(Canvas canvas, Paint paint);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public abstract int mo10081d();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public abstract int mo10080e();

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: f */
    public void m10101f(AbstractC4988g abstractC4988g) {
        this.f19219b = abstractC4988g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public void m10100g(Canvas canvas, float f) {
        this.f19218a.mo10043e();
        mo10084a(canvas, f);
    }
}
