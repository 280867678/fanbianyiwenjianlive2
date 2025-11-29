package defpackage;

import android.animation.ValueAnimator;

/* compiled from: RotatingCircle.java */
/* renamed from: pa  reason: default package */
/* loaded from: classes.dex */
public class pa extends z9 {
    @Override // defpackage.da
    public ValueAnimator p() {
        float[] fArr = {0.0f, 0.5f, 1.0f};
        r9 r9Var = new r9(this);
        r9Var.c(fArr, 0, -180, -180);
        r9Var.d(fArr, 0, 0, -180);
        r9Var.a(1200L);
        r9Var.a(fArr);
        return r9Var.a();
    }
}
