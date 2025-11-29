package defpackage;

import android.animation.ValueAnimator;

/* compiled from: Pulse.java */
/* renamed from: na  reason: default package */
/* loaded from: classes.dex */
public class na extends z9 {
    public na() {
        c(0.0f);
    }

    @Override // defpackage.da
    public ValueAnimator p() {
        float[] fArr = {0.0f, 1.0f};
        r9 r9Var = new r9(this);
        r9Var.a(fArr, Float.valueOf(0.0f), Float.valueOf(1.0f));
        r9Var.a(fArr, 255, 0);
        r9Var.a(1000L);
        r9Var.a(fArr);
        return r9Var.a();
    }
}
