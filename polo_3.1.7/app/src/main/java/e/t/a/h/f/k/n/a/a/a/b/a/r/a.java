package e.t.a.h.f.k.n.a.a.a.b.a.r;

import android.annotation.SuppressLint;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Build;
import android.support.v4.view.ViewCompat;
import android.text.TextPaint;
import com.tencent.smtt.sdk.TbsListener;
import e.t.a.h.f.k.n.a.a.a.b.a.b;
import e.t.a.h.f.k.n.a.a.a.b.a.c;
import e.t.a.h.f.k.n.a.a.a.b.a.d;
import java.util.HashMap;
import java.util.Map;

/* compiled from: AndroidDisplayer.java */
/* loaded from: classes2.dex */
public class a extends b<Canvas, Typeface> {

    /* renamed from: e  reason: collision with root package name */
    public Canvas f13390e;

    /* renamed from: f  reason: collision with root package name */
    public int f13391f;

    /* renamed from: g  reason: collision with root package name */
    public int f13392g;

    /* renamed from: h  reason: collision with root package name */
    public float f13393h;

    /* renamed from: a  reason: collision with root package name */
    public Camera f13386a = new Camera();

    /* renamed from: b  reason: collision with root package name */
    public Matrix f13387b = new Matrix();

    /* renamed from: c  reason: collision with root package name */
    public final C0148a f13388c = new C0148a();

    /* renamed from: d  reason: collision with root package name */
    public b f13389d = new i();

    /* renamed from: i  reason: collision with root package name */
    public float f13394i = 1.0f;
    public int j = 160;
    public float k = 1.0f;
    public int l = 0;
    public boolean m = true;
    public int n = 2048;
    public int o = 2048;

    /* compiled from: AndroidDisplayer.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.b.a.r.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0148a {

        /* renamed from: a  reason: collision with root package name */
        public float f13395a;
        public boolean v;

        /* renamed from: b  reason: collision with root package name */
        public final Map<Float, Float> f13396b = new HashMap(10);

        /* renamed from: h  reason: collision with root package name */
        public int f13402h = 4;

        /* renamed from: i  reason: collision with root package name */
        public float f13403i = 4.0f;
        public float j = 3.5f;
        public float k = 1.0f;
        public float l = 1.0f;
        public int m = TbsListener.ErrorCode.APK_INVALID;
        public boolean n = false;
        public boolean o = this.n;
        public boolean p = true;
        public boolean q = this.p;
        public boolean r = false;
        public boolean s = this.r;
        public boolean t = true;
        public boolean u = this.t;
        public int w = c.f13349a;
        public float x = 1.0f;
        public boolean y = false;
        public int z = 0;
        public int A = 0;

        /* renamed from: c  reason: collision with root package name */
        public final TextPaint f13397c = new TextPaint();

        /* renamed from: d  reason: collision with root package name */
        public final TextPaint f13398d = new TextPaint(this.f13397c);

        /* renamed from: e  reason: collision with root package name */
        public Paint f13399e = new Paint();

        /* renamed from: f  reason: collision with root package name */
        public Paint f13400f = new Paint();

        /* renamed from: g  reason: collision with root package name */
        public Paint f13401g = new Paint();

        public C0148a() {
            this.f13397c.setStrokeWidth(this.j);
            this.f13400f.setStrokeWidth(this.f13402h);
            this.f13400f.setStyle(Paint.Style.STROKE);
            this.f13401g.setStyle(Paint.Style.STROKE);
            this.f13401g.setStrokeWidth(4.0f);
        }

        public void a(int i2) {
            this.v = i2 != c.f13349a;
            this.w = i2;
        }

        public void b(boolean z) {
            this.f13397c.setFakeBoldText(z);
        }

        public boolean c(d dVar) {
            return (this.q || this.s) && this.j > 0.0f && dVar.f13359i != 0;
        }

        public Paint b(d dVar) {
            this.f13400f.setColor(dVar.j);
            return this.f13400f;
        }

        public void a(float f2) {
            this.y = f2 != 1.0f;
            this.x = f2;
        }

        public float b() {
            if (this.o && this.q) {
                return Math.max(this.f13403i, this.j);
            }
            if (this.o) {
                return this.f13403i;
            }
            if (this.q) {
                return this.j;
            }
            return 0.0f;
        }

        public final void a(d dVar, Paint paint) {
            if (this.y) {
                Float f2 = this.f13396b.get(Float.valueOf(dVar.k));
                if (f2 == null || this.f13395a != this.x) {
                    float f3 = this.x;
                    this.f13395a = f3;
                    f2 = Float.valueOf(dVar.k * f3);
                    this.f13396b.put(Float.valueOf(dVar.k), f2);
                }
                paint.setTextSize(f2.floatValue());
            }
        }

