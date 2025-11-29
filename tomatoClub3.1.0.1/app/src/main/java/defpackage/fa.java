package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.os.Build;
import android.support.v4.app.NotificationManagerCompat;
import android.view.animation.LinearInterpolator;

/* compiled from: ChasingDots.java */
/* renamed from: fa  reason: default package */
/* loaded from: classes.dex */
public class fa extends ea {

    /* compiled from: ChasingDots.java */
    /* renamed from: fa$a */
    /* loaded from: classes.dex */
    private class a extends z9 {
        a(fa faVar) {
            c(0.0f);
        }

        @Override // defpackage.da
        public ValueAnimator p() {
            float[] fArr = {0.0f, 0.5f, 1.0f};
            r9 r9Var = new r9(this);
            Float valueOf = Float.valueOf(0.0f);
            r9Var.a(fArr, valueOf, Float.valueOf(1.0f), valueOf);
            r9Var.a(2000L);
            r9Var.a(fArr);
            return r9Var.a();
        }
    }

    @Override // defpackage.ea
    public void a(da... daVarArr) {
        super.a(daVarArr);
        if (Build.VERSION.SDK_INT >= 24) {
            daVarArr[1].a(1000);
        } else {
            daVarArr[1].a(NotificationManagerCompat.IMPORTANCE_UNSPECIFIED);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.ea, defpackage.da, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Rect a2 = a(rect);
        int width = (int) (a2.width() * 0.6f);
        da h = h(0);
        int i = a2.right;
        int i2 = a2.top;
        h.a(i - width, i2, i, i2 + width);
        da h2 = h(1);
        int i3 = a2.right;
        int i4 = a2.bottom;
        h2.a(i3 - width, i4 - width, i3, i4);
    }

    @Override // defpackage.ea, defpackage.da
    public ValueAnimator p() {
        r9 r9Var = new r9(this);
        r9Var.b(new float[]{0.0f, 1.0f}, 0, 360);
        r9Var.a(2000L);
        r9Var.a(new LinearInterpolator());
        return r9Var.a();
    }

    @Override // defpackage.ea
    public da[] s() {
        return new da[]{new a(this), new a(this)};
    }
}
