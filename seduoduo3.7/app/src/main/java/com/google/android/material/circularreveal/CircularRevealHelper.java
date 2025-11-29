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
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.circularreveal.CircularRevealWidget;
import com.google.android.material.math.MathUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public class CircularRevealHelper {

    /* renamed from: a */
    public static final int f22627a;

    /* renamed from: b */
    public final Delegate f22628b;
    @NonNull

    /* renamed from: c */
    public final View f22629c;
    @NonNull

    /* renamed from: d */
    public final Path f22630d = new Path();
    @NonNull

    /* renamed from: e */
    public final Paint f22631e = new Paint(7);
    @NonNull

    /* renamed from: f */
    public final Paint f22632f = new Paint(1);
    @Nullable

    /* renamed from: g */
    public CircularRevealWidget.RevealInfo f22633g;
    @Nullable

    /* renamed from: h */
    public Drawable f22634h;

    /* renamed from: i */
    public boolean f22635i;

    /* renamed from: j */
    public boolean f22636j;

    /* loaded from: classes.dex */
    public interface Delegate {
        /* renamed from: a */
        void mo21064a(Canvas canvas);

        /* renamed from: c */
        boolean mo21062c();
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Strategy {
    }

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 21) {
            f22627a = 2;
        } else if (i >= 18) {
            f22627a = 1;
        } else {
            f22627a = 0;
        }
    }

    public CircularRevealHelper(Delegate delegate) {
        this.f22628b = delegate;
        this.f22629c = (View) delegate;
        this.f22629c.setWillNotDraw(false);
        this.f22632f.setColor(0);
    }

    /* renamed from: a */
    public void m21089a() {
        if (f22627a == 0) {
            this.f22635i = true;
            this.f22636j = false;
            this.f22629c.buildDrawingCache();
            Bitmap drawingCache = this.f22629c.getDrawingCache();
            if (!(drawingCache != null || this.f22629c.getWidth() == 0 || this.f22629c.getHeight() == 0)) {
                drawingCache = Bitmap.createBitmap(this.f22629c.getWidth(), this.f22629c.getHeight(), Bitmap.Config.ARGB_8888);
                this.f22629c.draw(new Canvas(drawingCache));
            }
            if (drawingCache != null) {
                Paint paint = this.f22631e;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint.setShader(new BitmapShader(drawingCache, tileMode, tileMode));
            }
            this.f22635i = false;
            this.f22636j = true;
        }
    }

    /* renamed from: b */
    public void m21084b() {
        if (f22627a == 0) {
            this.f22636j = false;
            this.f22629c.destroyDrawingCache();
            this.f22631e.setShader(null);
            this.f22629c.invalidate();
        }
    }

    @Nullable
    /* renamed from: c */
    public Drawable m21081c() {
        return this.f22634h;
    }

    @ColorInt
    /* renamed from: d */
    public int m21080d() {
        return this.f22632f.getColor();
    }

    @Nullable
    /* renamed from: e */
    public CircularRevealWidget.RevealInfo m21079e() {
        CircularRevealWidget.RevealInfo revealInfo = this.f22633g;
        if (revealInfo == null) {
            return null;
        }
        CircularRevealWidget.RevealInfo revealInfo2 = new CircularRevealWidget.RevealInfo(revealInfo);
        if (revealInfo2.m21068a()) {
            revealInfo2.f22645c = m21085a(revealInfo2);
        }
        return revealInfo2;
    }

    /* renamed from: f */
    public final void m21078f() {
        if (f22627a == 1) {
            this.f22630d.rewind();
            CircularRevealWidget.RevealInfo revealInfo = this.f22633g;
            if (revealInfo != null) {
                this.f22630d.addCircle(revealInfo.f22643a, revealInfo.f22644b, revealInfo.f22645c, Path.Direction.CW);
            }
        }
        this.f22629c.invalidate();
    }

    /* renamed from: g */
    public boolean m21077g() {
        return this.f22628b.mo21062c() && !m21076h();
    }

    /* renamed from: h */
    public final boolean m21076h() {
        CircularRevealWidget.RevealInfo revealInfo = this.f22633g;
        boolean z = revealInfo == null || revealInfo.m21068a();
        return f22627a == 0 ? !z && this.f22636j : !z;
    }

    /* renamed from: i */
    public final boolean m21075i() {
        return (this.f22635i || this.f22634h == null || this.f22633g == null) ? false : true;
    }

    /* renamed from: j */
    public final boolean m21074j() {
        return !this.f22635i && Color.alpha(this.f22632f.getColor()) != 0;
    }

    /* renamed from: b */
    public void m21082b(@Nullable CircularRevealWidget.RevealInfo revealInfo) {
        if (revealInfo == null) {
            this.f22633g = null;
        } else {
            CircularRevealWidget.RevealInfo revealInfo2 = this.f22633g;
            if (revealInfo2 == null) {
                this.f22633g = new CircularRevealWidget.RevealInfo(revealInfo);
            } else {
                revealInfo2.m21066a(revealInfo);
            }
            if (MathUtils.m20469a(revealInfo.f22645c, m21085a(revealInfo), 1.0E-4f)) {
                this.f22633g.f22645c = Float.MAX_VALUE;
            }
        }
        m21078f();
    }

    /* renamed from: a */
    public void m21088a(@ColorInt int i) {
        this.f22632f.setColor(i);
        this.f22629c.invalidate();
    }

    /* renamed from: a */
    public void m21086a(@Nullable Drawable drawable) {
        this.f22634h = drawable;
        this.f22629c.invalidate();
    }

    /* renamed from: b */
    public final void m21083b(@NonNull Canvas canvas) {
        if (m21075i()) {
            Rect bounds = this.f22634h.getBounds();
            float width = this.f22633g.f22643a - (bounds.width() / 2.0f);
            float height = this.f22633g.f22644b - (bounds.height() / 2.0f);
            canvas.translate(width, height);
            this.f22634h.draw(canvas);
            canvas.translate(-width, -height);
        }
    }

    /* renamed from: a */
    public final float m21085a(@NonNull CircularRevealWidget.RevealInfo revealInfo) {
        return MathUtils.m20467a(revealInfo.f22643a, revealInfo.f22644b, 0.0f, 0.0f, this.f22629c.getWidth(), this.f22629c.getHeight());
    }

    /* renamed from: a */
    public void m21087a(@NonNull Canvas canvas) {
        if (m21076h()) {
            int i = f22627a;
            if (i == 0) {
                CircularRevealWidget.RevealInfo revealInfo = this.f22633g;
                canvas.drawCircle(revealInfo.f22643a, revealInfo.f22644b, revealInfo.f22645c, this.f22631e);
                if (m21074j()) {
                    CircularRevealWidget.RevealInfo revealInfo2 = this.f22633g;
                    canvas.drawCircle(revealInfo2.f22643a, revealInfo2.f22644b, revealInfo2.f22645c, this.f22632f);
                }
            } else if (i == 1) {
                int save = canvas.save();
                canvas.clipPath(this.f22630d);
                this.f22628b.mo21064a(canvas);
                if (m21074j()) {
                    canvas.drawRect(0.0f, 0.0f, this.f22629c.getWidth(), this.f22629c.getHeight(), this.f22632f);
                }
                canvas.restoreToCount(save);
            } else if (i == 2) {
                this.f22628b.mo21064a(canvas);
                if (m21074j()) {
                    canvas.drawRect(0.0f, 0.0f, this.f22629c.getWidth(), this.f22629c.getHeight(), this.f22632f);
                }
            } else {
                throw new IllegalStateException("Unsupported strategy " + f22627a);
            }
        } else {
            this.f22628b.mo21064a(canvas);
            if (m21074j()) {
                canvas.drawRect(0.0f, 0.0f, this.f22629c.getWidth(), this.f22629c.getHeight(), this.f22632f);
            }
        }
        m21083b(canvas);
    }
}
