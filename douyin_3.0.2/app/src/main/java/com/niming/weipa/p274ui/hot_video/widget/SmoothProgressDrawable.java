package com.niming.weipa.p274ui.hot_video.widget;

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
import com.lili.dwalulu.R;
import java.util.Locale;

/* renamed from: com.niming.weipa.ui.hot_video.widget.d */
/* loaded from: classes2.dex */
public class SmoothProgressDrawable extends Drawable implements Animatable {

    /* renamed from: a */
    private static final long f27968a = 16;

    /* renamed from: b */
    private static final float f27969b = 0.01f;

    /* renamed from: A */
    private Drawable f27970A;

    /* renamed from: B */
    private boolean f27971B;

    /* renamed from: C */
    private int[] f27972C;

    /* renamed from: D */
    private float[] f27973D;

    /* renamed from: E */
    private final Runnable f27974E;

    /* renamed from: c */
    private final Rect f27975c;

    /* renamed from: d */
    private AbstractC5156b f27976d;

    /* renamed from: e */
    private Interpolator f27977e;

    /* renamed from: f */
    private Rect f27978f;

    /* renamed from: g */
    private Paint f27979g;

    /* renamed from: h */
    private int[] f27980h;

    /* renamed from: i */
    private int f27981i;

    /* renamed from: j */
    private boolean f27982j;

    /* renamed from: k */
    private float f27983k;

    /* renamed from: l */
    private float f27984l;

    /* renamed from: m */
    private int f27985m;

    /* renamed from: n */
    private int f27986n;

    /* renamed from: o */
    private float f27987o;

    /* renamed from: p */
    private float f27988p;

    /* renamed from: q */
    private float f27989q;

    /* renamed from: r */
    private boolean f27990r;

    /* renamed from: s */
    private boolean f27991s;

    /* renamed from: t */
    private boolean f27992t;

    /* renamed from: u */
    private float f27993u;

    /* renamed from: v */
    private boolean f27994v;

    /* renamed from: w */
    private boolean f27995w;

    /* renamed from: x */
    private int f27996x;

    /* renamed from: y */
    private int f27997y;

    /* renamed from: z */
    private float f27998z;

    /* compiled from: SmoothProgressDrawable.java */
    /* renamed from: com.niming.weipa.ui.hot_video.widget.d$b */
    /* loaded from: classes2.dex */
    public interface AbstractC5156b {
        /* renamed from: a */
        void m7756a();

        /* renamed from: b */
        void m7755b();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    private SmoothProgressDrawable(Interpolator interpolator, int i, int i2, int[] iArr, float f, float f2, float f3, float f4, boolean z, boolean z2, AbstractC5156b bVar, boolean z3, Drawable drawable, boolean z4) {
        this.f27975c = new Rect();
        this.f27974E = new Runnable() { // from class: com.niming.weipa.ui.hot_video.widget.d.1
            @Override // java.lang.Runnable
            public void run() {
                if (SmoothProgressDrawable.this.m7781g()) {
                    SmoothProgressDrawable.this.f27984l += SmoothProgressDrawable.this.f27989q * SmoothProgressDrawable.f27969b;
                    SmoothProgressDrawable.this.f27983k += SmoothProgressDrawable.this.f27989q * SmoothProgressDrawable.f27969b;
                    if (SmoothProgressDrawable.this.f27984l >= 1.0f) {
                        SmoothProgressDrawable.this.stop();
                    }
                } else if (SmoothProgressDrawable.this.m7784f()) {
                    SmoothProgressDrawable.this.f27983k += SmoothProgressDrawable.this.f27988p * SmoothProgressDrawable.f27969b;
                } else {
                    SmoothProgressDrawable.this.f27983k += SmoothProgressDrawable.this.f27987o * SmoothProgressDrawable.f27969b;
                }
                if (SmoothProgressDrawable.this.f27983k >= SmoothProgressDrawable.this.f27993u) {
                    SmoothProgressDrawable.this.f27991s = true;
                    SmoothProgressDrawable.this.f27983k -= SmoothProgressDrawable.this.f27993u;
                }
                if (SmoothProgressDrawable.this.isRunning()) {
                    SmoothProgressDrawable dVar = SmoothProgressDrawable.this;
                    dVar.scheduleSelf(dVar.f27974E, SystemClock.uptimeMillis() + 16);
                }
                SmoothProgressDrawable.this.invalidateSelf();
            }
        };
        this.f27982j = false;
        this.f27977e = interpolator;
        this.f27986n = i;
        this.f27996x = 0;
        int i3 = this.f27986n;
        this.f27997y = i3;
        this.f27985m = i2;
        this.f27987o = f2;
        this.f27988p = f3;
        this.f27989q = f4;
        this.f27990r = z;
        this.f27980h = iArr;
        this.f27981i = 0;
        this.f27992t = z2;
        this.f27994v = false;
        this.f27970A = drawable;
        this.f27998z = f;
        this.f27993u = 1.0f / i3;
        this.f27979g = new Paint();
        this.f27979g.setStrokeWidth(f);
        this.f27979g.setStyle(Paint.Style.STROKE);
        this.f27979g.setDither(false);
        this.f27979g.setAntiAlias(false);
        this.f27995w = z3;
        this.f27976d = bVar;
        this.f27971B = z4;
        m7778h();
    }

