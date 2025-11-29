package moe.codeest.enviews;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.OvershootInterpolator;
import com.shuyu.gsyvideoplayer.R$styleable;

/* loaded from: classes2.dex */
public class ENDownloadView extends View {
    public static final DownloadUnit x = DownloadUnit.B;

    /* renamed from: b  reason: collision with root package name */
    public int f14941b;

    /* renamed from: c  reason: collision with root package name */
    public float f14942c;

    /* renamed from: d  reason: collision with root package name */
    public double f14943d;

    /* renamed from: e  reason: collision with root package name */
    public double f14944e;

    /* renamed from: f  reason: collision with root package name */
    public int f14945f;

    /* renamed from: g  reason: collision with root package name */
    public int f14946g;

    /* renamed from: h  reason: collision with root package name */
    public DownloadUnit f14947h;

    /* renamed from: i  reason: collision with root package name */
    public Paint f14948i;
    public Paint j;
    public Paint k;
    public Path l;
    public RectF m;
    public RectF n;
    public ValueAnimator o;
    public float p;
    public float q;
    public float r;
    public float s;
    public float t;
    public float u;
    public float v;
    public float w;

    /* loaded from: classes2.dex */
    public enum DownloadUnit {
        GB,
        MB,
        KB,
        B,
        NONE
    }

