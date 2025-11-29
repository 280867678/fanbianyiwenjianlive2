package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Rect;

/* compiled from: ThreeBounce.java */
/* renamed from: ra  reason: default package */
/* loaded from: classes.dex */
public class ra extends ea {

    /* compiled from: ThreeBounce.java */
    /* renamed from: ra$a */
    /* loaded from: classes.dex */
    private class a extends z9 {
        a(ra raVar) {
            c(0.0f);
        }

        @Override // defpackage.da
        public ValueAnimator p() {
            float[] fArr = {0.0f, 0.4f, 0.8f, 1.0f};
            r9 r9Var = new r9(this);
            Float valueOf = Float.valueOf(0.0f);
            r9Var.a(fArr, valueOf, Float.valueOf(1.0f), valueOf, valueOf);
            r9Var.a(1400L);
            r9Var.a(fArr);
            return r9Var.a();
        }
    }

    @Override // defpackage.ea
    public void a(da... daVarArr) {
        super.a(daVarArr);
        daVarArr[1].a(160);
        daVarArr[2].a(320);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.ea, defpackage.da, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Rect a2 = a(rect);
        int width = a2.width() / 8;
        int centerY = a2.centerY() - width;
        int centerY2 = a2.centerY() + width;
        for (int i = 0; i < r(); i++) {
            int width2 = ((a2.width() * i) / 3) + a2.left;
            h(i).a(width2, centerY, (width * 2) + width2, centerY2);
        }
    }

    @Override // defpackage.ea
    public da[] s() {
        return new da[]{new a(this), new a(this), new a(this)};
    }
}