    @UiThread
    /* renamed from: a */
    public void m7811a(Interpolator interpolator) {
        if (interpolator != null) {
            this.f27977e = interpolator;
            invalidateSelf();
            return;
        }
        throw new IllegalArgumentException("Interpolator cannot be null");
    }

    @UiThread
    /* renamed from: a */
    public void m7805a(int[] iArr) {
        if (iArr == null || iArr.length == 0) {
            throw new IllegalArgumentException("Colors cannot be null or empty");
        }
        this.f27981i = 0;
        this.f27980h = iArr;
        m7778h();
        invalidateSelf();
    }

    @UiThread
    /* renamed from: a */
    public void m7816a(int i) {
        m7805a(new int[]{i});
    }

    @UiThread
    /* renamed from: a */
    public void m7817a(float f) {
        if (f >= 0.0f) {
            this.f27987o = f;
            invalidateSelf();
            return;
        }
        throw new IllegalArgumentException("Speed must be >= 0");
    }

    @UiThread
    /* renamed from: b */
    public void m7803b(float f) {
        if (f >= 0.0f) {
            this.f27988p = f;
            invalidateSelf();
            return;
        }
        throw new IllegalArgumentException("SpeedProgressiveStart must be >= 0");
    }

    @UiThread
    /* renamed from: c */
    public void m7796c(float f) {
        if (f >= 0.0f) {
            this.f27989q = f;
            invalidateSelf();
            return;
        }
        throw new IllegalArgumentException("SpeedProgressiveStop must be >= 0");
    }

    @UiThread
    /* renamed from: b */
    public void m7802b(int i) {
        if (i > 0) {
            this.f27986n = i;
            this.f27993u = 1.0f / this.f27986n;
            this.f27983k %= this.f27993u;
            m7778h();
            invalidateSelf();
            return;
        }
        throw new IllegalArgumentException("SectionsCount must be > 0");
    }

    @UiThread
    /* renamed from: c */
    public void m7795c(int i) {
        if (i >= 0) {
            this.f27985m = i;
            invalidateSelf();
            return;
        }
        throw new IllegalArgumentException("SeparatorLength must be >= 0");
    }

    @UiThread
    /* renamed from: d */
    public void m7791d(float f) {
        if (f >= 0.0f) {
            this.f27979g.setStrokeWidth(f);
            invalidateSelf();
            return;
        }
        throw new IllegalArgumentException("The strokeWidth must be >= 0");
    }

    @UiThread
    /* renamed from: a */
    public void m7806a(boolean z) {
        if (this.f27990r != z) {
            this.f27990r = z;
            invalidateSelf();
        }
    }

    @UiThread
    /* renamed from: b */
    public void m7798b(boolean z) {
        if (this.f27992t != z) {
            this.f27992t = z;
            invalidateSelf();
        }
    }

    @UiThread
    /* renamed from: a */
    public void m7812a(Drawable drawable) {
        if (this.f27970A != drawable) {
            this.f27970A = drawable;
            invalidateSelf();
        }
    }

    /* renamed from: a */
    public Drawable m7818a() {
        return this.f27970A;
    }

    /* renamed from: b */
    public int[] m7804b() {
        return this.f27980h;
    }

    /* renamed from: c */
    public float m7797c() {
        return this.f27998z;
    }

    @UiThread
    /* renamed from: c */
    public void m7793c(boolean z) {
        this.f27995w = z;
    }

    @UiThread
    /* renamed from: d */
    public void m7788d(boolean z) {
        if (this.f27971B != z) {
            this.f27971B = z;
            m7778h();
            invalidateSelf();
        }
    }

