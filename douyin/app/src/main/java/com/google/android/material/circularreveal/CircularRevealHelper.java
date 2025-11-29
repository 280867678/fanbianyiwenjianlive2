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
import androidx.core.view.ViewCompat;
import com.google.android.material.circularreveal.b;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public class CircularRevealHelper {
    private static final boolean k = false;
    public static final int l = 0;
    public static final int m = 1;
    public static final int n = 2;
    public static final int o;

    /* renamed from: a  reason: collision with root package name */
    private final a f6833a;

    /* renamed from: b  reason: collision with root package name */
    private final View f6834b;

    /* renamed from: c  reason: collision with root package name */
    private final Path f6835c = new Path();

    /* renamed from: d  reason: collision with root package name */
    private final Paint f6836d = new Paint(7);
    private final Paint e = new Paint(1);
    @Nullable
    private b.e f;
    @Nullable
    private Drawable g;
    private Paint h;
    private boolean i;
    private boolean j;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Strategy {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface a {
        void a(Canvas canvas);

        boolean c();
    }

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 21) {
            o = 2;
        } else if (i >= 18) {
            o = 1;
        } else {
            o = 0;
        }
    }

    public CircularRevealHelper(a aVar) {
        this.f6833a = aVar;
        this.f6834b = (View) aVar;
        this.f6834b.setWillNotDraw(false);
        this.e.setColor(0);
    }

    private void g() {
        if (o == 1) {
            this.f6835c.rewind();
            b.e eVar = this.f;
            if (eVar != null) {
                this.f6835c.addCircle(eVar.f6842a, eVar.f6843b, eVar.f6844c, Path.Direction.CW);
            }
        }
        this.f6834b.invalidate();
    }

    private boolean h() {
        b.e eVar = this.f;
        boolean z = eVar == null || eVar.a();
        return o == 0 ? !z && this.j : !z;
    }

    private boolean i() {
        return (this.i || this.g == null || this.f == null) ? false : true;
    }

    private boolean j() {
        return !this.i && Color.alpha(this.e.getColor()) != 0;
    }

    public void a() {
        if (o == 0) {
            this.i = true;
            this.j = false;
            this.f6834b.buildDrawingCache();
            Bitmap drawingCache = this.f6834b.getDrawingCache();
            if (!(drawingCache != null || this.f6834b.getWidth() == 0 || this.f6834b.getHeight() == 0)) {
                drawingCache = Bitmap.createBitmap(this.f6834b.getWidth(), this.f6834b.getHeight(), Bitmap.Config.ARGB_8888);
                this.f6834b.draw(new Canvas(drawingCache));
            }
            if (drawingCache != null) {
                Paint paint = this.f6836d;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint.setShader(new BitmapShader(drawingCache, tileMode, tileMode));
            }
            this.i = false;
            this.j = true;
        }
    }

    public void b() {
        if (o == 0) {
            this.j = false;
            this.f6834b.destroyDrawingCache();
            this.f6836d.setShader(null);
            this.f6834b.invalidate();
        }
    }

    @Nullable
    public Drawable c() {
        return this.g;
    }

    @ColorInt
    public int d() {
        return this.e.getColor();
    }

    @Nullable
    public b.e e() {
        b.e eVar = this.f;
        if (eVar == null) {
            return null;
        }
        b.e eVar2 = new b.e(eVar);
        if (eVar2.a()) {
            eVar2.f6844c = b(eVar2);
        }
        return eVar2;
    }

    public boolean f() {
        return this.f6833a.c() && !h();
    }

    private void c(Canvas canvas) {
        if (i()) {
            Rect bounds = this.g.getBounds();
            float width = this.f.f6842a - (bounds.width() / 2.0f);
            float height = this.f.f6843b - (bounds.height() / 2.0f);
            canvas.translate(width, height);
            this.g.draw(canvas);
            canvas.translate(-width, -height);
        }
    }

    private float b(b.e eVar) {
        return com.google.android.material.e.a.a(eVar.f6842a, eVar.f6843b, 0.0f, 0.0f, this.f6834b.getWidth(), this.f6834b.getHeight());
    }

    private void b(Canvas canvas) {
        this.f6833a.a(canvas);
        if (j()) {
            b.e eVar = this.f;
            canvas.drawCircle(eVar.f6842a, eVar.f6843b, eVar.f6844c, this.e);
        }
        if (h()) {
            a(canvas, ViewCompat.t, 10.0f);
            a(canvas, androidx.core.d.b.a.f878c, 5.0f);
        }
        c(canvas);
    }

    public void a(@Nullable b.e eVar) {
        if (eVar == null) {
            this.f = null;
        } else {
            b.e eVar2 = this.f;
            if (eVar2 == null) {
                this.f = new b.e(eVar);
            } else {
                eVar2.a(eVar);
            }
            if (com.google.android.material.e.a.a(eVar.f6844c, b(eVar), 1.0E-4f)) {
                this.f.f6844c = Float.MAX_VALUE;
            }
        }
        g();
    }

    public void a(@ColorInt int i) {
        this.e.setColor(i);
        this.f6834b.invalidate();
    }

    public void a(@Nullable Drawable drawable) {
        this.g = drawable;
        this.f6834b.invalidate();
    }

    public void a(Canvas canvas) {
        if (h()) {
            int i = o;
            if (i == 0) {
                b.e eVar = this.f;
                canvas.drawCircle(eVar.f6842a, eVar.f6843b, eVar.f6844c, this.f6836d);
                if (j()) {
                    b.e eVar2 = this.f;
                    canvas.drawCircle(eVar2.f6842a, eVar2.f6843b, eVar2.f6844c, this.e);
                }
            } else if (i == 1) {
                int save = canvas.save();
                canvas.clipPath(this.f6835c);
                this.f6833a.a(canvas);
                if (j()) {
                    canvas.drawRect(0.0f, 0.0f, this.f6834b.getWidth(), this.f6834b.getHeight(), this.e);
                }
                canvas.restoreToCount(save);
            } else if (i == 2) {
                this.f6833a.a(canvas);
                if (j()) {
                    canvas.drawRect(0.0f, 0.0f, this.f6834b.getWidth(), this.f6834b.getHeight(), this.e);
                }
            } else {
                throw new IllegalStateException("Unsupported strategy " + o);
            }
        } else {
            this.f6833a.a(canvas);
            if (j()) {
                canvas.drawRect(0.0f, 0.0f, this.f6834b.getWidth(), this.f6834b.getHeight(), this.e);
            }
        }
        c(canvas);
    }

    private void a(Canvas canvas, int i, float f) {
        this.h.setColor(i);
        this.h.setStrokeWidth(f);
        b.e eVar = this.f;
        canvas.drawCircle(eVar.f6842a, eVar.f6843b, eVar.f6844c - (f / 2.0f), this.h);
    }
}
