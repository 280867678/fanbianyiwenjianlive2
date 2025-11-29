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
import com.shuyu.gsyvideoplayer.C6705R;

/* loaded from: classes2.dex */
public class ENDownloadView extends View {

    /* renamed from: a */
    public static final int f36285a = 0;

    /* renamed from: b */
    public static final int f36286b = 1;

    /* renamed from: c */
    public static final int f36287c = 2;

    /* renamed from: d */
    public static final int f36288d = 3;

    /* renamed from: f */
    private static final int f36289f = -1;

    /* renamed from: g */
    private static final int f36290g = -12959931;

    /* renamed from: h */
    private static final int f36291h = -1;

    /* renamed from: i */
    private static final int f36292i = 9;

    /* renamed from: j */
    private static final int f36293j = 9;

    /* renamed from: k */
    private static final int f36294k = 14;

    /* renamed from: l */
    private static final int f36295l = 0;

    /* renamed from: m */
    private static final int f36296m = 2;

    /* renamed from: n */
    private static final int f36297n = 2000;

    /* renamed from: o */
    private static final DownloadUnit f36298o = DownloadUnit.B;

    /* renamed from: A */
    private Path f36299A;

    /* renamed from: B */
    private RectF f36300B;

    /* renamed from: C */
    private RectF f36301C;

    /* renamed from: D */
    private float f36302D;

    /* renamed from: E */
    private float f36303E;

    /* renamed from: F */
    private float f36304F;

    /* renamed from: G */
    private float f36305G;

    /* renamed from: H */
    private float f36306H;

    /* renamed from: I */
    private float f36307I;

    /* renamed from: J */
    private float f36308J;

    /* renamed from: K */
    private float f36309K;

    /* renamed from: e */
    ValueAnimator f36310e;

    /* renamed from: p */
    private AbstractC7471a f36311p;

    /* renamed from: q */
    private int f36312q;

    /* renamed from: r */
    private float f36313r;

    /* renamed from: s */
    private double f36314s;

    /* renamed from: t */
    private double f36315t;

    /* renamed from: u */
    private int f36316u;

    /* renamed from: v */
    private int f36317v;

    /* renamed from: w */
    private DownloadUnit f36318w;

    /* renamed from: x */
    private Paint f36319x;

    /* renamed from: y */
    private Paint f36320y;

    /* renamed from: z */
    private Paint f36321z;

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
    interface AbstractC7471a {
        /* renamed from: a */
        void m1930a();

        /* renamed from: b */
        void m1929b();
    }

    public ENDownloadView(Context context) {
        super(context);
    }

