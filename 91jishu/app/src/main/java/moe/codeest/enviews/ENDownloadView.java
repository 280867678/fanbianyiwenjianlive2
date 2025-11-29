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
import com.shuyu.gsyvideoplayer.C6230j;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;

/* loaded from: classes2.dex */
public class ENDownloadView extends View {

    /* renamed from: a */
    private static final EnumC7778f f30656a = EnumC7778f.B;

    /* renamed from: b */
    private AbstractC7779g f30657b;

    /* renamed from: c */
    private int f30658c;

    /* renamed from: d */
    private float f30659d;

    /* renamed from: e */
    private double f30660e;

    /* renamed from: f */
    private double f30661f;

    /* renamed from: g */
    private int f30662g;

    /* renamed from: h */
    private int f30663h;

    /* renamed from: i */
    private EnumC7778f f30664i;

    /* renamed from: j */
    private Paint f30665j;

    /* renamed from: k */
    private Paint f30666k;

    /* renamed from: l */
    private Paint f30667l;

    /* renamed from: m */
    private Path f30668m;

    /* renamed from: n */
    private RectF f30669n;

    /* renamed from: o */
    private RectF f30670o;

    /* renamed from: p */
    ValueAnimator f30671p;

    /* renamed from: q */
    private float f30672q;

    /* renamed from: r */
    private float f30673r;

    /* renamed from: s */
    private float f30674s;

    /* renamed from: t */
    private float f30675t;

    /* renamed from: u */
    private float f30676u;

    /* renamed from: v */
    private float f30677v;

    /* renamed from: w */
    private float f30678w;

    /* renamed from: x */
    private float f30679x;

    /* renamed from: moe.codeest.enviews.ENDownloadView$a */
    /* loaded from: classes2.dex */
    public class C7773a implements ValueAnimator.AnimatorUpdateListener {
        C7773a() {
            ENDownloadView.this = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ENDownloadView.this.f30672q = valueAnimator.getAnimatedFraction();
            ENDownloadView.this.invalidate();
        }
    }

    /* renamed from: moe.codeest.enviews.ENDownloadView$b */
    /* loaded from: classes2.dex */
    public class C7774b extends AnimatorListenerAdapter {
        C7774b() {
            ENDownloadView.this = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ENDownloadView.this.f30658c = 1;
            ENDownloadView.this.m199h();
        }
    }

    /* renamed from: moe.codeest.enviews.ENDownloadView$c */
    /* loaded from: classes2.dex */
    public class C7775c implements ValueAnimator.AnimatorUpdateListener {
        C7775c() {
            ENDownloadView.this = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ENDownloadView.this.f30672q = valueAnimator.getAnimatedFraction();
            if (ENDownloadView.this.f30664i != EnumC7778f.NONE && ENDownloadView.this.f30661f > 0.0d) {
                ENDownloadView eNDownloadView = ENDownloadView.this;
                eNDownloadView.f30660e = eNDownloadView.f30672q * ENDownloadView.this.f30661f;
            }
            ENDownloadView.this.invalidate();
        }
    }

    /* renamed from: moe.codeest.enviews.ENDownloadView$d */
    /* loaded from: classes2.dex */
    public class C7776d extends AnimatorListenerAdapter {
        C7776d() {
            ENDownloadView.this = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ENDownloadView.this.f30658c = 1;
            ENDownloadView.this.m199h();
        }
    }

