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

    /* renamed from: x */
    public static final DownloadUnit f21267x = DownloadUnit.B;

    /* renamed from: b */
    public int f21268b;

    /* renamed from: c */
    public float f21269c;

    /* renamed from: d */
    public double f21270d;

    /* renamed from: e */
    public double f21271e;

    /* renamed from: f */
    public int f21272f;

    /* renamed from: g */
    public int f21273g;

    /* renamed from: h */
    public DownloadUnit f21274h;

    /* renamed from: i */
    public Paint f21275i;

    /* renamed from: j */
    public Paint f21276j;

    /* renamed from: k */
    public Paint f21277k;

    /* renamed from: l */
    public Path f21278l;

    /* renamed from: m */
    public RectF f21279m;

    /* renamed from: n */
    public RectF f21280n;

    /* renamed from: o */
    public ValueAnimator f21281o;

    /* renamed from: p */
    public float f21282p;

    /* renamed from: q */
    public float f21283q;

    /* renamed from: r */
    public float f21284r;

    /* renamed from: s */
    public float f21285s;

    /* renamed from: t */
    public float f21286t;

    /* renamed from: u */
    public float f21287u;

    /* renamed from: v */
    public float f21288v;

    /* renamed from: w */
    public float f21289w;

    /* loaded from: classes2.dex */
    public enum DownloadUnit {
        GB,
        MB,
        KB,
        B,
        NONE
    }

    /* renamed from: moe.codeest.enviews.ENDownloadView$a */
    /* loaded from: classes2.dex */
    public class C6358a implements ValueAnimator.AnimatorUpdateListener {
        public C6358a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ENDownloadView.this.f21282p = valueAnimator.getAnimatedFraction();
            ENDownloadView.this.invalidate();
        }
    }

    /* renamed from: moe.codeest.enviews.ENDownloadView$b */
    /* loaded from: classes2.dex */
    public class C6359b extends AnimatorListenerAdapter {
        public C6359b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ENDownloadView.this.f21268b = 1;
            ENDownloadView.this.m61a();
        }
    }

    /* renamed from: moe.codeest.enviews.ENDownloadView$c */
    /* loaded from: classes2.dex */
    public class C6360c implements ValueAnimator.AnimatorUpdateListener {
        public C6360c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ENDownloadView.this.f21282p = valueAnimator.getAnimatedFraction();
            if (ENDownloadView.this.f21274h != DownloadUnit.NONE && ENDownloadView.this.f21271e > 0.0d) {
                ENDownloadView eNDownloadView = ENDownloadView.this;
                double d = eNDownloadView.f21282p;
                double d2 = ENDownloadView.this.f21271e;
                Double.isNaN(d);
                eNDownloadView.f21270d = d * d2;
            }
            ENDownloadView.this.invalidate();
        }
    }

    /* renamed from: moe.codeest.enviews.ENDownloadView$d */
    /* loaded from: classes2.dex */
    public class C6361d extends AnimatorListenerAdapter {
        public C6361d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ENDownloadView.this.f21268b = 1;
            ENDownloadView.this.m61a();
        }
    }

    /* renamed from: moe.codeest.enviews.ENDownloadView$e */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C6362e {

        /* renamed from: a */
        public static final /* synthetic */ int[] f21298a = new int[DownloadUnit.values().length];

        static {
            try {
                f21298a[DownloadUnit.GB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21298a[DownloadUnit.MB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f21298a[DownloadUnit.KB.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f21298a[DownloadUnit.B.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: moe.codeest.enviews.ENDownloadView$f */
    /* loaded from: classes2.dex */
    public interface AbstractC6363f {
    }

    public ENDownloadView(Context context) {
        super(context);
    }

    public int getCurrentState() {
        return this.f21268b;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = this.f21268b;
        if (i != 0) {
            if (i == 1) {
                float f = this.f21282p;
                if (f <= 0.2d) {
                    this.f21277k.setTextSize((this.f21272f / 0.2f) * f);
                }
                canvas.drawCircle(this.f21285s, this.f21286t, this.f21288v, this.f21276j);
                canvas.drawArc(this.f21279m, -90.0f, this.f21282p * 359.99f, false, this.f21275i);
                this.f21278l.reset();
                this.f21269c += 2.0f;
                float f2 = this.f21269c;
                float f3 = this.f21285s;
                float f4 = this.f21289w;
                if (f2 > f3 - (6.0f * f4)) {
                    this.f21269c = f3 - (f4 * 10.0f);
                }
                this.f21278l.moveTo(this.f21269c, this.f21286t);
                for (int i2 = 0; i2 < 4; i2++) {
                    Path path = this.f21278l;
                    float f5 = this.f21289w;
                    path.rQuadTo(f5, (-(1.0f - this.f21282p)) * f5, f5 * 2.0f, 0.0f);
                    Path path2 = this.f21278l;
                    float f6 = this.f21289w;
                    path2.rQuadTo(f6, (1.0f - this.f21282p) * f6, f6 * 2.0f, 0.0f);
                }
                canvas.save();
                canvas.clipRect(this.f21280n);
                canvas.drawPath(this.f21278l, this.f21275i);
                canvas.restore();
                if (this.f21274h != DownloadUnit.NONE) {
                    int i3 = (this.f21270d > 0.0d ? 1 : (this.f21270d == 0.0d ? 0 : -1));
                }
            } else if (i == 2) {
                canvas.drawCircle(this.f21285s, this.f21286t, this.f21288v, this.f21275i);
                float f7 = this.f21282p;
                if (f7 <= 0.5d) {
                    Paint paint = this.f21277k;
                    int i4 = this.f21272f;
                    paint.setTextSize(i4 - ((i4 / 0.2f) * f7));
                } else {
                    this.f21277k.setTextSize(0.0f);
                }
                if (this.f21274h != DownloadUnit.NONE && this.f21270d > 0.0d) {
                    canvas.drawText(String.format("%.2f", Double.valueOf(this.f21270d)) + m60a(this.f21274h), this.f21285s, this.f21286t + (this.f21287u * 1.4f), this.f21277k);
                }
                float f8 = this.f21285s;
                float f9 = this.f21287u;
                float f10 = this.f21282p;
                float f11 = this.f21286t;
                canvas.drawLine((f8 - (f9 * 2.2f)) + (1.2f * f9 * f10), f11, f8 - (f9 * 0.5f), f11 + (f9 * 0.5f * f10 * 1.3f), this.f21275i);
                float f12 = this.f21285s;
                float f13 = this.f21287u;
                float f14 = this.f21286t;
                float f15 = this.f21282p;
                canvas.drawLine(f12 - (f13 * 0.5f), f14 + (0.5f * f13 * f15 * 1.3f), (f12 + (2.2f * f13)) - (f13 * f15), f14 - ((f13 * f15) * 1.3f), this.f21275i);
            } else if (i == 3) {
                canvas.drawCircle(this.f21285s, this.f21286t, this.f21288v, this.f21276j);
                float f16 = this.f21285s;
                float f17 = this.f21287u;
                float f18 = this.f21286t;
                float f19 = this.f21282p;
                canvas.drawLine(f16 - f17, f18, (f17 * 0.5f * f19) + (f16 - (f17 * 0.5f)), (f17 * 0.65f) + f18 + (f17 * 0.35f * f19), this.f21275i);
                float f20 = this.f21285s;
                float f21 = this.f21287u;
                float f22 = this.f21282p;
                float f23 = this.f21286t;
                canvas.drawLine((f20 - (f21 * 0.5f)) + (f21 * 0.5f * f22), (f21 * 0.65f) + f23 + (f21 * 0.35f * f22), (f20 + (1.2f * f21)) - ((0.2f * f21) * f22), (f23 - (f21 * 1.3f)) + (f21 * 1.3f * f22), this.f21275i);
                float f24 = this.f21285s;
                float f25 = this.f21287u;
                float f26 = this.f21282p;
                float f27 = this.f21286t;
                canvas.drawLine((f24 - (f25 * 0.5f)) + (f25 * 0.5f * f26), (f25 * 0.65f) + f27 + (0.35f * f25 * f26), (0.5f * f25 * f26) + (f24 - (f25 * 0.5f)), (f27 + (0.65f * f25)) - ((f25 * 2.25f) * f26), this.f21275i);
            }
        } else {
            float f28 = this.f21282p;
            if (f28 <= 0.4d) {
                canvas.drawCircle(this.f21285s, this.f21286t, this.f21288v, this.f21276j);
                float f29 = this.f21285s;
                float f30 = this.f21287u;
                float f31 = this.f21286t;
                canvas.drawLine(f29 - f30, f31, f29, f31 + f30, this.f21275i);
                float f32 = this.f21285s;
                float f33 = this.f21286t;
                float f34 = this.f21287u;
                canvas.drawLine(f32, f33 + f34, f32 + f34, f33, this.f21275i);
                float f35 = this.f21285s;
                float f36 = this.f21286t;
                float f37 = this.f21287u;
                float f38 = this.f21282p;
                canvas.drawLine(f35, (f36 + f37) - (((f37 * 1.3f) / 0.4f) * f38), f35, (f36 - (1.6f * f37)) + (((f37 * 1.3f) / 0.4f) * f38), this.f21275i);
            } else if (f28 <= 0.6d) {
                canvas.drawCircle(this.f21285s, this.f21286t, this.f21288v, this.f21276j);
                canvas.drawCircle(this.f21285s, this.f21286t - (this.f21287u * 0.3f), 2.0f, this.f21275i);
                float f39 = this.f21285s;
                float f40 = this.f21287u;
                float f41 = this.f21282p;
                float f42 = this.f21286t;
                canvas.drawLine((f39 - f40) - (((f40 * 1.2f) / 0.2f) * (f41 - 0.4f)), f42, f39, (f42 + f40) - ((f40 / 0.2f) * (f41 - 0.4f)), this.f21275i);
                float f43 = this.f21285s;
                float f44 = this.f21286t;
                float f45 = this.f21287u;
                float f46 = this.f21282p;
                canvas.drawLine(f43, (f44 + f45) - ((f45 / 0.2f) * (f46 - 0.4f)), f43 + f45 + (((f45 * 1.2f) / 0.2f) * (f46 - 0.4f)), f44, this.f21275i);
            } else if (f28 <= 1.0f) {
                canvas.drawCircle(this.f21285s, this.f21286t, this.f21288v, this.f21276j);
                float f47 = this.f21285s;
                float f48 = this.f21286t;
                float f49 = this.f21287u;
                canvas.drawCircle(f47, (f48 - (f49 * 0.3f)) - (((this.f21288v - (f49 * 0.3f)) / 0.4f) * (this.f21282p - 0.6f)), 2.0f, this.f21275i);
                float f50 = this.f21285s;
                float f51 = this.f21287u;
                float f52 = this.f21286t;
                canvas.drawLine(f50 - (f51 * 2.2f), f52, f50 + (f51 * 2.2f), f52, this.f21275i);
            } else {
                canvas.drawCircle(this.f21285s, this.f21286t, this.f21288v, this.f21276j);
                canvas.drawCircle(this.f21285s, (this.f21286t - this.f21288v) - ((this.f21287u * 3.0f) * (this.f21282p - 1.0f)), 3.0f, this.f21275i);
                float f53 = this.f21285s;
                float f54 = this.f21287u;
                float f55 = this.f21286t;
                canvas.drawLine(f53 - (f54 * 2.2f), f55, f53 + (f54 * 2.2f), f55, this.f21275i);
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f21283q = i;
        this.f21284r = i2;
        float f = this.f21283q;
        this.f21285s = f / 2.0f;
        this.f21286t = this.f21284r / 2.0f;
        this.f21288v = (f * 5.0f) / 12.0f;
        float f2 = this.f21288v;
        this.f21287u = f2 / 3.0f;
        this.f21289w = (this.f21287u * 4.4f) / 12.0f;
        float f3 = this.f21285s;
        this.f21269c = f3 - (this.f21289w * 10.0f);
        float f4 = this.f21286t;
        this.f21279m = new RectF(f3 - f2, f4 - f2, f3 + f2, f4 + f2);
        float f5 = this.f21285s;
        float f6 = this.f21289w;
        this.f21280n = new RectF(f5 - (f6 * 6.0f), 0.0f, f5 + (f6 * 6.0f), this.f21284r);
    }

    public void setDownloadConfig(int i, double d, DownloadUnit downloadUnit) {
        this.f21273g = i;
        this.f21271e = d;
        this.f21274h = downloadUnit;
    }

    public void setOnDownloadStateListener(AbstractC6363f fVar) {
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
        this.f21275i = new Paint(1);
        this.f21275i.setStyle(Paint.Style.STROKE);
        this.f21275i.setStrokeCap(Paint.Cap.ROUND);
        this.f21275i.setStrokeWidth(integer);
        this.f21275i.setColor(color);
        this.f21276j = new Paint(1);
        this.f21276j.setStyle(Paint.Style.STROKE);
        this.f21276j.setStrokeCap(Paint.Cap.ROUND);
        this.f21276j.setStrokeWidth(integer2);
        this.f21276j.setColor(color2);
        this.f21277k = new Paint(1);
        this.f21277k.setColor(color3);
        this.f21277k.setTextSize(integer3);
        this.f21277k.setTextAlign(Paint.Align.CENTER);
        this.f21278l = new Path();
        this.f21272f = integer3;
        this.f21268b = 0;
        this.f21274h = f21267x;
        this.f21273g = 2000;
    }

    /* renamed from: b */
    public void m55b() {
        this.f21282p = 0.0f;
        this.f21268b = 0;
        ValueAnimator valueAnimator = this.f21281o;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f21281o.removeAllUpdateListeners();
            if (this.f21281o.isRunning()) {
                this.f21281o.cancel();
            }
            this.f21281o = null;
        }
    }

    /* renamed from: c */
    public void m53c() {
        ValueAnimator valueAnimator = this.f21281o;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f21281o.removeAllUpdateListeners();
            if (this.f21281o.isRunning()) {
                this.f21281o.cancel();
            }
            this.f21281o = null;
        }
        this.f21268b = 1;
        this.f21281o = ValueAnimator.ofFloat(1.0f, 100.0f);
        this.f21281o.setDuration(1500L);
        this.f21281o.setInterpolator(new OvershootInterpolator());
        this.f21281o.addUpdateListener(new C6358a());
        this.f21281o.addListener(new C6359b());
        this.f21281o.start();
    }

    /* renamed from: a */
    public final void m61a() {
        ValueAnimator valueAnimator = this.f21281o;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f21281o.removeAllUpdateListeners();
            if (this.f21281o.isRunning()) {
                this.f21281o.cancel();
            }
            this.f21281o = null;
        }
        if (this.f21268b == 1) {
            this.f21281o = ValueAnimator.ofFloat(1.0f, 100.0f);
            this.f21281o.setDuration(this.f21273g);
            this.f21281o.setInterpolator(new LinearInterpolator());
            this.f21281o.addUpdateListener(new C6360c());
            this.f21281o.addListener(new C6361d());
            this.f21281o.start();
        }
    }

    /* renamed from: a */
    public final String m60a(DownloadUnit downloadUnit) {
        int i = C6362e.f21298a[downloadUnit.ordinal()];
        if (i == 1) {
            return " gb";
        }
        if (i == 2) {
            return " mb";
        }
        if (i == 3) {
            return " kb";
        }
        if (i != 4) {
        }
        return " b";
    }
}
