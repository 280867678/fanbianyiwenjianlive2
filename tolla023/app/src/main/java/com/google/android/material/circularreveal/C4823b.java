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
import com.google.android.material.circularreveal.AbstractC4825c;
import p063c.p120j.p121a.p168b.p178u.C2607a;

/* renamed from: com.google.android.material.circularreveal.b */
/* loaded from: classes.dex */
public class C4823b {

    /* renamed from: a */
    public static final int f18647a;

    /* renamed from: b */
    private final AbstractC4824a f18648b;

    /* renamed from: c */
    private final View f18649c;

    /* renamed from: d */
    private final Path f18650d = new Path();

    /* renamed from: e */
    private final Paint f18651e = new Paint(7);

    /* renamed from: f */
    private final Paint f18652f;

    /* renamed from: g */
    private AbstractC4825c.C4830e f18653g;

    /* renamed from: h */
    private Drawable f18654h;

    /* renamed from: i */
    private boolean f18655i;

    /* renamed from: j */
    private boolean f18656j;

    /* renamed from: com.google.android.material.circularreveal.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC4824a {
        /* renamed from: c */
        void mo10722c(Canvas canvas);

        /* renamed from: d */
        boolean mo10721d();
    }

    static {
        int i = Build.VERSION.SDK_INT;
        f18647a = i >= 21 ? 2 : i >= 18 ? 1 : 0;
    }

    public C4823b(AbstractC4824a abstractC4824a) {
        this.f18648b = abstractC4824a;
        View view = (View) abstractC4824a;
        this.f18649c = view;
        view.setWillNotDraw(false);
        Paint paint = new Paint(1);
        this.f18652f = paint;
        paint.setColor(0);
    }

    /* renamed from: d */
    private void m10746d(Canvas canvas) {
        if (m10735o()) {
            Rect bounds = this.f18654h.getBounds();
            float width = this.f18653g.f18661a - (bounds.width() / 2.0f);
            float height = this.f18653g.f18662b - (bounds.height() / 2.0f);
            canvas.translate(width, height);
            this.f18654h.draw(canvas);
            canvas.translate(-width, -height);
        }
    }

    /* renamed from: g */
    private float m10743g(AbstractC4825c.C4830e c4830e) {
        return C2607a.m17663b(c4830e.f18661a, c4830e.f18662b, 0.0f, 0.0f, this.f18649c.getWidth(), this.f18649c.getHeight());
    }

    /* renamed from: i */
    private void m10741i() {
        if (f18647a == 1) {
            this.f18650d.rewind();
            AbstractC4825c.C4830e c4830e = this.f18653g;
            if (c4830e != null) {
                this.f18650d.addCircle(c4830e.f18661a, c4830e.f18662b, c4830e.f18663c, Path.Direction.CW);
            }
        }
        this.f18649c.invalidate();
    }

    /* renamed from: n */
    private boolean m10736n() {
        AbstractC4825c.C4830e c4830e = this.f18653g;
        boolean z = c4830e == null || c4830e.m10728a();
        return f18647a == 0 ? !z && this.f18656j : !z;
    }

    /* renamed from: o */
    private boolean m10735o() {
        return (this.f18655i || this.f18654h == null || this.f18653g == null) ? false : true;
    }

    /* renamed from: p */
    private boolean m10734p() {
        return !this.f18655i && Color.alpha(this.f18652f.getColor()) != 0;
    }

    /* renamed from: a */
    public void m10749a() {
        if (f18647a == 0) {
            this.f18655i = true;
            this.f18656j = false;
            this.f18649c.buildDrawingCache();
            Bitmap drawingCache = this.f18649c.getDrawingCache();
            if (drawingCache == null && this.f18649c.getWidth() != 0 && this.f18649c.getHeight() != 0) {
                drawingCache = Bitmap.createBitmap(this.f18649c.getWidth(), this.f18649c.getHeight(), Bitmap.Config.ARGB_8888);
                this.f18649c.draw(new Canvas(drawingCache));
            }
            if (drawingCache != null) {
                Paint paint = this.f18651e;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint.setShader(new BitmapShader(drawingCache, tileMode, tileMode));
            }
            this.f18655i = false;
            this.f18656j = true;
        }
    }

    /* renamed from: b */
    public void m10748b() {
        if (f18647a == 0) {
            this.f18656j = false;
            this.f18649c.destroyDrawingCache();
            this.f18651e.setShader(null);
            this.f18649c.invalidate();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0019, code lost:
        if (m10734p() != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x008d, code lost:
        r9.drawRect(0.0f, 0.0f, r8.f18649c.getWidth(), r8.f18649c.getHeight(), r8.f18652f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x008b, code lost:
        if (m10734p() != false) goto L14;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m10747c(Canvas canvas) {
        if (m10736n()) {
            int i = f18647a;
            if (i == 0) {
                AbstractC4825c.C4830e c4830e = this.f18653g;
                canvas.drawCircle(c4830e.f18661a, c4830e.f18662b, c4830e.f18663c, this.f18651e);
                if (m10734p()) {
                    AbstractC4825c.C4830e c4830e2 = this.f18653g;
                    canvas.drawCircle(c4830e2.f18661a, c4830e2.f18662b, c4830e2.f18663c, this.f18652f);
                }
            } else if (i == 1) {
                int save = canvas.save();
                canvas.clipPath(this.f18650d);
                this.f18648b.mo10722c(canvas);
                if (m10734p()) {
                    canvas.drawRect(0.0f, 0.0f, this.f18649c.getWidth(), this.f18649c.getHeight(), this.f18652f);
                }
                canvas.restoreToCount(save);
            } else if (i != 2) {
                throw new IllegalStateException("Unsupported strategy " + i);
            } else {
                this.f18648b.mo10722c(canvas);
            }
        } else {
            this.f18648b.mo10722c(canvas);
        }
        m10746d(canvas);
    }

    /* renamed from: e */
    public Drawable m10745e() {
        return this.f18654h;
    }

    /* renamed from: f */
    public int m10744f() {
        return this.f18652f.getColor();
    }

    /* renamed from: h */
    public AbstractC4825c.C4830e m10742h() {
        AbstractC4825c.C4830e c4830e = this.f18653g;
        if (c4830e == null) {
            return null;
        }
        AbstractC4825c.C4830e c4830e2 = new AbstractC4825c.C4830e(c4830e);
        if (c4830e2.m10728a()) {
            c4830e2.f18663c = m10743g(c4830e2);
        }
        return c4830e2;
    }

    /* renamed from: j */
    public boolean m10740j() {
        return this.f18648b.mo10721d() && !m10736n();
    }

    /* renamed from: k */
    public void m10739k(Drawable drawable) {
        this.f18654h = drawable;
        this.f18649c.invalidate();
    }

    /* renamed from: l */
    public void m10738l(int i) {
        this.f18652f.setColor(i);
        this.f18649c.invalidate();
    }

    /* renamed from: m */
    public void m10737m(AbstractC4825c.C4830e c4830e) {
        if (c4830e == null) {
            this.f18653g = null;
        } else {
            AbstractC4825c.C4830e c4830e2 = this.f18653g;
            if (c4830e2 == null) {
                this.f18653g = new AbstractC4825c.C4830e(c4830e);
            } else {
                c4830e2.m10726c(c4830e);
            }
            if (C2607a.m17662c(c4830e.f18663c, m10743g(c4830e), 1.0E-4f)) {
                this.f18653g.f18663c = Float.MAX_VALUE;
            }
        }
        m10741i();
    }
}
