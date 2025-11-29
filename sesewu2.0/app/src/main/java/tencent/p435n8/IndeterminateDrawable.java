package tencent.p435n8;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import tencent.p435n8.BaseProgressIndicatorSpec;

/* renamed from: tencent.n8.n */
/* loaded from: classes.dex */
public final class IndeterminateDrawable<S extends BaseProgressIndicatorSpec> extends AbstractC3421k {

    /* renamed from: l */
    public DrawingDelegate<S> f14719l;

    /* renamed from: m */
    public IndeterminateAnimatorDelegate<ObjectAnimator> f14720m;

    public IndeterminateDrawable(Context context, BaseProgressIndicatorSpec bVar, DrawingDelegate<S> lVar, IndeterminateAnimatorDelegate<ObjectAnimator> mVar) {
        super(context, bVar);
        this.f14719l = lVar;
        lVar.f14715b = this;
        this.f14720m = mVar;
        mVar.f14716a = this;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            canvas.save();
            DrawingDelegate<S> lVar = this.f14719l;
            float c = m6816c();
            lVar.f14714a.mo6793a();
            lVar.mo6807a(canvas, c);
            this.f14719l.mo6805c(canvas, this.f14712i);
            int i = 0;
            while (true) {
                IndeterminateAnimatorDelegate<ObjectAnimator> mVar = this.f14720m;
                int[] iArr = mVar.f14718c;
                if (i < iArr.length) {
                    DrawingDelegate<S> lVar2 = this.f14719l;
                    Paint paint = this.f14712i;
                    float[] fArr = mVar.f14717b;
                    int i2 = i * 2;
                    lVar2.mo6806b(canvas, paint, fArr[i2], fArr[i2 + 1], iArr[i]);
                    i++;
                } else {
                    canvas.restore();
                    return;
                }
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f14719l.mo6804d();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f14719l.mo6803e();
    }

    @Override // tencent.p435n8.AbstractC3421k
    /* renamed from: i */
    public boolean mo6808i(boolean z, boolean z2, boolean z3) {
        boolean i = super.mo6808i(z, z2, z3);
        if (!isRunning()) {
            this.f14720m.mo6800a();
        }
        this.f14706c.m6821a(this.f14704a.getContentResolver());
        if (z && z3) {
            this.f14720m.mo6796f();
        }
        return i;
    }
}
