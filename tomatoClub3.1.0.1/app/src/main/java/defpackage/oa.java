package defpackage;

import android.animation.ValueAnimator;

/* compiled from: PulseRing.java */
/* renamed from: oa  reason: default package */
/* loaded from: classes.dex */
public class oa extends ba {
    public oa() {
        c(0.0f);
    }

    @Override // defpackage.da
    public ValueAnimator p() {
        float[] fArr = {0.0f, 0.7f, 1.0f};
        r9 r9Var = new r9(this);
        Float valueOf = Float.valueOf(1.0f);
        r9Var.a(fArr, Float.valueOf(0.0f), valueOf, valueOf);
        r9Var.a(fArr, 255, 178, 0);
        r9Var.a(1000L);
        r9Var.a(t9.a(0.21f, 0.53f, 0.56f, 0.8f, fArr));
        return r9Var.a();
    }
}
