package e.a.a.d.b.s;

import android.annotation.SuppressLint;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextPaint;
import com.duoduo.util.r;
import com.pgl.sys.ces.out.ISdkLite;
import com.yalantis.ucrop.view.CropImageView;
import e.a.a.d.b.b;
import e.a.a.d.b.c;
import e.a.a.d.b.d;
import java.util.HashMap;
import java.util.Map;

/* compiled from: AndroidDisplayer.java */
/* loaded from: classes.dex */
public class a extends b<Canvas, Typeface> {

    /* renamed from: e  reason: collision with root package name */
    public Canvas f11252e;

    /* renamed from: f  reason: collision with root package name */
    private int f11253f;

    /* renamed from: g  reason: collision with root package name */
    private int f11254g;

    /* renamed from: h  reason: collision with root package name */
    private float f11255h;

    /* renamed from: a  reason: collision with root package name */
    private Camera f11248a = new Camera();

    /* renamed from: b  reason: collision with root package name */
    private Matrix f11249b = new Matrix();

    /* renamed from: c  reason: collision with root package name */
    private final C0318a f11250c = new C0318a();

    /* renamed from: d  reason: collision with root package name */
    private b f11251d = new j();

    /* renamed from: i  reason: collision with root package name */
    private float f11256i = 1.0f;

    /* renamed from: j  reason: collision with root package name */
    private int f11257j = 160;

    /* renamed from: k  reason: collision with root package name */
    private float f11258k = 1.0f;
    private int l = 0;
    private boolean m = true;
    private int n = r.MAX_BUFFER_BYTES;
    private int o = r.MAX_BUFFER_BYTES;

    /* compiled from: AndroidDisplayer.java */
    /* renamed from: e.a.a.d.b.s.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0318a {
        public static final int BORDER_WIDTH = 4;

        /* renamed from: a  reason: collision with root package name */
        private float f11259a;
        private boolean v;

        /* renamed from: b  reason: collision with root package name */
        private final Map<Float, Float> f11260b = new HashMap(10);

        /* renamed from: h  reason: collision with root package name */
        public int f11266h = 4;

        /* renamed from: i  reason: collision with root package name */
        private float f11267i = 4.0f;

        /* renamed from: j  reason: collision with root package name */
        private float f11268j = 3.5f;

        /* renamed from: k  reason: collision with root package name */
        public float f11269k = 1.0f;
        public float l = 1.0f;
        private int m = 204;
        public boolean n = false;
        private boolean o = this.n;
        public boolean p = true;
        private boolean q = this.p;
        public boolean r = false;
        public boolean s = this.r;
        public boolean t = true;
        private boolean u = this.t;
        private int w = c.MAX;
        private float x = 1.0f;
        private boolean y = false;
        private int z = 0;
        private int A = 0;

        /* renamed from: c  reason: collision with root package name */
        public final TextPaint f11261c = new TextPaint();

        /* renamed from: d  reason: collision with root package name */
        public final TextPaint f11262d = new TextPaint(this.f11261c);

        /* renamed from: e  reason: collision with root package name */
        private Paint f11263e = new Paint();

        /* renamed from: f  reason: collision with root package name */
        private Paint f11264f = new Paint();

        /* renamed from: g  reason: collision with root package name */
        private Paint f11265g = new Paint();

        public C0318a() {
            this.f11261c.setStrokeWidth(this.f11268j);
            this.f11264f.setStrokeWidth(this.f11266h);
            this.f11264f.setStyle(Paint.Style.STROKE);
            this.f11265g.setStyle(Paint.Style.STROKE);
            this.f11265g.setStrokeWidth(4.0f);
        }

        public void c(float f2) {
            this.f11261c.setStrokeWidth(f2);
            this.f11268j = f2;
        }

        public void a(Typeface typeface) {
            this.f11261c.setTypeface(typeface);
        }

        public void b(float f2) {
            this.f11267i = f2;
        }

        public void a(float f2, float f3, int i2) {
            if (this.f11269k != f2 || this.l != f3 || this.m != i2) {
                if (f2 <= 1.0f) {
                    f2 = 1.0f;
                }
                this.f11269k = f2;
                if (f3 <= 1.0f) {
                    f3 = 1.0f;
                }
                this.l = f3;
                if (i2 < 0) {
                    i2 = 0;
                } else if (i2 > 255) {
                    i2 = ISdkLite.REGION_UNSET;
                }
                this.m = i2;
            }
        }

