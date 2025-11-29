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
import com.shuyu.gsyvideoplayer.R;

/* loaded from: classes2.dex */
public class ENDownloadView extends View {
    public static final int L0 = 0;
    public static final int M0 = 1;
    public static final int N0 = 2;
    public static final int O0 = 3;
    private static final int P0 = -1;
    private static final int Q0 = -12959931;
    private static final int R0 = -1;
    private static final int S0 = 9;
    private static final int T0 = 9;
    private static final int U0 = 14;
    private static final int V0 = 0;
    private static final int W0 = 2;
    private static final int X0 = 2000;
    private static final DownloadUnit Y0 = DownloadUnit.B;
    private RectF A0;
    private RectF B0;
    ValueAnimator C0;
    private float D0;
    private float E0;
    private float F0;
    private float G0;
    private float H0;
    private float I0;
    private float J0;
    private float K0;
    private h o0;
    private int p0;
    private float q0;
    private double r0;
    private double s0;
    private int t0;
    private int u0;
    private DownloadUnit v0;
    private Paint w0;
    private Paint x0;
    private Paint y0;
    private Path z0;

    /* loaded from: classes2.dex */
    public enum DownloadUnit {
        GB,
        MB,
        KB,
        B,
        NONE
    }

    /* loaded from: classes2.dex */
    class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ENDownloadView.this.D0 = valueAnimator.getAnimatedFraction();
            ENDownloadView.this.invalidate();
        }
    }

    /* loaded from: classes2.dex */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ENDownloadView.this.p0 = 1;
            ENDownloadView.this.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class c implements ValueAnimator.AnimatorUpdateListener {
        c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ENDownloadView.this.D0 = valueAnimator.getAnimatedFraction();
            if (ENDownloadView.this.v0 != DownloadUnit.NONE && ENDownloadView.this.s0 > 0.0d) {
                ENDownloadView eNDownloadView = ENDownloadView.this;
                eNDownloadView.r0 = eNDownloadView.D0 * ENDownloadView.this.s0;
            }
            ENDownloadView.this.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class d extends AnimatorListenerAdapter {
        d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ENDownloadView.this.p0 = 1;
            ENDownloadView.this.d();
        }
    }

    /* loaded from: classes2.dex */
    class e implements ValueAnimator.AnimatorUpdateListener {
        e() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ENDownloadView.this.D0 = valueAnimator.getAnimatedFraction();
            ENDownloadView.this.invalidate();
        }
    }

    /* loaded from: classes2.dex */
    class f extends AnimatorListenerAdapter {
        f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ENDownloadView.this.D0 = 0.0f;
            ENDownloadView.this.p0 = 3;
            if (ENDownloadView.this.o0 != null) {
                ENDownloadView.this.o0.b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class g {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10281a = new int[DownloadUnit.values().length];

        static {
            try {
                f10281a[DownloadUnit.GB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10281a[DownloadUnit.MB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10281a[DownloadUnit.KB.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10281a[DownloadUnit.B.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* loaded from: classes2.dex */
    interface h {
        void a();

        void b();
    }

    public ENDownloadView(Context context) {
        super(context);
    }

    public int getCurrentState() {
        return this.p0;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = this.p0;
        if (i != 0) {
            if (i == 1) {
                float f2 = this.D0;
                if (f2 <= 0.2d) {
                    this.y0.setTextSize((this.t0 / 0.2f) * f2);
                }
                canvas.drawCircle(this.G0, this.H0, this.J0, this.x0);
                canvas.drawArc(this.A0, -90.0f, this.D0 * 359.99f, false, this.w0);
                this.z0.reset();
                this.q0 += 2.0f;
                float f3 = this.q0;
                float f4 = this.G0;
                float f5 = this.K0;
                if (f3 > f4 - (6.0f * f5)) {
                    this.q0 = f4 - (f5 * 10.0f);
                }
                this.z0.moveTo(this.q0, this.H0);
                for (int i2 = 0; i2 < 4; i2++) {
                    Path path = this.z0;
                    float f6 = this.K0;
                    path.rQuadTo(f6, (-(1.0f - this.D0)) * f6, f6 * 2.0f, 0.0f);
                    Path path2 = this.z0;
                    float f7 = this.K0;
                    path2.rQuadTo(f7, (1.0f - this.D0) * f7, f7 * 2.0f, 0.0f);
                }
                canvas.save();
                canvas.clipRect(this.B0);
                canvas.drawPath(this.z0, this.w0);
                canvas.restore();
                if (this.v0 != DownloadUnit.NONE) {
                    int i3 = (this.r0 > 0.0d ? 1 : (this.r0 == 0.0d ? 0 : -1));
                }
            } else if (i == 2) {
                canvas.drawCircle(this.G0, this.H0, this.J0, this.w0);
                float f8 = this.D0;
                if (f8 <= 0.5d) {
                    Paint paint = this.y0;
                    int i4 = this.t0;
                    paint.setTextSize(i4 - ((i4 / 0.2f) * f8));
                } else {
                    this.y0.setTextSize(0.0f);
                }
                if (this.v0 != DownloadUnit.NONE && this.r0 > 0.0d) {
                    canvas.drawText(String.format("%.2f", Double.valueOf(this.r0)) + a(this.v0), this.G0, this.H0 + (this.I0 * 1.4f), this.y0);
                }
                float f9 = this.G0;
                float f10 = this.I0;
                float f11 = this.D0;
                float f12 = this.H0;
                canvas.drawLine((f9 - (f10 * 2.2f)) + (1.2f * f10 * f11), f12, f9 - (f10 * 0.5f), f12 + (f10 * 0.5f * f11 * 1.3f), this.w0);
                float f13 = this.G0;
                float f14 = this.I0;
                float f15 = this.H0;
                float f16 = this.D0;
                canvas.drawLine(f13 - (f14 * 0.5f), f15 + (0.5f * f14 * f16 * 1.3f), (f13 + (2.2f * f14)) - (f14 * f16), f15 - ((f14 * f16) * 1.3f), this.w0);
            } else if (i == 3) {
                canvas.drawCircle(this.G0, this.H0, this.J0, this.x0);
                float f17 = this.G0;
                float f18 = this.I0;
                float f19 = this.H0;
                float f20 = this.D0;
                canvas.drawLine(f17 - f18, f19, (f18 * 0.5f * f20) + (f17 - (f18 * 0.5f)), (f18 * 0.65f) + f19 + (f18 * 0.35f * f20), this.w0);
                float f21 = this.G0;
                float f22 = this.I0;
                float f23 = this.D0;
                float f24 = this.H0;
                canvas.drawLine((f21 - (f22 * 0.5f)) + (f22 * 0.5f * f23), (f22 * 0.65f) + f24 + (f22 * 0.35f * f23), (f21 + (1.2f * f22)) - ((0.2f * f22) * f23), (f24 - (f22 * 1.3f)) + (f22 * 1.3f * f23), this.w0);
                float f25 = this.G0;
                float f26 = this.I0;
                float f27 = this.D0;
                float f28 = this.H0;
                canvas.drawLine((f25 - (f26 * 0.5f)) + (f26 * 0.5f * f27), (f26 * 0.65f) + f28 + (0.35f * f26 * f27), (0.5f * f26 * f27) + (f25 - (f26 * 0.5f)), (f28 + (0.65f * f26)) - ((f26 * 2.25f) * f27), this.w0);
            }
        } else {
            float f29 = this.D0;
            if (f29 <= 0.4d) {
                canvas.drawCircle(this.G0, this.H0, this.J0, this.x0);
                float f30 = this.G0;
                float f31 = this.I0;
                float f32 = this.H0;
                canvas.drawLine(f30 - f31, f32, f30, f32 + f31, this.w0);
                float f33 = this.G0;
                float f34 = this.H0;
                float f35 = this.I0;
                canvas.drawLine(f33, f34 + f35, f33 + f35, f34, this.w0);
                float f36 = this.G0;
                float f37 = this.H0;
                float f38 = this.I0;
                float f39 = this.D0;
                canvas.drawLine(f36, (f37 + f38) - (((f38 * 1.3f) / 0.4f) * f39), f36, (f37 - (1.6f * f38)) + (((f38 * 1.3f) / 0.4f) * f39), this.w0);
            } else if (f29 <= 0.6d) {
                canvas.drawCircle(this.G0, this.H0, this.J0, this.x0);
                canvas.drawCircle(this.G0, this.H0 - (this.I0 * 0.3f), 2.0f, this.w0);
                float f40 = this.G0;
                float f41 = this.I0;
                float f42 = this.D0;
                float f43 = this.H0;
                canvas.drawLine((f40 - f41) - (((f41 * 1.2f) / 0.2f) * (f42 - 0.4f)), f43, f40, (f43 + f41) - ((f41 / 0.2f) * (f42 - 0.4f)), this.w0);
                float f44 = this.G0;
                float f45 = this.H0;
                float f46 = this.I0;
                float f47 = this.D0;
                canvas.drawLine(f44, (f45 + f46) - ((f46 / 0.2f) * (f47 - 0.4f)), f44 + f46 + (((f46 * 1.2f) / 0.2f) * (f47 - 0.4f)), f45, this.w0);
            } else if (f29 <= 1.0f) {
                canvas.drawCircle(this.G0, this.H0, this.J0, this.x0);
                float f48 = this.G0;
                float f49 = this.H0;
                float f50 = this.I0;
                canvas.drawCircle(f48, (f49 - (f50 * 0.3f)) - (((this.J0 - (f50 * 0.3f)) / 0.4f) * (this.D0 - 0.6f)), 2.0f, this.w0);
                float f51 = this.G0;
                float f52 = this.I0;
                float f53 = this.H0;
                canvas.drawLine(f51 - (f52 * 2.2f), f53, f51 + (f52 * 2.2f), f53, this.w0);
            } else {
                canvas.drawCircle(this.G0, this.H0, this.J0, this.x0);
                canvas.drawCircle(this.G0, (this.H0 - this.J0) - ((this.I0 * 3.0f) * (this.D0 - 1.0f)), 3.0f, this.w0);
                float f54 = this.G0;
                float f55 = this.I0;
                float f56 = this.H0;
                canvas.drawLine(f54 - (f55 * 2.2f), f56, f54 + (f55 * 2.2f), f56, this.w0);
            }
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.E0 = i;
        this.F0 = i2;
        float f2 = this.E0;
        this.G0 = f2 / 2.0f;
        this.H0 = this.F0 / 2.0f;
        this.J0 = (f2 * 5.0f) / 12.0f;
        float f3 = this.J0;
        this.I0 = f3 / 3.0f;
        this.K0 = (this.I0 * 4.4f) / 12.0f;
        float f4 = this.G0;
        this.q0 = f4 - (this.K0 * 10.0f);
        float f5 = this.H0;
        this.A0 = new RectF(f4 - f3, f5 - f3, f4 + f3, f5 + f3);
        float f6 = this.G0;
        float f7 = this.K0;
        this.B0 = new RectF(f6 - (f7 * 6.0f), 0.0f, f6 + (f7 * 6.0f), this.F0);
    }

    public void setOnDownloadStateListener(h hVar) {
        this.o0 = hVar;
    }

    public ENDownloadView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.download);
        int color = obtainStyledAttributes.getColor(R.styleable.download_download_line_color, -1);
        int color2 = obtainStyledAttributes.getColor(R.styleable.download_download_bg_line_color, Q0);
        int color3 = obtainStyledAttributes.getColor(R.styleable.download_download_text_color, -1);
        int integer = obtainStyledAttributes.getInteger(R.styleable.download_download_line_width, 9);
        int integer2 = obtainStyledAttributes.getInteger(R.styleable.download_download_bg_line_width, 9);
        int integer3 = obtainStyledAttributes.getInteger(R.styleable.download_download_text_size, 14);
        obtainStyledAttributes.recycle();
        this.w0 = new Paint(1);
        this.w0.setStyle(Paint.Style.STROKE);
        this.w0.setStrokeCap(Paint.Cap.ROUND);
        this.w0.setStrokeWidth(integer);
        this.w0.setColor(color);
        this.x0 = new Paint(1);
        this.x0.setStyle(Paint.Style.STROKE);
        this.x0.setStrokeCap(Paint.Cap.ROUND);
        this.x0.setStrokeWidth(integer2);
        this.x0.setColor(color2);
        this.y0 = new Paint(1);
        this.y0.setColor(color3);
        this.y0.setTextSize(integer3);
        this.y0.setTextAlign(Paint.Align.CENTER);
        this.z0 = new Path();
        this.t0 = integer3;
        this.p0 = 0;
        this.v0 = Y0;
        this.u0 = 2000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        ValueAnimator valueAnimator = this.C0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.C0.removeAllUpdateListeners();
            if (this.C0.isRunning()) {
                this.C0.cancel();
            }
            this.C0 = null;
        }
        if (this.p0 == 1) {
            this.C0 = ValueAnimator.ofFloat(1.0f, 100.0f);
            this.C0.setDuration(this.u0);
            this.C0.setInterpolator(new LinearInterpolator());
            this.C0.addUpdateListener(new c());
            this.C0.addListener(new d());
            this.C0.start();
        }
    }

    private void e() {
        ValueAnimator valueAnimator = this.C0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.C0.removeAllUpdateListeners();
            if (this.C0.isRunning()) {
                this.C0.cancel();
            }
            this.C0 = null;
        }
        this.C0 = ValueAnimator.ofFloat(1.0f, 100.0f);
        this.C0.setDuration(700L);
        this.C0.setInterpolator(new OvershootInterpolator());
        this.C0.addUpdateListener(new e());
        this.C0.addListener(new f());
        this.C0.start();
    }

    public void b() {
        this.D0 = 0.0f;
        this.p0 = 0;
        ValueAnimator valueAnimator = this.C0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.C0.removeAllUpdateListeners();
            if (this.C0.isRunning()) {
                this.C0.cancel();
            }
            this.C0 = null;
        }
    }

    public void c() {
        ValueAnimator valueAnimator = this.C0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.C0.removeAllUpdateListeners();
            if (this.C0.isRunning()) {
                this.C0.cancel();
            }
            this.C0 = null;
        }
        this.p0 = 1;
        this.C0 = ValueAnimator.ofFloat(1.0f, 100.0f);
        this.C0.setDuration(1500L);
        this.C0.setInterpolator(new OvershootInterpolator());
        this.C0.addUpdateListener(new a());
        this.C0.addListener(new b());
        this.C0.start();
    }

    public void a() {
        ValueAnimator valueAnimator = this.C0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.C0.removeAllUpdateListeners();
            if (this.C0.isRunning()) {
                this.C0.cancel();
            }
            this.C0 = null;
        }
    }

    private String a(DownloadUnit downloadUnit) {
        int i = g.f10281a[downloadUnit.ordinal()];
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

    public void a(int i, double d2, DownloadUnit downloadUnit) {
        this.u0 = i;
        this.s0 = d2;
        this.v0 = downloadUnit;
    }
}
