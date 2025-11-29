package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;

/* compiled from: Circle.java */
/* renamed from: ga  reason: default package */
/* loaded from: classes.dex */
public class ga extends y9 {

    /* compiled from: Circle.java */
    /* renamed from: ga$a */
    /* loaded from: classes.dex */
    private class a extends z9 {
        a(ga gaVar) {
            c(0.0f);
        }

        @Override // defpackage.da
        public ValueAnimator p() {
            float[] fArr = {0.0f, 0.5f, 1.0f};
            r9 r9Var = new r9(this);
            Float valueOf = Float.valueOf(0.0f);
            r9Var.a(fArr, valueOf, Float.valueOf(1.0f), valueOf);
            r9Var.a(1200L);
            r9Var.a(fArr);
            return r9Var.a();
        }
    }

    @Override // defpackage.ea
    public da[] s() {
        a[] aVarArr = new a[12];
        for (int i = 0; i < aVarArr.length; i++) {
            aVarArr[i] = new a(this);
            if (Build.VERSION.SDK_INT >= 24) {
                aVarArr[i].a(i * 100);
            } else {
                aVarArr[i].a((i * 100) - 1200);
            }
        }
        return aVarArr;
    }
}
