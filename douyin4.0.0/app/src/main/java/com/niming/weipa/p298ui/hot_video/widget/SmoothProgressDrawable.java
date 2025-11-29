package com.niming.weipa.p298ui.hot_video.widget;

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
import com.wechat.gogogo_0423.R;
import java.util.Locale;

/* renamed from: com.niming.weipa.ui.hot_video.widget.d */
/* loaded from: classes2.dex */
public class SmoothProgressDrawable extends Drawable implements Animatable {

    /* renamed from: a */
    private static final long f30979a = 16;

    /* renamed from: b */
    private static final float f30980b = 0.01f;

    /* renamed from: A */
    private Drawable f30981A;

    /* renamed from: B */
    private boolean f30982B;

    /* renamed from: C */
    private int[] f30983C;

    /* renamed from: D */
    private float[] f30984D;

    /* renamed from: E */
    private final Runnable f30985E;

    /* renamed from: c */
    private final Rect f30986c;

    /* renamed from: d */
    private AbstractC5915b f30987d;

    /* renamed from: e */
    private Interpolator f30988e;

    /* renamed from: f */
    private Rect f30989f;

    /* renamed from: g */
    private Paint f30990g;

    /* renamed from: h */
    private int[] f30991h;

    /* renamed from: i */
    private int f30992i;

    /* renamed from: j */
    private boolean f30993j;

    /* renamed from: k */
    private float f30994k;

    /* renamed from: l */
    private float f30995l;

    /* renamed from: m */
    private int f30996m;

    /* renamed from: n */
    private int f30997n;

    /* renamed from: o */
    private float f30998o;

    /* renamed from: p */
    private float f30999p;

    /* renamed from: q */
    private float f31000q;

    /* renamed from: r */
    private boolean f31001r;

    /* renamed from: s */
    private boolean f31002s;

    /* renamed from: t */
    private boolean f31003t;

    /* renamed from: u */
    private float f31004u;

    /* renamed from: v */
    private boolean f31005v;

    /* renamed from: w */
    private boolean f31006w;

    /* renamed from: x */
    private int f31007x;

    /* renamed from: y */
    private int f31008y;

    /* renamed from: z */
    private float f31009z;

    /* compiled from: SmoothProgressDrawable.java */
    /* renamed from: com.niming.weipa.ui.hot_video.widget.d$b */
    /* loaded from: classes2.dex */
    public interface AbstractC5915b {
        /* renamed from: a */
        void m8759a();

