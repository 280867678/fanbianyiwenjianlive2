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
import com.shuyu.gsyvideoplayer.C11627R;

/* loaded from: classes.dex */
public class ENDownloadView extends View {

    /* renamed from: a */
    public static final int f61072a = 0;

    /* renamed from: b */
    public static final int f61073b = 1;

    /* renamed from: c */
    public static final int f61074c = 2;

    /* renamed from: d */
    public static final int f61075d = 3;

    /* renamed from: f */
    private static final int f61076f = -1;

    /* renamed from: g */
    private static final int f61077g = -12959931;

    /* renamed from: h */
    private static final int f61078h = -1;

    /* renamed from: i */
    private static final int f61079i = 9;

    /* renamed from: j */
    private static final int f61080j = 9;

    /* renamed from: k */
    private static final int f61081k = 14;

    /* renamed from: l */
    private static final int f61082l = 0;

    /* renamed from: m */
    private static final int f61083m = 2;

    /* renamed from: n */
    private static final int f61084n = 2000;

    /* renamed from: o */
    private static final DownloadUnit f61085o = DownloadUnit.B;

    /* renamed from: A */
    private Path f61086A;

    /* renamed from: B */
    private RectF f61087B;

    /* renamed from: C */
    private RectF f61088C;

    /* renamed from: D */
    private float f61089D;

    /* renamed from: E */
    private float f61090E;

    /* renamed from: F */
    private float f61091F;

    /* renamed from: G */
    private float f61092G;

    /* renamed from: H */
    private float f61093H;

    /* renamed from: I */
    private float f61094I;

    /* renamed from: J */
    private float f61095J;

    /* renamed from: K */
    private float f61096K;

    /* renamed from: e */
    ValueAnimator f61097e;

    /* renamed from: p */
    private AbstractC19933a f61098p;

    /* renamed from: q */
    private int f61099q;

    /* renamed from: r */
    private float f61100r;

    /* renamed from: s */
    private double f61101s;

    /* renamed from: t */
    private double f61102t;

    /* renamed from: u */
    private int f61103u;

    /* renamed from: v */
    private int f61104v;

    /* renamed from: w */
    private DownloadUnit f61105w;

    /* renamed from: x */
    private Paint f61106x;

    /* renamed from: y */
    private Paint f61107y;

    /* renamed from: z */
    private Paint f61108z;

    /* loaded from: classes.dex */
    public enum DownloadUnit {
        GB,
        MB,
        KB,
        B,
        NONE
    }

    /* renamed from: moe.codeest.enviews.ENDownloadView$a */
    /* loaded from: classes.dex */
    interface AbstractC19933a {
        /* renamed from: a */
        void m8705a();

        /* renamed from: b */
        void m8704b();
    }

    public ENDownloadView(Context context) {
        super(context);
    }