    /* renamed from: h */
    private void m7778h() {
        if (this.f27971B) {
            int i = this.f27986n;
            this.f27972C = new int[i + 2];
            this.f27973D = new float[i + 2];
            return;
        }
        this.f27979g.setShader(null);
        this.f27972C = null;
        this.f27973D = null;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f27978f = getBounds();
        canvas.clipRect(this.f27978f);
        if (this.f27991s) {
            this.f27981i = m7783f(this.f27981i);
            this.f27991s = false;
            if (m7781g()) {
                this.f27996x++;
                if (this.f27996x > this.f27986n) {
                    stop();
                    return;
                }
            }
            int i = this.f27997y;
            if (i < this.f27986n) {
                this.f27997y = i + 1;
            }
        }
        if (this.f27971B) {
            m7776i();
        }
        m7815a(canvas);
    }

    @UiThread
    /* renamed from: i */
    private void m7776i() {
        int[] iArr;
        float f = 1.0f / this.f27986n;
        int i = this.f27981i;
        float[] fArr = this.f27973D;
        int i2 = 0;
        fArr[0] = 0.0f;
        fArr[fArr.length - 1] = 1.0f;
        int i3 = i - 1;
        if (i3 < 0) {
            i3 += this.f27980h.length;
        }
        this.f27972C[0] = this.f27980h[i3];
        while (i2 < this.f27986n) {
            float interpolation = this.f27977e.getInterpolation((i2 * f) + this.f27983k);
            i2++;
            this.f27973D[i2] = interpolation;
            int[] iArr2 = this.f27972C;
            int[] iArr3 = this.f27980h;
            iArr2[i2] = iArr3[i];
            i = (i + 1) % iArr3.length;
        }
        this.f27972C[iArr.length - 1] = this.f27980h[i];
        this.f27979g.setShader(new LinearGradient((!this.f27990r || !this.f27992t) ? this.f27978f.left : Math.abs(this.f27978f.left - this.f27978f.right) / 2, this.f27978f.centerY() - (this.f27998z / 2.0f), this.f27992t ? this.f27990r ? this.f27978f.left : Math.abs(this.f27978f.left - this.f27978f.right) / 2 : this.f27978f.right, (this.f27998z / 2.0f) + this.f27978f.centerY(), this.f27972C, this.f27973D, this.f27992t ? Shader.TileMode.MIRROR : Shader.TileMode.CLAMP));
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00fe  */
    @androidx.annotation.UiThread
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m7815a(android.graphics.Canvas r24) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.niming.weipa.p274ui.hot_video.widget.SmoothProgressDrawable.m7815a(android.graphics.Canvas):void");
    }

    @UiThread
    /* renamed from: a */
    private void m7813a(Canvas canvas, int i, float f, float f2, float f3, float f4, int i2) {
        this.f27979g.setColor(this.f27980h[i2]);
        if (!this.f27992t) {
            canvas.drawLine(f, f2, f3, f4, this.f27979g);
        } else if (this.f27990r) {
            float f5 = i;
            canvas.drawLine(f5 + f, f2, f5 + f3, f4, this.f27979g);
            canvas.drawLine(f5 - f, f2, f5 - f3, f4, this.f27979g);
        } else {
            canvas.drawLine(f, f2, f3, f4, this.f27979g);
            float f6 = i * 2;
            canvas.drawLine(f6 - f, f2, f6 - f3, f4, this.f27979g);
        }
    }

    @UiThread
    /* renamed from: a */
    private void m7814a(Canvas canvas, float f, float f2) {
        if (this.f27970A != null) {
            this.f27975c.top = (int) ((canvas.getHeight() - this.f27998z) / 2.0f);
            this.f27975c.bottom = (int) ((canvas.getHeight() + this.f27998z) / 2.0f);
            Rect rect = this.f27975c;
            rect.left = 0;
            rect.right = this.f27992t ? canvas.getWidth() / 2 : canvas.getWidth();
            this.f27970A.setBounds(this.f27975c);
            if (!isRunning()) {
                if (this.f27992t) {
                    canvas.save();
                    canvas.translate(canvas.getWidth() / 2, 0.0f);
                    m7801b(canvas, 0.0f, this.f27975c.width());
                    canvas.scale(-1.0f, 1.0f);
                    m7801b(canvas, 0.0f, this.f27975c.width());
                    canvas.restore();
                    return;
                }
                m7801b(canvas, 0.0f, this.f27975c.width());
            } else if (m7781g() || m7784f()) {
                if (f > f2) {
                    f2 = f;
                    f = f2;
                }
                if (f > 0.0f) {
                    if (this.f27992t) {
                        canvas.save();
                        canvas.translate(canvas.getWidth() / 2, 0.0f);
                        if (this.f27990r) {
                            m7801b(canvas, 0.0f, f);
                            canvas.scale(-1.0f, 1.0f);
                            m7801b(canvas, 0.0f, f);
                        } else {
                            m7801b(canvas, (canvas.getWidth() / 2) - f, canvas.getWidth() / 2);
                            canvas.scale(-1.0f, 1.0f);
                            m7801b(canvas, (canvas.getWidth() / 2) - f, canvas.getWidth() / 2);
                        }
                        canvas.restore();
                    } else {
                        m7801b(canvas, 0.0f, f);
                    }
                }
                if (f2 > canvas.getWidth()) {
                    return;
                }
                if (this.f27992t) {
                    canvas.save();
                    canvas.translate(canvas.getWidth() / 2, 0.0f);
                    if (this.f27990r) {
                        m7801b(canvas, f2, canvas.getWidth() / 2);
                        canvas.scale(-1.0f, 1.0f);
                        m7801b(canvas, f2, canvas.getWidth() / 2);
                    } else {
                        m7801b(canvas, 0.0f, (canvas.getWidth() / 2) - f2);
                        canvas.scale(-1.0f, 1.0f);
                        m7801b(canvas, 0.0f, (canvas.getWidth() / 2) - f2);
                    }
                    canvas.restore();
                    return;
                }
                m7801b(canvas, f2, canvas.getWidth());
            }
        }
    }