        public void b(boolean z) {
            this.f11261c.setFakeBoldText(z);
        }

        public boolean c(d dVar) {
            return (this.q || this.s) && this.f11268j > CropImageView.DEFAULT_ASPECT_RATIO && dVar.f11218j != 0;
        }

        public Paint b(d dVar) {
            this.f11264f.setColor(dVar.f11219k);
            return this.f11264f;
        }

        public float b() {
            if (this.o && this.q) {
                return Math.max(this.f11267i, this.f11268j);
            }
            if (this.o) {
                return this.f11267i;
            }
            return this.q ? this.f11268j : CropImageView.DEFAULT_ASPECT_RATIO;
        }

        public void a(int i2) {
            this.v = i2 != c.MAX;
            this.w = i2;
        }

        public void a(float f2) {
            this.y = f2 != 1.0f;
            this.x = f2;
        }

        private void a(d dVar, Paint paint) {
            if (this.y) {
                Float f2 = this.f11260b.get(Float.valueOf(dVar.l));
                if (f2 == null || this.f11259a != this.x) {
                    float f3 = this.x;
                    this.f11259a = f3;
                    f2 = Float.valueOf(dVar.l * f3);
                    this.f11260b.put(Float.valueOf(dVar.l), f2);
                }
                paint.setTextSize(f2.floatValue());
            }
        }

        public Paint a(d dVar) {
            this.f11265g.setColor(dVar.m);
            return this.f11265g;
        }

        public TextPaint a(d dVar, boolean z) {
            TextPaint textPaint;
            int i2;
            if (z) {
                textPaint = this.f11261c;
            } else {
                textPaint = this.f11262d;
                textPaint.set(this.f11261c);
            }
            textPaint.setTextSize(dVar.l);
            a(dVar, textPaint);
            if (this.o) {
                float f2 = this.f11267i;
                if (f2 > CropImageView.DEFAULT_ASPECT_RATIO && (i2 = dVar.f11218j) != 0) {
                    textPaint.setShadowLayer(f2, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, i2);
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
                    paint.setColor(dVar.f11218j & 16777215);
                    paint.setAlpha(this.s ? (int) (this.m * (this.w / c.MAX)) : this.w);
                } else {
                    paint.setStyle(Paint.Style.FILL);
                    paint.setColor(dVar.f11215g & 16777215);
                    paint.setAlpha(this.w);
                }
            } else if (z) {
                paint.setStyle(this.s ? Paint.Style.FILL : Paint.Style.FILL_AND_STROKE);
                paint.setColor(dVar.f11218j & 16777215);
                paint.setAlpha(this.s ? this.m : c.MAX);
            } else {
                paint.setStyle(Paint.Style.FILL);
                paint.setColor(dVar.f11215g & 16777215);
                paint.setAlpha(c.MAX);
            }
            if (dVar.k() == 7) {
                paint.setAlpha(dVar.b());
            }
        }

        public void a() {
            this.f11260b.clear();
        }

