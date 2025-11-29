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
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import androidx.core.p026d.p027a.SupportMenu;
import androidx.core.view.ViewCompat;
import com.google.android.material.circularreveal.CircularRevealWidget;
import com.google.android.material.p226e.C4269a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public class CircularRevealHelper {

    /* renamed from: a */
    public static final int f24146a = 0;

    /* renamed from: b */
    public static final int f24147b = 1;

    /* renamed from: c */
    public static final int f24148c = 2;

    /* renamed from: d */
    public static final int f24149d;

    /* renamed from: e */
    private static final boolean f24150e = false;

    /* renamed from: f */
    private final AbstractC4262a f24151f;

    /* renamed from: g */
    private final View f24152g;

    /* renamed from: h */
    private final Path f24153h = new Path();

    /* renamed from: i */
    private final Paint f24154i = new Paint(7);

    /* renamed from: j */
    private final Paint f24155j = new Paint(1);
    @Nullable

    /* renamed from: k */
    private CircularRevealWidget.C4268d f24156k;
    @Nullable

    /* renamed from: l */
    private Drawable f24157l;

    /* renamed from: m */
    private Paint f24158m;

    /* renamed from: n */
    private boolean f24159n;

    /* renamed from: o */
    private boolean f24160o;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Strategy {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.circularreveal.CircularRevealHelper$a */
    /* loaded from: classes.dex */
    public interface AbstractC4262a {
        /* renamed from: a */
        void mo17572a(Canvas canvas);

        /* renamed from: c */
        boolean mo17571c();
    }

    static {
        if (Build.VERSION.SDK_INT >= 21) {
            f24149d = 2;
        } else if (Build.VERSION.SDK_INT >= 18) {
            f24149d = 1;
        } else {
            f24149d = 0;
        }
    }

    public CircularRevealHelper(AbstractC4262a aVar) {
        this.f24151f = aVar;
        this.f24152g = (View) aVar;
        this.f24152g.setWillNotDraw(false);
        this.f24155j.setColor(0);
    }

    /* renamed from: a */
    public void m17603a() {
        if (f24149d == 0) {
            this.f24159n = true;
            this.f24160o = false;
            this.f24152g.buildDrawingCache();
            Bitmap drawingCache = this.f24152g.getDrawingCache();
            if (!(drawingCache != null || this.f24152g.getWidth() == 0 || this.f24152g.getHeight() == 0)) {
                drawingCache = Bitmap.createBitmap(this.f24152g.getWidth(), this.f24152g.getHeight(), Bitmap.Config.ARGB_8888);
                this.f24152g.draw(new Canvas(drawingCache));
            }
            if (drawingCache != null) {
                this.f24154i.setShader(new BitmapShader(drawingCache, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP));
            }
            this.f24159n = false;
            this.f24160o = true;
        }
    }

    /* renamed from: b */
    public void m17597b() {
        if (f24149d == 0) {
            this.f24160o = false;
            this.f24152g.destroyDrawingCache();
            this.f24154i.setShader(null);
            this.f24152g.invalidate();
        }
    }

    /* renamed from: a */
    public void m17598a(@Nullable CircularRevealWidget.C4268d dVar) {
        if (dVar == null) {
            this.f24156k = null;
        } else {
            CircularRevealWidget.C4268d dVar2 = this.f24156k;
            if (dVar2 == null) {
                this.f24156k = new CircularRevealWidget.C4268d(dVar);
            } else {
                dVar2.m17575a(dVar);
            }
            if (C4269a.m17560b(dVar.f24171d, m17595b(dVar), 1.0E-4f)) {
                this.f24156k.f24171d = Float.MAX_VALUE;
            }
        }
        m17589g();
    }

    @Nullable
    /* renamed from: c */
    public CircularRevealWidget.C4268d m17594c() {
        CircularRevealWidget.C4268d dVar = this.f24156k;
        if (dVar == null) {
            return null;
        }
        CircularRevealWidget.C4268d dVar2 = new CircularRevealWidget.C4268d(dVar);
        if (dVar2.m17577a()) {
            dVar2.f24171d = m17595b(dVar2);
        }
        return dVar2;
    }

    /* renamed from: a */
    public void m17602a(@ColorInt int i) {
        this.f24155j.setColor(i);
        this.f24152g.invalidate();
    }

    @ColorInt
    /* renamed from: d */
    public int m17592d() {
        return this.f24155j.getColor();
    }

    @Nullable
    /* renamed from: e */
    public Drawable m17591e() {
        return this.f24157l;
    }

    /* renamed from: a */
    public void m17599a(@Nullable Drawable drawable) {
        this.f24157l = drawable;
        this.f24152g.invalidate();
    }

    /* renamed from: g */
    private void m17589g() {
        if (f24149d == 1) {
            this.f24153h.rewind();
            CircularRevealWidget.C4268d dVar = this.f24156k;
            if (dVar != null) {
                this.f24153h.addCircle(dVar.f24169b, this.f24156k.f24170c, this.f24156k.f24171d, Path.Direction.CW);
            }
        }
        this.f24152g.invalidate();
    }

    /* renamed from: b */
    private float m17595b(CircularRevealWidget.C4268d dVar) {
        return C4269a.m17561a(dVar.f24169b, dVar.f24170c, 0.0f, 0.0f, this.f24152g.getWidth(), this.f24152g.getHeight());
    }

    /* renamed from: a */
    public void m17601a(Canvas canvas) {
        if (m17588h()) {
            switch (f24149d) {
                case 0:
                    canvas.drawCircle(this.f24156k.f24169b, this.f24156k.f24170c, this.f24156k.f24171d, this.f24154i);
                    if (m17587i()) {
                        canvas.drawCircle(this.f24156k.f24169b, this.f24156k.f24170c, this.f24156k.f24171d, this.f24155j);
                        break;
                    }
                    break;
                case 1:
                    int save = canvas.save();
                    canvas.clipPath(this.f24153h);
                    this.f24151f.mo17572a(canvas);
                    if (m17587i()) {
                        canvas.drawRect(0.0f, 0.0f, this.f24152g.getWidth(), this.f24152g.getHeight(), this.f24155j);
                    }
                    canvas.restoreToCount(save);
                    break;
                case 2:
                    this.f24151f.mo17572a(canvas);
                    if (m17587i()) {
                        canvas.drawRect(0.0f, 0.0f, this.f24152g.getWidth(), this.f24152g.getHeight(), this.f24155j);
                        break;
                    }
                    break;
                default:
                    throw new IllegalStateException("Unsupported strategy " + f24149d);
            }
        } else {
            this.f24151f.mo17572a(canvas);
            if (m17587i()) {
                canvas.drawRect(0.0f, 0.0f, this.f24152g.getWidth(), this.f24152g.getHeight(), this.f24155j);
            }
        }
        m17596b(canvas);
    }

    /* renamed from: b */
    private void m17596b(Canvas canvas) {
        if (m17586j()) {
            Rect bounds = this.f24157l.getBounds();
            float width = this.f24156k.f24169b - (bounds.width() / 2.0f);
            float height = this.f24156k.f24170c - (bounds.height() / 2.0f);
            canvas.translate(width, height);
            this.f24157l.draw(canvas);
            canvas.translate(-width, -height);
        }
    }

    /* renamed from: f */
    public boolean m17590f() {
        return this.f24151f.mo17571c() && !m17588h();
    }

    /* renamed from: h */
    private boolean m17588h() {
        CircularRevealWidget.C4268d dVar = this.f24156k;
        boolean z = dVar == null || dVar.m17577a();
        return f24149d == 0 ? !z && this.f24160o : !z;
    }

    /* renamed from: i */
    private boolean m17587i() {
        return !this.f24159n && Color.alpha(this.f24155j.getColor()) != 0;
    }

    /* renamed from: j */
    private boolean m17586j() {
        return (this.f24159n || this.f24157l == null || this.f24156k == null) ? false : true;
    }

    /* renamed from: c */
    private void m17593c(Canvas canvas) {
        this.f24151f.mo17572a(canvas);
        if (m17587i()) {
            canvas.drawCircle(this.f24156k.f24169b, this.f24156k.f24170c, this.f24156k.f24171d, this.f24155j);
        }
        if (m17588h()) {
            m17600a(canvas, ViewCompat.f5179s, 10.0f);
            m17600a(canvas, SupportMenu.f4723f, 5.0f);
        }
        m17596b(canvas);
    }

    /* renamed from: a */
    private void m17600a(Canvas canvas, int i, float f) {
        this.f24158m.setColor(i);
        this.f24158m.setStrokeWidth(f);
        canvas.drawCircle(this.f24156k.f24169b, this.f24156k.f24170c, this.f24156k.f24171d - (f / 2.0f), this.f24158m);
    }
}
