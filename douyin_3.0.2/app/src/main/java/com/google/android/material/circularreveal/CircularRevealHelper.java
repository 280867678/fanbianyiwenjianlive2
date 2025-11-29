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
import androidx.core.p023d.p024a.SupportMenu;
import androidx.core.view.ViewCompat;
import com.google.android.material.circularreveal.CircularRevealWidget;
import com.google.android.material.p206e.C3906a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public class CircularRevealHelper {

    /* renamed from: a */
    public static final int f22120a = 0;

    /* renamed from: b */
    public static final int f22121b = 1;

    /* renamed from: c */
    public static final int f22122c = 2;

    /* renamed from: d */
    public static final int f22123d;

    /* renamed from: e */
    private static final boolean f22124e = false;

    /* renamed from: f */
    private final AbstractC3899a f22125f;

    /* renamed from: g */
    private final View f22126g;

    /* renamed from: h */
    private final Path f22127h = new Path();

    /* renamed from: i */
    private final Paint f22128i = new Paint(7);

    /* renamed from: j */
    private final Paint f22129j = new Paint(1);
    @Nullable

    /* renamed from: k */
    private CircularRevealWidget.C3905d f22130k;
    @Nullable

    /* renamed from: l */
    private Drawable f22131l;

    /* renamed from: m */
    private Paint f22132m;

    /* renamed from: n */
    private boolean f22133n;

    /* renamed from: o */
    private boolean f22134o;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Strategy {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.circularreveal.CircularRevealHelper$a */
    /* loaded from: classes.dex */
    public interface AbstractC3899a {
        /* renamed from: a */
        void mo14987a(Canvas canvas);

        /* renamed from: c */
        boolean mo14986c();
    }

    static {
        if (Build.VERSION.SDK_INT >= 21) {
            f22123d = 2;
        } else if (Build.VERSION.SDK_INT >= 18) {
            f22123d = 1;
        } else {
            f22123d = 0;
        }
    }

    public CircularRevealHelper(AbstractC3899a aVar) {
        this.f22125f = aVar;
        this.f22126g = (View) aVar;
        this.f22126g.setWillNotDraw(false);
        this.f22129j.setColor(0);
    }

    /* renamed from: a */
    public void m15018a() {
        if (f22123d == 0) {
            this.f22133n = true;
            this.f22134o = false;
            this.f22126g.buildDrawingCache();
            Bitmap drawingCache = this.f22126g.getDrawingCache();
            if (!(drawingCache != null || this.f22126g.getWidth() == 0 || this.f22126g.getHeight() == 0)) {
                drawingCache = Bitmap.createBitmap(this.f22126g.getWidth(), this.f22126g.getHeight(), Bitmap.Config.ARGB_8888);
                this.f22126g.draw(new Canvas(drawingCache));
            }
            if (drawingCache != null) {
                this.f22128i.setShader(new BitmapShader(drawingCache, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP));
            }
            this.f22133n = false;
            this.f22134o = true;
        }
    }

    /* renamed from: b */
    public void m15012b() {
        if (f22123d == 0) {
            this.f22134o = false;
            this.f22126g.destroyDrawingCache();
            this.f22128i.setShader(null);
            this.f22126g.invalidate();
        }
    }

    /* renamed from: a */
    public void m15013a(@Nullable CircularRevealWidget.C3905d dVar) {
        if (dVar == null) {
            this.f22130k = null;
        } else {
            CircularRevealWidget.C3905d dVar2 = this.f22130k;
            if (dVar2 == null) {
                this.f22130k = new CircularRevealWidget.C3905d(dVar);
            } else {
                dVar2.m14990a(dVar);
            }
            if (C3906a.m14975b(dVar.f22145d, m15010b(dVar), 1.0E-4f)) {
                this.f22130k.f22145d = Float.MAX_VALUE;
            }
        }
        m15004g();
    }

    @Nullable
    /* renamed from: c */
    public CircularRevealWidget.C3905d m15009c() {
        CircularRevealWidget.C3905d dVar = this.f22130k;
        if (dVar == null) {
            return null;
        }
        CircularRevealWidget.C3905d dVar2 = new CircularRevealWidget.C3905d(dVar);
        if (dVar2.m14992a()) {
            dVar2.f22145d = m15010b(dVar2);
        }
        return dVar2;
    }

    /* renamed from: a */
    public void m15017a(@ColorInt int i) {
        this.f22129j.setColor(i);
        this.f22126g.invalidate();
    }

    @ColorInt
    /* renamed from: d */
    public int m15007d() {
        return this.f22129j.getColor();
    }

    @Nullable
    /* renamed from: e */
    public Drawable m15006e() {
        return this.f22131l;
    }

    /* renamed from: a */
    public void m15014a(@Nullable Drawable drawable) {
        this.f22131l = drawable;
        this.f22126g.invalidate();
    }

    /* renamed from: g */
    private void m15004g() {
        if (f22123d == 1) {
            this.f22127h.rewind();
            CircularRevealWidget.C3905d dVar = this.f22130k;
            if (dVar != null) {
                this.f22127h.addCircle(dVar.f22143b, this.f22130k.f22144c, this.f22130k.f22145d, Path.Direction.CW);
            }
        }
        this.f22126g.invalidate();
    }

    /* renamed from: b */
    private float m15010b(CircularRevealWidget.C3905d dVar) {
        return C3906a.m14976a(dVar.f22143b, dVar.f22144c, 0.0f, 0.0f, this.f22126g.getWidth(), this.f22126g.getHeight());
    }

    /* renamed from: a */
    public void m15016a(Canvas canvas) {
        if (m15003h()) {
            switch (f22123d) {
                case 0:
                    canvas.drawCircle(this.f22130k.f22143b, this.f22130k.f22144c, this.f22130k.f22145d, this.f22128i);
                    if (m15002i()) {
                        canvas.drawCircle(this.f22130k.f22143b, this.f22130k.f22144c, this.f22130k.f22145d, this.f22129j);
                        break;
                    }
                    break;
                case 1:
                    int save = canvas.save();
                    canvas.clipPath(this.f22127h);
                    this.f22125f.mo14987a(canvas);
                    if (m15002i()) {
                        canvas.drawRect(0.0f, 0.0f, this.f22126g.getWidth(), this.f22126g.getHeight(), this.f22129j);
                    }
                    canvas.restoreToCount(save);
                    break;
                case 2:
                    this.f22125f.mo14987a(canvas);
                    if (m15002i()) {
                        canvas.drawRect(0.0f, 0.0f, this.f22126g.getWidth(), this.f22126g.getHeight(), this.f22129j);
                        break;
                    }
                    break;
                default:
                    throw new IllegalStateException("Unsupported strategy " + f22123d);
            }
        } else {
            this.f22125f.mo14987a(canvas);
            if (m15002i()) {
                canvas.drawRect(0.0f, 0.0f, this.f22126g.getWidth(), this.f22126g.getHeight(), this.f22129j);
            }
        }
        m15011b(canvas);
    }

    /* renamed from: b */
    private void m15011b(Canvas canvas) {
        if (m15001j()) {
            Rect bounds = this.f22131l.getBounds();
            float width = this.f22130k.f22143b - (bounds.width() / 2.0f);
            float height = this.f22130k.f22144c - (bounds.height() / 2.0f);
            canvas.translate(width, height);
            this.f22131l.draw(canvas);
            canvas.translate(-width, -height);
        }
    }

    /* renamed from: f */
    public boolean m15005f() {
        return this.f22125f.mo14986c() && !m15003h();
    }

    /* renamed from: h */
    private boolean m15003h() {
        CircularRevealWidget.C3905d dVar = this.f22130k;
        boolean z = dVar == null || dVar.m14992a();
        return f22123d == 0 ? !z && this.f22134o : !z;
    }

    /* renamed from: i */
    private boolean m15002i() {
        return !this.f22133n && Color.alpha(this.f22129j.getColor()) != 0;
    }

    /* renamed from: j */
    private boolean m15001j() {
        return (this.f22133n || this.f22131l == null || this.f22130k == null) ? false : true;
    }

    /* renamed from: c */
    private void m15008c(Canvas canvas) {
        this.f22125f.mo14987a(canvas);
        if (m15002i()) {
            canvas.drawCircle(this.f22130k.f22143b, this.f22130k.f22144c, this.f22130k.f22145d, this.f22129j);
        }
        if (m15003h()) {
            m15015a(canvas, ViewCompat.f3799s, 10.0f);
            m15015a(canvas, SupportMenu.f3362f, 5.0f);
        }
        m15011b(canvas);
    }

    /* renamed from: a */
    private void m15015a(Canvas canvas, int i, float f) {
        this.f22132m.setColor(i);
        this.f22132m.setStrokeWidth(f);
        canvas.drawCircle(this.f22130k.f22143b, this.f22130k.f22144c, this.f22130k.f22145d - (f / 2.0f), this.f22132m);
    }
}