        public void a(boolean z) {
            this.q = this.p;
            this.o = this.n;
            this.s = this.r;
            this.u = this.t;
        }
    }

    @SuppressLint({"NewApi"})
    private static final int c(Canvas canvas) {
        if (Build.VERSION.SDK_INT >= 14) {
            return canvas.getMaximumBitmapWidth();
        }
        return canvas.getWidth();
    }

    private void e(Canvas canvas) {
        this.f11252e = canvas;
        if (canvas != null) {
            this.f11253f = canvas.getWidth();
            this.f11254g = canvas.getHeight();
            if (this.m) {
                this.n = c(canvas);
                this.o = b(canvas);
            }
        }
    }

    public void d(float f2) {
        this.f11250c.b(f2);
    }

    @Override // e.a.a.d.b.n
    public float f() {
        return this.f11258k;
    }

    @Override // e.a.a.d.b.n
    public int g() {
        return this.f11250c.A;
    }

    @Override // e.a.a.d.b.n
    public int getHeight() {
        return this.f11254g;
    }

    @Override // e.a.a.d.b.n
    public int getWidth() {
        return this.f11253f;
    }

    @Override // e.a.a.d.b.n
    public int h() {
        return this.n;
    }

    @Override // e.a.a.d.b.n
    public float i() {
        return this.f11250c.b();
    }

    @Override // e.a.a.d.b.b, e.a.a.d.b.n
    public boolean isHardwareAccelerated() {
        return this.m;
    }

    @Override // e.a.a.d.b.b
    public void j() {
        this.f11251d.a();
        this.f11250c.a();
    }

    @Override // e.a.a.d.b.b
    public b k() {
        return this.f11251d;
    }

    @SuppressLint({"NewApi"})
    private static final int b(Canvas canvas) {
        if (Build.VERSION.SDK_INT >= 14) {
            return canvas.getMaximumBitmapHeight();
        }
        return canvas.getHeight();
    }

    private void d(Canvas canvas) {
        canvas.restore();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // e.a.a.d.b.b
    public Canvas l() {
        return this.f11252e;
    }

    /* renamed from: a */
    public void b(Typeface typeface) {
        this.f11250c.a(typeface);
    }

    @Override // e.a.a.d.b.n
    public int d() {
        return this.o;
    }

    public void a(float f2, float f3, int i2) {
        this.f11250c.a(f2, f3, i2);
    }

    public void c(float f2) {
        this.f11250c.c(f2);
    }

    @Override // e.a.a.d.b.b
    public void a(b bVar) {
        if (bVar != this.f11251d) {
            this.f11251d = bVar;
        }
    }

    @Override // e.a.a.d.b.b
    public void b(boolean z) {
        this.f11250c.b(z);
    }

    @Override // e.a.a.d.b.b
    public void c(int i2) {
        this.f11250c.a(i2);
    }

    @Override // e.a.a.d.b.b
    public void b(float f2) {
        this.f11250c.a(f2);
    }

    @Override // e.a.a.d.b.n
    public int c() {
        return this.f11250c.z;
    }

    private synchronized TextPaint c(d dVar, boolean z) {
        return this.f11250c.a(dVar, z);
    }

    @Override // e.a.a.d.b.n
    public void a(int i2) {
        this.f11250c.z = i2;
    }

    @Override // e.a.a.d.b.n
    public void b(int i2) {
        this.f11250c.A = i2;
    }

    @Override // e.a.a.d.b.n
    public int e() {
        return this.f11257j;
    }

    @Override // e.a.a.d.b.n
    public float a() {
        return this.f11256i;
    }

    @Override // e.a.a.d.b.n
    public void b(d dVar) {
        b bVar = this.f11251d;
        if (bVar != null) {
            bVar.b(dVar);
        }
    }

    @Override // e.a.a.d.b.n
    public int a(d dVar) {
        boolean z;
        float j2 = dVar.j();
        float f2 = dVar.f();
        if (this.f11252e == null) {
            return 0;
        }
        Paint paint = null;
        int i2 = 1;
        if (dVar.k() != 7) {
            paint = null;
            z = false;
        } else if (dVar.b() == c.TRANSPARENT) {
            return 0;
        } else {
            if (dVar.f11216h == CropImageView.DEFAULT_ASPECT_RATIO && dVar.f11217i == CropImageView.DEFAULT_ASPECT_RATIO) {
                z = false;
            } else {
                a(dVar, this.f11252e, f2, j2);
                z = true;
            }
            if (dVar.b() != c.MAX) {
                paint = this.f11250c.f11263e;
                paint.setAlpha(dVar.b());
            }
        }
        if (paint != null && paint.getAlpha() == c.TRANSPARENT) {
            return 0;
        }
        if (!this.f11251d.a(dVar, this.f11252e, f2, j2, paint, this.f11250c.f11261c)) {
            if (paint != null) {
                this.f11250c.f11261c.setAlpha(paint.getAlpha());
                this.f11250c.f11262d.setAlpha(paint.getAlpha());
            } else {
                a((Paint) this.f11250c.f11261c);
            }
            a(dVar, this.f11252e, f2, j2, false);
            i2 = 2;
        }
        if (z) {
            d(this.f11252e);
        }
        return i2;
    }

    @Override // e.a.a.d.b.n
    public void b(d dVar, boolean z) {
        b bVar = this.f11251d;
        if (bVar != null) {
            bVar.a(dVar, z);
        }
    }

    @Override // e.a.a.d.b.n
    public int b() {
        return this.l;
    }

    private void a(Paint paint) {
        int alpha = paint.getAlpha();
        int i2 = c.MAX;
        if (alpha != i2) {
            paint.setAlpha(i2);
        }
    }

    private int a(d dVar, Canvas canvas, float f2, float f3) {
        this.f11248a.save();
        float f4 = this.f11255h;
        if (f4 != CropImageView.DEFAULT_ASPECT_RATIO && Build.VERSION.SDK_INT >= 12) {
            this.f11248a.setLocation(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, f4);
        }
        this.f11248a.rotateY(-dVar.f11217i);
        this.f11248a.rotateZ(-dVar.f11216h);
        this.f11248a.getMatrix(this.f11249b);
        this.f11249b.preTranslate(-f2, -f3);
        this.f11249b.postTranslate(f2, f3);
        this.f11248a.restore();
        int save = canvas.save();
        canvas.concat(this.f11249b);
        return save;
    }

    public synchronized void a(d dVar, Canvas canvas, float f2, float f3, boolean z) {
        if (this.f11251d != null) {
            this.f11251d.a(dVar, canvas, f2, f3, z, this.f11250c);
        }
    }

    @Override // e.a.a.d.b.n
    public void a(d dVar, boolean z) {
        TextPaint c2 = c(dVar, z);
        if (this.f11250c.q) {
            this.f11250c.a(dVar, (Paint) c2, true);
        }
        a(dVar, c2, z);
        if (this.f11250c.q) {
            this.f11250c.a(dVar, (Paint) c2, false);
        }
    }

    private void a(d dVar, TextPaint textPaint, boolean z) {
        this.f11251d.a(dVar, textPaint, z);
        a(dVar, dVar.p, dVar.q);
    }

    private void a(d dVar, float f2, float f3) {
        int i2 = dVar.n;
        float f4 = f2 + (i2 * 2);
        float f5 = f3 + (i2 * 2);
        if (dVar.m != 0) {
            float f6 = 8;
            f4 += f6;
            f5 += f6;
        }
        dVar.p = f4 + i();
        dVar.q = f5;
    }

    @Override // e.a.a.d.b.n
    public void a(float f2) {
        float max = Math.max(f2, getWidth() / 682.0f) * 25.0f;
        this.l = (int) max;
        if (f2 > 1.0f) {
            this.l = (int) (max * f2);
        }
    }

    @Override // e.a.a.d.b.n
    public void a(float f2, int i2, float f3) {
        this.f11256i = f2;
        this.f11257j = i2;
        this.f11258k = f3;
    }

    @Override // e.a.a.d.b.n
    public void a(int i2, int i3) {
        this.f11253f = i2;
        this.f11254g = i3;
        double d2 = i2 / 2.0f;
        double tan = Math.tan(0.4799655442984406d);
        Double.isNaN(d2);
        this.f11255h = (float) (d2 / tan);
    }

    @Override // e.a.a.d.b.n
    public void a(int i2, float[] fArr) {
        if (i2 != -1) {
            if (i2 == 0) {
                C0318a aVar = this.f11250c;
                aVar.n = false;
                aVar.p = false;
                aVar.r = false;
                return;
            } else if (i2 == 1) {
                C0318a aVar2 = this.f11250c;
                aVar2.n = true;
                aVar2.p = false;
                aVar2.r = false;
                d(fArr[0]);
                return;
            } else if (i2 != 2) {
                if (i2 == 3) {
                    C0318a aVar3 = this.f11250c;
                    aVar3.n = false;
                    aVar3.p = false;
                    aVar3.r = true;
                    a(fArr[0], fArr[1], (int) fArr[2]);
                    return;
                }
                return;
            }
        }
        C0318a aVar4 = this.f11250c;
        aVar4.n = false;
        aVar4.p = true;
        aVar4.r = false;
        c(fArr[0]);
    }

    public void a(Canvas canvas) {
        e(canvas);
    }

    @Override // e.a.a.d.b.n
    public void a(boolean z) {
        this.m = z;
    }
}