    @UiThread
    /* renamed from: b */
    private void m7801b(Canvas canvas, float f, float f2) {
        int save = canvas.save();
        canvas.clipRect(f, (int) ((canvas.getHeight() - this.f27998z) / 2.0f), f2, (int) ((canvas.getHeight() + this.f27998z) / 2.0f));
        this.f27970A.draw(canvas);
        canvas.restoreToCount(save);
    }

    @UiThread
    /* renamed from: e */
    private int m7786e(int i) {
        int i2 = i + 1;
        if (i2 >= this.f27980h.length) {
            return 0;
        }
        return i2;
    }

    @UiThread
    /* renamed from: f */
    private int m7783f(int i) {
        int i2 = i - 1;
        return i2 < 0 ? this.f27980h.length - 1 : i2;
    }

    @UiThread
    /* renamed from: d */
    public void m7792d() {
        m7790d(0);
    }

    @UiThread
    /* renamed from: d */
    public void m7790d(int i) {
        m7780g(i);
        start();
    }

    @UiThread
    /* renamed from: g */
    private void m7780g(int i) {
        m7777h(i);
        this.f27983k = 0.0f;
        this.f27994v = false;
        this.f27984l = 0.0f;
        this.f27996x = 0;
        this.f27997y = 0;
        this.f27981i = i;
    }

