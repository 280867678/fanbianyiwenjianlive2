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
import com.shuyu.gsyvideoplayer.C6203j;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;

/* loaded from: classes2.dex */
public class ENDownloadView extends View {

    /* renamed from: a */
    private static final EnumC7751f f27807a = EnumC7751f.B;

    /* renamed from: b */
    private AbstractC7752g f27808b;

    /* renamed from: c */
    private int f27809c;

    /* renamed from: d */
    private float f27810d;

    /* renamed from: e */
    private double f27811e;

    /* renamed from: f */
    private double f27812f;

    /* renamed from: g */
    private int f27813g;

    /* renamed from: h */
    private int f27814h;

    /* renamed from: i */
    private EnumC7751f f27815i;

    /* renamed from: j */
    private Paint f27816j;

    /* renamed from: k */
    private Paint f27817k;

    /* renamed from: l */
    private Paint f27818l;

    /* renamed from: m */
    private Path f27819m;

    /* renamed from: n */
    private RectF f27820n;

    /* renamed from: o */
    private RectF f27821o;

    /* renamed from: p */
    ValueAnimator f27822p;

    /* renamed from: q */
    private float f27823q;

    /* renamed from: r */
    private float f27824r;

    /* renamed from: s */
    private float f27825s;

    /* renamed from: t */
    private float f27826t;

    /* renamed from: u */
    private float f27827u;

    /* renamed from: v */
    private float f27828v;

    /* renamed from: w */
    private float f27829w;

    /* renamed from: x */
    private float f27830x;

    /* renamed from: moe.codeest.enviews.ENDownloadView$a */
    /* loaded from: classes2.dex */
    public class C7746a implements ValueAnimator.AnimatorUpdateListener {
        C7746a() {
            ENDownloadView.this = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ENDownloadView.this.f27823q = valueAnimator.getAnimatedFraction();
            ENDownloadView.this.invalidate();
        }
    }

    /* renamed from: moe.codeest.enviews.ENDownloadView$b */
    /* loaded from: classes2.dex */
    public class C7747b extends AnimatorListenerAdapter {
        C7747b() {
            ENDownloadView.this = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ENDownloadView.this.f27809c = 1;
            ENDownloadView.this.m32659h();
        }
    }

    /* renamed from: moe.codeest.enviews.ENDownloadView$c */
    /* loaded from: classes2.dex */
    public class C7748c implements ValueAnimator.AnimatorUpdateListener {
        C7748c() {
            ENDownloadView.this = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ENDownloadView.this.f27823q = valueAnimator.getAnimatedFraction();
            if (ENDownloadView.this.f27815i != EnumC7751f.NONE && ENDownloadView.this.f27812f > 0.0d) {
                ENDownloadView eNDownloadView = ENDownloadView.this;
                eNDownloadView.f27811e = eNDownloadView.f27823q * ENDownloadView.this.f27812f;
            }
            ENDownloadView.this.invalidate();
        }
    }

    /* renamed from: moe.codeest.enviews.ENDownloadView$d */
    /* loaded from: classes2.dex */
    public class C7749d extends AnimatorListenerAdapter {
        C7749d() {
            ENDownloadView.this = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ENDownloadView.this.f27809c = 1;
            ENDownloadView.this.m32659h();
        }
    }