        /* renamed from: b */
        void m8758b();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    private SmoothProgressDrawable(Interpolator interpolator, int i, int i2, int[] iArr, float f, float f2, float f3, float f4, boolean z, boolean z2, AbstractC5915b bVar, boolean z3, Drawable drawable, boolean z4) {
        this.f30986c = new Rect();
        this.f30985E = new Runnable() { // from class: com.niming.weipa.ui.hot_video.widget.d.1
            @Override // java.lang.Runnable
            public void run() {
                if (SmoothProgressDrawable.this.m8784g()) {
                    SmoothProgressDrawable.this.f30995l += SmoothProgressDrawable.this.f31000q * SmoothProgressDrawable.f30980b;
                    SmoothProgressDrawable.this.f30994k += SmoothProgressDrawable.this.f31000q * SmoothProgressDrawable.f30980b;
                    if (SmoothProgressDrawable.this.f30995l >= 1.0f) {
                        SmoothProgressDrawable.this.stop();
                    }
                } else if (SmoothProgressDrawable.this.m8787f()) {
                    SmoothProgressDrawable.this.f30994k += SmoothProgressDrawable.this.f30999p * SmoothProgressDrawable.f30980b;
                } else {
                    SmoothProgressDrawable.this.f30994k += SmoothProgressDrawable.this.f30998o * SmoothProgressDrawable.f30980b;
                }
                if (SmoothProgressDrawable.this.f30994k >= SmoothProgressDrawable.this.f31004u) {
                    SmoothProgressDrawable.this.f31002s = true;
                    SmoothProgressDrawable.this.f30994k -= SmoothProgressDrawable.this.f31004u;
                }
                if (SmoothProgressDrawable.this.isRunning()) {
                    SmoothProgressDrawable dVar = SmoothProgressDrawable.this;
                    dVar.scheduleSelf(dVar.f30985E, SystemClock.uptimeMillis() + 16);
                }
                SmoothProgressDrawable.this.invalidateSelf();
            }
        };
        this.f30993j = false;
        this.f30988e = interpolator;
        this.f30997n = i;
        this.f31007x = 0;
        int i3 = this.f30997n;
        this.f31008y = i3;
        this.f30996m = i2;
        this.f30998o = f2;
        this.f30999p = f3;
        this.f31000q = f4;
        this.f31001r = z;
        this.f30991h = iArr;
        this.f30992i = 0;
        this.f31003t = z2;
        this.f31005v = false;
        this.f30981A = drawable;
        this.f31009z = f;
        this.f31004u = 1.0f / i3;
        this.f30990g = new Paint();
        this.f30990g.setStrokeWidth(f);
        this.f30990g.setStyle(Paint.Style.STROKE);
        this.f30990g.setDither(false);
        this.f30990g.setAntiAlias(false);
        this.f31006w = z3;
        this.f30987d = bVar;
        this.f30982B = z4;
        m8781h();
    }

    @UiThread
    /* renamed from: a */
    public void m8814a(Interpolator interpolator) {
        if (interpolator != null) {
            this.f30988e = interpolator;
            invalidateSelf();
            return;
        }
        throw new IllegalArgumentException("Interpolator cannot be null");
    }

    @UiThread
    /* renamed from: a */
    public void m8808a(int[] iArr) {
        if (iArr == null || iArr.length == 0) {
            throw new IllegalArgumentException("Colors cannot be null or empty");
        }
        this.f30992i = 0;
        this.f30991h = iArr;
        m8781h();
        invalidateSelf();
    }

    @UiThread
    /* renamed from: a */
    public void m8819a(int i) {
        m8808a(new int[]{i});
    }

    @UiThread
    /* renamed from: a */
    public void m8820a(float f) {
        if (f >= 0.0f) {
            this.f30998o = f;
            invalidateSelf();
            return;
        }
        throw new IllegalArgumentException("Speed must be >= 0");
    }

    @UiThread
    /* renamed from: b */
    public void m8806b(float f) {
        if (f >= 0.0f) {
            this.f30999p = f;
            invalidateSelf();
            return;
        }
        throw new IllegalArgumentException("SpeedProgressiveStart must be >= 0");
    }

    @UiThread
    /* renamed from: c */
    public void m8799c(float f) {
        if (f >= 0.0f) {
            this.f31000q = f;
            invalidateSelf();
            return;
        }
        throw new IllegalArgumentException("SpeedProgressiveStop must be >= 0");
    }

    @UiThread
    /* renamed from: b */
    public void m8805b(int i) {
        if (i > 0) {
            this.f30997n = i;
            this.f31004u = 1.0f / this.f30997n;
            this.f30994k %= this.f31004u;
            m8781h();
            invalidateSelf();
            return;
        }
        throw new IllegalArgumentException("SectionsCount must be > 0");
    }

    @UiThread
    /* renamed from: c */
    public void m8798c(int i) {
        if (i >= 0) {
            this.f30996m = i;
            invalidateSelf();
            return;
        }
        throw new IllegalArgumentException("SeparatorLength must be >= 0");
    }

    @UiThread
    /* renamed from: d */
    public void m8794d(float f) {
        if (f >= 0.0f) {
            this.f30990g.setStrokeWidth(f);
            invalidateSelf();
            return;
        }
        throw new IllegalArgumentException("The strokeWidth must be >= 0");
    }

