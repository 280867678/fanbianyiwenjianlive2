package com.niming.weipa.ui.hot_video.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.annotation.UiThread;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.Locale;

/* compiled from: SmoothProgressDrawable.java */
/* loaded from: classes2.dex */
public class d extends Drawable implements Animatable {
    private static final long R0 = 16;
    private static final float S0 = 0.01f;
    private float A0;
    private float B0;
    private float C0;
    private boolean D0;
    private boolean E0;
    private boolean F0;
    private float G0;
    private boolean H0;
    private boolean I0;
    private int J0;
    private int K0;
    private float L0;
    private Drawable M0;
    private boolean N0;
    private int[] O0;
    private float[] P0;
    private final Runnable Q0;
    private final Rect o0;
    private c p0;
    private Interpolator q0;
    private Rect r0;
    private Paint s0;
    private int[] t0;
    private int u0;
    private boolean v0;
    private float w0;
    private float x0;
    private int y0;
    private int z0;

    /* compiled from: SmoothProgressDrawable.java */
    /* loaded from: classes2.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (d.this.e()) {
                d.this.x0 += d.this.C0 * d.S0;
                d.this.w0 += d.this.C0 * d.S0;
                if (d.this.x0 >= 1.0f) {
                    d.this.stop();
                }
            } else if (d.this.f()) {
                d.this.w0 += d.this.B0 * d.S0;
            } else {
                d.this.w0 += d.this.A0 * d.S0;
            }
            if (d.this.w0 >= d.this.G0) {
                d.this.E0 = true;
                d.this.w0 -= d.this.G0;
            }
            if (d.this.isRunning()) {
                d dVar = d.this;
                dVar.scheduleSelf(dVar.Q0, SystemClock.uptimeMillis() + 16);
            }
            d.this.invalidateSelf();
        }
    }

    /* compiled from: SmoothProgressDrawable.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private Interpolator f8891a;

        /* renamed from: b  reason: collision with root package name */
        private int f8892b;

        /* renamed from: c  reason: collision with root package name */
        private int[] f8893c;

        /* renamed from: d  reason: collision with root package name */
        private float f8894d;
        private float e;
        private float f;
        private boolean g;
        private boolean h;
        private float i;
        private int j;
        private boolean k;
        private boolean l;
        private boolean m;
        private Drawable n;
        private c o;

        public b(Context context) {
            this(context, false);
        }

        public d a() {
            if (this.l) {
                this.n = com.niming.weipa.ui.hot_video.widget.c.a(this.f8893c, this.i);
            }
            return new d(this.f8891a, this.f8892b, this.j, this.f8893c, this.i, this.f8894d, this.e, this.f, this.g, this.h, this.o, this.k, this.n, this.m, null);
        }

        public b b(int i) {
            com.niming.weipa.ui.hot_video.widget.c.a(i, "Sections count");
            this.f8892b = i;
            return this;
        }

        public b c(int i) {
            com.niming.weipa.ui.hot_video.widget.c.a(i, "Separator length");
            this.j = i;
            return this;
        }

        public b d(float f) {
            com.niming.weipa.ui.hot_video.widget.c.a(f, "Width");
            this.i = f;
            return this;
        }

        public b(Context context, boolean z) {
            a(context, z);
        }

        public b b(float f) {
            com.niming.weipa.ui.hot_video.widget.c.a(f);
            this.f = f;
            return this;
        }

        public b c(float f) {
            com.niming.weipa.ui.hot_video.widget.c.a(f);
            this.f8894d = f;
            return this;
        }

        public b d(boolean z) {
            this.g = z;
            return this;
        }

        private void a(Context context, boolean z) {
            Resources resources = context.getResources();
            this.f8891a = new AccelerateInterpolator();
            if (!z) {
                this.f8892b = resources.getInteger(R.integer.spb_default_sections_count);
                this.f8894d = Float.parseFloat(resources.getString(R.string.spb_default_speed));
                this.g = resources.getBoolean(R.bool.spb_default_reversed);
                this.k = resources.getBoolean(R.bool.spb_default_progressiveStart_activated);
                this.f8893c = new int[]{resources.getColor(R.color.spb_default_color)};
                this.j = resources.getDimensionPixelSize(R.dimen.spb_default_stroke_separator_length);
                this.i = resources.getDimensionPixelOffset(R.dimen.spb_default_stroke_width);
            } else {
                this.f8892b = 4;
                this.f8894d = 1.0f;
                this.g = false;
                this.k = false;
                this.f8893c = new int[]{-13388315};
                this.j = 4;
                this.i = 4.0f;
            }
            float f = this.f8894d;
            this.e = f;
            this.f = f;
            this.m = false;
        }