    public ENDownloadView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C11627R.styleable.download);
        int color = obtainStyledAttributes.getColor(C11627R.styleable.download_download_line_color, -1);
        int color2 = obtainStyledAttributes.getColor(C11627R.styleable.download_download_bg_line_color, f61077g);
        int color3 = obtainStyledAttributes.getColor(C11627R.styleable.download_download_text_color, -1);
        int integer = obtainStyledAttributes.getInteger(C11627R.styleable.download_download_line_width, 9);
        int integer2 = obtainStyledAttributes.getInteger(C11627R.styleable.download_download_bg_line_width, 9);
        int integer3 = obtainStyledAttributes.getInteger(C11627R.styleable.download_download_text_size, 14);
        obtainStyledAttributes.recycle();
        this.f61106x = new Paint(1);
        this.f61106x.setStyle(Paint.Style.STROKE);
        this.f61106x.setStrokeCap(Paint.Cap.ROUND);
        this.f61106x.setStrokeWidth(integer);
        this.f61106x.setColor(color);
        this.f61107y = new Paint(1);
        this.f61107y.setStyle(Paint.Style.STROKE);
        this.f61107y.setStrokeCap(Paint.Cap.ROUND);
        this.f61107y.setStrokeWidth(integer2);
        this.f61107y.setColor(color2);
        this.f61108z = new Paint(1);
        this.f61108z.setColor(color3);
        this.f61108z.setTextSize(integer3);
        this.f61108z.setTextAlign(Paint.Align.CENTER);
        this.f61086A = new Path();
        this.f61103u = integer3;
        this.f61099q = 0;
        this.f61105w = f61085o;
        this.f61104v = 2000;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f61090E = i;
        this.f61091F = i2;
        float f = this.f61090E;
        this.f61092G = f / 2.0f;
        this.f61093H = this.f61091F / 2.0f;
        this.f61095J = (f * 5.0f) / 12.0f;
        float f2 = this.f61095J;
        this.f61094I = f2 / 3.0f;
        this.f61096K = (this.f61094I * 4.4f) / 12.0f;
        float f3 = this.f61092G;
        this.f61100r = f3 - (this.f61096K * 10.0f);
        float f4 = this.f61093H;
        this.f61087B = new RectF(f3 - f2, f4 - f2, f3 + f2, f4 + f2);
        float f5 = this.f61092G;
        float f6 = this.f61096K;
        this.f61088C = new RectF(f5 - (f6 * 6.0f), 0.0f, f5 + (f6 * 6.0f), this.f61091F);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = this.f61099q;
        if (i != 0) {
            if (i == 1) {
                float f = this.f61089D;
                if (f <= 0.2d) {
                    this.f61108z.setTextSize((this.f61103u / 0.2f) * f);
                }
                canvas.drawCircle(this.f61092G, this.f61093H, this.f61095J, this.f61107y);
                canvas.drawArc(this.f61087B, -90.0f, this.f61089D * 359.99f, false, this.f61106x);
                this.f61086A.reset();
                this.f61100r += 2.0f;
                float f2 = this.f61100r;
                float f3 = this.f61092G;
                float f4 = this.f61096K;
                if (f2 > f3 - (6.0f * f4)) {
                    this.f61100r = f3 - (f4 * 10.0f);
                }
                this.f61086A.moveTo(this.f61100r, this.f61093H);
                for (int i2 = 0; i2 < 4; i2++) {
                    Path path = this.f61086A;
                    float f5 = this.f61096K;
                    path.rQuadTo(f5, (-(1.0f - this.f61089D)) * f5, f5 * 2.0f, 0.0f);
                    Path path2 = this.f61086A;
                    float f6 = this.f61096K;
                    path2.rQuadTo(f6, (1.0f - this.f61089D) * f6, f6 * 2.0f, 0.0f);
                }
                canvas.save();
                canvas.clipRect(this.f61088C);
                canvas.drawPath(this.f61086A, this.f61106x);
                canvas.restore();
                if (this.f61105w != DownloadUnit.NONE) {
                    int i3 = (this.f61101s > 0.0d ? 1 : (this.f61101s == 0.0d ? 0 : -1));
                }
            } else if (i == 2) {
                canvas.drawCircle(this.f61092G, this.f61093H, this.f61095J, this.f61106x);
                float f7 = this.f61089D;
                if (f7 <= 0.5d) {
                    Paint paint = this.f61108z;
                    int i4 = this.f61103u;
                    paint.setTextSize(i4 - ((i4 / 0.2f) * f7));
                } else {
                    this.f61108z.setTextSize(0.0f);
                }
                if (this.f61105w != DownloadUnit.NONE && this.f61101s > 0.0d) {
                    canvas.drawText(String.format("%.2f", Double.valueOf(this.f61101s)) + m8718a(this.f61105w), this.f61092G, this.f61093H + (this.f61094I * 1.4f), this.f61108z);
                }
                float f8 = this.f61092G;
                float f9 = this.f61094I;
                float f10 = this.f61089D;
                float f11 = this.f61093H;
                canvas.drawLine((f8 - (f9 * 2.2f)) + (1.2f * f9 * f10), f11, f8 - (f9 * 0.5f), f11 + (f9 * 0.5f * f10 * 1.3f), this.f61106x);
                float f12 = this.f61092G;
                float f13 = this.f61094I;
                float f14 = this.f61093H;
                float f15 = this.f61089D;
                canvas.drawLine(f12 - (f13 * 0.5f), f14 + (0.5f * f13 * f15 * 1.3f), (f12 + (2.2f * f13)) - (f13 * f15), f14 - ((f13 * f15) * 1.3f), this.f61106x);
            } else if (i == 3) {
                canvas.drawCircle(this.f61092G, this.f61093H, this.f61095J, this.f61107y);
                float f16 = this.f61092G;
                float f17 = this.f61094I;
                float f18 = this.f61093H;
                float f19 = this.f61089D;
                canvas.drawLine(f16 - f17, f18, (f17 * 0.5f * f19) + (f16 - (f17 * 0.5f)), (f17 * 0.65f) + f18 + (f17 * 0.35f * f19), this.f61106x);
                float f20 = this.f61092G;
                float f21 = this.f61094I;
                float f22 = this.f61089D;
                float f23 = this.f61093H;
                canvas.drawLine((f20 - (f21 * 0.5f)) + (f21 * 0.5f * f22), (f21 * 0.65f) + f23 + (f21 * 0.35f * f22), (f20 + (1.2f * f21)) - ((0.2f * f21) * f22), (f23 - (f21 * 1.3f)) + (f21 * 1.3f * f22), this.f61106x);
                float f24 = this.f61092G;
                float f25 = this.f61094I;
                float f26 = this.f61089D;
                float f27 = this.f61093H;
                canvas.drawLine((f24 - (f25 * 0.5f)) + (f25 * 0.5f * f26), (f25 * 0.65f) + f27 + (0.35f * f25 * f26), (0.5f * f25 * f26) + (f24 - (f25 * 0.5f)), (f27 + (0.65f * f25)) - ((f25 * 2.25f) * f26), this.f61106x);
            }
        } else {
            float f28 = this.f61089D;
            if (f28 <= 0.4d) {
                canvas.drawCircle(this.f61092G, this.f61093H, this.f61095J, this.f61107y);
                float f29 = this.f61092G;
                float f30 = this.f61094I;
                float f31 = this.f61093H;
                canvas.drawLine(f29 - f30, f31, f29, f31 + f30, this.f61106x);
                float f32 = this.f61092G;
                float f33 = this.f61093H;
                float f34 = this.f61094I;
                canvas.drawLine(f32, f33 + f34, f32 + f34, f33, this.f61106x);
                float f35 = this.f61092G;
                float f36 = this.f61093H;
                float f37 = this.f61094I;
                float f38 = this.f61089D;
                canvas.drawLine(f35, (f36 + f37) - (((f37 * 1.3f) / 0.4f) * f38), f35, (f36 - (1.6f * f37)) + (((f37 * 1.3f) / 0.4f) * f38), this.f61106x);
            } else if (f28 <= 0.6d) {
                canvas.drawCircle(this.f61092G, this.f61093H, this.f61095J, this.f61107y);
                canvas.drawCircle(this.f61092G, this.f61093H - (this.f61094I * 0.3f), 2.0f, this.f61106x);
                float f39 = this.f61092G;
                float f40 = this.f61094I;
                float f41 = this.f61089D;
                float f42 = this.f61093H;
                canvas.drawLine((f39 - f40) - (((f40 * 1.2f) / 0.2f) * (f41 - 0.4f)), f42, f39, (f42 + f40) - ((f40 / 0.2f) * (f41 - 0.4f)), this.f61106x);
                float f43 = this.f61092G;
                float f44 = this.f61093H;
                float f45 = this.f61094I;
                float f46 = this.f61089D;
                canvas.drawLine(f43, (f44 + f45) - ((f45 / 0.2f) * (f46 - 0.4f)), f43 + f45 + (((f45 * 1.2f) / 0.2f) * (f46 - 0.4f)), f44, this.f61106x);
            } else if (f28 <= 1.0f) {
                canvas.drawCircle(this.f61092G, this.f61093H, this.f61095J, this.f61107y);
                float f47 = this.f61092G;
                float f48 = this.f61093H;
                float f49 = this.f61094I;
                canvas.drawCircle(f47, (f48 - (f49 * 0.3f)) - (((this.f61095J - (f49 * 0.3f)) / 0.4f) * (this.f61089D - 0.6f)), 2.0f, this.f61106x);
                float f50 = this.f61092G;
                float f51 = this.f61094I;
                float f52 = this.f61093H;
                canvas.drawLine(f50 - (f51 * 2.2f), f52, f50 + (f51 * 2.2f), f52, this.f61106x);
            } else {
                canvas.drawCircle(this.f61092G, this.f61093H, this.f61095J, this.f61107y);
                canvas.drawCircle(this.f61092G, (this.f61093H - this.f61095J) - ((this.f61094I * 3.0f) * (this.f61089D - 1.0f)), 3.0f, this.f61106x);
                float f53 = this.f61092G;
                float f54 = this.f61094I;
                float f55 = this.f61093H;
                canvas.drawLine(f53 - (f54 * 2.2f), f55, f53 + (f54 * 2.2f), f55, this.f61106x);
            }
        }
    }

    /* renamed from: a */
    public void m8719a() {
        ValueAnimator valueAnimator = this.f61097e;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f61097e.removeAllUpdateListeners();
            if (this.f61097e.isRunning()) {
                this.f61097e.cancel();
            }
            this.f61097e = null;
        }
    }

    /* renamed from: b */
    public void m8713b() {
        ValueAnimator valueAnimator = this.f61097e;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f61097e.removeAllUpdateListeners();
            if (this.f61097e.isRunning()) {
                this.f61097e.cancel();
            }
            this.f61097e = null;
        }
        this.f61099q = 1;
        this.f61097e = ValueAnimator.ofFloat(1.0f, 100.0f);
        this.f61097e.setDuration(1500L);
        this.f61097e.setInterpolator(new OvershootInterpolator());
        this.f61097e.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: moe.codeest.enviews.ENDownloadView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                ENDownloadView.this.f61089D = valueAnimator2.getAnimatedFraction();
                ENDownloadView.this.invalidate();
            }
        });
        this.f61097e.addListener(new AnimatorListenerAdapter() { // from class: moe.codeest.enviews.ENDownloadView.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ENDownloadView.this.f61099q = 1;
                ENDownloadView.this.m8709d();
            }
        });
        this.f61097e.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m8709d() {
        ValueAnimator valueAnimator = this.f61097e;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f61097e.removeAllUpdateListeners();
            if (this.f61097e.isRunning()) {
                this.f61097e.cancel();
            }
            this.f61097e = null;
        }
        if (this.f61099q == 1) {
            this.f61097e = ValueAnimator.ofFloat(1.0f, 100.0f);
            this.f61097e.setDuration(this.f61104v);
            this.f61097e.setInterpolator(new LinearInterpolator());
            this.f61097e.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: moe.codeest.enviews.ENDownloadView.3
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    ENDownloadView.this.f61089D = valueAnimator2.getAnimatedFraction();
                    if (ENDownloadView.this.f61105w != DownloadUnit.NONE && ENDownloadView.this.f61102t > 0.0d) {
                        ENDownloadView eNDownloadView = ENDownloadView.this;
                        double d = eNDownloadView.f61089D;
                        double d2 = ENDownloadView.this.f61102t;
                        Double.isNaN(d);
                        eNDownloadView.f61101s = d * d2;
                    }
                    ENDownloadView.this.invalidate();
                }
            });
            this.f61097e.addListener(new AnimatorListenerAdapter() { // from class: moe.codeest.enviews.ENDownloadView.4
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    ENDownloadView.this.f61099q = 1;
                    ENDownloadView.this.m8709d();
                }
            });
            this.f61097e.start();
        }
    }

    /* renamed from: e */
    private void m8707e() {
        ValueAnimator valueAnimator = this.f61097e;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f61097e.removeAllUpdateListeners();
            if (this.f61097e.isRunning()) {
                this.f61097e.cancel();
            }
            this.f61097e = null;
        }
        this.f61097e = ValueAnimator.ofFloat(1.0f, 100.0f);
        this.f61097e.setDuration(700L);
        this.f61097e.setInterpolator(new OvershootInterpolator());
        this.f61097e.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: moe.codeest.enviews.ENDownloadView.5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                ENDownloadView.this.f61089D = valueAnimator2.getAnimatedFraction();
                ENDownloadView.this.invalidate();
            }
        });
        this.f61097e.addListener(new AnimatorListenerAdapter() { // from class: moe.codeest.enviews.ENDownloadView.6
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ENDownloadView.this.f61089D = 0.0f;
                ENDownloadView.this.f61099q = 3;
                if (ENDownloadView.this.f61098p != null) {
                    ENDownloadView.this.f61098p.m8705a();
                }
            }
        });
        this.f61097e.start();
    }

    /* renamed from: c */
    public void m8711c() {
        this.f61089D = 0.0f;
        this.f61099q = 0;
        ValueAnimator valueAnimator = this.f61097e;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f61097e.removeAllUpdateListeners();
            if (this.f61097e.isRunning()) {
                this.f61097e.cancel();
            }
            this.f61097e = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: moe.codeest.enviews.ENDownloadView$7 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C199327 {

        /* renamed from: a */
        static final /* synthetic */ int[] f61115a = new int[DownloadUnit.values().length];

        static {
            try {
                f61115a[DownloadUnit.GB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f61115a[DownloadUnit.MB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f61115a[DownloadUnit.KB.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f61115a[DownloadUnit.B.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: a */
    private String m8718a(DownloadUnit downloadUnit) {
        int i = C199327.f61115a[downloadUnit.ordinal()];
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

    public void setDownloadConfig(int i, double d, DownloadUnit downloadUnit) {
        this.f61104v = i;
        this.f61102t = d;
        this.f61105w = downloadUnit;
    }

    public int getCurrentState() {
        return this.f61099q;
    }

    public void setOnDownloadStateListener(AbstractC19933a aVar) {
        this.f61098p = aVar;
    }
}