    @UiThread
    /* renamed from: e */
    public void m7787e() {
        this.f27994v = true;
        this.f27996x = 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f27979g.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f27979g.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (this.f27995w) {
            m7780g(0);
        }
        if (!isRunning()) {
            AbstractC5156b bVar = this.f27976d;
            if (bVar != null) {
                bVar.m7755b();
            }
            scheduleSelf(this.f27974E, SystemClock.uptimeMillis() + 16);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (isRunning()) {
            AbstractC5156b bVar = this.f27976d;
            if (bVar != null) {
                bVar.m7756a();
            }
            this.f27982j = false;
            unscheduleSelf(this.f27974E);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j) {
        this.f27982j = true;
        super.scheduleSelf(runnable, j);
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f27982j;
    }

    /* renamed from: f */
    public boolean m7784f() {
        return this.f27997y < this.f27986n;
    }

    /* renamed from: g */
    public boolean m7781g() {
        return this.f27994v;
    }

    /* renamed from: a */
    public void m7810a(AbstractC5156b bVar) {
        this.f27976d = bVar;
    }

    /* renamed from: h */
    private void m7777h(int i) {
        if (i < 0 || i >= this.f27980h.length) {
            throw new IllegalArgumentException(String.format(Locale.US, "Index %d not valid", Integer.valueOf(i)));
        }
    }

    /* compiled from: SmoothProgressDrawable.java */
    /* renamed from: com.niming.weipa.ui.hot_video.widget.d$a */
    /* loaded from: classes2.dex */
    public static class C5155a {

        /* renamed from: a */
        private Interpolator f28000a;

        /* renamed from: b */
        private int f28001b;

        /* renamed from: c */
        private int[] f28002c;

        /* renamed from: d */
        private float f28003d;

        /* renamed from: e */
        private float f28004e;

        /* renamed from: f */
        private float f28005f;

        /* renamed from: g */
        private boolean f28006g;

        /* renamed from: h */
        private boolean f28007h;

        /* renamed from: i */
        private float f28008i;

        /* renamed from: j */
        private int f28009j;

        /* renamed from: k */
        private boolean f28010k;

        /* renamed from: l */
        private boolean f28011l;

        /* renamed from: m */
        private boolean f28012m;

        /* renamed from: n */
        private Drawable f28013n;

        /* renamed from: o */
        private AbstractC5156b f28014o;

        public C5155a(Context context) {
            this(context, false);
        }

        public C5155a(Context context, boolean z) {
            m7772a(context, z);
        }

        /* renamed from: a */
        public SmoothProgressDrawable m7775a() {
            if (this.f28011l) {
                this.f28013n = SmoothProgressBarUtils.m7819a(this.f28002c, this.f28008i);
            }
            return new SmoothProgressDrawable(this.f28000a, this.f28001b, this.f28009j, this.f28002c, this.f28008i, this.f28003d, this.f28004e, this.f28005f, this.f28006g, this.f28007h, this.f28014o, this.f28010k, this.f28013n, this.f28012m);
        }

        /* renamed from: a */
        private void m7772a(Context context, boolean z) {
            Resources resources = context.getResources();
            this.f28000a = new AccelerateInterpolator();
            if (!z) {
                this.f28001b = resources.getInteger(R.integer.spb_default_sections_count);
                this.f28003d = Float.parseFloat(resources.getString(R.string.spb_default_speed));
                this.f28006g = resources.getBoolean(R.bool.spb_default_reversed);
                this.f28010k = resources.getBoolean(R.bool.spb_default_progressiveStart_activated);
                this.f28002c = new int[]{resources.getColor(R.color.spb_default_color)};
                this.f28009j = resources.getDimensionPixelSize(R.dimen.spb_default_stroke_separator_length);
                this.f28008i = resources.getDimensionPixelOffset(R.dimen.spb_default_stroke_width);
            } else {
                this.f28001b = 4;
                this.f28003d = 1.0f;
                this.f28006g = false;
                this.f28010k = false;
                this.f28002c = new int[]{-13388315};
                this.f28009j = 4;
                this.f28008i = 4.0f;
            }
            float f = this.f28003d;
            this.f28004e = f;
            this.f28005f = f;
            this.f28012m = false;
        }

        /* renamed from: a */
        public C5155a m7770a(Interpolator interpolator) {
            SmoothProgressBarUtils.m7821a(interpolator, "Interpolator");
            this.f28000a = interpolator;
            return this;
        }

        /* renamed from: a */
        public C5155a m7773a(int i) {
            SmoothProgressBarUtils.m7822a(i, "Sections count");
            this.f28001b = i;
            return this;
        }

        /* renamed from: b */
        public C5155a m7764b(int i) {
            SmoothProgressBarUtils.m7824a(i, "Separator length");
            this.f28009j = i;
            return this;
        }

        /* renamed from: c */
        public C5155a m7760c(int i) {
            this.f28002c = new int[]{i};
            return this;
        }

        /* renamed from: a */
        public C5155a m7767a(int[] iArr) {
            SmoothProgressBarUtils.m7820a(iArr);
            this.f28002c = iArr;
            return this;
        }

        /* renamed from: a */
        public C5155a m7774a(float f) {
            SmoothProgressBarUtils.m7824a(f, "Width");
            this.f28008i = f;
            return this;
        }

        /* renamed from: b */
        public C5155a m7765b(float f) {
            SmoothProgressBarUtils.m7825a(f);
            this.f28003d = f;
            return this;
        }

        /* renamed from: c */
        public C5155a m7761c(float f) {
            SmoothProgressBarUtils.m7825a(f);
            this.f28004e = f;
            return this;
        }

        /* renamed from: d */
        public C5155a m7758d(float f) {
            SmoothProgressBarUtils.m7825a(f);
            this.f28005f = f;
            return this;
        }

        /* renamed from: a */
        public C5155a m7768a(boolean z) {
            this.f28006g = z;
            return this;
        }

        /* renamed from: b */
        public C5155a m7763b(boolean z) {
            this.f28007h = z;
            return this;
        }

        /* renamed from: c */
        public C5155a m7759c(boolean z) {
            this.f28010k = z;
            return this;
        }

        /* renamed from: a */
        public C5155a m7769a(AbstractC5156b bVar) {
            this.f28014o = bVar;
            return this;
        }

        /* renamed from: a */
        public C5155a m7771a(Drawable drawable) {
            this.f28013n = drawable;
            return this;
        }

        /* renamed from: b */
        public C5155a m7766b() {
            this.f28011l = true;
            return this;
        }

        /* renamed from: c */
        public C5155a m7762c() {
            return m7757d(true);
        }

        /* renamed from: d */
        public C5155a m7757d(boolean z) {
            this.f28012m = z;
            return this;
        }
    }
}