    /* renamed from: moe.codeest.enviews.ENDownloadView$e */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C7777e {

        /* renamed from: a */
        static final /* synthetic */ int[] f30684a;

        static {
            int[] iArr = new int[EnumC7778f.values().length];
            f30684a = iArr;
            try {
                iArr[EnumC7778f.GB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f30684a[EnumC7778f.MB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f30684a[EnumC7778f.KB.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f30684a[EnumC7778f.B.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: moe.codeest.enviews.ENDownloadView$f */
    /* loaded from: classes2.dex */
    public enum EnumC7778f {
        GB,
        MB,
        KB,
        B,
        NONE
    }

    /* renamed from: moe.codeest.enviews.ENDownloadView$g */
    /* loaded from: classes2.dex */
    interface AbstractC7779g {
    }

    public ENDownloadView(Context context) {
        super(context);
    }

    public ENDownloadView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6230j.f25245R);
        int color = obtainStyledAttributes.getColor(C6230j.f25248U, -1);
        int color2 = obtainStyledAttributes.getColor(C6230j.f25246S, -12959931);
        int color3 = obtainStyledAttributes.getColor(C6230j.f25250W, -1);
        int integer = obtainStyledAttributes.getInteger(C6230j.f25249V, 9);
        int integer2 = obtainStyledAttributes.getInteger(C6230j.f25247T, 9);
        int integer3 = obtainStyledAttributes.getInteger(C6230j.f25251X, 14);
        obtainStyledAttributes.recycle();
        Paint paint = new Paint(1);
        this.f30665j = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.f30665j.setStrokeCap(Paint.Cap.ROUND);
        this.f30665j.setStrokeWidth(integer);
        this.f30665j.setColor(color);
        Paint paint2 = new Paint(1);
        this.f30666k = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.f30666k.setStrokeCap(Paint.Cap.ROUND);
        this.f30666k.setStrokeWidth(integer2);
        this.f30666k.setColor(color2);
        Paint paint3 = new Paint(1);
        this.f30667l = paint3;
        paint3.setColor(color3);
        this.f30667l.setTextSize(integer3);
        this.f30667l.setTextAlign(Paint.Align.CENTER);
        this.f30668m = new Path();
        this.f30662g = integer3;
        this.f30658c = 0;
        this.f30664i = f30656a;
        this.f30663h = GSYVideoView.CHANGE_DELAY_TIME;
    }

    /* renamed from: h */
    public void m199h() {
        ValueAnimator valueAnimator = this.f30671p;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f30671p.removeAllUpdateListeners();
            if (this.f30671p.isRunning()) {
                this.f30671p.cancel();
            }
            this.f30671p = null;
        }
        if (this.f30658c != 1) {
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 100.0f);
        this.f30671p = ofFloat;
        ofFloat.setDuration(this.f30663h);
        this.f30671p.setInterpolator(new LinearInterpolator());
        this.f30671p.addUpdateListener(new C7775c());
        this.f30671p.addListener(new C7776d());
        this.f30671p.start();
    }

    /* renamed from: i */
    private String m198i(EnumC7778f enumC7778f) {
        int i = C7777e.f30684a[enumC7778f.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? " b" : " kb" : " mb" : " gb";
    }

    public int getCurrentState() {
        return this.f30658c;
    }

    /* renamed from: j */
    public void m197j() {
        this.f30672q = 0.0f;
        this.f30658c = 0;
        ValueAnimator valueAnimator = this.f30671p;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f30671p.removeAllUpdateListeners();
            if (this.f30671p.isRunning()) {
                this.f30671p.cancel();
            }
            this.f30671p = null;
        }
    }

    /* renamed from: k */
    public void m196k() {
        ValueAnimator valueAnimator = this.f30671p;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f30671p.removeAllUpdateListeners();
            if (this.f30671p.isRunning()) {
                this.f30671p.cancel();
            }
            this.f30671p = null;
        }
        this.f30658c = 1;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 100.0f);
        this.f30671p = ofFloat;
        ofFloat.setDuration(1500L);
        this.f30671p.setInterpolator(new OvershootInterpolator());
        this.f30671p.addUpdateListener(new C7773a());
        this.f30671p.addListener(new C7774b());
        this.f30671p.start();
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
        int i = this.f30658c;
        if (i == 0) {
            float f10 = this.f30672q;
            if (f10 <= 0.4d) {
                canvas.drawCircle(this.f30675t, this.f30676u, this.f30678w, this.f30666k);
                float f11 = this.f30675t;
                float f12 = this.f30677v;
                float f13 = this.f30676u;
                canvas.drawLine(f11 - f12, f13, f11, f13 + f12, this.f30665j);
                float f14 = this.f30675t;
                float f15 = this.f30676u;
                float f16 = this.f30677v;
                canvas.drawLine(f14, f15 + f16, f14 + f16, f15, this.f30665j);
                f2 = this.f30675t;
                float f17 = this.f30676u;
                float f18 = this.f30677v;
                float f19 = this.f30672q;
                f4 = (f17 + f18) - (((f18 * 1.3f) / 0.4f) * f19);
                f = (f17 - (1.6f * f18)) + (((f18 * 1.3f) / 0.4f) * f19);
                paint = this.f30665j;
                canvas2 = canvas;
                f3 = f2;
            } else if (f10 <= 0.6d) {
                canvas.drawCircle(this.f30675t, this.f30676u, this.f30678w, this.f30666k);
                canvas.drawCircle(this.f30675t, this.f30676u - (this.f30677v * 0.3f), 2.0f, this.f30665j);
                float f20 = this.f30675t;
                float f21 = this.f30677v;
                float f22 = this.f30672q;
                float f23 = this.f30676u;
                canvas.drawLine((f20 - f21) - (((f21 * 1.2f) / 0.2f) * (f22 - 0.4f)), f23, f20, (f23 + f21) - ((f21 / 0.2f) * (f22 - 0.4f)), this.f30665j);
                f3 = this.f30675t;
                f = this.f30676u;
                float f24 = this.f30677v;
                float f25 = this.f30672q;
                f4 = (f + f24) - ((f24 / 0.2f) * (f25 - 0.4f));
                f2 = f3 + f24 + (((f24 * 1.2f) / 0.2f) * (f25 - 0.4f));
                paint = this.f30665j;
                canvas2 = canvas;
            } else {
                if (f10 <= 1.0f) {
                    canvas.drawCircle(this.f30675t, this.f30676u, this.f30678w, this.f30666k);
                    float f26 = this.f30675t;
                    float f27 = this.f30676u;
                    float f28 = this.f30677v;
                    canvas.drawCircle(f26, (f27 - (f28 * 0.3f)) - (((this.f30678w - (f28 * 0.3f)) / 0.4f) * (this.f30672q - 0.6f)), 2.0f, this.f30665j);
                } else {
                    canvas.drawCircle(this.f30675t, this.f30676u, this.f30678w, this.f30666k);
                    canvas.drawCircle(this.f30675t, (this.f30676u - this.f30678w) - ((this.f30677v * 3.0f) * (this.f30672q - 1.0f)), 3.0f, this.f30665j);
                }
                float f29 = this.f30675t;
                float f30 = this.f30677v;
                float f31 = f29 - (f30 * 2.2f);
                f = this.f30676u;
                f2 = f29 + (f30 * 2.2f);
                paint = this.f30665j;
                canvas2 = canvas;
                f3 = f31;
                f4 = f;
            }
        } else if (i == 1) {
            float f32 = this.f30672q;
            if (f32 <= 0.2d) {
                this.f30667l.setTextSize((this.f30662g / 0.2f) * f32);
            }
            canvas.drawCircle(this.f30675t, this.f30676u, this.f30678w, this.f30666k);
            canvas.drawArc(this.f30669n, -90.0f, this.f30672q * 359.99f, false, this.f30665j);
            this.f30668m.reset();
            float f33 = this.f30659d + 2.0f;
            this.f30659d = f33;
            float f34 = this.f30675t;
            float f35 = this.f30679x;
            if (f33 > f34 - (6.0f * f35)) {
                this.f30659d = f34 - (f35 * 10.0f);
            }
            this.f30668m.moveTo(this.f30659d, this.f30676u);
            for (int i2 = 0; i2 < 4; i2++) {
                Path path = this.f30668m;
                float f36 = this.f30679x;
                path.rQuadTo(f36, (-(1.0f - this.f30672q)) * f36, f36 * 2.0f, 0.0f);
                Path path2 = this.f30668m;
                float f37 = this.f30679x;
                path2.rQuadTo(f37, (1.0f - this.f30672q) * f37, f37 * 2.0f, 0.0f);
            }
            canvas.save();
            canvas.clipRect(this.f30670o);
            canvas.drawPath(this.f30668m, this.f30665j);
            canvas.restore();
            if (this.f30664i == EnumC7778f.NONE) {
                return;
            }
            int i3 = (this.f30660e > 0.0d ? 1 : (this.f30660e == 0.0d ? 0 : -1));
            return;
        } else {
            if (i == 2) {
                canvas.drawCircle(this.f30675t, this.f30676u, this.f30678w, this.f30665j);
                float f38 = this.f30672q;
                if (f38 <= 0.5d) {
                    Paint paint2 = this.f30667l;
                    int i4 = this.f30662g;
                    paint2.setTextSize(i4 - ((i4 / 0.2f) * f38));
                } else {
                    this.f30667l.setTextSize(0.0f);
                }
                if (this.f30664i != EnumC7778f.NONE && this.f30660e > 0.0d) {
                    canvas.drawText(String.format("%.2f", Double.valueOf(this.f30660e)) + m198i(this.f30664i), this.f30675t, this.f30676u + (this.f30677v * 1.4f), this.f30667l);
                }
                float f39 = this.f30675t;
                float f40 = this.f30677v;
                float f41 = this.f30672q;
                float f42 = this.f30676u;
                canvas.drawLine((f39 - (f40 * 2.2f)) + (1.2f * f40 * f41), f42, f39 - (f40 * 0.5f), f42 + (f40 * 0.5f * f41 * 1.3f), this.f30665j);
                float f43 = this.f30675t;
                float f44 = this.f30677v;
                f5 = f43 - (f44 * 0.5f);
                f6 = this.f30676u;
                float f45 = this.f30672q;
                f7 = f6 + (0.5f * f44 * f45 * 1.3f);
                f8 = (f43 + (2.2f * f44)) - (f44 * f45);
                f9 = f44 * f45 * 1.3f;
            } else if (i != 3) {
                return;
            } else {
                canvas.drawCircle(this.f30675t, this.f30676u, this.f30678w, this.f30666k);
                float f46 = this.f30675t;
                float f47 = this.f30677v;
                float f48 = this.f30676u;
                float f49 = this.f30672q;
                canvas.drawLine(f46 - f47, f48, (f47 * 0.5f * f49) + (f46 - (f47 * 0.5f)), (f47 * 0.65f) + f48 + (f47 * 0.35f * f49), this.f30665j);
                float f50 = this.f30675t;
                float f51 = this.f30677v;
                float f52 = this.f30672q;
                float f53 = this.f30676u;
                canvas.drawLine((f50 - (f51 * 0.5f)) + (f51 * 0.5f * f52), (f51 * 0.65f) + f53 + (f51 * 0.35f * f52), (f50 + (1.2f * f51)) - ((0.2f * f51) * f52), (f53 - (f51 * 1.3f)) + (f51 * 1.3f * f52), this.f30665j);
                float f54 = this.f30675t;
                float f55 = this.f30677v;
                float f56 = this.f30672q;
                f5 = (f54 - (f55 * 0.5f)) + (f55 * 0.5f * f56);
                float f57 = this.f30676u;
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
            paint = this.f30665j;
        }
        canvas2.drawLine(f3, f4, f2, f, paint);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float f = i;
        this.f30673r = f;
        float f2 = i2;
        this.f30674s = f2;
        float f3 = f / 2.0f;
        this.f30675t = f3;
        this.f30676u = f2 / 2.0f;
        float f4 = (f * 5.0f) / 12.0f;
        this.f30678w = f4;
        float f5 = f4 / 3.0f;
        this.f30677v = f5;
        float f6 = (f5 * 4.4f) / 12.0f;
        this.f30679x = f6;
        this.f30659d = f3 - (f6 * 10.0f);
        float f7 = this.f30675t;
        float f8 = this.f30678w;
        float f9 = this.f30676u;
        this.f30669n = new RectF(f7 - f8, f9 - f8, f7 + f8, f9 + f8);
        float f10 = this.f30675t;
        float f11 = this.f30679x;
        this.f30670o = new RectF(f10 - (f11 * 6.0f), 0.0f, f10 + (f11 * 6.0f), this.f30674s);
    }

    public void setOnDownloadStateListener(AbstractC7779g abstractC7779g) {
        this.f30657b = abstractC7779g;
    }
}
