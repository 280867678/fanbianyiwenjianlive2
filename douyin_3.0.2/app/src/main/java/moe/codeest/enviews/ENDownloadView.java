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
import com.shuyu.gsyvideoplayer.C5633R;

/* loaded from: classes2.dex */
public class ENDownloadView extends View {

    /* renamed from: a */
    public static final int f32767a = 0;

    /* renamed from: b */
    public static final int f32768b = 1;

    /* renamed from: c */
    public static final int f32769c = 2;

    /* renamed from: d */
    public static final int f32770d = 3;

    /* renamed from: f */
    private static final int f32771f = -1;

    /* renamed from: g */
    private static final int f32772g = -12959931;

    /* renamed from: h */
    private static final int f32773h = -1;

    /* renamed from: i */
    private static final int f32774i = 9;

    /* renamed from: j */
    private static final int f32775j = 9;

    /* renamed from: k */
    private static final int f32776k = 14;

    /* renamed from: l */
    private static final int f32777l = 0;

    /* renamed from: m */
    private static final int f32778m = 2;

    /* renamed from: n */
    private static final int f32779n = 2000;

    /* renamed from: o */
    private static final DownloadUnit f32780o = DownloadUnit.B;

    /* renamed from: A */
    private Path f32781A;

    /* renamed from: B */
    private RectF f32782B;

    /* renamed from: C */
    private RectF f32783C;

    /* renamed from: D */
    private float f32784D;

    /* renamed from: E */
    private float f32785E;

    /* renamed from: F */
    private float f32786F;

    /* renamed from: G */
    private float f32787G;

    /* renamed from: H */
    private float f32788H;

    /* renamed from: I */
    private float f32789I;

    /* renamed from: J */
    private float f32790J;

    /* renamed from: K */
    private float f32791K;

    /* renamed from: e */
    ValueAnimator f32792e;

    /* renamed from: p */
    private AbstractC6403a f32793p;

    /* renamed from: q */
    private int f32794q;

    /* renamed from: r */
    private float f32795r;

    /* renamed from: s */
    private double f32796s;

    /* renamed from: t */
    private double f32797t;

    /* renamed from: u */
    private int f32798u;

    /* renamed from: v */
    private int f32799v;

    /* renamed from: w */
    private DownloadUnit f32800w;

    /* renamed from: x */
    private Paint f32801x;

    /* renamed from: y */
    private Paint f32802y;

