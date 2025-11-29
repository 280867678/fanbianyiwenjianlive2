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
import com.google.android.material.circularreveal.AbstractC4730c;
import p063c.p118i.p119a.p166b.p176u.C2565a;

/* renamed from: com.google.android.material.circularreveal.b */
/* loaded from: classes.dex */
public class C4728b {

    /* renamed from: a */
    public static final int f18461a;

    /* renamed from: b */
    private final AbstractC4729a f18462b;

    /* renamed from: c */
    private final View f18463c;

    /* renamed from: d */
    private final Path f18464d = new Path();

    /* renamed from: e */
    private final Paint f18465e = new Paint(7);

    /* renamed from: f */
    private final Paint f18466f;

    /* renamed from: g */
    private AbstractC4730c.C4735e f18467g;

    /* renamed from: h */
    private Drawable f18468h;

    /* renamed from: i */
    private boolean f18469i;

    /* renamed from: j */
    private boolean f18470j;

    /* renamed from: com.google.android.material.circularreveal.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC4729a {
        /* renamed from: c */
        void mo16994c(Canvas canvas);

        /* renamed from: d */
        boolean mo16995d();
    }

    static {
        int i = Build.VERSION.SDK_INT;
        f18461a = i >= 21 ? 2 : i >= 18 ? 1 : 0;
    }

    public C4728b(AbstractC4729a abstractC4729a) {
        this.f18462b = abstractC4729a;
        View view = (View) abstractC4729a;
        this.f18463c = view;
        view.setWillNotDraw(false);
        Paint paint = new Paint(1);
        this.f18466f = paint;
        paint.setColor(0);
    }

    /* renamed from: d */
    private void m21106d(Canvas canvas) {
        if (m21110o()) {
            Rect bounds = this.f18468h.getBounds();
            float width = this.f18467g.f18475a - (bounds.width() / 2.0f);
            float height = this.f18467g.f18476b - (bounds.height() / 2.0f);
            canvas.translate(width, height);
            this.f18468h.draw(canvas);
            canvas.translate(-width, -height);
        }
    }

    /* renamed from: g */
    private float m21107g(AbstractC4730c.C4735e c4735e) {
        return C2565a.m12760b(c4735e.f18475a, c4735e.f18476b, 0.0f, 0.0f, this.f18463c.getWidth(), this.f18463c.getHeight());
    }

    /* renamed from: i */
    private void m21108i() {
        if (f18461a == 1) {
            this.f18464d.rewind();
            AbstractC4730c.C4735e c4735e = this.f18467g;
            if (c4735e != null) {
                this.f18464d.addCircle(c4735e.f18475a, c4735e.f18476b, c4735e.f18477c, Path.Direction.CW);
            }
        }
        this.f18463c.invalidate();
    }

    /* renamed from: n */
    private boolean m21109n() {
        AbstractC4730c.C4735e c4735e = this.f18467g;
        boolean z = c4735e == null || c4735e.mo17035a();
        return f18461a == 0 ? !z && this.f18470j : !z;
    }

    /* renamed from: o */
    private boolean m21110o() {
        return (this.f18469i || this.f18468h == null || this.f18467g == null) ? false : true;
    }

    /* renamed from: p */
    private boolean m21111p() {
        return !this.f18469i && Color.alpha(this.f18466f.getColor()) != 0;
    }

    /* renamed from: a */
    public void mo17015a() {
        if (f18461a == 0) {
            this.f18469i = true;
            this.f18470j = false;
            this.f18463c.buildDrawingCache();
            Bitmap drawingCache = this.f18463c.getDrawingCache();
            if (drawingCache == null && this.f18463c.getWidth() != 0 && this.f18463c.getHeight() != 0) {
                drawingCache = Bitmap.createBitmap(this.f18463c.getWidth(), this.f18463c.getHeight(), Bitmap.Config.ARGB_8888);
                this.f18463c.draw(new Canvas(drawingCache));
            }
            if (drawingCache != null) {
                Paint paint = this.f18465e;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint.setShader(new BitmapShader(drawingCache, tileMode, tileMode));
            }
            this.f18469i = false;
            this.f18470j = true;
        }
    }

    /* renamed from: b */
    public void mo17016b() {
        if (f18461a == 0) {
            this.f18470j = false;
            this.f18463c.destroyDrawingCache();
            this.f18465e.setShader(null);
            this.f18463c.invalidate();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0019, code lost:
        if (m21111p() != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x008d, code lost:
        r9.drawRect(0.0f, 0.0f, r8.f18463c.getWidth(), r8.f18463c.getHeight(), r8.f18466f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x008b, code lost:
        if (m21111p() != false) goto L14;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo17017c(Canvas canvas) {
        if (m21109n()) {
            int i = f18461a;
            if (i == 0) {
                AbstractC4730c.C4735e c4735e = this.f18467g;
                canvas.drawCircle(c4735e.f18475a, c4735e.f18476b, c4735e.f18477c, this.f18465e);
                if (m21111p()) {
                    AbstractC4730c.C4735e c4735e2 = this.f18467g;
                    canvas.drawCircle(c4735e2.f18475a, c4735e2.f18476b, c4735e2.f18477c, this.f18466f);
                }
            } else if (i == 1) {
                int save = canvas.save();
                canvas.clipPath(this.f18464d);
                this.f18462b.mo16994c(canvas);
                if (m21111p()) {
                    canvas.drawRect(0.0f, 0.0f, this.f18463c.getWidth(), this.f18463c.getHeight(), this.f18466f);
                }
                canvas.restoreToCount(save);
            } else if (i != 2) {
                throw new IllegalStateException("Unsupported strategy " + i);
            } else {
                this.f18462b.mo16994c(canvas);
            }
        } else {
            this.f18462b.mo16994c(canvas);
        }
        m21106d(canvas);
    }

    /* renamed from: e */
    public Drawable mo17018e() {
        return this.f18468h;
    }

    /* renamed from: f */
    public int mo17019f() {
        return this.f18466f.getColor();
    }

    /* renamed from: h */
    public AbstractC4730c.C4735e mo17020h() {
        AbstractC4730c.C4735e c4735e = this.f18467g;
        if (c4735e == null) {
            return null;
        }
        AbstractC4730c.C4735e c4735e2 = new AbstractC4730c.C4735e(c4735e);
        if (c4735e2.mo17035a()) {
            c4735e2.f18477c = m21107g(c4735e2);
        }
        return c4735e2;
    }

    /* renamed from: j */
    public boolean mo17021j() {
        return this.f18462b.mo16995d() && !m21109n();
    }

    /* renamed from: k */
    public void mo17022k(Drawable drawable) {
        this.f18468h = drawable;
        this.f18463c.invalidate();
    }

    /* renamed from: l */
    public void mo17023l(int i) {
        this.f18466f.setColor(i);
        this.f18463c.invalidate();
    }

    /* renamed from: m */
    public void mo17024m(AbstractC4730c.C4735e c4735e) {
        if (c4735e == null) {
            this.f18467g = null;
        } else {
            AbstractC4730c.C4735e c4735e2 = this.f18467g;
            if (c4735e2 == null) {
                this.f18467g = new AbstractC4730c.C4735e(c4735e);
            } else {
                c4735e2.mo17037c(c4735e);
            }
            if (C2565a.m12761c(c4735e.f18477c, m21107g(c4735e), 1.0E-4f)) {
                this.f18467g.f18477c = Float.MAX_VALUE;
            }
        }
        m21108i();
    }
}
