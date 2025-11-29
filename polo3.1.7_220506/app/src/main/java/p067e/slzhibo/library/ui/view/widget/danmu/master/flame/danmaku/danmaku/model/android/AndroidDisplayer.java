package p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android;

import android.annotation.SuppressLint;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Build;
import android.support.p001v4.view.ViewCompat;
import android.text.TextPaint;
import com.tencent.smtt.sdk.TbsListener;
import java.util.HashMap;
import java.util.Map;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.AbsDisplayer;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.AlphaValue;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku;

/* renamed from: e.t.a.h.f.k.n.a.a.a.b.a.r.a */
/* loaded from: classes2.dex */
public class AndroidDisplayer extends AbsDisplayer<Canvas, Typeface> {

    /* renamed from: e */
    public Canvas f19409e;

    /* renamed from: f */
    public int f19410f;

    /* renamed from: g */
    public int f19411g;

    /* renamed from: h */
    public float f19412h;

    /* renamed from: a */
    public Camera f19405a = new Camera();

    /* renamed from: b */
    public Matrix f19406b = new Matrix();

    /* renamed from: c */
    public final C5867a f19407c = new C5867a();

    /* renamed from: d */
    public BaseCacheStuffer f19408d = new SimpleTextCacheStuffer();

    /* renamed from: i */
    public float f19413i = 1.0f;

    /* renamed from: j */
    public int f19414j = 160;

    /* renamed from: k */
    public float f19415k = 1.0f;

    /* renamed from: l */
    public int f19416l = 0;

    /* renamed from: m */
    public boolean f19417m = true;

    /* renamed from: n */
    public int f19418n = 2048;

    /* renamed from: o */
    public int f19419o = 2048;

    /* compiled from: AndroidDisplayer.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.b.a.r.a$a */
    /* loaded from: classes2.dex */
    public static class C5867a {

        /* renamed from: a */
        public float f19421a;

        /* renamed from: v */
        public boolean f19442v;

        /* renamed from: b */
        public final Map<Float, Float> f19422b = new HashMap(10);

        /* renamed from: h */
        public int f19428h = 4;

        /* renamed from: i */
        public float f19429i = 4.0f;

        /* renamed from: j */
        public float f19430j = 3.5f;

        /* renamed from: k */
        public float f19431k = 1.0f;

        /* renamed from: l */
        public float f19432l = 1.0f;

        /* renamed from: m */
        public int f19433m = TbsListener.ErrorCode.APK_INVALID;

        /* renamed from: n */
        public boolean f19434n = false;

        /* renamed from: o */
        public boolean f19435o = this.f19434n;

        /* renamed from: p */
        public boolean f19436p = true;

        /* renamed from: q */
        public boolean f19437q = this.f19436p;

        /* renamed from: r */
        public boolean f19438r = false;

        /* renamed from: s */
        public boolean f19439s = this.f19438r;

        /* renamed from: t */
        public boolean f19440t = true;

        /* renamed from: u */
        public boolean f19441u = this.f19440t;

        /* renamed from: w */
        public int f19443w = AlphaValue.f19310a;

        /* renamed from: x */
        public float f19444x = 1.0f;

        /* renamed from: y */
        public boolean f19445y = false;

        /* renamed from: z */
        public int f19446z = 0;

        /* renamed from: A */
        public int f19420A = 0;

        /* renamed from: c */
        public final TextPaint f19423c = new TextPaint();

        /* renamed from: d */
        public final TextPaint f19424d = new TextPaint(this.f19423c);

        /* renamed from: e */
        public Paint f19425e = new Paint();

        /* renamed from: f */
        public Paint f19426f = new Paint();

        /* renamed from: g */
        public Paint f19427g = new Paint();

        public C5867a() {
            this.f19423c.setStrokeWidth(this.f19430j);
            this.f19426f.setStrokeWidth(this.f19428h);
            this.f19426f.setStyle(Paint.Style.STROKE);
            this.f19427g.setStyle(Paint.Style.STROKE);
            this.f19427g.setStrokeWidth(4.0f);
        }

        /* renamed from: a */
        public void m2373a(int i) {
            this.f19442v = i != AlphaValue.f19310a;
            this.f19443w = i;
        }