    @UiThread
    /* renamed from: a */
    public void m8809a(boolean z) {
        if (this.f31001r != z) {
            this.f31001r = z;
            invalidateSelf();
        }
    }

    @UiThread
    /* renamed from: b */
    public void m8801b(boolean z) {
        if (this.f31003t != z) {
            this.f31003t = z;
            invalidateSelf();
        }
    }

    @UiThread
    /* renamed from: a */
    public void m8815a(Drawable drawable) {
        if (this.f30981A != drawable) {
            this.f30981A = drawable;
            invalidateSelf();
        }
    }

    /* renamed from: a */
    public Drawable m8821a() {
        return this.f30981A;
    }

    /* renamed from: b */
    public int[] m8807b() {
        return this.f30991h;
    }

    /* renamed from: c */
    public float m8800c() {
        return this.f31009z;
    }

    @UiThread
    /* renamed from: c */
    public void m8796c(boolean z) {
        this.f31006w = z;
    }

    @UiThread
    /* renamed from: d */
    public void m8791d(boolean z) {
        if (this.f30982B != z) {
            this.f30982B = z;
            m8781h();
            invalidateSelf();
        }
    }

    /* renamed from: h */
    private void m8781h() {
        if (this.f30982B) {
            int i = this.f30997n;
            this.f30983C = new int[i + 2];
            this.f30984D = new float[i + 2];
            return;
        }
        this.f30990g.setShader(null);
        this.f30983C = null;
        this.f30984D = null;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f30989f = getBounds();
        canvas.clipRect(this.f30989f);
        if (this.f31002s) {
            this.f30992i = m8786f(this.f30992i);
            this.f31002s = false;
            if (m8784g()) {
                this.f31007x++;
                if (this.f31007x > this.f30997n) {
                    stop();
                    return;
                }
            }
            int i = this.f31008y;
            if (i < this.f30997n) {
                this.f31008y = i + 1;
            }
        }
        if (this.f30982B) {
            m8779i();
        }
        m8818a(canvas);
    }

    @UiThread
    /* renamed from: i */
    private void m8779i() {
        int[] iArr;
        float f = 1.0f / this.f30997n;
        int i = this.f30992i;
        float[] fArr = this.f30984D;
        int i2 = 0;
        fArr[0] = 0.0f;
        fArr[fArr.length - 1] = 1.0f;
        int i3 = i - 1;
        if (i3 < 0) {
            i3 += this.f30991h.length;
        }
        this.f30983C[0] = this.f30991h[i3];
        while (i2 < this.f30997n) {
            float interpolation = this.f30988e.getInterpolation((i2 * f) + this.f30994k);
            i2++;
            this.f30984D[i2] = interpolation;
            int[] iArr2 = this.f30983C;
            int[] iArr3 = this.f30991h;
            iArr2[i2] = iArr3[i];
            i = (i + 1) % iArr3.length;
        }
        this.f30983C[iArr.length - 1] = this.f30991h[i];
        this.f30990g.setShader(new LinearGradient((!this.f31001r || !this.f31003t) ? this.f30989f.left : Math.abs(this.f30989f.left - this.f30989f.right) / 2, this.f30989f.centerY() - (this.f31009z / 2.0f), this.f31003t ? this.f31001r ? this.f30989f.left : Math.abs(this.f30989f.left - this.f30989f.right) / 2 : this.f30989f.right, (this.f31009z / 2.0f) + this.f30989f.centerY(), this.f30983C, this.f30984D, this.f31003t ? Shader.TileMode.MIRROR : Shader.TileMode.CLAMP));
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00fe  */
    @androidx.annotation.UiThread
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m8818a(android.graphics.Canvas r24) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.niming.weipa.p298ui.hot_video.widget.SmoothProgressDrawable.m8818a(android.graphics.Canvas):void");
    }