        public b b(boolean z) {
            this.h = z;
            return this;
        }

        public b c(boolean z) {
            this.k = z;
            return this;
        }

        public b b() {
            this.l = true;
            return this;
        }

        public b c() {
            return a(true);
        }

        public b a(Interpolator interpolator) {
            com.niming.weipa.ui.hot_video.widget.c.a(interpolator, "Interpolator");
            this.f8891a = interpolator;
            return this;
        }

        public b a(int i) {
            this.f8893c = new int[]{i};
            return this;
        }

        public b a(int[] iArr) {
            com.niming.weipa.ui.hot_video.widget.c.a(iArr);
            this.f8893c = iArr;
            return this;
        }

        public b a(float f) {
            com.niming.weipa.ui.hot_video.widget.c.a(f);
            this.e = f;
            return this;
        }

        public b a(c cVar) {
            this.o = cVar;
            return this;
        }

        public b a(Drawable drawable) {
            this.n = drawable;
            return this;
        }

        public b a(boolean z) {
            this.m = z;
            return this;
        }
    }

    /* compiled from: SmoothProgressDrawable.java */
    /* loaded from: classes2.dex */
    public interface c {
        void onStart();

        void onStop();
    }

    /* synthetic */ d(Interpolator interpolator, int i, int i2, int[] iArr, float f, float f2, float f3, float f4, boolean z, boolean z2, c cVar, boolean z3, Drawable drawable, boolean z4, a aVar) {
        this(interpolator, i, i2, iArr, f, f2, f3, f4, z, z2, cVar, z3, drawable, z4);
    }

    @UiThread
    private void h(int i) {
        e(i);
        this.w0 = 0.0f;
        this.H0 = false;
        this.x0 = 0.0f;
        this.J0 = 0;
        this.K0 = 0;
        this.u0 = i;
    }

    @UiThread
    private void i() {
        int[] iArr;
        int i;
        int i2;
        float f = 1.0f / this.z0;
        int i3 = this.u0;
        float[] fArr = this.P0;
        int i4 = 0;
        fArr[0] = 0.0f;
        fArr[fArr.length - 1] = 1.0f;
        int i5 = i3 - 1;
        if (i5 < 0) {
            i5 += this.t0.length;
        }
        this.O0[0] = this.t0[i5];
        while (i4 < this.z0) {
            float interpolation = this.q0.getInterpolation((i4 * f) + this.w0);
            i4++;
            this.P0[i4] = interpolation;
            int[] iArr2 = this.O0;
            int[] iArr3 = this.t0;
            iArr2[i4] = iArr3[i3];
            i3 = (i3 + 1) % iArr3.length;
        }
        this.O0[iArr.length - 1] = this.t0[i3];
        if (!this.D0 || !this.F0) {
            i = this.r0.left;
        } else {
            Rect rect = this.r0;
            i = Math.abs(rect.left - rect.right) / 2;
        }
        float f2 = i;
        if (!this.F0) {
            i2 = this.r0.right;
        } else if (this.D0) {
            i2 = this.r0.left;
        } else {
            Rect rect2 = this.r0;
            i2 = Math.abs(rect2.left - rect2.right) / 2;
        }
        this.s0.setShader(new LinearGradient(f2, this.r0.centerY() - (this.L0 / 2.0f), i2, (this.L0 / 2.0f) + this.r0.centerY(), this.O0, this.P0, this.F0 ? Shader.TileMode.MIRROR : Shader.TileMode.CLAMP));
    }

    private void j() {
        if (this.N0) {
            int i = this.z0;
            this.O0 = new int[i + 2];
            this.P0 = new float[i + 2];
            return;
        }
        this.s0.setShader(null);
        this.O0 = null;
        this.P0 = null;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.r0 = getBounds();
        canvas.clipRect(this.r0);
        if (this.E0) {
            this.u0 = f(this.u0);
            this.E0 = false;
            if (e()) {
                this.J0++;
                if (this.J0 > this.z0) {
                    stop();
                    return;
                }
            }
            int i = this.K0;
            if (i < this.z0) {
                this.K0 = i + 1;
            }
        }
        if (this.N0) {
            i();
        }
        a(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.v0;
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j) {
        this.v0 = true;
        super.scheduleSelf(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.s0.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.s0.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (this.I0) {
            h(0);
        }
        if (!isRunning()) {
            c cVar = this.p0;
            if (cVar != null) {
                cVar.onStart();
            }
            scheduleSelf(this.Q0, SystemClock.uptimeMillis() + 16);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (isRunning()) {
            c cVar = this.p0;
            if (cVar != null) {
                cVar.onStop();
            }
            this.v0 = false;
            unscheduleSelf(this.Q0);
        }
    }

    private d(Interpolator interpolator, int i, int i2, int[] iArr, float f, float f2, float f3, float f4, boolean z, boolean z2, c cVar, boolean z3, Drawable drawable, boolean z4) {
        this.o0 = new Rect();
        this.Q0 = new a();
        this.v0 = false;
        this.q0 = interpolator;
        this.z0 = i;
        this.J0 = 0;
        int i3 = this.z0;
        this.K0 = i3;
        this.y0 = i2;
        this.A0 = f2;
        this.B0 = f3;
        this.C0 = f4;
        this.D0 = z;
        this.t0 = iArr;
        this.u0 = 0;
        this.F0 = z2;
        this.H0 = false;
        this.M0 = drawable;
        this.L0 = f;
        this.G0 = 1.0f / i3;
        this.s0 = new Paint();
        this.s0.setStrokeWidth(f);
        this.s0.setStyle(Paint.Style.STROKE);
        this.s0.setDither(false);
        this.s0.setAntiAlias(false);
        this.I0 = z3;
        this.p0 = cVar;
        this.N0 = z4;
        j();
    }

    @UiThread
    private int f(int i) {
        int i2 = i - 1;
        return i2 < 0 ? this.t0.length - 1 : i2;
    }

    @UiThread
    private int g(int i) {
        int i2 = i + 1;
        if (i2 >= this.t0.length) {
            return 0;
        }
        return i2;
    }

    @UiThread
    public void c(float f) {
        if (f >= 0.0f) {
            this.A0 = f;
            invalidateSelf();
            return;
        }
        throw new IllegalArgumentException("Speed must be >= 0");
    }

    @UiThread
    public void d(int i) {
        if (i >= 0) {
            this.y0 = i;
            invalidateSelf();
            return;
        }
        throw new IllegalArgumentException("SeparatorLength must be >= 0");
    }

    public boolean e() {
        return this.H0;
    }

    private void e(int i) {
        if (i < 0 || i >= this.t0.length) {
            throw new IllegalArgumentException(String.format(Locale.US, "Index %d not valid", Integer.valueOf(i)));
        }
    }

    @UiThread
    public void b(int i) {
        a(new int[]{i});
    }

    public boolean f() {
        return this.K0 < this.z0;
    }

    @UiThread
    public void g() {
        a(0);
    }

    @UiThread
    public void a(Interpolator interpolator) {
        if (interpolator != null) {
            this.q0 = interpolator;
            invalidateSelf();
            return;
        }
        throw new IllegalArgumentException("Interpolator cannot be null");
    }

    @UiThread
    public void b(float f) {
        if (f >= 0.0f) {
            this.C0 = f;
            invalidateSelf();
            return;
        }
        throw new IllegalArgumentException("SpeedProgressiveStop must be >= 0");
    }

    @UiThread
    public void c(int i) {
        if (i > 0) {
            this.z0 = i;
            this.G0 = 1.0f / this.z0;
            this.w0 %= this.G0;
            j();
            invalidateSelf();
            return;
        }
        throw new IllegalArgumentException("SectionsCount must be > 0");
    }

    @UiThread
    public void d(float f) {
        if (f >= 0.0f) {
            this.s0.setStrokeWidth(f);
            invalidateSelf();
            return;
        }
        throw new IllegalArgumentException("The strokeWidth must be >= 0");
    }

    @UiThread
    public void a(int[] iArr) {
        if (iArr == null || iArr.length == 0) {
            throw new IllegalArgumentException("Colors cannot be null or empty");
        }
        this.u0 = 0;
        this.t0 = iArr;
        j();
        invalidateSelf();
    }

    public Drawable b() {
        return this.M0;
    }

    @UiThread
    public void b(boolean z) {
        this.I0 = z;
    }

    public float d() {
        return this.L0;
    }

    @UiThread
    public void h() {
        this.H0 = true;
        this.J0 = 0;
    }

    @UiThread
    private void b(Canvas canvas, float f, float f2) {
        if (this.M0 != null) {
            this.o0.top = (int) ((canvas.getHeight() - this.L0) / 2.0f);
            this.o0.bottom = (int) ((canvas.getHeight() + this.L0) / 2.0f);
            Rect rect = this.o0;
            rect.left = 0;
            rect.right = this.F0 ? canvas.getWidth() / 2 : canvas.getWidth();
            this.M0.setBounds(this.o0);
            if (!isRunning()) {
                if (this.F0) {
                    canvas.save();
                    canvas.translate(canvas.getWidth() / 2, 0.0f);
                    a(canvas, 0.0f, this.o0.width());
                    canvas.scale(-1.0f, 1.0f);
                    a(canvas, 0.0f, this.o0.width());
                    canvas.restore();
                    return;
                }
                a(canvas, 0.0f, this.o0.width());
            } else if (e() || f()) {
                if (f > f2) {
                    f2 = f;
                    f = f2;
                }
                if (f > 0.0f) {
                    if (this.F0) {
                        canvas.save();
                        canvas.translate(canvas.getWidth() / 2, 0.0f);
                        if (this.D0) {
                            a(canvas, 0.0f, f);
                            canvas.scale(-1.0f, 1.0f);
                            a(canvas, 0.0f, f);
                        } else {
                            a(canvas, (canvas.getWidth() / 2) - f, canvas.getWidth() / 2);
                            canvas.scale(-1.0f, 1.0f);
                            a(canvas, (canvas.getWidth() / 2) - f, canvas.getWidth() / 2);
                        }
                        canvas.restore();
                    } else {
                        a(canvas, 0.0f, f);
                    }
                }
                if (f2 > canvas.getWidth()) {
                    return;
                }
                if (this.F0) {
                    canvas.save();
                    canvas.translate(canvas.getWidth() / 2, 0.0f);
                    if (this.D0) {
                        a(canvas, f2, canvas.getWidth() / 2);
                        canvas.scale(-1.0f, 1.0f);
                        a(canvas, f2, canvas.getWidth() / 2);
                    } else {
                        a(canvas, 0.0f, (canvas.getWidth() / 2) - f2);
                        canvas.scale(-1.0f, 1.0f);
                        a(canvas, 0.0f, (canvas.getWidth() / 2) - f2);
                    }
                    canvas.restore();
                    return;
                }
                a(canvas, f2, canvas.getWidth());
            }
        }
    }

    @UiThread
    public void d(boolean z) {
        if (this.N0 != z) {
            this.N0 = z;
            j();
            invalidateSelf();
        }
    }

    @UiThread
    public void c(boolean z) {
        if (this.D0 != z) {
            this.D0 = z;
            invalidateSelf();
        }
    }

    @UiThread
    public void a(float f) {
        if (f >= 0.0f) {
            this.B0 = f;
            invalidateSelf();
            return;
        }
        throw new IllegalArgumentException("SpeedProgressiveStart must be >= 0");
    }

    public int[] c() {
        return this.t0;
    }

    @UiThread
    public void a(boolean z) {
        if (this.F0 != z) {
            this.F0 = z;
            invalidateSelf();
        }
    }

    @UiThread
    public void a(Drawable drawable) {
        if (this.M0 != drawable) {
            this.M0 = drawable;
            invalidateSelf();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00fe  */
    @androidx.annotation.UiThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(android.graphics.Canvas r24) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.niming.weipa.ui.hot_video.widget.d.a(android.graphics.Canvas):void");
    }

    @UiThread
    private void a(Canvas canvas, int i, float f, float f2, float f3, float f4, int i2) {
        this.s0.setColor(this.t0[i2]);
        if (!this.F0) {
            canvas.drawLine(f, f2, f3, f4, this.s0);
        } else if (this.D0) {
            float f5 = i;
            canvas.drawLine(f5 + f, f2, f5 + f3, f4, this.s0);
            canvas.drawLine(f5 - f, f2, f5 - f3, f4, this.s0);
        } else {
            canvas.drawLine(f, f2, f3, f4, this.s0);
            float f6 = i * 2;
            canvas.drawLine(f6 - f, f2, f6 - f3, f4, this.s0);
        }
    }

    @UiThread
    private void a(Canvas canvas, float f, float f2) {
        int save = canvas.save();
        canvas.clipRect(f, (int) ((canvas.getHeight() - this.L0) / 2.0f), f2, (int) ((canvas.getHeight() + this.L0) / 2.0f));
        this.M0.draw(canvas);
        canvas.restoreToCount(save);
    }

    @UiThread
    public void a(int i) {
        h(i);
        start();
    }

    public void a(c cVar) {
        this.p0 = cVar;
    }
}
