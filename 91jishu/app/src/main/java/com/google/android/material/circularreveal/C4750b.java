package com.google.android.material.circularreveal;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import com.google.android.material.circularreveal.AbstractC4752c;
import p063c.p118i.p119a.p166b.p176u.C2583a;

/* renamed from: com.google.android.material.circularreveal.b */
/* loaded from: classes.dex */
public class C4750b {

    /* renamed from: a */
    public static final int f18474a;

    /* renamed from: b */
    private final AbstractC4751a f18475b;

    /* renamed from: c */
    private final View f18476c;

    /* renamed from: d */
    private final Path f18477d = new Path();

    /* renamed from: e */
    private final Paint f18478e = new Paint(7);

    /* renamed from: f */
    private final Paint f18479f;

    /* renamed from: g */
    private AbstractC4752c.C4757e f18480g;

    /* renamed from: h */
    private Drawable f18481h;

    /* renamed from: i */
    private boolean f18482i;

    /* renamed from: j */
    private boolean f18483j;

    /* renamed from: com.google.android.material.circularreveal.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC4751a {
        /* renamed from: c */
        void mo9812c(Canvas canvas);

        /* renamed from: d */
        boolean mo9811d();
    }

    static {
        int i = Build.VERSION.SDK_INT;
        f18474a = i >= 21 ? 2 : i >= 18 ? 1 : 0;
    }

    public C4750b(AbstractC4751a abstractC4751a) {
        this.f18475b = abstractC4751a;
        View view = (View) abstractC4751a;
        this.f18476c = view;
        view.setWillNotDraw(false);
        Paint paint = new Paint(1);
        this.f18479f = paint;
        paint.setColor(0);
    }

    /* renamed from: d */
    private void m9836d(Canvas canvas) {
        if (m9825o()) {
            Rect bounds = this.f18481h.getBounds();
            float width = this.f18480g.f18488a - (bounds.width() / 2.0f);
            float height = this.f18480g.f18489b - (bounds.height() / 2.0f);
            canvas.translate(width, height);
            this.f18481h.draw(canvas);
            canvas.translate(-width, -height);
        }
    }

    /* renamed from: g */
    private float m9833g(AbstractC4752c.C4757e c4757e) {
        return C2583a.m16656b(c4757e.f18488a, c4757e.f18489b, 0.0f, 0.0f, this.f18476c.getWidth(), this.f18476c.getHeight());
    }

    /* renamed from: i */
    private void m9831i() {
        if (f18474a == 1) {
            this.f18477d.rewind();
            AbstractC4752c.C4757e c4757e = this.f18480g;
            if (c4757e != null) {
                this.f18477d.addCircle(c4757e.f18488a, c4757e.f18489b, c4757e.f18490c, Path.Direction.CW);
            }
        }
        this.f18476c.invalidate();
    }

    /* renamed from: n */
    private boolean m9826n() {
        AbstractC4752c.C4757e c4757e = this.f18480g;
        boolean z = c4757e == null || c4757e.m9818a();
        return f18474a == 0 ? !z && this.f18483j : !z;
    }

    /* renamed from: o */
    private boolean m9825o() {
        return (this.f18482i || this.f18481h == null || this.f18480g == null) ? false : true;
    }

    /* renamed from: p */
    private boolean m9824p() {
        return !this.f18482i && Color.alpha(this.f18479f.getColor()) != 0;
    }

    /* renamed from: a */
    public void m9839a() {
        if (f18474a == 0) {
            this.f18482i = true;
            this.f18483j = false;
            this.f18476c.buildDrawingCache();
            Bitmap drawingCache = this.f18476c.getDrawingCache();
            if (drawingCache == null && this.f18476c.getWidth() != 0 && this.f18476c.getHeight() != 0) {
                drawingCache = Bitmap.createBitmap(this.f18476c.getWidth(), this.f18476c.getHeight(), Bitmap.Config.ARGB_8888);
                this.f18476c.draw(new Canvas(drawingCache));
            }
            if (drawingCache != null) {
                Paint paint = this.f18478e;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint.setShader(new BitmapShader(drawingCache, tileMode, tileMode));
            }
            this.f18482i = false;
            this.f18483j = true;
        }
    }

    /* renamed from: b */
    public void m9838b() {
        if (f18474a == 0) {
            this.f18483j = false;
            this.f18476c.destroyDrawingCache();
            this.f18478e.setShader(null);
            this.f18476c.invalidate();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0019, code lost:
        if (m9824p() != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x008d, code lost:
        r9.drawRect(0.0f, 0.0f, r8.f18476c.getWidth(), r8.f18476c.getHeight(), r8.f18479f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x008b, code lost:
        if (m9824p() != false) goto L14;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m9837c(Canvas canvas) {
        if (m9826n()) {
            int i = f18474a;
            if (i == 0) {
                AbstractC4752c.C4757e c4757e = this.f18480g;
                canvas.drawCircle(c4757e.f18488a, c4757e.f18489b, c4757e.f18490c, this.f18478e);
                if (m9824p()) {
                    AbstractC4752c.C4757e c4757e2 = this.f18480g;
                    canvas.drawCircle(c4757e2.f18488a, c4757e2.f18489b, c4757e2.f18490c, this.f18479f);
                }
            } else if (i == 1) {
                int save = canvas.save();
                canvas.clipPath(this.f18477d);
                this.f18475b.mo9812c(canvas);
                if (m9824p()) {
                    canvas.drawRect(0.0f, 0.0f, this.f18476c.getWidth(), this.f18476c.getHeight(), this.f18479f);
                }
                canvas.restoreToCount(save);
            } else if (i != 2) {
                throw new IllegalStateException("Unsupported strategy " + i);
            } else {
                this.f18475b.mo9812c(canvas);
            }
        } else {
            this.f18475b.mo9812c(canvas);
        }
        m9836d(canvas);
    }

    /* renamed from: e */
    public Drawable m9835e() {
        return this.f18481h;
    }

    /* renamed from: f */
    public int m9834f() {
        return this.f18479f.getColor();
    }

    /* renamed from: h */
    public AbstractC4752c.C4757e m9832h() {
        AbstractC4752c.C4757e c4757e = this.f18480g;
        if (c4757e == null) {
            return null;
        }
        AbstractC4752c.C4757e c4757e2 = new AbstractC4752c.C4757e(c4757e);
        if (c4757e2.m9818a()) {
            c4757e2.f18490c = m9833g(c4757e2);
        }
        return c4757e2;
    }

    /* renamed from: j */
    public boolean m9830j() {
        return this.f18475b.mo9811d() && !m9826n();
    }

    /* renamed from: k */
    public void m9829k(Drawable drawable) {
        this.f18481h = drawable;
        this.f18476c.invalidate();
    }

    /* renamed from: l */
    public void m9828l(int i) {
        this.f18479f.setColor(i);
        this.f18476c.invalidate();
    }

    /* renamed from: m */
    public void m9827m(AbstractC4752c.C4757e c4757e) {
        if (c4757e == null) {
            this.f18480g = null;
        } else {
            AbstractC4752c.C4757e c4757e2 = this.f18480g;
            if (c4757e2 == null) {
                this.f18480g = new AbstractC4752c.C4757e(c4757e);
            } else {
                c4757e2.m9816c(c4757e);
            }
            if (C2583a.m16655c(c4757e.f18490c, m9833g(c4757e), 1.0E-4f)) {
                this.f18480g.f18490c = Float.MAX_VALUE;
            }
        }
        m9831i();
    }
}
