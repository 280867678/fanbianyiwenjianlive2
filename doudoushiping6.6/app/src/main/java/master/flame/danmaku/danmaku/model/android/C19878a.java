package master.flame.danmaku.danmaku.model.android;

import android.annotation.SuppressLint;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextPaint;
import java.util.HashMap;
import java.util.Map;
import master.flame.danmaku.danmaku.model.AbstractC19892b;
import master.flame.danmaku.danmaku.model.AbstractC19894d;
import master.flame.danmaku.danmaku.model.C19893c;

/* renamed from: master.flame.danmaku.danmaku.model.android.a */
/* loaded from: classes.dex */
public class C19878a extends AbstractC19892b<Canvas, Typeface> {

    /* renamed from: f */
    public Canvas f60748f;

    /* renamed from: k */
    private int f60753k;

    /* renamed from: l */
    private int f60754l;

    /* renamed from: m */
    private float f60755m;

    /* renamed from: g */
    private Camera f60749g = new Camera();

    /* renamed from: h */
    private Matrix f60750h = new Matrix();

    /* renamed from: i */
    private final C19879a f60751i = new C19879a();

    /* renamed from: j */
    private AbstractC19880b f60752j = new C19888i();

    /* renamed from: n */
    private float f60756n = 1.0f;

    /* renamed from: o */
    private int f60757o = 160;

    /* renamed from: p */
    private float f60758p = 1.0f;

    /* renamed from: q */
    private int f60759q = 0;

    /* renamed from: r */
    private boolean f60760r = true;

    /* renamed from: s */
    private int f60761s = 2048;

    /* renamed from: t */
    private int f60762t = 2048;

    /* renamed from: master.flame.danmaku.danmaku.model.android.a$a */
    /* loaded from: classes.dex */
    public static class C19879a {

        /* renamed from: d */
        public static final int f60763d = 4;

        /* renamed from: l */
        private float f60776l;

        /* renamed from: w */
        private boolean f60787w;

        /* renamed from: m */
        private final Map<Float, Float> f60777m = new HashMap(10);

        /* renamed from: c */
        public int f60768c = 4;

        /* renamed from: q */
        private float f60781q = 4.0f;

        /* renamed from: r */
        private float f60782r = 3.5f;

        /* renamed from: e */
        public float f60769e = 1.0f;

        /* renamed from: f */
        public float f60770f = 1.0f;

        /* renamed from: s */
        private int f60783s = 204;

        /* renamed from: g */
        public boolean f60771g = false;

        /* renamed from: t */
        private boolean f60784t = this.f60771g;

        /* renamed from: h */
        public boolean f60772h = true;

        /* renamed from: u */
        private boolean f60785u = this.f60772h;

        /* renamed from: i */
        public boolean f60773i = false;

        /* renamed from: j */
        public boolean f60774j = this.f60773i;

        /* renamed from: k */
        public boolean f60775k = true;

        /* renamed from: v */
        private boolean f60786v = this.f60775k;

        /* renamed from: x */
        private int f60788x = C19893c.f60849a;

        /* renamed from: y */
        private float f60789y = 1.0f;

        /* renamed from: z */
        private boolean f60790z = false;

        /* renamed from: A */
        private int f60764A = 0;

        /* renamed from: B */
        private int f60765B = 0;

        /* renamed from: a */
        public final TextPaint f60766a = new TextPaint();

        /* renamed from: b */
        public final TextPaint f60767b = new TextPaint(this.f60766a);

        /* renamed from: n */
        private Paint f60778n = new Paint();

        /* renamed from: o */
        private Paint f60779o = new Paint();

        /* renamed from: p */
        private Paint f60780p = new Paint();

        public C19879a() {
            this.f60766a.setStrokeWidth(this.f60782r);
            this.f60779o.setStrokeWidth(this.f60768c);
            this.f60779o.setStyle(Paint.Style.STROKE);
            this.f60780p.setStyle(Paint.Style.STROKE);
            this.f60780p.setStrokeWidth(4.0f);
        }