    /* renamed from: z */
    private Paint f32803z;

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
    interface AbstractC6403a {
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
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5633R.styleable.download);
        int color = obtainStyledAttributes.getColor(C5633R.styleable.download_download_line_color, -1);
        int color2 = obtainStyledAttributes.getColor(C5633R.styleable.download_download_bg_line_color, f32772g);
        int color3 = obtainStyledAttributes.getColor(C5633R.styleable.download_download_text_color, -1);
        int integer = obtainStyledAttributes.getInteger(C5633R.styleable.download_download_line_width, 9);
        int integer2 = obtainStyledAttributes.getInteger(C5633R.styleable.download_download_bg_line_width, 9);
        int integer3 = obtainStyledAttributes.getInteger(C5633R.styleable.download_download_text_size, 14);
        obtainStyledAttributes.recycle();
        this.f32801x = new Paint(1);
        this.f32801x.setStyle(Paint.Style.STROKE);
        this.f32801x.setStrokeCap(Paint.Cap.ROUND);
        this.f32801x.setStrokeWidth(integer);
        this.f32801x.setColor(color);
        this.f32802y = new Paint(1);
        this.f32802y.setStyle(Paint.Style.STROKE);
        this.f32802y.setStrokeCap(Paint.Cap.ROUND);
        this.f32802y.setStrokeWidth(integer2);
        this.f32802y.setColor(color2);
        this.f32803z = new Paint(1);
        this.f32803z.setColor(color3);
        this.f32803z.setTextSize(integer3);
        this.f32803z.setTextAlign(Paint.Align.CENTER);
        this.f32781A = new Path();
        this.f32798u = integer3;
        this.f32794q = 0;
        this.f32800w = f32780o;
        this.f32799v = 2000;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f32785E = i;
        this.f32786F = i2;
        float f = this.f32785E;
        this.f32787G = f / 2.0f;
        this.f32788H = this.f32786F / 2.0f;
        this.f32790J = (f * 5.0f) / 12.0f;
        float f2 = this.f32790J;
        this.f32789I = f2 / 3.0f;
        this.f32791K = (this.f32789I * 4.4f) / 12.0f;
        float f3 = this.f32787G;
        this.f32795r = f3 - (this.f32791K * 10.0f);
        float f4 = this.f32788H;
        this.f32782B = new RectF(f3 - f2, f4 - f2, f3 + f2, f4 + f2);
        float f5 = this.f32787G;
        float f6 = this.f32791K;
        this.f32783C = new RectF(f5 - (f6 * 6.0f), 0.0f, f5 + (f6 * 6.0f), this.f32786F);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        switch (this.f32794q) {
            case 0:
                float f = this.f32784D;
                if (f <= 0.4d) {
                    canvas.drawCircle(this.f32787G, this.f32788H, this.f32790J, this.f32802y);
                    float f2 = this.f32787G;
                    float f3 = this.f32789I;
                    float f4 = this.f32788H;
                    canvas.drawLine(f2 - f3, f4, f2, f4 + f3, this.f32801x);
                    float f5 = this.f32787G;
                    float f6 = this.f32788H;
                    float f7 = this.f32789I;
                    canvas.drawLine(f5, f6 + f7, f5 + f7, f6, this.f32801x);
                    float f8 = this.f32787G;
                    float f9 = this.f32788H;
                    float f10 = this.f32789I;
                    float f11 = this.f32784D;
                    canvas.drawLine(f8, (f9 + f10) - (((f10 * 1.3f) / 0.4f) * f11), f8, (f9 - (1.6f * f10)) + (((f10 * 1.3f) / 0.4f) * f11), this.f32801x);
                    return;
                } else if (f <= 0.6d) {
                    canvas.drawCircle(this.f32787G, this.f32788H, this.f32790J, this.f32802y);
                    canvas.drawCircle(this.f32787G, this.f32788H - (this.f32789I * 0.3f), 2.0f, this.f32801x);
                    float f12 = this.f32787G;
                    float f13 = this.f32789I;
                    float f14 = this.f32784D;
                    float f15 = this.f32788H;
                    canvas.drawLine((f12 - f13) - (((f13 * 1.2f) / 0.2f) * (f14 - 0.4f)), f15, f12, (f15 + f13) - ((f13 / 0.2f) * (f14 - 0.4f)), this.f32801x);
                    float f16 = this.f32787G;
                    float f17 = this.f32788H;
                    float f18 = this.f32789I;
                    float f19 = this.f32784D;
                    canvas.drawLine(f16, (f17 + f18) - ((f18 / 0.2f) * (f19 - 0.4f)), f16 + f18 + (((f18 * 1.2f) / 0.2f) * (f19 - 0.4f)), f17, this.f32801x);
                    return;
                } else if (f <= 1.0f) {
                    canvas.drawCircle(this.f32787G, this.f32788H, this.f32790J, this.f32802y);
                    float f20 = this.f32787G;
                    float f21 = this.f32788H;
                    float f22 = this.f32789I;
                    canvas.drawCircle(f20, (f21 - (f22 * 0.3f)) - (((this.f32790J - (f22 * 0.3f)) / 0.4f) * (this.f32784D - 0.6f)), 2.0f, this.f32801x);
                    float f23 = this.f32787G;
                    float f24 = this.f32789I;
                    float f25 = this.f32788H;
                    canvas.drawLine(f23 - (f24 * 2.2f), f25, f23 + (f24 * 2.2f), f25, this.f32801x);
                    return;
                } else {
                    canvas.drawCircle(this.f32787G, this.f32788H, this.f32790J, this.f32802y);
                    canvas.drawCircle(this.f32787G, (this.f32788H - this.f32790J) - ((this.f32789I * 3.0f) * (this.f32784D - 1.0f)), 3.0f, this.f32801x);
                    float f26 = this.f32787G;
                    float f27 = this.f32789I;
                    float f28 = this.f32788H;
                    canvas.drawLine(f26 - (f27 * 2.2f), f28, f26 + (f27 * 2.2f), f28, this.f32801x);
                    return;
                }
            case 1:
                float f29 = this.f32784D;
                if (f29 <= 0.2d) {
                    this.f32803z.setTextSize((this.f32798u / 0.2f) * f29);
                }
                canvas.drawCircle(this.f32787G, this.f32788H, this.f32790J, this.f32802y);
                canvas.drawArc(this.f32782B, -90.0f, this.f32784D * 359.99f, false, this.f32801x);
                this.f32781A.reset();
                this.f32795r += 2.0f;
                float f30 = this.f32795r;
                float f31 = this.f32787G;
                float f32 = this.f32791K;
                if (f30 > f31 - (6.0f * f32)) {
                    this.f32795r = f31 - (f32 * 10.0f);
                }
                this.f32781A.moveTo(this.f32795r, this.f32788H);
                for (int i = 0; i < 4; i++) {
                    Path path = this.f32781A;
                    float f33 = this.f32791K;
                    path.rQuadTo(f33, (-(1.0f - this.f32784D)) * f33, f33 * 2.0f, 0.0f);
                    Path path2 = this.f32781A;
                    float f34 = this.f32791K;
                    path2.rQuadTo(f34, (1.0f - this.f32784D) * f34, f34 * 2.0f, 0.0f);
                }
                canvas.save();
                canvas.clipRect(this.f32783C);
                canvas.drawPath(this.f32781A, this.f32801x);
                canvas.restore();
                if (this.f32800w != DownloadUnit.NONE) {
                    int i2 = (this.f32796s > 0.0d ? 1 : (this.f32796s == 0.0d ? 0 : -1));
                    return;
                }
                return;
            case 2:
                canvas.drawCircle(this.f32787G, this.f32788H, this.f32790J, this.f32801x);
                float f35 = this.f32784D;
                if (f35 <= 0.5d) {
                    Paint paint = this.f32803z;
                    int i3 = this.f32798u;
                    paint.setTextSize(i3 - ((i3 / 0.2f) * f35));
                } else {
                    this.f32803z.setTextSize(0.0f);
                }
                if (this.f32800w != DownloadUnit.NONE && this.f32796s > 0.0d) {
                    canvas.drawText(String.format("%.2f", Double.valueOf(this.f32796s)) + m1943a(this.f32800w), this.f32787G, this.f32788H + (this.f32789I * 1.4f), this.f32803z);
                }
                float f36 = this.f32787G;
                float f37 = this.f32789I;
                float f38 = this.f32784D;
                float f39 = this.f32788H;
                canvas.drawLine((f36 - (f37 * 2.2f)) + (1.2f * f37 * f38), f39, f36 - (f37 * 0.5f), f39 + (f37 * 0.5f * f38 * 1.3f), this.f32801x);
                float f40 = this.f32787G;
                float f41 = this.f32789I;
                float f42 = this.f32788H;
                float f43 = this.f32784D;
                canvas.drawLine(f40 - (f41 * 0.5f), f42 + (0.5f * f41 * f43 * 1.3f), (f40 + (2.2f * f41)) - (f41 * f43), f42 - ((f41 * f43) * 1.3f), this.f32801x);
                return;
            case 3:
                canvas.drawCircle(this.f32787G, this.f32788H, this.f32790J, this.f32802y);
                float f44 = this.f32787G;
                float f45 = this.f32789I;
                float f46 = this.f32788H;
                float f47 = this.f32784D;
                canvas.drawLine(f44 - f45, f46, (f45 * 0.5f * f47) + (f44 - (f45 * 0.5f)), (f45 * 0.65f) + f46 + (f45 * 0.35f * f47), this.f32801x);
                float f48 = this.f32787G;
                float f49 = this.f32789I;
                float f50 = this.f32784D;
                float f51 = this.f32788H;
                canvas.drawLine((f48 - (f49 * 0.5f)) + (f49 * 0.5f * f50), (f49 * 0.65f) + f51 + (f49 * 0.35f * f50), (f48 + (1.2f * f49)) - ((0.2f * f49) * f50), (f51 - (f49 * 1.3f)) + (f49 * 1.3f * f50), this.f32801x);
                float f52 = this.f32787G;
                float f53 = this.f32789I;
                float f54 = this.f32784D;
                float f55 = this.f32788H;
                canvas.drawLine((f52 - (f53 * 0.5f)) + (f53 * 0.5f * f54), (f53 * 0.65f) + f55 + (0.35f * f53 * f54), (f52 - (f53 * 0.5f)) + (0.5f * f53 * f54), (f55 + (0.65f * f53)) - ((f53 * 2.25f) * f54), this.f32801x);
                return;
            default:
                return;
        }
    }

    /* renamed from: a */
    public void m1945a() {
        ValueAnimator valueAnimator = this.f32792e;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f32792e.removeAllUpdateListeners();
            if (this.f32792e.isRunning()) {
                this.f32792e.cancel();
            }
            this.f32792e = null;
        }
    }

    /* renamed from: b */
    public void m1938b() {
        ValueAnimator valueAnimator = this.f32792e;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f32792e.removeAllUpdateListeners();
            if (this.f32792e.isRunning()) {
                this.f32792e.cancel();
            }
            this.f32792e = null;
        }
        this.f32794q = 1;
        this.f32792e = ValueAnimator.ofFloat(1.0f, 100.0f);
        this.f32792e.setDuration(1500L);
        this.f32792e.setInterpolator(new OvershootInterpolator());
        this.f32792e.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: moe.codeest.enviews.ENDownloadView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                ENDownloadView.this.f32784D = valueAnimator2.getAnimatedFraction();
                ENDownloadView.this.invalidate();
            }
        });
        this.f32792e.addListener(new AnimatorListenerAdapter() { // from class: moe.codeest.enviews.ENDownloadView.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ENDownloadView.this.f32794q = 1;
                ENDownloadView.this.m1934d();
            }
        });
        this.f32792e.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m1934d() {
        ValueAnimator valueAnimator = this.f32792e;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f32792e.removeAllUpdateListeners();
            if (this.f32792e.isRunning()) {
                this.f32792e.cancel();
            }
            this.f32792e = null;
        }
        if (this.f32794q == 1) {
            this.f32792e = ValueAnimator.ofFloat(1.0f, 100.0f);
            this.f32792e.setDuration(this.f32799v);
            this.f32792e.setInterpolator(new LinearInterpolator());
            this.f32792e.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: moe.codeest.enviews.ENDownloadView.3
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    ENDownloadView.this.f32784D = valueAnimator2.getAnimatedFraction();
                    if (ENDownloadView.this.f32800w != DownloadUnit.NONE && ENDownloadView.this.f32797t > 0.0d) {
                        ENDownloadView eNDownloadView = ENDownloadView.this;
                        eNDownloadView.f32796s = eNDownloadView.f32784D * ENDownloadView.this.f32797t;
                    }
                    ENDownloadView.this.invalidate();
                }
            });
            this.f32792e.addListener(new AnimatorListenerAdapter() { // from class: moe.codeest.enviews.ENDownloadView.4
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    ENDownloadView.this.f32794q = 1;
                    ENDownloadView.this.m1934d();
                }
            });
            this.f32792e.start();
        }
    }

    /* renamed from: e */
    private void m1932e() {
        ValueAnimator valueAnimator = this.f32792e;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f32792e.removeAllUpdateListeners();
            if (this.f32792e.isRunning()) {
                this.f32792e.cancel();
            }
            this.f32792e = null;
        }
        this.f32792e = ValueAnimator.ofFloat(1.0f, 100.0f);
        this.f32792e.setDuration(700L);
        this.f32792e.setInterpolator(new OvershootInterpolator());
        this.f32792e.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: moe.codeest.enviews.ENDownloadView.5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                ENDownloadView.this.f32784D = valueAnimator2.getAnimatedFraction();
                ENDownloadView.this.invalidate();
            }
        });
        this.f32792e.addListener(new AnimatorListenerAdapter() { // from class: moe.codeest.enviews.ENDownloadView.6
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ENDownloadView.this.f32784D = 0.0f;
                ENDownloadView.this.f32794q = 3;
                if (ENDownloadView.this.f32793p != null) {
                    ENDownloadView.this.f32793p.m1930a();
                }
            }
        });
        this.f32792e.start();
    }

    /* renamed from: c */
    public void m1936c() {
        this.f32784D = 0.0f;
        this.f32794q = 0;
        ValueAnimator valueAnimator = this.f32792e;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f32792e.removeAllUpdateListeners();
            if (this.f32792e.isRunning()) {
                this.f32792e.cancel();
            }
            this.f32792e = null;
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
        this.f32799v = i;
        this.f32797t = d;
        this.f32800w = downloadUnit;
    }

    public int getCurrentState() {
        return this.f32794q;
    }

    public void setOnDownloadStateListener(AbstractC6403a aVar) {
        this.f32793p = aVar;
    }
}