    @UiThread
    /* renamed from: a */
    private void m8816a(Canvas canvas, int i, float f, float f2, float f3, float f4, int i2) {
        this.f30990g.setColor(this.f30991h[i2]);
        if (!this.f31003t) {
            canvas.drawLine(f, f2, f3, f4, this.f30990g);
        } else if (this.f31001r) {
            float f5 = i;
            canvas.drawLine(f5 + f, f2, f5 + f3, f4, this.f30990g);
            canvas.drawLine(f5 - f, f2, f5 - f3, f4, this.f30990g);
        } else {
            canvas.drawLine(f, f2, f3, f4, this.f30990g);
            float f6 = i * 2;
            canvas.drawLine(f6 - f, f2, f6 - f3, f4, this.f30990g);
        }
    }

    @UiThread
    /* renamed from: a */
    private void m8817a(Canvas canvas, float f, float f2) {
        if (this.f30981A != null) {
            this.f30986c.top = (int) ((canvas.getHeight() - this.f31009z) / 2.0f);
            this.f30986c.bottom = (int) ((canvas.getHeight() + this.f31009z) / 2.0f);
            Rect rect = this.f30986c;
            rect.left = 0;
            rect.right = this.f31003t ? canvas.getWidth() / 2 : canvas.getWidth();
            this.f30981A.setBounds(this.f30986c);
            if (!isRunning()) {
                if (this.f31003t) {
                    canvas.save();
                    canvas.translate(canvas.getWidth() / 2, 0.0f);
                    m8804b(canvas, 0.0f, this.f30986c.width());
                    canvas.scale(-1.0f, 1.0f);
                    m8804b(canvas, 0.0f, this.f30986c.width());
                    canvas.restore();
                    return;
                }
                m8804b(canvas, 0.0f, this.f30986c.width());
            } else if (m8784g() || m8787f()) {
                if (f > f2) {
                    f2 = f;
                    f = f2;
                }
                if (f > 0.0f) {
                    if (this.f31003t) {
                        canvas.save();
                        canvas.translate(canvas.getWidth() / 2, 0.0f);
                        if (this.f31001r) {
                            m8804b(canvas, 0.0f, f);
                            canvas.scale(-1.0f, 1.0f);
                            m8804b(canvas, 0.0f, f);
                        } else {
                            m8804b(canvas, (canvas.getWidth() / 2) - f, canvas.getWidth() / 2);
                            canvas.scale(-1.0f, 1.0f);
                            m8804b(canvas, (canvas.getWidth() / 2) - f, canvas.getWidth() / 2);
                        }
                        canvas.restore();
                    } else {
                        m8804b(canvas, 0.0f, f);
                    }
                }
                if (f2 > canvas.getWidth()) {
                    return;
                }
                if (this.f31003t) {
                    canvas.save();
                    canvas.translate(canvas.getWidth() / 2, 0.0f);
                    if (this.f31001r) {
                        m8804b(canvas, f2, canvas.getWidth() / 2);
                        canvas.scale(-1.0f, 1.0f);
                        m8804b(canvas, f2, canvas.getWidth() / 2);
                    } else {
                        m8804b(canvas, 0.0f, (canvas.getWidth() / 2) - f2);
                        canvas.scale(-1.0f, 1.0f);
                        m8804b(canvas, 0.0f, (canvas.getWidth() / 2) - f2);
                    }
                    canvas.restore();
                    return;
                }
                m8804b(canvas, f2, canvas.getWidth());
            }
        }
    }

    @UiThread
    /* renamed from: b */
    private void m8804b(Canvas canvas, float f, float f2) {
        int save = canvas.save();
        canvas.clipRect(f, (int) ((canvas.getHeight() - this.f31009z) / 2.0f), f2, (int) ((canvas.getHeight() + this.f31009z) / 2.0f));
        this.f30981A.draw(canvas);
        canvas.restoreToCount(save);
    }