        /* renamed from: a */
        public void m9001a(Typeface typeface) {
            this.f60766a.setTypeface(typeface);
        }

        /* renamed from: a */
        public void m9004a(float f) {
            this.f60781q = f;
        }

        /* renamed from: b */
        public void m8992b(float f) {
            this.f60766a.setStrokeWidth(f);
            this.f60782r = f;
        }

        /* renamed from: a */
        public void m9003a(float f, float f2, int i) {
            if (this.f60769e != f || this.f60770f != f2 || this.f60783s != i) {
                if (f <= 1.0f) {
                    f = 1.0f;
                }
                this.f60769e = f;
                if (f2 <= 1.0f) {
                    f2 = 1.0f;
                }
                this.f60770f = f2;
                if (i < 0) {
                    i = 0;
                } else if (i > 255) {
                    i = 255;
                }
                this.f60783s = i;
            }
        }

        /* renamed from: a */
        public void m8994a(boolean z) {
            this.f60766a.setFakeBoldText(z);
        }

        /* renamed from: a */
        public void m9002a(int i) {
            this.f60787w = i != C19893c.f60849a;
            this.f60788x = i;
        }

        /* renamed from: c */
        public void m8987c(float f) {
            this.f60790z = f != 1.0f;
            this.f60789y = f;
        }

        /* renamed from: a */
        private void m8997a(AbstractC19894d dVar, Paint paint) {
            if (this.f60790z) {
                Float f = this.f60777m.get(Float.valueOf(dVar.f60895v));
                if (f == null || this.f60776l != this.f60789y) {
                    this.f60776l = this.f60789y;
                    f = Float.valueOf(dVar.f60895v * this.f60789y);
                    this.f60777m.put(Float.valueOf(dVar.f60895v), f);
                }
                paint.setTextSize(f.floatValue());
            }
        }

        /* renamed from: a */
        public boolean m8998a(AbstractC19894d dVar) {
            return (this.f60785u || this.f60774j) && this.f60782r > 0.0f && dVar.f60893t != 0;
        }

        /* renamed from: b */
        public Paint m8989b(AbstractC19894d dVar) {
            this.f60780p.setColor(dVar.f60896w);
            return this.f60780p;
        }

        /* renamed from: c */
        public Paint m8985c(AbstractC19894d dVar) {
            this.f60779o.setColor(dVar.f60894u);
            return this.f60779o;
        }

        /* renamed from: a */
        public TextPaint m8995a(AbstractC19894d dVar, boolean z) {
            TextPaint textPaint;
            if (z) {
                textPaint = this.f60766a;
            } else {
                textPaint = this.f60767b;
                textPaint.set(this.f60766a);
            }
            textPaint.setTextSize(dVar.f60895v);
            m8997a(dVar, textPaint);
            if (!this.f60784t || this.f60781q <= 0.0f || dVar.f60893t == 0) {
                textPaint.clearShadowLayer();
            } else {
                textPaint.setShadowLayer(this.f60781q, 0.0f, 0.0f, dVar.f60893t);
            }
            textPaint.setAntiAlias(this.f60786v);
            return textPaint;
        }

        /* renamed from: a */
        public void m8996a(AbstractC19894d dVar, Paint paint, boolean z) {
            if (this.f60787w) {
                if (z) {
                    paint.setStyle(this.f60774j ? Paint.Style.FILL : Paint.Style.FILL_AND_STROKE);
                    paint.setColor(dVar.f60893t & 16777215);
                    paint.setAlpha(this.f60774j ? (int) (this.f60783s * (this.f60788x / C19893c.f60849a)) : this.f60788x);
                } else {
                    paint.setStyle(Paint.Style.FILL);
                    paint.setColor(dVar.f60890q & 16777215);
                    paint.setAlpha(this.f60788x);
                }
            } else if (z) {
                paint.setStyle(this.f60774j ? Paint.Style.FILL : Paint.Style.FILL_AND_STROKE);
                paint.setColor(dVar.f60893t & 16777215);
                paint.setAlpha(this.f60774j ? this.f60783s : C19893c.f60849a);
            } else {
                paint.setStyle(Paint.Style.FILL);
                paint.setColor(dVar.f60890q & 16777215);
                paint.setAlpha(C19893c.f60849a);
            }
            if (dVar.mo8812o() == 7) {
                paint.setAlpha(dVar.m8902q());
            }
        }

