package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.os.Build;

/* compiled from: Wave.java */
/* renamed from: ta  reason: default package */
/* loaded from: classes.dex */
public class ta extends ea {

    /* compiled from: Wave.java */
    /* renamed from: ta$a */
    /* loaded from: classes.dex */
    private class a extends aa {
        a(ta taVar) {
            e(0.4f);
        }

        @Override // defpackage.da
        public ValueAnimator p() {
            float[] fArr = {0.0f, 0.2f, 0.4f, 1.0f};
            r9 r9Var = new r9(this);
            Float valueOf = Float.valueOf(0.4f);
            r9Var.b(fArr, valueOf, Float.valueOf(1.0f), valueOf, valueOf);
            r9Var.a(1200L);
            r9Var.a(fArr);
            return r9Var.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.ea, defpackage.da, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Rect a2 = a(rect);
        int width = a2.width() / r();
        int width2 = ((a2.width() / 5) * 3) / 5;
        for (int i = 0; i < r(); i++) {
            da h = h(i);
            int i2 = a2.left + (i * width) + (width / 5);
            h.a(i2, a2.top, i2 + width2, a2.bottom);
        }
    }

    @Override // defpackage.ea
    public da[] s() {
        a[] aVarArr = new a[5];
        for (int i = 0; i < aVarArr.length; i++) {
            aVarArr[i] = new a(this);
            if (Build.VERSION.SDK_INT >= 24) {
                aVarArr[i].a((i * 100) + 600);
            } else {
                aVarArr[i].a((i * 100) - 1200);
            }
        }
        return aVarArr;
    }
}