    @UiThread
    /* renamed from: e */
    private int m8789e(int i) {
        int i2 = i + 1;
        if (i2 >= this.f30991h.length) {
            return 0;
        }
        return i2;
    }

    @UiThread
    /* renamed from: f */
    private int m8786f(int i) {
        int i2 = i - 1;
        return i2 < 0 ? this.f30991h.length - 1 : i2;
    }

    @UiThread
    /* renamed from: d */
    public void m8795d() {
        m8793d(0);
    }

    @UiThread
    /* renamed from: d */
    public void m8793d(int i) {
        m8783g(i);
        start();
    }

    @UiThread
    /* renamed from: g */
    private void m8783g(int i) {
        m8780h(i);
        this.f30994k = 0.0f;
        this.f31005v = false;
        this.f30995l = 0.0f;
        this.f31007x = 0;
        this.f31008y = 0;
        this.f30992i = i;
    }

    @UiThread
    /* renamed from: e */
    public void m8790e() {
        this.f31005v = true;
        this.f31007x = 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f30990g.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f30990g.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (this.f31006w) {
            m8783g(0);
        }
        if (!isRunning()) {
            AbstractC5915b bVar = this.f30987d;
            if (bVar != null) {
                bVar.m8758b();
            }
            scheduleSelf(this.f30985E, SystemClock.uptimeMillis() + 16);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (isRunning()) {
            AbstractC5915b bVar = this.f30987d;
            if (bVar != null) {
                bVar.m8759a();
            }
            this.f30993j = false;
            unscheduleSelf(this.f30985E);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j) {
        this.f30993j = true;
        super.scheduleSelf(runnable, j);
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f30993j;
    }

    /* renamed from: f */
    public boolean m8787f() {
        return this.f31008y < this.f30997n;
    }

    /* renamed from: g */
    public boolean m8784g() {
        return this.f31005v;
    }

    /* renamed from: a */
    public void m8813a(AbstractC5915b bVar) {
        this.f30987d = bVar;
    }

    /* renamed from: h */
    private void m8780h(int i) {
        if (i < 0 || i >= this.f30991h.length) {
            throw new IllegalArgumentException(String.format(Locale.US, "Index %d not valid", Integer.valueOf(i)));
        }
    }

    /* compiled from: SmoothProgressDrawable.java */
    /* renamed from: com.niming.weipa.ui.hot_video.widget.d$a */
    /* loaded from: classes2.dex */
    public static class C5914a {

        /* renamed from: a */
        private Interpolator f31011a;

        /* renamed from: b */
        private int f31012b;

        /* renamed from: c */
        private int[] f31013c;

        /* renamed from: d */
        private float f31014d;

        /* renamed from: e */
        private float f31015e;

        /* renamed from: f */
        private float f31016f;

        /* renamed from: g */
        private boolean f31017g;

        /* renamed from: h */
        private boolean f31018h;

        /* renamed from: i */
        private float f31019i;

        /* renamed from: j */
        private int f31020j;

        /* renamed from: k */
        private boolean f31021k;

        /* renamed from: l */
        private boolean f31022l;

        /* renamed from: m */
        private boolean f31023m;

        /* renamed from: n */
        private Drawable f31024n;

        /* renamed from: o */
        private AbstractC5915b f31025o;

        public C5914a(Context context) {
            this(context, false);
        }

        public C5914a(Context context, boolean z) {
            m8775a(context, z);
        }

        /* renamed from: a */
        public SmoothProgressDrawable m8778a() {
            if (this.f31022l) {
                this.f31024n = SmoothProgressBarUtils.m8822a(this.f31013c, this.f31019i);
            }
            return new SmoothProgressDrawable(this.f31011a, this.f31012b, this.f31020j, this.f31013c, this.f31019i, this.f31014d, this.f31015e, this.f31016f, this.f31017g, this.f31018h, this.f31025o, this.f31021k, this.f31024n, this.f31023m);
        }

        /* renamed from: a */
        private void m8775a(Context context, boolean z) {
            Resources resources = context.getResources();
            this.f31011a = new AccelerateInterpolator();
            if (!z) {
                this.f31012b = resources.getInteger(R.integer.spb_default_sections_count);
                this.f31014d = Float.parseFloat(resources.getString(R.string.spb_default_speed));
                this.f31017g = resources.getBoolean(R.bool.spb_default_reversed);
                this.f31021k = resources.getBoolean(R.bool.spb_default_progressiveStart_activated);
                this.f31013c = new int[]{resources.getColor(R.color.spb_default_color)};
                this.f31020j = resources.getDimensionPixelSize(R.dimen.spb_default_stroke_separator_length);
                this.f31019i = resources.getDimensionPixelOffset(R.dimen.spb_default_stroke_width);
            } else {
                this.f31012b = 4;
                this.f31014d = 1.0f;
                this.f31017g = false;
                this.f31021k = false;
                this.f31013c = new int[]{-13388315};
                this.f31020j = 4;
                this.f31019i = 4.0f;
            }
            float f = this.f31014d;
            this.f31015e = f;
            this.f31016f = f;
            this.f31023m = false;
        }

        /* renamed from: a */
        public C5914a m8773a(Interpolator interpolator) {
            SmoothProgressBarUtils.m8824a(interpolator, "Interpolator");
            this.f31011a = interpolator;
            return this;
        }

        /* renamed from: a */
        public C5914a m8776a(int i) {
            SmoothProgressBarUtils.m8825a(i, "Sections count");
            this.f31012b = i;
            return this;
        }

        /* renamed from: b */
        public C5914a m8767b(int i) {
            SmoothProgressBarUtils.m8827a(i, "Separator length");
            this.f31020j = i;
            return this;
        }

        /* renamed from: c */
        public C5914a m8763c(int i) {
            this.f31013c = new int[]{i};
            return this;
        }

        /* renamed from: a */
        public C5914a m8770a(int[] iArr) {
            SmoothProgressBarUtils.m8823a(iArr);
            this.f31013c = iArr;
            return this;
        }

        /* renamed from: a */
        public C5914a m8777a(float f) {
            SmoothProgressBarUtils.m8827a(f, "Width");
            this.f31019i = f;
            return this;
        }

        /* renamed from: b */
        public C5914a m8768b(float f) {
            SmoothProgressBarUtils.m8828a(f);
            this.f31014d = f;
            return this;
        }

        /* renamed from: c */
        public C5914a m8764c(float f) {
            SmoothProgressBarUtils.m8828a(f);
            this.f31015e = f;
            return this;
        }

        /* renamed from: d */
        public C5914a m8761d(float f) {
            SmoothProgressBarUtils.m8828a(f);
            this.f31016f = f;
            return this;
        }

        /* renamed from: a */
        public C5914a m8771a(boolean z) {
            this.f31017g = z;
            return this;
        }

        /* renamed from: b */
        public C5914a m8766b(boolean z) {
            this.f31018h = z;
            return this;
        }

        /* renamed from: c */
        public C5914a m8762c(boolean z) {
            this.f31021k = z;
            return this;
        }

        /* renamed from: a */
        public C5914a m8772a(AbstractC5915b bVar) {
            this.f31025o = bVar;
            return this;
        }

        /* renamed from: a */
        public C5914a m8774a(Drawable drawable) {
            this.f31024n = drawable;
            return this;
        }

        /* renamed from: b */
        public C5914a m8769b() {
            this.f31022l = true;
            return this;
        }

        /* renamed from: c */
        public C5914a m8765c() {
            return m8760d(true);
        }

        /* renamed from: d */
        public C5914a m8760d(boolean z) {
            this.f31023m = z;
            return this;
        }
    }
}
