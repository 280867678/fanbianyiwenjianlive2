package android.support.design.p017c;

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
import android.support.design.p017c.CircularRevealWidget;
import android.support.design.widget.MathUtils;
import android.view.View;

/* renamed from: android.support.design.c.c */
/* loaded from: classes.dex */
public class CircularRevealHelper {

    /* renamed from: a */
    public static final int f908a;

    /* renamed from: b */
    private final AbstractC0119a f909b;

    /* renamed from: c */
    private final View f910c;

    /* renamed from: d */
    private final Path f911d;

    /* renamed from: e */
    private final Paint f912e;

    /* renamed from: f */
    private final Paint f913f;

    /* renamed from: g */
    private CircularRevealWidget.C0124d f914g;

    /* renamed from: h */
    private Drawable f915h;

    /* renamed from: i */
    private boolean f916i;

    /* renamed from: j */
    private boolean f917j;

    /* compiled from: CircularRevealHelper.java */
    /* renamed from: android.support.design.c.c$a */
    /* loaded from: classes.dex */
    interface AbstractC0119a {
        /* renamed from: a */
        void mo25532a(Canvas canvas);

        /* renamed from: c */
        boolean mo25531c();
    }

    static {
        if (Build.VERSION.SDK_INT >= 21) {
            f908a = 2;
        } else if (Build.VERSION.SDK_INT >= 18) {
            f908a = 1;
        } else {
            f908a = 0;
        }
    }

    /* renamed from: a */
    public void m25548a() {
        if (f908a == 0) {
            this.f916i = true;
            this.f917j = false;
            this.f910c.buildDrawingCache();
            Bitmap drawingCache = this.f910c.getDrawingCache();
            if (!(drawingCache != null || this.f910c.getWidth() == 0 || this.f910c.getHeight() == 0)) {
                drawingCache = Bitmap.createBitmap(this.f910c.getWidth(), this.f910c.getHeight(), Bitmap.Config.ARGB_8888);
                this.f910c.draw(new Canvas(drawingCache));
            }
            if (drawingCache != null) {
                this.f912e.setShader(new BitmapShader(drawingCache, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP));
            }
            this.f916i = false;
            this.f917j = true;
        }
    }

    /* renamed from: b */
    public void m25543b() {
        if (f908a == 0) {
            this.f917j = false;
            this.f910c.destroyDrawingCache();
            this.f912e.setShader(null);
            this.f910c.invalidate();
        }
    }

    /* renamed from: a */
    public void m25544a(CircularRevealWidget.C0124d dVar) {
        if (dVar == null) {
            this.f914g = null;
        } else {
            CircularRevealWidget.C0124d dVar2 = this.f914g;
            if (dVar2 == null) {
                this.f914g = new CircularRevealWidget.C0124d(dVar);
            } else {
                dVar2.m25521a(dVar);
            }
            if (MathUtils.m24981b(dVar.f924c, m25541b(dVar), 1.0E-4f)) {
                this.f914g.f924c = Float.MAX_VALUE;
            }
        }
        m25536g();
    }

    /* renamed from: c */
    public CircularRevealWidget.C0124d m25540c() {
        CircularRevealWidget.C0124d dVar = this.f914g;
        if (dVar == null) {
            return null;
        }
        CircularRevealWidget.C0124d dVar2 = new CircularRevealWidget.C0124d(dVar);
        if (dVar2.m25523a()) {
            dVar2.f924c = m25541b(dVar2);
        }
        return dVar2;
    }

    /* renamed from: a */
    public void m25547a(int i) {
        this.f913f.setColor(i);
        this.f910c.invalidate();
    }

    /* renamed from: d */
    public int m25539d() {
        return this.f913f.getColor();
    }

    /* renamed from: e */
    public Drawable m25538e() {
        return this.f915h;
    }

    /* renamed from: a */
    public void m25545a(Drawable drawable) {
        this.f915h = drawable;
        this.f910c.invalidate();
    }

    /* renamed from: g */
    private void m25536g() {
        if (f908a == 1) {
            this.f911d.rewind();
            CircularRevealWidget.C0124d dVar = this.f914g;
            if (dVar != null) {
                this.f911d.addCircle(dVar.f922a, this.f914g.f923b, this.f914g.f924c, Path.Direction.CW);
            }
        }
        this.f910c.invalidate();
    }

    /* renamed from: b */
    private float m25541b(CircularRevealWidget.C0124d dVar) {
        return MathUtils.m24982a(dVar.f922a, dVar.f923b, 0.0f, 0.0f, this.f910c.getWidth(), this.f910c.getHeight());
    }

    /* renamed from: a */
    public void m25546a(Canvas canvas) {
        if (m25535h()) {
            switch (f908a) {
                case 0:
                    canvas.drawCircle(this.f914g.f922a, this.f914g.f923b, this.f914g.f924c, this.f912e);
                    if (m25534i()) {
                        canvas.drawCircle(this.f914g.f922a, this.f914g.f923b, this.f914g.f924c, this.f913f);
                        break;
                    }
                    break;
                case 1:
                    int save = canvas.save();
                    canvas.clipPath(this.f911d);
                    this.f909b.mo25532a(canvas);
                    if (m25534i()) {
                        canvas.drawRect(0.0f, 0.0f, this.f910c.getWidth(), this.f910c.getHeight(), this.f913f);
                    }
                    canvas.restoreToCount(save);
                    break;
                case 2:
                    this.f909b.mo25532a(canvas);
                    if (m25534i()) {
                        canvas.drawRect(0.0f, 0.0f, this.f910c.getWidth(), this.f910c.getHeight(), this.f913f);
                        break;
                    }
                    break;
                default:
                    throw new IllegalStateException("Unsupported strategy " + f908a);
            }
        } else {
            this.f909b.mo25532a(canvas);
            if (m25534i()) {
                canvas.drawRect(0.0f, 0.0f, this.f910c.getWidth(), this.f910c.getHeight(), this.f913f);
            }
        }
        m25542b(canvas);
    }

    /* renamed from: b */
    private void m25542b(Canvas canvas) {
        if (m25533j()) {
            Rect bounds = this.f915h.getBounds();
            float width = this.f914g.f922a - (bounds.width() / 2.0f);
            float height = this.f914g.f923b - (bounds.height() / 2.0f);
            canvas.translate(width, height);
            this.f915h.draw(canvas);
            canvas.translate(-width, -height);
        }
    }

    /* renamed from: f */
    public boolean m25537f() {
        return this.f909b.mo25531c() && !m25535h();
    }

    /* renamed from: h */
    private boolean m25535h() {
        CircularRevealWidget.C0124d dVar = this.f914g;
        boolean z = dVar == null || dVar.m25523a();
        return f908a == 0 ? !z && this.f917j : !z;
    }

    /* renamed from: i */
    private boolean m25534i() {
        return !this.f916i && Color.alpha(this.f913f.getColor()) != 0;
    }

    /* renamed from: j */
    private boolean m25533j() {
        return (this.f916i || this.f915h == null || this.f914g == null) ? false : true;
    }
}
