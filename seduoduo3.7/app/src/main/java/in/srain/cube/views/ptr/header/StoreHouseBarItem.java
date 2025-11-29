package in.srain.cube.views.ptr.header;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import java.util.Random;

/* loaded from: classes2.dex */
public class StoreHouseBarItem extends Animation {

    /* renamed from: a */
    public PointF f35448a;

    /* renamed from: b */
    public float f35449b;

    /* renamed from: c */
    public final Paint f35450c;

    /* renamed from: d */
    public float f35451d;

    /* renamed from: e */
    public float f35452e;

    /* renamed from: f */
    public PointF f35453f;

    /* renamed from: g */
    public PointF f35454g;

    /* renamed from: a */
    public void m5824a(int i) {
        this.f35449b = (-new Random().nextInt(i)) + i;
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f, Transformation transformation) {
        float f2 = this.f35451d;
        m5826a(f2 + ((this.f35452e - f2) * f));
    }

    /* renamed from: a */
    public void m5825a(float f, float f2) {
        this.f35451d = f;
        this.f35452e = f2;
        super.start();
    }

    /* renamed from: a */
    public void m5826a(float f) {
        this.f35450c.setAlpha((int) (f * 255.0f));
    }

    /* renamed from: a */
    public void m5823a(Canvas canvas) {
        PointF pointF = this.f35453f;
        float f = pointF.x;
        float f2 = pointF.y;
        PointF pointF2 = this.f35454g;
        canvas.drawLine(f, f2, pointF2.x, pointF2.y, this.f35450c);
    }
}