    public ENDownloadView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6705R.styleable.download);
        int color = obtainStyledAttributes.getColor(C6705R.styleable.download_download_line_color, -1);
        int color2 = obtainStyledAttributes.getColor(C6705R.styleable.download_download_bg_line_color, f36290g);
        int color3 = obtainStyledAttributes.getColor(C6705R.styleable.download_download_text_color, -1);
        int integer = obtainStyledAttributes.getInteger(C6705R.styleable.download_download_line_width, 9);
        int integer2 = obtainStyledAttributes.getInteger(C6705R.styleable.download_download_bg_line_width, 9);
        int integer3 = obtainStyledAttributes.getInteger(C6705R.styleable.download_download_text_size, 14);
        obtainStyledAttributes.recycle();
        this.f36319x = new Paint(1);
        this.f36319x.setStyle(Paint.Style.STROKE);
        this.f36319x.setStrokeCap(Paint.Cap.ROUND);
        this.f36319x.setStrokeWidth(integer);
        this.f36319x.setColor(color);
        this.f36320y = new Paint(1);
        this.f36320y.setStyle(Paint.Style.STROKE);
        this.f36320y.setStrokeCap(Paint.Cap.ROUND);
        this.f36320y.setStrokeWidth(integer2);
        this.f36320y.setColor(color2);
        this.f36321z = new Paint(1);
        this.f36321z.setColor(color3);
        this.f36321z.setTextSize(integer3);
        this.f36321z.setTextAlign(Paint.Align.CENTER);
        this.f36299A = new Path();
        this.f36316u = integer3;
        this.f36312q = 0;
        this.f36318w = f36298o;
        this.f36317v = 2000;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f36303E = i;
        this.f36304F = i2;
        float f = this.f36303E;
        this.f36305G = f / 2.0f;
        this.f36306H = this.f36304F / 2.0f;
        this.f36308J = (f * 5.0f) / 12.0f;
        float f2 = this.f36308J;
        this.f36307I = f2 / 3.0f;
        this.f36309K = (this.f36307I * 4.4f) / 12.0f;
        float f3 = this.f36305G;
        this.f36313r = f3 - (this.f36309K * 10.0f);
        float f4 = this.f36306H;
        this.f36300B = new RectF(f3 - f2, f4 - f2, f3 + f2, f4 + f2);
        float f5 = this.f36305G;
        float f6 = this.f36309K;
        this.f36301C = new RectF(f5 - (f6 * 6.0f), 0.0f, f5 + (f6 * 6.0f), this.f36304F);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        switch (this.f36312q) {
            case 0:
                float f = this.f36302D;
                if (f <= 0.4d) {
                    canvas.drawCircle(this.f36305G, this.f36306H, this.f36308J, this.f36320y);
                    float f2 = this.f36305G;
                    float f3 = this.f36307I;
                    float f4 = this.f36306H;
                    canvas.drawLine(f2 - f3, f4, f2, f4 + f3, this.f36319x);
                    float f5 = this.f36305G;
                    float f6 = this.f36306H;
                    float f7 = this.f36307I;
                    canvas.drawLine(f5, f6 + f7, f5 + f7, f6, this.f36319x);
                    float f8 = this.f36305G;
                    float f9 = this.f36306H;
                    float f10 = this.f36307I;
                    float f11 = this.f36302D;
                    canvas.drawLine(f8, (f9 + f10) - (((f10 * 1.3f) / 0.4f) * f11), f8, (f9 - (1.6f * f10)) + (((f10 * 1.3f) / 0.4f) * f11), this.f36319x);
                    return;
                } else if (f <= 0.6d) {
                    canvas.drawCircle(this.f36305G, this.f36306H, this.f36308J, this.f36320y);
                    canvas.drawCircle(this.f36305G, this.f36306H - (this.f36307I * 0.3f), 2.0f, this.f36319x);
                    float f12 = this.f36305G;
                    float f13 = this.f36307I;
                    float f14 = this.f36302D;
                    float f15 = this.f36306H;
                    canvas.drawLine((f12 - f13) - (((f13 * 1.2f) / 0.2f) * (f14 - 0.4f)), f15, f12, (f15 + f13) - ((f13 / 0.2f) * (f14 - 0.4f)), this.f36319x);
                    float f16 = this.f36305G;
                    float f17 = this.f36306H;
                    float f18 = this.f36307I;
                    float f19 = this.f36302D;
                    canvas.drawLine(f16, (f17 + f18) - ((f18 / 0.2f) * (f19 - 0.4f)), f16 + f18 + (((f18 * 1.2f) / 0.2f) * (f19 - 0.4f)), f17, this.f36319x);
                    return;
                } else if (f <= 1.0f) {
                    canvas.drawCircle(this.f36305G, this.f36306H, this.f36308J, this.f36320y);
                    float f20 = this.f36305G;
                    float f21 = this.f36306H;
                    float f22 = this.f36307I;
                    canvas.drawCircle(f20, (f21 - (f22 * 0.3f)) - (((this.f36308J - (f22 * 0.3f)) / 0.4f) * (this.f36302D - 0.6f)), 2.0f, this.f36319x);
                    float f23 = this.f36305G;
                    float f24 = this.f36307I;
                    float f25 = this.f36306H;
                    canvas.drawLine(f23 - (f24 * 2.2f), f25, f23 + (f24 * 2.2f), f25, this.f36319x);
                    return;
                } else {
                    canvas.drawCircle(this.f36305G, this.f36306H, this.f36308J, this.f36320y);
                    canvas.drawCircle(this.f36305G, (this.f36306H - this.f36308J) - ((this.f36307I * 3.0f) * (this.f36302D - 1.0f)), 3.0f, this.f36319x);
                    float f26 = this.f36305G;
                    float f27 = this.f36307I;
                    float f28 = this.f36306H;
                    canvas.drawLine(f26 - (f27 * 2.2f), f28, f26 + (f27 * 2.2f), f28, this.f36319x);
                    return;
                }
            case 1:
                float f29 = this.f36302D;
                if (f29 <= 0.2d) {
                    this.f36321z.setTextSize((this.f36316u / 0.2f) * f29);
                }
                canvas.drawCircle(this.f36305G, this.f36306H, this.f36308J, this.f36320y);
                canvas.drawArc(this.f36300B, -90.0f, this.f36302D * 359.99f, false, this.f36319x);
                this.f36299A.reset();
                this.f36313r += 2.0f;
                float f30 = this.f36313r;
                float f31 = this.f36305G;
                float f32 = this.f36309K;
                if (f30 > f31 - (6.0f * f32)) {
                    this.f36313r = f31 - (f32 * 10.0f);
                }
                this.f36299A.moveTo(this.f36313r, this.f36306H);
                for (int i = 0; i < 4; i++) {
                    Path path = this.f36299A;
                    float f33 = this.f36309K;
                    path.rQuadTo(f33, (-(1.0f - this.f36302D)) * f33, f33 * 2.0f, 0.0f);
                    Path path2 = this.f36299A;
                    float f34 = this.f36309K;
                    path2.rQuadTo(f34, (1.0f - this.f36302D) * f34, f34 * 2.0f, 0.0f);
                }
                canvas.save();
                canvas.clipRect(this.f36301C);
                canvas.drawPath(this.f36299A, this.f36319x);
                canvas.restore();
                if (this.f36318w != DownloadUnit.NONE) {
                    int i2 = (this.f36314s > 0.0d ? 1 : (this.f36314s == 0.0d ? 0 : -1));
                    return;
                }
                return;
            case 2:
                canvas.drawCircle(this.f36305G, this.f36306H, this.f36308J, this.f36319x);
                float f35 = this.f36302D;
                if (f35 <= 0.5d) {
                    Paint paint = this.f36321z;
                    int i3 = this.f36316u;
                    paint.setTextSize(i3 - ((i3 / 0.2f) * f35));
                } else {
                    this.f36321z.setTextSize(0.0f);
                }
                if (this.f36318w != DownloadUnit.NONE && this.f36314s > 0.0d) {
                    canvas.drawText(String.format("%.2f", Double.valueOf(this.f36314s)) + m1943a(this.f36318w), this.f36305G, this.f36306H + (this.f36307I * 1.4f), this.f36321z);
                }
                float f36 = this.f36305G;
                float f37 = this.f36307I;
                float f38 = this.f36302D;
                float f39 = this.f36306H;
                canvas.drawLine((f36 - (f37 * 2.2f)) + (1.2f * f37 * f38), f39, f36 - (f37 * 0.5f), f39 + (f37 * 0.5f * f38 * 1.3f), this.f36319x);
                float f40 = this.f36305G;
                float f41 = this.f36307I;
                float f42 = this.f36306H;
                float f43 = this.f36302D;
                canvas.drawLine(f40 - (f41 * 0.5f), f42 + (0.5f * f41 * f43 * 1.3f), (f40 + (2.2f * f41)) - (f41 * f43), f42 - ((f41 * f43) * 1.3f), this.f36319x);
                return;
            case 3:
                canvas.drawCircle(this.f36305G, this.f36306H, this.f36308J, this.f36320y);
                float f44 = this.f36305G;
                float f45 = this.f36307I;
                float f46 = this.f36306H;
                float f47 = this.f36302D;
                canvas.drawLine(f44 - f45, f46, (f45 * 0.5f * f47) + (f44 - (f45 * 0.5f)), (f45 * 0.65f) + f46 + (f45 * 0.35f * f47), this.f36319x);
                float f48 = this.f36305G;
                float f49 = this.f36307I;
                float f50 = this.f36302D;
                float f51 = this.f36306H;
                canvas.drawLine((f48 - (f49 * 0.5f)) + (f49 * 0.5f * f50), (f49 * 0.65f) + f51 + (f49 * 0.35f * f50), (f48 + (1.2f * f49)) - ((0.2f * f49) * f50), (f51 - (f49 * 1.3f)) + (f49 * 1.3f * f50), this.f36319x);
                float f52 = this.f36305G;
                float f53 = this.f36307I;
                float f54 = this.f36302D;
                float f55 = this.f36306H;
                canvas.drawLine((f52 - (f53 * 0.5f)) + (f53 * 0.5f * f54), (f53 * 0.65f) + f55 + (0.35f * f53 * f54), (f52 - (f53 * 0.5f)) + (0.5f * f53 * f54), (f55 + (0.65f * f53)) - ((f53 * 2.25f) * f54), this.f36319x);
                return;
            default:
                return;
        }
    }

    /* renamed from: a */
    public void m1945a() {
        ValueAnimator valueAnimator = this.f36310e;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f36310e.removeAllUpdateListeners();
            if (this.f36310e.isRunning()) {
                this.f36310e.cancel();
            }
            this.f36310e = null;
        }
    }

    /* renamed from: b */
    public void m1938b() {
        ValueAnimator valueAnimator = this.f36310e;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f36310e.removeAllUpdateListeners();
            if (this.f36310e.isRunning()) {
                this.f36310e.cancel();
            }
            this.f36310e = null;
        }
        this.f36312q = 1;
        this.f36310e = ValueAnimator.ofFloat(1.0f, 100.0f);
        this.f36310e.setDuration(1500L);
        this.f36310e.setInterpolator(new OvershootInterpolator());
        this.f36310e.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: moe.codeest.enviews.ENDownloadView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                ENDownloadView.this.f36302D = valueAnimator2.getAnimatedFraction();
                ENDownloadView.this.invalidate();
            }
        });
        this.f36310e.addListener(new AnimatorListenerAdapter() { // from class: moe.codeest.enviews.ENDownloadView.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ENDownloadView.this.f36312q = 1;
                ENDownloadView.this.m1934d();
            }
        });
        this.f36310e.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m1934d() {
        ValueAnimator valueAnimator = this.f36310e;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f36310e.removeAllUpdateListeners();
            if (this.f36310e.isRunning()) {
                this.f36310e.cancel();
            }
            this.f36310e = null;
        }
        if (this.f36312q == 1) {
            this.f36310e = ValueAnimator.ofFloat(1.0f, 100.0f);
            this.f36310e.setDuration(this.f36317v);
            this.f36310e.setInterpolator(new LinearInterpolator());
            this.f36310e.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: moe.codeest.enviews.ENDownloadView.3
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    ENDownloadView.this.f36302D = valueAnimator2.getAnimatedFraction();
                    if (ENDownloadView.this.f36318w != DownloadUnit.NONE && ENDownloadView.this.f36315t > 0.0d) {
                        ENDownloadView eNDownloadView = ENDownloadView.this;
                        eNDownloadView.f36314s = eNDownloadView.f36302D * ENDownloadView.this.f36315t;
                    }
                    ENDownloadView.this.invalidate();
                }
            });
            this.f36310e.addListener(new AnimatorListenerAdapter() { // from class: moe.codeest.enviews.ENDownloadView.4
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    ENDownloadView.this.f36312q = 1;
                    ENDownloadView.this.m1934d();
                }
            });
            this.f36310e.start();
        }
    }

    /* renamed from: e */
    private void m1932e() {
        ValueAnimator valueAnimator = this.f36310e;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f36310e.removeAllUpdateListeners();
            if (this.f36310e.isRunning()) {
                this.f36310e.cancel();
            }
            this.f36310e = null;
        }
        this.f36310e = ValueAnimator.ofFloat(1.0f, 100.0f);
        this.f36310e.setDuration(700L);
        this.f36310e.setInterpolator(new OvershootInterpolator());
        this.f36310e.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: moe.codeest.enviews.ENDownloadView.5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                ENDownloadView.this.f36302D = valueAnimator2.getAnimatedFraction();
                ENDownloadView.this.invalidate();
            }
        });
        this.f36310e.addListener(new AnimatorListenerAdapter() { // from class: moe.codeest.enviews.ENDownloadView.6
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ENDownloadView.this.f36302D = 0.0f;
                ENDownloadView.this.f36312q = 3;
                if (ENDownloadView.this.f36311p != null) {
                    ENDownloadView.this.f36311p.m1930a();
                }
            }
        });
        this.f36310e.start();
    }

    /* renamed from: c */
    public void m1936c() {
        this.f36302D = 0.0f;
        this.f36312q = 0;
        ValueAnimator valueAnimator = this.f36310e;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f36310e.removeAllUpdateListeners();
            if (this.f36310e.isRunning()) {
                this.f36310e.cancel();
            }
            this.f36310e = null;
        }
    }

    /* renamed from: a */
    private String m1943a(DownloadUnit downloadUnit) {
        switch (downloadUnit) {
            case GB:
                return " gb";
            case MB:
                return " mb";
            case KB:
                return " kb";
            case B:
                return " b";
            default:
                return " b";
        }
    }

    /* renamed from: a */
    public void m1944a(int i, double d, DownloadUnit downloadUnit) {
        this.f36317v = i;
        this.f36315t = d;
        this.f36318w = downloadUnit;
    }

    public int getCurrentState() {
        return this.f36312q;
    }

    public void setOnDownloadStateListener(AbstractC7471a aVar) {
        this.f36311p = aVar;
    }
}
