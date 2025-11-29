package p067e.p304t.p305a.p316h.p328f.p343i.p344b.p346f;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.slzhibo.library.p018ui.view.sticker.core.clip.IMGClip;
import java.lang.reflect.Array;
import p067e.p304t.p305a.p316h.p328f.p343i.p344b.p349i.IMGUtils;

/* renamed from: e.t.a.h.f.i.b.f.a */
/* loaded from: classes2.dex */
public class IMGClipWindow implements IMGClip {

    /* renamed from: e */
    public RectF f19026e = new RectF();

    /* renamed from: f */
    public RectF f19027f = new RectF();

    /* renamed from: g */
    public RectF f19028g = new RectF();

    /* renamed from: h */
    public RectF f19029h = new RectF();

    /* renamed from: i */
    public RectF f19030i = new RectF();

    /* renamed from: j */
    public float[] f19031j = new float[16];

    /* renamed from: k */
    public float[] f19032k = new float[32];

    /* renamed from: l */
    public float[][] f19033l = (float[][]) Array.newInstance(float.class, 2, 4);

    /* renamed from: m */
    public boolean f19034m = false;

    /* renamed from: n */
    public boolean f19035n = true;

    /* renamed from: o */
    public boolean f19036o = false;

    /* renamed from: p */
    public Matrix f19037p = new Matrix();

    /* renamed from: q */
    public Paint f19038q = new Paint(1);

    public IMGClipWindow() {
        new Path();
        this.f19038q.setStyle(Paint.Style.STROKE);
        this.f19038q.setStrokeCap(Paint.Cap.SQUARE);
    }

    /* renamed from: a */
    public void m2880a(RectF rectF, float f) {
        RectF rectF2 = new RectF();
        this.f19037p.setRotate(f, rectF.centerX(), rectF.centerY());
        this.f19037p.mapRect(rectF2, rectF);
        m2874c(rectF2.width(), rectF2.height());
    }

    /* renamed from: b */
    public boolean m2878b() {
        this.f19027f.set(this.f19026e);
        this.f19028g.set(this.f19026e);
        IMGUtils.m2855a(this.f19029h, this.f19028g, 60.0f);
        boolean z = !this.f19028g.equals(this.f19027f);
        this.f19036o = z;
        return z;
    }

    /* renamed from: c */
    public final void m2874c(float f, float f2) {
        m2873c(true);
        this.f19026e.set(0.0f, 0.0f, f, f2);
        IMGUtils.m2855a(this.f19029h, this.f19026e, 60.0f);
        this.f19028g.set(this.f19026e);
    }

    /* renamed from: d */
    public void m2871d(float f, float f2) {
        this.f19030i.set(0.0f, 0.0f, f, f2);
        this.f19029h.set(0.0f, 0.0f, f, f2 * 0.8f);
        if (!this.f19026e.isEmpty()) {
            IMGUtils.m2856a(this.f19029h, this.f19026e);
            this.f19028g.set(this.f19026e);
        }
    }

    /* renamed from: d */
    public void m2870d(boolean z) {
    }

    /* renamed from: e */
    public boolean m2869e() {
        return this.f19035n;
    }

    /* renamed from: a */
    public void m2883a(float f) {
        if (this.f19036o) {
            RectF rectF = this.f19026e;
            RectF rectF2 = this.f19027f;
            float f2 = rectF2.left;
            RectF rectF3 = this.f19028g;
            float f3 = f2 + ((rectF3.left - f2) * f);
            float f4 = rectF2.top;
            float f5 = f4 + ((rectF3.top - f4) * f);
            float f6 = rectF2.right;
            float f7 = rectF2.bottom;
            rectF.set(f3, f5, f6 + ((rectF3.right - f6) * f), f7 + ((rectF3.bottom - f7) * f));
        }
    }

    /* renamed from: b */
    public void m2876b(boolean z) {
        this.f19036o = z;
    }

    /* renamed from: c */
    public boolean m2875c() {
        return this.f19034m;
    }

    /* renamed from: b */
    public RectF m2877b(float f, float f2) {
        RectF rectF = new RectF(this.f19026e);
        rectF.offset(f, f2);
        return rectF;
    }

    /* renamed from: c */
    public void m2873c(boolean z) {
        this.f19035n = z;
    }

    /* renamed from: d */
    public boolean m2872d() {
        return this.f19036o;
    }

    /* renamed from: a */
    public void m2879a(boolean z) {
        this.f19034m = z;
    }

    /* renamed from: a */
    public RectF m2884a() {
        return this.f19028g;
    }

    /* renamed from: a */
    public void m2881a(Canvas canvas) {
        if (!this.f19035n) {
            int i = 0;
            float[] fArr = {this.f19026e.width(), this.f19026e.height()};
            for (int i2 = 0; i2 < this.f19033l.length; i2++) {
                int i3 = 0;
                while (true) {
                    float[][] fArr2 = this.f19033l;
                    if (i3 < fArr2[i2].length) {
                        fArr2[i2][i3] = fArr[i2] * IMGClip.f8050a[i3];
                        i3++;
                    }
                }
            }
            int i4 = 0;
            while (true) {
                float[] fArr3 = this.f19031j;
                if (i4 < fArr3.length) {
                    fArr3[i4] = this.f19033l[i4 & 1][(1935858840 >>> (i4 << 1)) & 3];
                    i4++;
                }
            }
            while (true) {
                float[] fArr4 = this.f19032k;
                if (i < fArr4.length) {
                    fArr4[i] = this.f19033l[i & 1][(179303760 >>> i) & 1] + IMGClip.f8052c[IMGClip.f8053d[i] & 3] + IMGClip.f8051b[IMGClip.f8053d[i] >> 2];
                    i++;
                } else {
                    RectF rectF = this.f19026e;
                    canvas.translate(rectF.left, rectF.top);
                    this.f19038q.setStyle(Paint.Style.STROKE);
                    this.f19038q.setColor(-2130706433);
                    this.f19038q.setStrokeWidth(3.0f);
                    canvas.drawLines(this.f19031j, this.f19038q);
                    RectF rectF2 = this.f19026e;
                    canvas.translate(-rectF2.left, -rectF2.top);
                    this.f19038q.setColor(-1);
                    this.f19038q.setStrokeWidth(8.0f);
                    canvas.drawRect(this.f19026e, this.f19038q);
                    RectF rectF3 = this.f19026e;
                    canvas.translate(rectF3.left, rectF3.top);
                    this.f19038q.setColor(-1);
                    this.f19038q.setStrokeWidth(14.0f);
                    canvas.drawLines(this.f19032k, this.f19038q);
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    public IMGClip.Anchor m2882a(float f, float f2) {
        if (!IMGClip.Anchor.isCohesionContains(this.f19026e, -48.0f, f, f2) || IMGClip.Anchor.isCohesionContains(this.f19026e, 48.0f, f, f2)) {
            return null;
        }
        float[] cohesion = IMGClip.Anchor.cohesion(this.f19026e, 0.0f);
        float[] fArr = {f, f2};
        int i = 0;
        for (int i2 = 0; i2 < cohesion.length; i2++) {
            if (Math.abs(cohesion[i2] - fArr[i2 >> 1]) < 48.0f) {
                i |= 1 << i2;
            }
        }
        IMGClip.Anchor valueOf = IMGClip.Anchor.valueOf(i);
        if (valueOf != null) {
            this.f19036o = false;
        }
        return valueOf;
    }
}