        /* renamed from: b */
        public void m2363b(boolean z) {
            this.f19423c.setFakeBoldText(z);
        }

        /* renamed from: c */
        public boolean m2362c(BaseDanmaku dVar) {
            return (this.f19437q || this.f19439s) && this.f19430j > 0.0f && dVar.f19330i != 0;
        }

        /* renamed from: b */
        public Paint m2365b(BaseDanmaku dVar) {
            this.f19426f.setColor(dVar.f19331j);
            return this.f19426f;
        }

        /* renamed from: a */
        public void m2374a(float f) {
            this.f19445y = f != 1.0f;
            this.f19444x = f;
        }

        /* renamed from: b */
        public float m2366b() {
            if (this.f19435o && this.f19437q) {
                return Math.max(this.f19429i, this.f19430j);
            }
            if (this.f19435o) {
                return this.f19429i;
            }
            if (this.f19437q) {
                return this.f19430j;
            }
            return 0.0f;
        }

        /* renamed from: a */
        public final void m2371a(BaseDanmaku dVar, Paint paint) {
            if (this.f19445y) {
                Float f = this.f19422b.get(Float.valueOf(dVar.f19332k));
                if (f == null || this.f19421a != this.f19444x) {
                    float f2 = this.f19444x;
                    this.f19421a = f2;
                    f = Float.valueOf(dVar.f19332k * f2);
                    this.f19422b.put(Float.valueOf(dVar.f19332k), f);
                }
                paint.setTextSize(f.floatValue());
            }
        }

        /* renamed from: a */
        public Paint m2372a(BaseDanmaku dVar) {
            this.f19427g.setColor(dVar.f19333l);
            return this.f19427g;
        }

        /* renamed from: a */
        public TextPaint m2369a(BaseDanmaku dVar, boolean z) {
            TextPaint textPaint;
            int i;
            if (z) {
                textPaint = this.f19423c;
            } else {
                textPaint = this.f19424d;
                textPaint.set(this.f19423c);
            }
            textPaint.setTextSize(dVar.f19332k);
            m2371a(dVar, textPaint);
            if (this.f19435o) {
                float f = this.f19429i;
                if (f > 0.0f && (i = dVar.f19330i) != 0) {
                    textPaint.setShadowLayer(f, 0.0f, 0.0f, i);
                    textPaint.setAntiAlias(this.f19441u);
                    return textPaint;
                }
            }
            textPaint.clearShadowLayer();
            textPaint.setAntiAlias(this.f19441u);
            return textPaint;
        }

        /* renamed from: a */
        public void m2370a(BaseDanmaku dVar, Paint paint, boolean z) {
            if (this.f19442v) {
                if (z) {
                    paint.setStyle(this.f19439s ? Paint.Style.FILL : Paint.Style.FILL_AND_STROKE);
                    paint.setColor(dVar.f19330i & ViewCompat.MEASURED_SIZE_MASK);
                    paint.setAlpha(this.f19439s ? (int) (this.f19433m * (this.f19443w / AlphaValue.f19310a)) : this.f19443w);
                } else {
                    paint.setStyle(Paint.Style.FILL);
                    paint.setColor(dVar.f19327f & ViewCompat.MEASURED_SIZE_MASK);
                    paint.setAlpha(this.f19443w);
                }
            } else if (z) {
                paint.setStyle(this.f19439s ? Paint.Style.FILL : Paint.Style.FILL_AND_STROKE);
                paint.setColor(dVar.f19330i & ViewCompat.MEASURED_SIZE_MASK);
                paint.setAlpha(this.f19439s ? this.f19433m : AlphaValue.f19310a);
            } else {
                paint.setStyle(Paint.Style.FILL);
                paint.setColor(dVar.f19327f & ViewCompat.MEASURED_SIZE_MASK);
                paint.setAlpha(AlphaValue.f19310a);
            }
            if (dVar.mo2420k() == 7) {
                paint.setAlpha(dVar.m2468b());
            }
        }

        /* renamed from: a */
        public void m2375a() {
            this.f19422b.clear();
        }

