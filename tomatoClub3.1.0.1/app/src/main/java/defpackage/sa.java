package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.os.Build;

/* compiled from: WanderingCubes.java */
/* renamed from: sa  reason: default package */
/* loaded from: classes.dex */
public class sa extends ea {

    /* compiled from: WanderingCubes.java */
    /* renamed from: sa$a */
    /* loaded from: classes.dex */
    private class a extends aa {
        int E;

        public a(sa saVar, int i) {
            this.E = i;
        }

        @Override // defpackage.da
        public ValueAnimator p() {
            float[] fArr = {0.0f, 0.25f, 0.5f, 0.51f, 0.75f, 1.0f};
            r9 r9Var = new r9(this);
            r9Var.b(fArr, 0, -90, -179, -180, -270, -360);
            Float valueOf = Float.valueOf(0.0f);
            Float valueOf2 = Float.valueOf(0.75f);
            r9Var.c(fArr, valueOf, valueOf2, valueOf2, valueOf2, valueOf, valueOf);
            r9Var.d(fArr, valueOf, valueOf, valueOf2, valueOf2, valueOf2, valueOf);
            Float valueOf3 = Float.valueOf(1.0f);
            Float valueOf4 = Float.valueOf(0.5f);
            r9Var.a(fArr, valueOf3, valueOf4, valueOf3, valueOf3, valueOf4, valueOf3);
            r9Var.a(1800L);
            r9Var.a(fArr);
            if (Build.VERSION.SDK_INT >= 24) {
                r9Var.a(this.E);
            }
            return r9Var.a();
        }
    }

    @Override // defpackage.ea
    public void a(da... daVarArr) {
        super.a(daVarArr);
        if (Build.VERSION.SDK_INT < 24) {
            daVarArr[1].a(-900);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.ea, defpackage.da, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Rect a2 = a(rect);
        super.onBoundsChange(a2);
        for (int i = 0; i < r(); i++) {
            da h = h(i);
            int i2 = a2.left;
            h.a(i2, a2.top, (a2.width() / 4) + i2, a2.top + (a2.height() / 4));
        }
    }

    @Override // defpackage.ea
    public da[] s() {
        return new da[]{new a(this, 0), new a(this, 3)};
    }
}
