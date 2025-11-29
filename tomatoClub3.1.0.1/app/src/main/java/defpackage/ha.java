package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Rect;

/* compiled from: CubeGrid.java */
/* renamed from: ha  reason: default package */
/* loaded from: classes.dex */
public class ha extends ea {

    /* compiled from: CubeGrid.java */
    /* renamed from: ha$b */
    /* loaded from: classes.dex */
    private class b extends aa {
        private b(ha haVar) {
        }

        @Override // defpackage.da
        public ValueAnimator p() {
            float[] fArr = {0.0f, 0.35f, 0.7f, 1.0f};
            r9 r9Var = new r9(this);
            Float valueOf = Float.valueOf(1.0f);
            r9Var.a(fArr, valueOf, Float.valueOf(0.0f), valueOf, valueOf);
            r9Var.a(1300L);
            r9Var.a(fArr);
            return r9Var.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.ea, defpackage.da, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Rect a2 = a(rect);
        int width = (int) (a2.width() * 0.33f);
        int height = (int) (a2.height() * 0.33f);
        for (int i = 0; i < r(); i++) {
            int i2 = a2.left + ((i % 3) * width);
            int i3 = a2.top + ((i / 3) * height);
            h(i).a(i2, i3, i2 + width, i3 + height);
        }
    }

    @Override // defpackage.ea
    public da[] s() {
        int[] iArr = {200, 300, 400, 100, 200, 300, 0, 100, 200};
        b[] bVarArr = new b[9];
        for (int i = 0; i < bVarArr.length; i++) {
            bVarArr[i] = new b();
            bVarArr[i].a(iArr[i]);
        }
        return bVarArr;
    }
}