    /* loaded from: classes2.dex */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ENDownloadView.this.p = valueAnimator.getAnimatedFraction();
            ENDownloadView.this.invalidate();
        }
    }

    /* loaded from: classes2.dex */
    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ENDownloadView.this.f14941b = 1;
            ENDownloadView.this.a();
        }
    }

    /* loaded from: classes2.dex */
    public class c implements ValueAnimator.AnimatorUpdateListener {
        public c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ENDownloadView.this.p = valueAnimator.getAnimatedFraction();
            if (ENDownloadView.this.f14947h != DownloadUnit.NONE && ENDownloadView.this.f14944e > 0.0d) {
                ENDownloadView eNDownloadView = ENDownloadView.this;
                double d2 = eNDownloadView.p;
                double d3 = ENDownloadView.this.f14944e;
                Double.isNaN(d2);
                eNDownloadView.f14943d = d2 * d3;
            }
            ENDownloadView.this.invalidate();
        }
    }

    /* loaded from: classes2.dex */
    public class d extends AnimatorListenerAdapter {
        public d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ENDownloadView.this.f14941b = 1;
            ENDownloadView.this.a();
        }
    }

    /* loaded from: classes2.dex */
    public static /* synthetic */ class e {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14953a = new int[DownloadUnit.values().length];

        static {
            try {
                f14953a[DownloadUnit.GB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14953a[DownloadUnit.MB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14953a[DownloadUnit.KB.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14953a[DownloadUnit.B.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface f {
    }

    public ENDownloadView(Context context) {
        super(context);
    }

    public int getCurrentState() {
        return this.f14941b;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i2 = this.f14941b;
        if (i2 != 0) {
            if (i2 == 1) {
                float f2 = this.p;
                if (f2 <= 0.2d) {
                    this.k.setTextSize((this.f14945f / 0.2f) * f2);
                }
                canvas.drawCircle(this.s, this.t, this.v, this.j);
                canvas.drawArc(this.m, -90.0f, this.p * 359.99f, false, this.f14948i);
                this.l.reset();
                this.f14942c += 2.0f;
                float f3 = this.f14942c;
                float f4 = this.s;
                float f5 = this.w;
                if (f3 > f4 - (6.0f * f5)) {
                    this.f14942c = f4 - (f5 * 10.0f);
                }
                this.l.moveTo(this.f14942c, this.t);
                for (int i3 = 0; i3 < 4; i3++) {
                    Path path = this.l;
                    float f6 = this.w;
                    path.rQuadTo(f6, (-(1.0f - this.p)) * f6, f6 * 2.0f, 0.0f);
                    Path path2 = this.l;
                    float f7 = this.w;
                    path2.rQuadTo(f7, (1.0f - this.p) * f7, f7 * 2.0f, 0.0f);
                }
                canvas.save();
                canvas.clipRect(this.n);
                canvas.drawPath(this.l, this.f14948i);
                canvas.restore();
                if (this.f14947h != DownloadUnit.NONE) {
                    int i4 = (this.f14943d > 0.0d ? 1 : (this.f14943d == 0.0d ? 0 : -1));
                }
            } else if (i2 == 2) {
                canvas.drawCircle(this.s, this.t, this.v, this.f14948i);
                float f8 = this.p;
                if (f8 <= 0.5d) {
                    Paint paint = this.k;
                    int i5 = this.f14945f;
                    paint.setTextSize(i5 - ((i5 / 0.2f) * f8));
                } else {
                    this.k.setTextSize(0.0f);
                }
                if (this.f14947h != DownloadUnit.NONE && this.f14943d > 0.0d) {
                    canvas.drawText(String.format("%.2f", Double.valueOf(this.f14943d)) + a(this.f14947h), this.s, this.t + (this.u * 1.4f), this.k);
                }
                float f9 = this.s;
                float f10 = this.u;
                float f11 = this.p;
                float f12 = this.t;
                canvas.drawLine((f9 - (f10 * 2.2f)) + (1.2f * f10 * f11), f12, f9 - (f10 * 0.5f), f12 + (f10 * 0.5f * f11 * 1.3f), this.f14948i);
                float f13 = this.s;
                float f14 = this.u;
                float f15 = this.t;
                float f16 = this.p;
                canvas.drawLine(f13 - (f14 * 0.5f), f15 + (0.5f * f14 * f16 * 1.3f), (f13 + (2.2f * f14)) - (f14 * f16), f15 - ((f14 * f16) * 1.3f), this.f14948i);
            } else if (i2 == 3) {
                canvas.drawCircle(this.s, this.t, this.v, this.j);
                float f17 = this.s;
                float f18 = this.u;
                float f19 = this.t;
                float f20 = this.p;
                canvas.drawLine(f17 - f18, f19, (f18 * 0.5f * f20) + (f17 - (f18 * 0.5f)), (f18 * 0.65f) + f19 + (f18 * 0.35f * f20), this.f14948i);
                float f21 = this.s;
                float f22 = this.u;
                float f23 = this.p;
                float f24 = this.t;
                canvas.drawLine((f21 - (f22 * 0.5f)) + (f22 * 0.5f * f23), (f22 * 0.65f) + f24 + (f22 * 0.35f * f23), (f21 + (1.2f * f22)) - ((0.2f * f22) * f23), (f24 - (f22 * 1.3f)) + (f22 * 1.3f * f23), this.f14948i);
                float f25 = this.s;
                float f26 = this.u;
                float f27 = this.p;
                float f28 = this.t;
                canvas.drawLine((f25 - (f26 * 0.5f)) + (f26 * 0.5f * f27), (f26 * 0.65f) + f28 + (0.35f * f26 * f27), (0.5f * f26 * f27) + (f25 - (f26 * 0.5f)), (f28 + (0.65f * f26)) - ((f26 * 2.25f) * f27), this.f14948i);
            }
        } else {
            float f29 = this.p;
            if (f29 <= 0.4d) {
                canvas.drawCircle(this.s, this.t, this.v, this.j);
                float f30 = this.s;
                float f31 = this.u;
                float f32 = this.t;
                canvas.drawLine(f30 - f31, f32, f30, f32 + f31, this.f14948i);
                float f33 = this.s;
                float f34 = this.t;
                float f35 = this.u;
                canvas.drawLine(f33, f34 + f35, f33 + f35, f34, this.f14948i);
                float f36 = this.s;
                float f37 = this.t;
                float f38 = this.u;
                float f39 = this.p;
                canvas.drawLine(f36, (f37 + f38) - (((f38 * 1.3f) / 0.4f) * f39), f36, (f37 - (1.6f * f38)) + (((f38 * 1.3f) / 0.4f) * f39), this.f14948i);
            } else if (f29 <= 0.6d) {
                canvas.drawCircle(this.s, this.t, this.v, this.j);
                canvas.drawCircle(this.s, this.t - (this.u * 0.3f), 2.0f, this.f14948i);
                float f40 = this.s;
                float f41 = this.u;
                float f42 = this.p;
                float f43 = this.t;
                canvas.drawLine((f40 - f41) - (((f41 * 1.2f) / 0.2f) * (f42 - 0.4f)), f43, f40, (f43 + f41) - ((f41 / 0.2f) * (f42 - 0.4f)), this.f14948i);
                float f44 = this.s;
                float f45 = this.t;
                float f46 = this.u;
                float f47 = this.p;
                canvas.drawLine(f44, (f45 + f46) - ((f46 / 0.2f) * (f47 - 0.4f)), f44 + f46 + (((f46 * 1.2f) / 0.2f) * (f47 - 0.4f)), f45, this.f14948i);
            } else if (f29 <= 1.0f) {
                canvas.drawCircle(this.s, this.t, this.v, this.j);
                float f48 = this.s;
                float f49 = this.t;
                float f50 = this.u;
                canvas.drawCircle(f48, (f49 - (f50 * 0.3f)) - (((this.v - (f50 * 0.3f)) / 0.4f) * (this.p - 0.6f)), 2.0f, this.f14948i);
                float f51 = this.s;
                float f52 = this.u;
                float f53 = this.t;
                canvas.drawLine(f51 - (f52 * 2.2f), f53, f51 + (f52 * 2.2f), f53, this.f14948i);
            } else {
                canvas.drawCircle(this.s, this.t, this.v, this.j);
                canvas.drawCircle(this.s, (this.t - this.v) - ((this.u * 3.0f) * (this.p - 1.0f)), 3.0f, this.f14948i);
                float f54 = this.s;
                float f55 = this.u;
                float f56 = this.t;
                canvas.drawLine(f54 - (f55 * 2.2f), f56, f54 + (f55 * 2.2f), f56, this.f14948i);
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.q = i2;
        this.r = i3;
        float f2 = this.q;
        this.s = f2 / 2.0f;
        this.t = this.r / 2.0f;
        this.v = (f2 * 5.0f) / 12.0f;
        float f3 = this.v;
        this.u = f3 / 3.0f;
        this.w = (this.u * 4.4f) / 12.0f;
        float f4 = this.s;
        this.f14942c = f4 - (this.w * 10.0f);
        float f5 = this.t;
        this.m = new RectF(f4 - f3, f5 - f3, f4 + f3, f5 + f3);
        float f6 = this.s;
        float f7 = this.w;
        this.n = new RectF(f6 - (f7 * 6.0f), 0.0f, f6 + (f7 * 6.0f), this.r);
    }

    public void setDownloadConfig(int i2, double d2, DownloadUnit downloadUnit) {
        this.f14946g = i2;
        this.f14944e = d2;
        this.f14947h = downloadUnit;
    }

    public void setOnDownloadStateListener(f fVar) {
    }

    public ENDownloadView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.download);
        int color = obtainStyledAttributes.getColor(R$styleable.download_download_line_color, -1);
        int color2 = obtainStyledAttributes.getColor(R$styleable.download_download_bg_line_color, -12959931);
        int color3 = obtainStyledAttributes.getColor(R$styleable.download_download_text_color, -1);
        int integer = obtainStyledAttributes.getInteger(R$styleable.download_download_line_width, 9);
        int integer2 = obtainStyledAttributes.getInteger(R$styleable.download_download_bg_line_width, 9);
        int integer3 = obtainStyledAttributes.getInteger(R$styleable.download_download_text_size, 14);
        obtainStyledAttributes.recycle();
        this.f14948i = new Paint(1);
        this.f14948i.setStyle(Paint.Style.STROKE);
        this.f14948i.setStrokeCap(Paint.Cap.ROUND);
        this.f14948i.setStrokeWidth(integer);
        this.f14948i.setColor(color);
        this.j = new Paint(1);
        this.j.setStyle(Paint.Style.STROKE);
        this.j.setStrokeCap(Paint.Cap.ROUND);
        this.j.setStrokeWidth(integer2);
        this.j.setColor(color2);
        this.k = new Paint(1);
        this.k.setColor(color3);
        this.k.setTextSize(integer3);
        this.k.setTextAlign(Paint.Align.CENTER);
        this.l = new Path();
        this.f14945f = integer3;
        this.f14941b = 0;
        this.f14947h = x;
        this.f14946g = 2000;
    }

    public void b() {
        this.p = 0.0f;
        this.f14941b = 0;
        ValueAnimator valueAnimator = this.o;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.o.removeAllUpdateListeners();
            if (this.o.isRunning()) {
                this.o.cancel();
            }
            this.o = null;
        }
    }

    public void c() {
        ValueAnimator valueAnimator = this.o;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.o.removeAllUpdateListeners();
            if (this.o.isRunning()) {
                this.o.cancel();
            }
            this.o = null;
        }
        this.f14941b = 1;
        this.o = ValueAnimator.ofFloat(1.0f, 100.0f);
        this.o.setDuration(1500L);
        this.o.setInterpolator(new OvershootInterpolator());
        this.o.addUpdateListener(new a());
        this.o.addListener(new b());
        this.o.start();
    }

    public final void a() {
        ValueAnimator valueAnimator = this.o;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.o.removeAllUpdateListeners();
            if (this.o.isRunning()) {
                this.o.cancel();
            }
            this.o = null;
        }
        if (this.f14941b == 1) {
            this.o = ValueAnimator.ofFloat(1.0f, 100.0f);
            this.o.setDuration(this.f14946g);
            this.o.setInterpolator(new LinearInterpolator());
            this.o.addUpdateListener(new c());
            this.o.addListener(new d());
            this.o.start();
        }
    }

    public final String a(DownloadUnit downloadUnit) {
        int i2 = e.f14953a[downloadUnit.ordinal()];
        if (i2 == 1) {
            return " gb";
        }
        if (i2 == 2) {
            return " mb";
        }
        if (i2 == 3) {
            return " kb";
        }
        if (i2 != 4) {
        }
        return " b";
    }
}
