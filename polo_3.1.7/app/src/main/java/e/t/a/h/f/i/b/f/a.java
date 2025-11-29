package e.t.a.h.f.i.b.f;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.slzhibo.library.ui.view.sticker.core.clip.IMGClip;
import java.lang.reflect.Array;

/* compiled from: IMGClipWindow.java */
/* loaded from: classes2.dex */
public class a implements IMGClip {

    /* renamed from: e  reason: collision with root package name */
    public RectF f13111e = new RectF();

    /* renamed from: f  reason: collision with root package name */
    public RectF f13112f = new RectF();

    /* renamed from: g  reason: collision with root package name */
    public RectF f13113g = new RectF();

    /* renamed from: h  reason: collision with root package name */
    public RectF f13114h = new RectF();

    /* renamed from: i  reason: collision with root package name */
    public RectF f13115i = new RectF();
    public float[] j = new float[16];
    public float[] k = new float[32];
    public float[][] l = (float[][]) Array.newInstance(float.class, 2, 4);
    public boolean m = false;
    public boolean n = true;
    public boolean o = false;
    public Matrix p = new Matrix();
    public Paint q = new Paint(1);

    public a() {
        new Path();
        this.q.setStyle(Paint.Style.STROKE);
        this.q.setStrokeCap(Paint.Cap.SQUARE);
    }

    public void a(RectF rectF, float f2) {
        RectF rectF2 = new RectF();
        this.p.setRotate(f2, rectF.centerX(), rectF.centerY());
        this.p.mapRect(rectF2, rectF);
        c(rectF2.width(), rectF2.height());
    }

    public boolean b() {
        this.f13112f.set(this.f13111e);
        this.f13113g.set(this.f13111e);
        e.t.a.h.f.i.b.i.a.a(this.f13114h, this.f13113g, 60.0f);
        boolean z = !this.f13113g.equals(this.f13112f);
        this.o = z;
        return z;
    }

    public final void c(float f2, float f3) {
        c(true);
        this.f13111e.set(0.0f, 0.0f, f2, f3);
        e.t.a.h.f.i.b.i.a.a(this.f13114h, this.f13111e, 60.0f);
        this.f13113g.set(this.f13111e);
    }

    public void d(float f2, float f3) {
        this.f13115i.set(0.0f, 0.0f, f2, f3);
        this.f13114h.set(0.0f, 0.0f, f2, f3 * 0.8f);
        if (!this.f13111e.isEmpty()) {
            e.t.a.h.f.i.b.i.a.a(this.f13114h, this.f13111e);
            this.f13113g.set(this.f13111e);
        }
    }

    public void d(boolean z) {
    }

    public boolean e() {
        return this.n;
    }

    public void a(float f2) {
        if (this.o) {
            RectF rectF = this.f13111e;
            RectF rectF2 = this.f13112f;
            float f3 = rectF2.left;
            RectF rectF3 = this.f13113g;
            float f4 = f3 + ((rectF3.left - f3) * f2);
            float f5 = rectF2.top;
            float f6 = f5 + ((rectF3.top - f5) * f2);
            float f7 = rectF2.right;
            float f8 = rectF2.bottom;
            rectF.set(f4, f6, f7 + ((rectF3.right - f7) * f2), f8 + ((rectF3.bottom - f8) * f2));
        }
    }

    public void b(boolean z) {
        this.o = z;
    }

    public boolean c() {
        return this.m;
    }

    public RectF b(float f2, float f3) {
        RectF rectF = new RectF(this.f13111e);
        rectF.offset(f2, f3);
        return rectF;
    }

    public void c(boolean z) {
        this.n = z;
    }

    public boolean d() {
        return this.o;
    }

    public void a(boolean z) {
        this.m = z;
    }

    public RectF a() {
        return this.f13113g;
    }

    public void a(Canvas canvas) {
        if (!this.n) {
            int i2 = 0;
            float[] fArr = {this.f13111e.width(), this.f13111e.height()};
            for (int i3 = 0; i3 < this.l.length; i3++) {
                int i4 = 0;
                while (true) {
                    float[][] fArr2 = this.l;
                    if (i4 < fArr2[i3].length) {
                        fArr2[i3][i4] = fArr[i3] * IMGClip.f4878a[i4];
                        i4++;
                    }
                }
            }
            int i5 = 0;
            while (true) {
                float[] fArr3 = this.j;
                if (i5 < fArr3.length) {
                    fArr3[i5] = this.l[i5 & 1][(1935858840 >>> (i5 << 1)) & 3];
                    i5++;
                }
            }
            while (true) {
                float[] fArr4 = this.k;
                if (i2 < fArr4.length) {
                    fArr4[i2] = this.l[i2 & 1][(179303760 >>> i2) & 1] + IMGClip.f4880c[IMGClip.f4881d[i2] & 3] + IMGClip.f4879b[IMGClip.f4881d[i2] >> 2];
                    i2++;
                } else {
                    RectF rectF = this.f13111e;
                    canvas.translate(rectF.left, rectF.top);
                    this.q.setStyle(Paint.Style.STROKE);
                    this.q.setColor(-2130706433);
                    this.q.setStrokeWidth(3.0f);
                    canvas.drawLines(this.j, this.q);
                    RectF rectF2 = this.f13111e;
                    canvas.translate(-rectF2.left, -rectF2.top);
                    this.q.setColor(-1);
                    this.q.setStrokeWidth(8.0f);
                    canvas.drawRect(this.f13111e, this.q);
                    RectF rectF3 = this.f13111e;
                    canvas.translate(rectF3.left, rectF3.top);
                    this.q.setColor(-1);
                    this.q.setStrokeWidth(14.0f);
                    canvas.drawLines(this.k, this.q);
                    return;
                }
            }
        }
    }

    public IMGClip.Anchor a(float f2, float f3) {
        if (!IMGClip.Anchor.isCohesionContains(this.f13111e, -48.0f, f2, f3) || IMGClip.Anchor.isCohesionContains(this.f13111e, 48.0f, f2, f3)) {
            return null;
        }
        float[] cohesion = IMGClip.Anchor.cohesion(this.f13111e, 0.0f);
        float[] fArr = {f2, f3};
        int i2 = 0;
        for (int i3 = 0; i3 < cohesion.length; i3++) {
            if (Math.abs(cohesion[i3] - fArr[i3 >> 1]) < 48.0f) {
                i2 |= 1 << i3;
            }
        }
        IMGClip.Anchor valueOf = IMGClip.Anchor.valueOf(i2);
        if (valueOf != null) {
            this.o = false;
        }
        return valueOf;
    }
}