        public Paint a(d dVar) {
            this.f13401g.setColor(dVar.l);
            return this.f13401g;
        }

        public TextPaint a(d dVar, boolean z) {
            TextPaint textPaint;
            int i2;
            if (z) {
                textPaint = this.f13397c;
            } else {
                textPaint = this.f13398d;
                textPaint.set(this.f13397c);
            }
            textPaint.setTextSize(dVar.k);
            a(dVar, textPaint);
            if (this.o) {
                float f2 = this.f13403i;
                if (f2 > 0.0f && (i2 = dVar.f13359i) != 0) {
                    textPaint.setShadowLayer(f2, 0.0f, 0.0f, i2);
                    textPaint.setAntiAlias(this.u);
                    return textPaint;
                }
            }
            textPaint.clearShadowLayer();
            textPaint.setAntiAlias(this.u);
            return textPaint;
        }

        public void a(d dVar, Paint paint, boolean z) {
            if (this.v) {
                if (z) {
                    paint.setStyle(this.s ? Paint.Style.FILL : Paint.Style.FILL_AND_STROKE);
                    paint.setColor(dVar.f13359i & ViewCompat.MEASURED_SIZE_MASK);
                    paint.setAlpha(this.s ? (int) (this.m * (this.w / c.f13349a)) : this.w);
                } else {
                    paint.setStyle(Paint.Style.FILL);
                    paint.setColor(dVar.f13356f & ViewCompat.MEASURED_SIZE_MASK);
                    paint.setAlpha(this.w);
                }
            } else if (z) {
                paint.setStyle(this.s ? Paint.Style.FILL : Paint.Style.FILL_AND_STROKE);
                paint.setColor(dVar.f13359i & ViewCompat.MEASURED_SIZE_MASK);
                paint.setAlpha(this.s ? this.m : c.f13349a);
            } else {
                paint.setStyle(Paint.Style.FILL);
                paint.setColor(dVar.f13356f & ViewCompat.MEASURED_SIZE_MASK);
                paint.setAlpha(c.f13349a);
            }
            if (dVar.k() == 7) {
                paint.setAlpha(dVar.b());
            }
        }

        public void a() {
            this.f13396b.clear();
        }