        /* renamed from: a */
        public void m2367a(boolean z) {
            this.f19437q = this.f19436p;
            this.f19435o = this.f19434n;
            this.f19439s = this.f19438r;
            this.f19441u = this.f19440t;
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: d */
    public static final int m2385d(Canvas canvas) {
        if (Build.VERSION.SDK_INT >= 14) {
            return canvas.getMaximumBitmapHeight();
        }
        return canvas.getHeight();
    }

    @SuppressLint({"NewApi"})
    /* renamed from: e */
    public static final int m2383e(Canvas canvas) {
        if (Build.VERSION.SDK_INT >= 14) {
            return canvas.getMaximumBitmapWidth();
        }
        return canvas.getWidth();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.AbsDisplayer
    /* renamed from: b */
    public void mo2390b(boolean z) {
        this.f19407c.m2363b(z);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDisplayer
    /* renamed from: c */
    public int mo2389c() {
        return this.f19407c.f19446z;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDisplayer
    /* renamed from: f */
    public float mo2382f() {
        return this.f19415k;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDisplayer
    /* renamed from: g */
    public int mo2381g() {
        return this.f19407c.f19420A;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDisplayer
    public int getHeight() {
        return this.f19411g;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDisplayer
    public int getWidth() {
        return this.f19410f;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDisplayer
    /* renamed from: h */
    public int mo2380h() {
        return this.f19418n;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.AbsDisplayer
    /* renamed from: i */
    public void mo2379i() {
        this.f19408d.mo2308a();
        this.f19407c.m2375a();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.AbsDisplayer, p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDisplayer
    public boolean isHardwareAccelerated() {
        return this.f19417m;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.AbsDisplayer
    /* renamed from: j */
    public BaseCacheStuffer mo2378j() {
        return this.f19408d;
    }

    /* renamed from: l */
    public float m2376l() {
        return this.f19407c.m2366b();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.AbsDisplayer
    /* renamed from: b */
    public void mo2394b(float f) {
        this.f19407c.m2374a(f);
    }

    /* renamed from: c */
    public final void m2388c(Canvas canvas) {
        this.f19409e = canvas;
        if (canvas != null) {
            this.f19410f = canvas.getWidth();
            this.f19411g = canvas.getHeight();
            if (this.f19417m) {
                this.f19418n = m2383e(canvas);
                this.f19419o = m2385d(canvas);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.AbsDisplayer
    /* renamed from: k */
    public Canvas mo2377k() {
        return this.f19409e;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.AbsDisplayer
    /* renamed from: a */
    public void mo2409a(int i) {
        this.f19407c.m2373a(i);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDisplayer
    /* renamed from: b */
    public int mo2392b(BaseDanmaku dVar) {
        boolean z;
        float j = dVar.mo2421j();
        float f = dVar.mo2423f();
        if (this.f19409e == null) {
            return 0;
        }
        Paint paint = null;
        int i = 1;
        if (dVar.mo2420k() != 7) {
            paint = null;
            z = false;
        } else if (dVar.m2468b() == AlphaValue.f19311b) {
            return 0;
        } else {
            if (dVar.f19328g == 0.0f && dVar.f19329h == 0.0f) {
                z = false;
            } else {
                m2403a(dVar, this.f19409e, f, j);
                z = true;
            }
            if (dVar.m2468b() != AlphaValue.f19310a) {
                paint = this.f19407c.f19425e;
                paint.setAlpha(dVar.m2468b());
            }
        }
        if (paint != null && paint.getAlpha() == AlphaValue.f19311b) {
            return 0;
        }
        if (!this.f19408d.m2359a(dVar, this.f19409e, f, j, paint, this.f19407c.f19423c)) {
            if (paint != null) {
                this.f19407c.f19423c.setAlpha(paint.getAlpha());
                this.f19407c.f19424d.setAlpha(paint.getAlpha());
            } else {
                m2406a((Paint) this.f19407c.f19423c);
            }
            mo2400a(dVar, this.f19409e, f, j, false);
            i = 2;
        }
        if (z) {
            m2407a(this.f19409e);
        }
        return i;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.AbsDisplayer
    /* renamed from: a */
    public void mo2398a(BaseCacheStuffer bVar) {
        if (bVar != this.f19408d) {
            this.f19408d = bVar;
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDisplayer
    /* renamed from: d */
    public int mo2386d() {
        return this.f19419o;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDisplayer
    /* renamed from: e */
    public int mo2384e() {
        return this.f19414j;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDisplayer
    /* renamed from: a */
    public float mo2412a() {
        return this.f19413i;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDisplayer
    /* renamed from: a */
    public void mo2405a(BaseDanmaku dVar) {
        BaseCacheStuffer bVar = this.f19408d;
        if (bVar != null) {
            bVar.mo2304a(dVar);
        }
    }

    /* renamed from: c */
    public final synchronized TextPaint m2387c(BaseDanmaku dVar, boolean z) {
        return this.f19407c.m2369a(dVar, z);
    }

    /* renamed from: a */
    public final void m2406a(Paint paint) {
        int alpha = paint.getAlpha();
        int i = AlphaValue.f19310a;
        if (alpha != i) {
            paint.setAlpha(i);
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final void m2407a(Canvas canvas) {
        canvas.restore();
    }

    /* renamed from: a */
    public final int m2403a(BaseDanmaku dVar, Canvas canvas, float f, float f2) {
        this.f19405a.save();
        float f3 = this.f19412h;
        if (f3 != 0.0f && Build.VERSION.SDK_INT >= 12) {
            this.f19405a.setLocation(0.0f, 0.0f, f3);
        }
        this.f19405a.rotateY(-dVar.f19329h);
        this.f19405a.rotateZ(-dVar.f19328g);
        this.f19405a.getMatrix(this.f19406b);
        this.f19406b.preTranslate(-f, -f2);
        this.f19406b.postTranslate(f, f2);
        this.f19405a.restore();
        int save = canvas.save();
        canvas.concat(this.f19406b);
        return save;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDisplayer
    /* renamed from: b */
    public void mo2391b(BaseDanmaku dVar, boolean z) {
        BaseCacheStuffer bVar = this.f19408d;
        if (bVar != null) {
            bVar.m2358a(dVar, z);
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public synchronized void mo2400a(BaseDanmaku dVar, Canvas canvas, float f, float f2, boolean z) {
        if (this.f19408d != null) {
            this.f19408d.mo2303a(dVar, canvas, f, f2, z, this.f19407c);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDisplayer
    /* renamed from: b */
    public int mo2395b() {
        return this.f19416l;
    }

    /* renamed from: b */
    public void mo2397a(Canvas canvas) {
        m2388c(canvas);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDisplayer
    /* renamed from: a */
    public void mo2399a(BaseDanmaku dVar, boolean z) {
        TextPaint c = m2387c(dVar, z);
        if (this.f19407c.f19437q) {
            this.f19407c.m2370a(dVar, c, true);
        }
        m2401a(dVar, c, z);
        if (this.f19407c.f19437q) {
            this.f19407c.m2370a(dVar, c, false);
        }
    }

    /* renamed from: a */
    public final void m2401a(BaseDanmaku dVar, TextPaint textPaint, boolean z) {
        this.f19408d.mo2302a(dVar, textPaint, z);
        m2404a(dVar, dVar.f19336o, dVar.f19337p);
    }

    /* renamed from: a */
    public final void m2404a(BaseDanmaku dVar, float f, float f2) {
        int i = dVar.f19334m;
        float f3 = f + (i * 2);
        float f4 = f2 + (i * 2);
        if (dVar.f19333l != 0) {
            float f5 = 8;
            f3 += f5;
            f4 += f5;
        }
        dVar.f19336o = f3 + m2376l();
        dVar.f19337p = f4;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDisplayer
    /* renamed from: a */
    public void mo2411a(float f) {
        float max = Math.max(f, getWidth() / 682.0f) * 25.0f;
        this.f19416l = (int) max;
        if (f > 1.0f) {
            this.f19416l = (int) (max * f);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDisplayer
    /* renamed from: a */
    public void mo2410a(float f, int i, float f2) {
        this.f19413i = f;
        this.f19414j = i;
        this.f19415k = f2;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDisplayer
    /* renamed from: a */
    public void mo2408a(int i, int i2) {
        this.f19410f = i;
        this.f19411g = i2;
        double d = i / 2.0f;
        double tan = Math.tan(0.4799655442984406d);
        Double.isNaN(d);
        this.f19412h = (float) (d / tan);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDisplayer
    /* renamed from: a */
    public void mo2396a(boolean z) {
        this.f19417m = z;
    }
}
