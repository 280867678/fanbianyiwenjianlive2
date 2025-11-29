package tencent.p435n8;

import android.graphics.Canvas;
import android.graphics.Paint;
import tencent.p435n8.BaseProgressIndicatorSpec;

/* renamed from: tencent.n8.l */
/* loaded from: classes.dex */
public abstract class DrawingDelegate<S extends BaseProgressIndicatorSpec> {

    /* renamed from: a */
    public S f14714a;

    /* renamed from: b */
    public AbstractC3421k f14715b;

    public DrawingDelegate(S s) {
        this.f14714a = s;
    }

    /* renamed from: a */
    public abstract void mo6807a(Canvas canvas, float f);

    /* renamed from: b */
    public abstract void mo6806b(Canvas canvas, Paint paint, float f, float f2, int i);

    /* renamed from: c */
    public abstract void mo6805c(Canvas canvas, Paint paint);

    /* renamed from: d */
    public abstract int mo6804d();

    /* renamed from: e */
    public abstract int mo6803e();
}