        /* renamed from: a */
        public void m9005a() {
            this.f60777m.clear();
        }

        /* renamed from: b */
        public float m8993b() {
            if (this.f60784t && this.f60785u) {
                return Math.max(this.f60781q, this.f60782r);
            }
            if (this.f60784t) {
                return this.f60781q;
            }
            if (this.f60785u) {
                return this.f60782r;
            }
            return 0.0f;
        }

        /* renamed from: b */
        public void m8988b(boolean z) {
            this.f60785u = this.f60772h;
            this.f60784t = this.f60771g;
            this.f60774j = this.f60773i;
            this.f60786v = this.f60775k;
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: b */
    private static final int m9013b(Canvas canvas) {
        if (Build.VERSION.SDK_INT >= 14) {
            return canvas.getMaximumBitmapWidth();
        }
        return canvas.getWidth();
    }

    @SuppressLint({"NewApi"})
    /* renamed from: c */
    private static final int m9011c(Canvas canvas) {
        if (Build.VERSION.SDK_INT >= 14) {
            return canvas.getMaximumBitmapHeight();
        }
        return canvas.getHeight();
    }

    /* renamed from: a */
    public void mo8928b(Typeface typeface) {
        this.f60751i.m9001a(typeface);
    }

    /* renamed from: c */
    public void m9012c(float f) {
        this.f60751i.m9004a(f);
    }

    /* renamed from: d */
    public void m9009d(float f) {
        this.f60751i.m8992b(f);
    }

    /* renamed from: a */
    public void m9021a(float f, float f2, int i) {
        this.f60751i.m9003a(f, f2, i);
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19892b
    /* renamed from: a */
    public void mo8929a(boolean z) {
        this.f60751i.m8994a(z);
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19892b
    /* renamed from: a */
    public void mo8933a(int i) {
        this.f60751i.m9002a(i);
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19892b
    /* renamed from: a */
    public void mo8934a(float f) {
        this.f60751i.m8987c(f);
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19892b
    /* renamed from: a */
    public void mo8931a(AbstractC19880b bVar) {
        if (bVar != this.f60752j) {
            this.f60752j = bVar;
        }
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19892b
    /* renamed from: d */
    public AbstractC19880b mo8926d() {
        return this.f60752j;
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19910n
    /* renamed from: b */
    public void mo8851b(int i) {
        this.f60751i.f60764A = i;
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19910n
    /* renamed from: n */
    public int mo8837n() {
        return this.f60751i.f60764A;
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19910n
    /* renamed from: c */
    public void mo8847c(int i) {
        this.f60751i.f60765B = i;
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19910n
    /* renamed from: o */
    public int mo8836o() {
        return this.f60751i.f60765B;
    }

    /* renamed from: d */
    private void m9008d(Canvas canvas) {
        this.f60748f = canvas;
        if (canvas != null) {
            this.f60753k = canvas.getWidth();
            this.f60754l = canvas.getHeight();
            if (this.f60760r) {
                this.f60761s = m9013b(canvas);
                this.f60762t = m9011c(canvas);
            }
        }
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19910n
    /* renamed from: e */
    public int mo8846e() {
        return this.f60753k;
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19910n
    /* renamed from: f */
    public int mo8845f() {
        return this.f60754l;
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19910n
    /* renamed from: g */
    public float mo8844g() {
        return this.f60756n;
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19910n
    /* renamed from: h */
    public int mo8843h() {
        return this.f60757o;
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19910n
    /* renamed from: a */
    public int mo8855a(AbstractC19894d dVar) {
        boolean z;
        Paint paint;
        boolean z2;
        float l = dVar.mo8815l();
        float k = dVar.mo8816k();
        if (this.f60748f == null) {
            return 0;
        }
        Paint paint2 = null;
        int i = 1;
        if (dVar.mo8812o() != 7) {
            paint = null;
            z = false;
        } else if (dVar.m8902q() == C19893c.f60850b) {
            return 0;
        } else {
            if (dVar.f60891r == 0.0f && dVar.f60892s == 0.0f) {
                z2 = false;
            } else {
                m9016a(dVar, this.f60748f, k, l);
                z2 = true;
            }
            if (dVar.m8902q() != C19893c.f60849a) {
                paint2 = this.f60751i.f60778n;
                paint2.setAlpha(dVar.m8902q());
            }
            paint = paint2;
            z = z2;
        }
        if (paint != null && paint.getAlpha() == C19893c.f60850b) {
            return 0;
        }
        if (!this.f60752j.drawCache(dVar, this.f60748f, k, l, paint, this.f60751i.f60766a)) {
            if (paint != null) {
                this.f60751i.f60766a.setAlpha(paint.getAlpha());
                this.f60751i.f60767b.setAlpha(paint.getAlpha());
            } else {
                m9019a((Paint) this.f60751i.f60766a);
            }
            mo8930a(dVar, this.f60748f, k, l, false);
            i = 2;
        }
        if (z) {
            m9007e(this.f60748f);
        }
        return i;
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19910n
    /* renamed from: b */
    public void mo8850b(AbstractC19894d dVar) {
        AbstractC19880b bVar = this.f60752j;
        if (bVar != null) {
            bVar.releaseResource(dVar);
        }
    }

    /* renamed from: a */
    private void m9019a(Paint paint) {
        if (paint.getAlpha() != C19893c.f60849a) {
            paint.setAlpha(C19893c.f60849a);
        }
    }

    /* renamed from: e */
    private void m9007e(Canvas canvas) {
        canvas.restore();
    }

    /* renamed from: a */
    private int m9016a(AbstractC19894d dVar, Canvas canvas, float f, float f2) {
        this.f60749g.save();
        if (this.f60755m != 0.0f && Build.VERSION.SDK_INT >= 12) {
            this.f60749g.setLocation(0.0f, 0.0f, this.f60755m);
        }
        this.f60749g.rotateY(-dVar.f60892s);
        this.f60749g.rotateZ(-dVar.f60891r);
        this.f60749g.getMatrix(this.f60750h);
        this.f60750h.preTranslate(-f, -f2);
        this.f60750h.postTranslate(f, f2);
        this.f60749g.restore();
        int save = canvas.save();
        canvas.concat(this.f60750h);
        return save;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public synchronized void mo8930a(AbstractC19894d dVar, Canvas canvas, float f, float f2, boolean z) {
        if (this.f60752j != null) {
            this.f60752j.drawDanmaku(dVar, canvas, f, f2, z, this.f60751i);
        }
    }

    /* renamed from: c */
    private synchronized TextPaint m9010c(AbstractC19894d dVar, boolean z) {
        return this.f60751i.m8995a(dVar, z);
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19910n
    /* renamed from: a */
    public void mo8854a(AbstractC19894d dVar, boolean z) {
        AbstractC19880b bVar = this.f60752j;
        if (bVar != null) {
            bVar.prepare(dVar, z);
        }
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19910n
    /* renamed from: b */
    public void mo8849b(AbstractC19894d dVar, boolean z) {
        TextPaint c = m9010c(dVar, z);
        if (this.f60751i.f60785u) {
            this.f60751i.m8996a(dVar, (Paint) c, true);
        }
        m9014a(dVar, c, z);
        if (this.f60751i.f60785u) {
            this.f60751i.m8996a(dVar, (Paint) c, false);
        }
    }

    /* renamed from: a */
    private void m9014a(AbstractC19894d dVar, TextPaint textPaint, boolean z) {
        this.f60752j.measure(dVar, textPaint, z);
        m9017a(dVar, dVar.f60899z, dVar.f60862A);
    }

    /* renamed from: a */
    private void m9017a(AbstractC19894d dVar, float f, float f2) {
        float f3 = f + (dVar.f60897x * 2);
        float f4 = f2 + (dVar.f60897x * 2);
        if (dVar.f60896w != 0) {
            C19879a aVar = this.f60751i;
            float f5 = 8;
            f3 += f5;
            f4 += f5;
        }
        dVar.f60899z = f3 + mo8840k();
        dVar.f60862A = f4;
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19892b
    /* renamed from: c */
    public void mo8927c() {
        this.f60752j.clearCaches();
        this.f60751i.m9005a();
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19910n
    /* renamed from: i */
    public float mo8842i() {
        return this.f60758p;
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19910n
    /* renamed from: b */
    public void mo8852b(float f) {
        float max = Math.max(f, mo8846e() / 682.0f) * 25.0f;
        this.f60759q = (int) max;
        if (f > 1.0f) {
            this.f60759q = (int) (max * f);
        }
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19910n
    /* renamed from: j */
    public int mo8841j() {
        return this.f60759q;
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19910n
    /* renamed from: a */
    public void mo8858a(float f, int i, float f2) {
        this.f60756n = f;
        this.f60757o = i;
        this.f60758p = f2;
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19910n
    /* renamed from: a */
    public void mo8857a(int i, int i2) {
        this.f60753k = i;
        this.f60754l = i2;
        double d = i / 2.0f;
        double tan = Math.tan(0.4799655442984406d);
        Double.isNaN(d);
        this.f60755m = (float) (d / tan);
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19910n
    /* renamed from: a */
    public void mo8856a(int i, float[] fArr) {
        if (i != -1) {
            if (i == 0) {
                C19879a aVar = this.f60751i;
                aVar.f60771g = false;
                aVar.f60772h = false;
                aVar.f60773i = false;
                return;
            } else if (i == 1) {
                C19879a aVar2 = this.f60751i;
                aVar2.f60771g = true;
                aVar2.f60772h = false;
                aVar2.f60773i = false;
                m9012c(fArr[0]);
                return;
            } else if (i != 2) {
                if (i == 3) {
                    C19879a aVar3 = this.f60751i;
                    aVar3.f60771g = false;
                    aVar3.f60772h = false;
                    aVar3.f60773i = true;
                    m9021a(fArr[0], fArr[1], (int) fArr[2]);
                    return;
                }
                return;
            }
        }
        C19879a aVar4 = this.f60751i;
        aVar4.f60771g = false;
        aVar4.f60772h = true;
        aVar4.f60773i = false;
        m9009d(fArr[0]);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo8932a(Canvas canvas) {
        m9008d(canvas);
    }

    /* renamed from: p */
    public Canvas mo8935a() {
        return this.f60748f;
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19910n
    /* renamed from: k */
    public float mo8840k() {
        return this.f60751i.m8993b();
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19910n
    /* renamed from: b */
    public void mo8848b(boolean z) {
        this.f60760r = z;
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19892b, master.flame.danmaku.danmaku.model.AbstractC19910n
    /* renamed from: b */
    public boolean mo8853b() {
        return this.f60760r;
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19910n
    /* renamed from: l */
    public int mo8839l() {
        return this.f60761s;
    }

    @Override // master.flame.danmaku.danmaku.model.AbstractC19910n
    /* renamed from: m */
    public int mo8838m() {
        return this.f60762t;
    }
}