    /* renamed from: moe.codeest.enviews.ENDownloadView$e */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C7750e {

        /* renamed from: a */
        static final /* synthetic */ int[] f27835a;

        static {
            int[] iArr = new int[EnumC7751f.values().length];
            f27835a = iArr;
            try {
                iArr[EnumC7751f.GB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f27835a[EnumC7751f.MB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f27835a[EnumC7751f.KB.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f27835a[EnumC7751f.B.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: moe.codeest.enviews.ENDownloadView$f */
    /* loaded from: classes2.dex */
    public enum EnumC7751f {
        GB,
        MB,
        KB,
        B,
        NONE
    }

    /* renamed from: moe.codeest.enviews.ENDownloadView$g */
    /* loaded from: classes2.dex */
    interface AbstractC7752g {
    }

    public ENDownloadView(Context context) {
        super(context);
    }

    public ENDownloadView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6203j.f23093R);
        int color = obtainStyledAttributes.getColor(C6203j.f23096U, -1);
        int color2 = obtainStyledAttributes.getColor(C6203j.f23094S, -12959931);
        int color3 = obtainStyledAttributes.getColor(C6203j.f23098W, -1);
        int integer = obtainStyledAttributes.getInteger(C6203j.f23097V, 9);
        int integer2 = obtainStyledAttributes.getInteger(C6203j.f23095T, 9);
        int integer3 = obtainStyledAttributes.getInteger(C6203j.f23099X, 14);
        obtainStyledAttributes.recycle();
        Paint paint = new Paint(1);
        this.f27816j = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.f27816j.setStrokeCap(Paint.Cap.ROUND);
        this.f27816j.setStrokeWidth(integer);
        this.f27816j.setColor(color);
        Paint paint2 = new Paint(1);
        this.f27817k = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.f27817k.setStrokeCap(Paint.Cap.ROUND);
        this.f27817k.setStrokeWidth(integer2);
        this.f27817k.setColor(color2);
        Paint paint3 = new Paint(1);
        this.f27818l = paint3;
        paint3.setColor(color3);
        this.f27818l.setTextSize(integer3);
        this.f27818l.setTextAlign(Paint.Align.CENTER);
        this.f27819m = new Path();
        this.f27813g = integer3;
        this.f27809c = 0;
        this.f27815i = f27807a;
        this.f27814h = GSYVideoView.CHANGE_DELAY_TIME;
    }

    /* renamed from: h */
    public void m32659h() {
        ValueAnimator valueAnimator = this.f27822p;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f27822p.removeAllUpdateListeners();
            if (this.f27822p.isRunning()) {
                this.f27822p.cancel();
            }
            this.f27822p = null;
        }
        if (this.f27809c != 1) {
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 100.0f);
        this.f27822p = ofFloat;
        ofFloat.setDuration(this.f27814h);
        this.f27822p.setInterpolator(new LinearInterpolator());
        this.f27822p.addUpdateListener(new C7748c());
        this.f27822p.addListener(new C7749d());
        this.f27822p.start();
    }

    /* renamed from: i */
    private String m32660i(EnumC7751f enumC7751f) {
        int i = C7750e.f27835a[enumC7751f.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? " b" : " kb" : " mb" : " gb";
    }

    public int getCurrentState() {
        return this.f27809c;
    }

    /* renamed from: j */
    public void mo26395j() {
        this.f27823q = 0.0f;
        this.f27809c = 0;
        ValueAnimator valueAnimator = this.f27822p;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f27822p.removeAllUpdateListeners();
            if (this.f27822p.isRunning()) {
                this.f27822p.cancel();
            }
            this.f27822p = null;
        }
    }

    /* renamed from: k */
    public void mo26396k() {
        ValueAnimator valueAnimator = this.f27822p;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f27822p.removeAllUpdateListeners();
            if (this.f27822p.isRunning()) {
                this.f27822p.cancel();
            }
            this.f27822p = null;
        }
        this.f27809c = 1;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 100.0f);
        this.f27822p = ofFloat;
        ofFloat.setDuration(1500L);
        this.f27822p.setInterpolator(new OvershootInterpolator());
        this.f27822p.addUpdateListener(new C7746a());
        this.f27822p.addListener(new C7747b());
        this.f27822p.start();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        float f;
        float f2;
        Paint paint;
        Canvas canvas2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        super.onDraw(canvas);
        int i = this.f27809c;
        if (i == 0) {
            float f10 = this.f27823q;
            if (f10 <= 0.4d) {
                canvas.drawCircle(this.f27826t, this.f27827u, this.f27829w, this.f27817k);
                float f11 = this.f27826t;
                float f12 = this.f27828v;
                float f13 = this.f27827u;
                canvas.drawLine(f11 - f12, f13, f11, f13 + f12, this.f27816j);
                float f14 = this.f27826t;
                float f15 = this.f27827u;
                float f16 = this.f27828v;
                canvas.drawLine(f14, f15 + f16, f14 + f16, f15, this.f27816j);
                f2 = this.f27826t;
                float f17 = this.f27827u;
                float f18 = this.f27828v;
                float f19 = this.f27823q;
                f4 = (f17 + f18) - (((f18 * 1.3f) / 0.4f) * f19);
                f = (f17 - (1.6f * f18)) + (((f18 * 1.3f) / 0.4f) * f19);
                paint = this.f27816j;
                canvas2 = canvas;
                f3 = f2;
            } else if (f10 <= 0.6d) {
                canvas.drawCircle(this.f27826t, this.f27827u, this.f27829w, this.f27817k);
                canvas.drawCircle(this.f27826t, this.f27827u - (this.f27828v * 0.3f), 2.0f, this.f27816j);
                float f20 = this.f27826t;
                float f21 = this.f27828v;
                float f22 = this.f27823q;
                float f23 = this.f27827u;
                canvas.drawLine((f20 - f21) - (((f21 * 1.2f) / 0.2f) * (f22 - 0.4f)), f23, f20, (f23 + f21) - ((f21 / 0.2f) * (f22 - 0.4f)), this.f27816j);
                f3 = this.f27826t;
                f = this.f27827u;
                float f24 = this.f27828v;
                float f25 = this.f27823q;
                f4 = (f + f24) - ((f24 / 0.2f) * (f25 - 0.4f));
                f2 = f3 + f24 + (((f24 * 1.2f) / 0.2f) * (f25 - 0.4f));
                paint = this.f27816j;
                canvas2 = canvas;
            } else {
                if (f10 <= 1.0f) {
                    canvas.drawCircle(this.f27826t, this.f27827u, this.f27829w, this.f27817k);
                    float f26 = this.f27826t;
                    float f27 = this.f27827u;
                    float f28 = this.f27828v;
                    canvas.drawCircle(f26, (f27 - (f28 * 0.3f)) - (((this.f27829w - (f28 * 0.3f)) / 0.4f) * (this.f27823q - 0.6f)), 2.0f, this.f27816j);
                } else {
                    canvas.drawCircle(this.f27826t, this.f27827u, this.f27829w, this.f27817k);
                    canvas.drawCircle(this.f27826t, (this.f27827u - this.f27829w) - ((this.f27828v * 3.0f) * (this.f27823q - 1.0f)), 3.0f, this.f27816j);
                }
                float f29 = this.f27826t;
                float f30 = this.f27828v;
                float f31 = f29 - (f30 * 2.2f);
                f = this.f27827u;
                f2 = f29 + (f30 * 2.2f);
                paint = this.f27816j;
                canvas2 = canvas;
                f3 = f31;
                f4 = f;
            }
        } else if (i == 1) {
            float f32 = this.f27823q;
            if (f32 <= 0.2d) {
                this.f27818l.setTextSize((this.f27813g / 0.2f) * f32);
            }
            canvas.drawCircle(this.f27826t, this.f27827u, this.f27829w, this.f27817k);
            canvas.drawArc(this.f27820n, -90.0f, this.f27823q * 359.99f, false, this.f27816j);
            this.f27819m.reset();
            float f33 = this.f27810d + 2.0f;
            this.f27810d = f33;
            float f34 = this.f27826t;
            float f35 = this.f27830x;
            if (f33 > f34 - (6.0f * f35)) {
                this.f27810d = f34 - (f35 * 10.0f);
            }
            this.f27819m.moveTo(this.f27810d, this.f27827u);
            for (int i2 = 0; i2 < 4; i2++) {
                Path path = this.f27819m;
                float f36 = this.f27830x;
                path.rQuadTo(f36, (-(1.0f - this.f27823q)) * f36, f36 * 2.0f, 0.0f);
                Path path2 = this.f27819m;
                float f37 = this.f27830x;
                path2.rQuadTo(f37, (1.0f - this.f27823q) * f37, f37 * 2.0f, 0.0f);
            }
            canvas.save();
            canvas.clipRect(this.f27821o);
            canvas.drawPath(this.f27819m, this.f27816j);
            canvas.restore();
            if (this.f27815i == EnumC7751f.NONE) {
                return;
            }
            int i3 = (this.f27811e > 0.0d ? 1 : (this.f27811e == 0.0d ? 0 : -1));
            return;
        } else {
            if (i == 2) {
                canvas.drawCircle(this.f27826t, this.f27827u, this.f27829w, this.f27816j);
                float f38 = this.f27823q;
                if (f38 <= 0.5d) {
                    Paint paint2 = this.f27818l;
                    int i4 = this.f27813g;
                    paint2.setTextSize(i4 - ((i4 / 0.2f) * f38));
                } else {
                    this.f27818l.setTextSize(0.0f);
                }
                if (this.f27815i != EnumC7751f.NONE && this.f27811e > 0.0d) {
                    canvas.drawText(String.format("%.2f", Double.valueOf(this.f27811e)) + m32660i(this.f27815i), this.f27826t, this.f27827u + (this.f27828v * 1.4f), this.f27818l);
                }
                float f39 = this.f27826t;
                float f40 = this.f27828v;
                float f41 = this.f27823q;
                float f42 = this.f27827u;
                canvas.drawLine((f39 - (f40 * 2.2f)) + (1.2f * f40 * f41), f42, f39 - (f40 * 0.5f), f42 + (f40 * 0.5f * f41 * 1.3f), this.f27816j);
                float f43 = this.f27826t;
                float f44 = this.f27828v;
                f5 = f43 - (f44 * 0.5f);
                f6 = this.f27827u;
                float f45 = this.f27823q;
                f7 = f6 + (0.5f * f44 * f45 * 1.3f);
                f8 = (f43 + (2.2f * f44)) - (f44 * f45);
                f9 = f44 * f45 * 1.3f;
            } else if (i != 3) {
                return;
            } else {
                canvas.drawCircle(this.f27826t, this.f27827u, this.f27829w, this.f27817k);
                float f46 = this.f27826t;
                float f47 = this.f27828v;
                float f48 = this.f27827u;
                float f49 = this.f27823q;
                canvas.drawLine(f46 - f47, f48, (f47 * 0.5f * f49) + (f46 - (f47 * 0.5f)), (f47 * 0.65f) + f48 + (f47 * 0.35f * f49), this.f27816j);
                float f50 = this.f27826t;
                float f51 = this.f27828v;
                float f52 = this.f27823q;
                float f53 = this.f27827u;
                canvas.drawLine((f50 - (f51 * 0.5f)) + (f51 * 0.5f * f52), (f51 * 0.65f) + f53 + (f51 * 0.35f * f52), (f50 + (1.2f * f51)) - ((0.2f * f51) * f52), (f53 - (f51 * 1.3f)) + (f51 * 1.3f * f52), this.f27816j);
                float f54 = this.f27826t;
                float f55 = this.f27828v;
                float f56 = this.f27823q;
                f5 = (f54 - (f55 * 0.5f)) + (f55 * 0.5f * f56);
                float f57 = this.f27827u;
                f7 = (f55 * 0.65f) + f57 + (0.35f * f55 * f56);
                f8 = (0.5f * f55 * f56) + (f54 - (f55 * 0.5f));
                f6 = f57 + (0.65f * f55);
                f9 = f55 * 2.25f * f56;
            }
            f = f6 - f9;
            canvas2 = canvas;
            f3 = f5;
            f4 = f7;
            f2 = f8;
            paint = this.f27816j;
        }
        canvas2.drawLine(f3, f4, f2, f, paint);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float f = i;
        this.f27824r = f;
        float f2 = i2;
        this.f27825s = f2;
        float f3 = f / 2.0f;
        this.f27826t = f3;
        this.f27827u = f2 / 2.0f;
        float f4 = (f * 5.0f) / 12.0f;
        this.f27829w = f4;
        float f5 = f4 / 3.0f;
        this.f27828v = f5;
        float f6 = (f5 * 4.4f) / 12.0f;
        this.f27830x = f6;
        this.f27810d = f3 - (f6 * 10.0f);
        float f7 = this.f27826t;
        float f8 = this.f27829w;
        float f9 = this.f27827u;
        this.f27820n = new RectF(f7 - f8, f9 - f8, f7 + f8, f9 + f8);
        float f10 = this.f27826t;
        float f11 = this.f27830x;
        this.f27821o = new RectF(f10 - (f11 * 6.0f), 0.0f, f10 + (f11 * 6.0f), this.f27825s);
    }

    public void setOnDownloadStateListener(AbstractC7752g abstractC7752g) {
        this.f27808b = abstractC7752g;
    }
}