        public void a(boolean z) {
            this.q = this.p;
            this.o = this.n;
            this.s = this.r;
            this.u = this.t;
        }
    }

    @SuppressLint({"NewApi"})
    public static final int d(Canvas canvas) {
        if (Build.VERSION.SDK_INT >= 14) {
            return canvas.getMaximumBitmapHeight();
        }
        return canvas.getHeight();
    }

    @SuppressLint({"NewApi"})
    public static final int e(Canvas canvas) {
        if (Build.VERSION.SDK_INT >= 14) {
            return canvas.getMaximumBitmapWidth();
        }
        return canvas.getWidth();
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.b
    public void b(boolean z) {
        this.f13388c.b(z);
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.m
    public int c() {
        return this.f13388c.z;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.m
    public float f() {
        return this.k;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.m
    public int g() {
        return this.f13388c.A;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.m
    public int getHeight() {
        return this.f13392g;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.m
    public int getWidth() {
        return this.f13391f;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.m
    public int h() {
        return this.n;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.b
    public void i() {
        this.f13389d.a();
        this.f13388c.a();
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.b, e.t.a.h.f.k.n.a.a.a.b.a.m
    public boolean isHardwareAccelerated() {
        return this.m;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.b
    public b j() {
        return this.f13389d;
    }

    public float l() {
        return this.f13388c.b();
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.b
    public void b(float f2) {
        this.f13388c.a(f2);
    }

    public final void c(Canvas canvas) {
        this.f13390e = canvas;
        if (canvas != null) {
            this.f13391f = canvas.getWidth();
            this.f13392g = canvas.getHeight();
            if (this.m) {
                this.n = e(canvas);
                this.o = d(canvas);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // e.t.a.h.f.k.n.a.a.a.b.a.b
    public Canvas k() {
        return this.f13390e;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.b
    public void a(int i2) {
        this.f13388c.a(i2);
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.m
    public int b(d dVar) {
        boolean z;
        float j = dVar.j();
        float f2 = dVar.f();
        if (this.f13390e == null) {
            return 0;
        }
        Paint paint = null;
        int i2 = 1;
        if (dVar.k() != 7) {
            paint = null;
            z = false;
        } else if (dVar.b() == c.f13350b) {
            return 0;
        } else {
            if (dVar.f13357g == 0.0f && dVar.f13358h == 0.0f) {
                z = false;
            } else {
                a(dVar, this.f13390e, f2, j);
                z = true;
            }
            if (dVar.b() != c.f13349a) {
                paint = this.f13388c.f13399e;
                paint.setAlpha(dVar.b());
            }
        }
        if (paint != null && paint.getAlpha() == c.f13350b) {
            return 0;
        }
        if (!this.f13389d.a(dVar, this.f13390e, f2, j, paint, this.f13388c.f13397c)) {
            if (paint != null) {
                this.f13388c.f13397c.setAlpha(paint.getAlpha());
                this.f13388c.f13398d.setAlpha(paint.getAlpha());
            } else {
                a((Paint) this.f13388c.f13397c);
            }
            a(dVar, this.f13390e, f2, j, false);
            i2 = 2;
        }
        if (z) {
            a2(this.f13390e);
        }
        return i2;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.b
    public void a(b bVar) {
        if (bVar != this.f13389d) {
            this.f13389d = bVar;
        }
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.m
    public int d() {
        return this.o;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.m
    public int e() {
        return this.j;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.m
    public float a() {
        return this.f13394i;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.m
    public void a(d dVar) {
        b bVar = this.f13389d;
        if (bVar != null) {
            bVar.a(dVar);
        }
    }

    public final synchronized TextPaint c(d dVar, boolean z) {
        return this.f13388c.a(dVar, z);
    }

    public final void a(Paint paint) {
        int alpha = paint.getAlpha();
        int i2 = c.f13349a;
        if (alpha != i2) {
            paint.setAlpha(i2);
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final void a2(Canvas canvas) {
        canvas.restore();
    }

    public final int a(d dVar, Canvas canvas, float f2, float f3) {
        this.f13386a.save();
        float f4 = this.f13393h;
        if (f4 != 0.0f && Build.VERSION.SDK_INT >= 12) {
            this.f13386a.setLocation(0.0f, 0.0f, f4);
        }
        this.f13386a.rotateY(-dVar.f13358h);
        this.f13386a.rotateZ(-dVar.f13357g);
        this.f13386a.getMatrix(this.f13387b);
        this.f13387b.preTranslate(-f2, -f3);
        this.f13387b.postTranslate(f2, f3);
        this.f13386a.restore();
        int save = canvas.save();
        canvas.concat(this.f13387b);
        return save;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.m
    public void b(d dVar, boolean z) {
        b bVar = this.f13389d;
        if (bVar != null) {
            bVar.a(dVar, z);
        }
    }

    public synchronized void a(d dVar, Canvas canvas, float f2, float f3, boolean z) {
        if (this.f13389d != null) {
            this.f13389d.a(dVar, canvas, f2, f3, z, this.f13388c);
        }
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.m
    public int b() {
        return this.l;
    }

    /* renamed from: b */
    public void a(Canvas canvas) {
        c(canvas);
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.m
    public void a(d dVar, boolean z) {
        TextPaint c2 = c(dVar, z);
        if (this.f13388c.q) {
            this.f13388c.a(dVar, c2, true);
        }
        a(dVar, c2, z);
        if (this.f13388c.q) {
            this.f13388c.a(dVar, c2, false);
        }
    }

    public final void a(d dVar, TextPaint textPaint, boolean z) {
        this.f13389d.a(dVar, textPaint, z);
        a(dVar, dVar.o, dVar.p);
    }

    public final void a(d dVar, float f2, float f3) {
        int i2 = dVar.m;
        float f4 = f2 + (i2 * 2);
        float f5 = f3 + (i2 * 2);
        if (dVar.l != 0) {
            float f6 = 8;
            f4 += f6;
            f5 += f6;
        }
        dVar.o = f4 + l();
        dVar.p = f5;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.m
    public void a(float f2) {
        float max = Math.max(f2, getWidth() / 682.0f) * 25.0f;
        this.l = (int) max;
        if (f2 > 1.0f) {
            this.l = (int) (max * f2);
        }
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.m
    public void a(float f2, int i2, float f3) {
        this.f13394i = f2;
        this.j = i2;
        this.k = f3;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.m
    public void a(int i2, int i3) {
        this.f13391f = i2;
        this.f13392g = i3;
        double d2 = i2 / 2.0f;
        double tan = Math.tan(0.4799655442984406d);
        Double.isNaN(d2);
        this.f13393h = (float) (d2 / tan);
    }

    @Override // e.t.a.h.f.k.n.a.a.a.b.a.m
    public void a(boolean z) {
        this.m = z;
    }
}
