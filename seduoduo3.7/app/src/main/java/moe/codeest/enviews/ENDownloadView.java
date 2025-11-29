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
import com.shuyu.gsyvideoplayer.C4643R;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;

/* loaded from: classes.dex */
public class ENDownloadView extends View {

    /* renamed from: a */
    public static final DownloadUnit f41040a = DownloadUnit.B;

    /* renamed from: b */
    public OnDownloadStateListener f41041b;

    /* renamed from: c */
    public int f41042c;

    /* renamed from: d */
    public float f41043d;

    /* renamed from: e */
    public double f41044e;

    /* renamed from: f */
    public double f41045f;

    /* renamed from: g */
    public int f41046g;

    /* renamed from: h */
    public int f41047h;

    /* renamed from: i */
    public DownloadUnit f41048i;

    /* renamed from: j */
    public Paint f41049j;

    /* renamed from: k */
    public Paint f41050k;

    /* renamed from: l */
    public Paint f41051l;

    /* renamed from: m */
    public Path f41052m;

    /* renamed from: n */
    public RectF f41053n;

    /* renamed from: o */
    public RectF f41054o;

    /* renamed from: p */
    public ValueAnimator f41055p;

    /* renamed from: q */
    public float f41056q;

    /* renamed from: r */
    public float f41057r;

    /* renamed from: s */
    public float f41058s;

    /* renamed from: t */
    public float f41059t;

    /* renamed from: u */
    public float f41060u;

    /* renamed from: v */
    public float f41061v;

    /* renamed from: w */
    public float f41062w;

    /* renamed from: x */
    public float f41063x;

    /* renamed from: moe.codeest.enviews.ENDownloadView$5 */
    /* loaded from: classes.dex */
    public class C52095 implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ ENDownloadView this$0;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.this$0.f41056q = valueAnimator.getAnimatedFraction();
            this.this$0.invalidate();
        }
    }

    /* renamed from: moe.codeest.enviews.ENDownloadView$6 */
    /* loaded from: classes.dex */
    public class C52106 extends AnimatorListenerAdapter {
        public final /* synthetic */ ENDownloadView this$0;

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.this$0.f41056q = 0.0f;
            this.this$0.f41042c = 3;
            if (this.this$0.f41041b != null) {
                this.this$0.f41041b.m3535a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: moe.codeest.enviews.ENDownloadView$7 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C52117 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f41064a = new int[DownloadUnit.values().length];

        static {
            try {
                f41064a[DownloadUnit.GB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f41064a[DownloadUnit.MB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f41064a[DownloadUnit.KB.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f41064a[DownloadUnit.B.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* loaded from: classes.dex */
    public enum DownloadUnit {
        GB,
        MB,
        KB,
        B,
        NONE
    }

    /* loaded from: classes.dex */
    interface OnDownloadStateListener {
        /* renamed from: a */
        void m3535a();
    }

    public ENDownloadView(Context context) {
        super(context);
    }

    public int getCurrentState() {
        return this.f41042c;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = this.f41042c;
        if (i != 0) {
            if (i == 1) {
                float f = this.f41056q;
                if (f <= 0.2d) {
                    this.f41051l.setTextSize((this.f41046g / 0.2f) * f);
                }
                canvas.drawCircle(this.f41059t, this.f41060u, this.f41062w, this.f41050k);
                canvas.drawArc(this.f41053n, -90.0f, this.f41056q * 359.99f, false, this.f41049j);
                this.f41052m.reset();
                this.f41043d += 2.0f;
                float f2 = this.f41043d;
                float f3 = this.f41059t;
                float f4 = this.f41063x;
                if (f2 > f3 - (6.0f * f4)) {
                    this.f41043d = f3 - (f4 * 10.0f);
                }
                this.f41052m.moveTo(this.f41043d, this.f41060u);
                for (int i2 = 0; i2 < 4; i2++) {
                    Path path = this.f41052m;
                    float f5 = this.f41063x;
                    path.rQuadTo(f5, (-(1.0f - this.f41056q)) * f5, f5 * 2.0f, 0.0f);
                    Path path2 = this.f41052m;
                    float f6 = this.f41063x;
                    path2.rQuadTo(f6, (1.0f - this.f41056q) * f6, f6 * 2.0f, 0.0f);
                }
                canvas.save();
                canvas.clipRect(this.f41054o);
                canvas.drawPath(this.f41052m, this.f41049j);
                canvas.restore();
                if (this.f41048i != DownloadUnit.NONE) {
                    int i3 = (this.f41044e > 0.0d ? 1 : (this.f41044e == 0.0d ? 0 : -1));
                }
            } else if (i == 2) {
                canvas.drawCircle(this.f41059t, this.f41060u, this.f41062w, this.f41049j);
                float f7 = this.f41056q;
                if (f7 <= 0.5d) {
                    Paint paint = this.f41051l;
                    int i4 = this.f41046g;
                    paint.setTextSize(i4 - ((i4 / 0.2f) * f7));
                } else {
                    this.f41051l.setTextSize(0.0f);
                }
                if (this.f41048i != DownloadUnit.NONE && this.f41044e > 0.0d) {
                    canvas.drawText(String.format("%.2f", Double.valueOf(this.f41044e)) + m3546a(this.f41048i), this.f41059t, this.f41060u + (this.f41061v * 1.4f), this.f41051l);
                }
                float f8 = this.f41059t;
                float f9 = this.f41061v;
                float f10 = this.f41056q;
                float f11 = this.f41060u;
                canvas.drawLine((f8 - (f9 * 2.2f)) + (1.2f * f9 * f10), f11, f8 - (f9 * 0.5f), f11 + (f9 * 0.5f * f10 * 1.3f), this.f41049j);
                float f12 = this.f41059t;
                float f13 = this.f41061v;
                float f14 = this.f41060u;
                float f15 = this.f41056q;
                canvas.drawLine(f12 - (f13 * 0.5f), f14 + (0.5f * f13 * f15 * 1.3f), (f12 + (2.2f * f13)) - (f13 * f15), f14 - ((f13 * f15) * 1.3f), this.f41049j);
            } else if (i == 3) {
                canvas.drawCircle(this.f41059t, this.f41060u, this.f41062w, this.f41050k);
                float f16 = this.f41059t;
                float f17 = this.f41061v;
                float f18 = this.f41060u;
                float f19 = this.f41056q;
                canvas.drawLine(f16 - f17, f18, (f17 * 0.5f * f19) + (f16 - (f17 * 0.5f)), (f17 * 0.65f) + f18 + (f17 * 0.35f * f19), this.f41049j);
                float f20 = this.f41059t;
                float f21 = this.f41061v;
                float f22 = this.f41056q;
                float f23 = this.f41060u;
                canvas.drawLine((f20 - (f21 * 0.5f)) + (f21 * 0.5f * f22), (f21 * 0.65f) + f23 + (f21 * 0.35f * f22), (f20 + (1.2f * f21)) - ((0.2f * f21) * f22), (f23 - (f21 * 1.3f)) + (f21 * 1.3f * f22), this.f41049j);
                float f24 = this.f41059t;
                float f25 = this.f41061v;
                float f26 = this.f41056q;
                float f27 = this.f41060u;
                canvas.drawLine((f24 - (f25 * 0.5f)) + (f25 * 0.5f * f26), (f25 * 0.65f) + f27 + (0.35f * f25 * f26), (0.5f * f25 * f26) + (f24 - (f25 * 0.5f)), (f27 + (0.65f * f25)) - ((f25 * 2.25f) * f26), this.f41049j);
            }
        } else {
            float f28 = this.f41056q;
            if (f28 <= 0.4d) {
                canvas.drawCircle(this.f41059t, this.f41060u, this.f41062w, this.f41050k);
                float f29 = this.f41059t;
                float f30 = this.f41061v;
                float f31 = this.f41060u;
                canvas.drawLine(f29 - f30, f31, f29, f31 + f30, this.f41049j);
                float f32 = this.f41059t;
                float f33 = this.f41060u;
                float f34 = this.f41061v;
                canvas.drawLine(f32, f33 + f34, f32 + f34, f33, this.f41049j);
                float f35 = this.f41059t;
                float f36 = this.f41060u;
                float f37 = this.f41061v;
                float f38 = this.f41056q;
                canvas.drawLine(f35, (f36 + f37) - (((f37 * 1.3f) / 0.4f) * f38), f35, (f36 - (1.6f * f37)) + (((f37 * 1.3f) / 0.4f) * f38), this.f41049j);
            } else if (f28 <= 0.6d) {
                canvas.drawCircle(this.f41059t, this.f41060u, this.f41062w, this.f41050k);
                canvas.drawCircle(this.f41059t, this.f41060u - (this.f41061v * 0.3f), 2.0f, this.f41049j);
                float f39 = this.f41059t;
                float f40 = this.f41061v;
                float f41 = this.f41056q;
                float f42 = this.f41060u;
                canvas.drawLine((f39 - f40) - (((f40 * 1.2f) / 0.2f) * (f41 - 0.4f)), f42, f39, (f42 + f40) - ((f40 / 0.2f) * (f41 - 0.4f)), this.f41049j);
                float f43 = this.f41059t;
                float f44 = this.f41060u;
                float f45 = this.f41061v;
                float f46 = this.f41056q;
                canvas.drawLine(f43, (f44 + f45) - ((f45 / 0.2f) * (f46 - 0.4f)), f43 + f45 + (((f45 * 1.2f) / 0.2f) * (f46 - 0.4f)), f44, this.f41049j);
            } else if (f28 <= 1.0f) {
                canvas.drawCircle(this.f41059t, this.f41060u, this.f41062w, this.f41050k);
                float f47 = this.f41059t;
                float f48 = this.f41060u;
                float f49 = this.f41061v;
                canvas.drawCircle(f47, (f48 - (f49 * 0.3f)) - (((this.f41062w - (f49 * 0.3f)) / 0.4f) * (this.f41056q - 0.6f)), 2.0f, this.f41049j);
                float f50 = this.f41059t;
                float f51 = this.f41061v;
                float f52 = this.f41060u;
                canvas.drawLine(f50 - (f51 * 2.2f), f52, f50 + (f51 * 2.2f), f52, this.f41049j);
            } else {
                canvas.drawCircle(this.f41059t, this.f41060u, this.f41062w, this.f41050k);
                canvas.drawCircle(this.f41059t, (this.f41060u - this.f41062w) - ((this.f41061v * 3.0f) * (this.f41056q - 1.0f)), 3.0f, this.f41049j);
                float f53 = this.f41059t;
                float f54 = this.f41061v;
                float f55 = this.f41060u;
                canvas.drawLine(f53 - (f54 * 2.2f), f55, f53 + (f54 * 2.2f), f55, this.f41049j);
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f41057r = i;
        this.f41058s = i2;
        float f = this.f41057r;
        this.f41059t = f / 2.0f;
        this.f41060u = this.f41058s / 2.0f;
        this.f41062w = (f * 5.0f) / 12.0f;
        float f2 = this.f41062w;
        this.f41061v = f2 / 3.0f;
        this.f41063x = (this.f41061v * 4.4f) / 12.0f;
        float f3 = this.f41059t;
        this.f41043d = f3 - (this.f41063x * 10.0f);
        float f4 = this.f41060u;
        this.f41053n = new RectF(f3 - f2, f4 - f2, f3 + f2, f4 + f2);
        float f5 = this.f41059t;
        float f6 = this.f41063x;
        this.f41054o = new RectF(f5 - (f6 * 6.0f), 0.0f, f5 + (f6 * 6.0f), this.f41058s);
    }

    public void setOnDownloadStateListener(OnDownloadStateListener onDownloadStateListener) {
        this.f41041b = onDownloadStateListener;
    }

    public ENDownloadView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4643R.styleable.download);
        int color = obtainStyledAttributes.getColor(C4643R.styleable.download_download_line_color, -1);
        int color2 = obtainStyledAttributes.getColor(C4643R.styleable.download_download_bg_line_color, -12959931);
        int color3 = obtainStyledAttributes.getColor(C4643R.styleable.download_download_text_color, -1);
        int integer = obtainStyledAttributes.getInteger(C4643R.styleable.download_download_line_width, 9);
        int integer2 = obtainStyledAttributes.getInteger(C4643R.styleable.download_download_bg_line_width, 9);
        int integer3 = obtainStyledAttributes.getInteger(C4643R.styleable.download_download_text_size, 14);
        obtainStyledAttributes.recycle();
        this.f41049j = new Paint(1);
        this.f41049j.setStyle(Paint.Style.STROKE);
        this.f41049j.setStrokeCap(Paint.Cap.ROUND);
        this.f41049j.setStrokeWidth(integer);
        this.f41049j.setColor(color);
        this.f41050k = new Paint(1);
        this.f41050k.setStyle(Paint.Style.STROKE);
        this.f41050k.setStrokeCap(Paint.Cap.ROUND);
        this.f41050k.setStrokeWidth(integer2);
        this.f41050k.setColor(color2);
        this.f41051l = new Paint(1);
        this.f41051l.setColor(color3);
        this.f41051l.setTextSize(integer3);
        this.f41051l.setTextAlign(Paint.Align.CENTER);
        this.f41052m = new Path();
        this.f41046g = integer3;
        this.f41042c = 0;
        this.f41048i = f41040a;
        this.f41047h = GSYVideoView.CHANGE_DELAY_TIME;
    }

    /* renamed from: b */
    public void m3541b() {
        this.f41056q = 0.0f;
        this.f41042c = 0;
        ValueAnimator valueAnimator = this.f41055p;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f41055p.removeAllUpdateListeners();
            if (this.f41055p.isRunning()) {
                this.f41055p.cancel();
            }
            this.f41055p = null;
        }
    }

    /* renamed from: c */
    public void m3539c() {
        ValueAnimator valueAnimator = this.f41055p;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f41055p.removeAllUpdateListeners();
            if (this.f41055p.isRunning()) {
                this.f41055p.cancel();
            }
            this.f41055p = null;
        }
        this.f41042c = 1;
        this.f41055p = ValueAnimator.ofFloat(1.0f, 100.0f);
        this.f41055p.setDuration(1500L);
        this.f41055p.setInterpolator(new OvershootInterpolator());
        this.f41055p.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: moe.codeest.enviews.ENDownloadView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                ENDownloadView.this.f41056q = valueAnimator2.getAnimatedFraction();
                ENDownloadView.this.invalidate();
            }
        });
        this.f41055p.addListener(new AnimatorListenerAdapter() { // from class: moe.codeest.enviews.ENDownloadView.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ENDownloadView.this.f41042c = 1;
                ENDownloadView.this.m3547a();
            }
        });
        this.f41055p.start();
    }

    /* renamed from: a */
    public final void m3547a() {
        ValueAnimator valueAnimator = this.f41055p;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f41055p.removeAllUpdateListeners();
            if (this.f41055p.isRunning()) {
                this.f41055p.cancel();
            }
            this.f41055p = null;
        }
        if (this.f41042c == 1) {
            this.f41055p = ValueAnimator.ofFloat(1.0f, 100.0f);
            this.f41055p.setDuration(this.f41047h);
            this.f41055p.setInterpolator(new LinearInterpolator());
            this.f41055p.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: moe.codeest.enviews.ENDownloadView.3
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    ENDownloadView.this.f41056q = valueAnimator2.getAnimatedFraction();
                    if (ENDownloadView.this.f41048i != DownloadUnit.NONE && ENDownloadView.this.f41045f > 0.0d) {
                        ENDownloadView eNDownloadView = ENDownloadView.this;
                        eNDownloadView.f41044e = eNDownloadView.f41056q * ENDownloadView.this.f41045f;
                    }
                    ENDownloadView.this.invalidate();
                }
            });
            this.f41055p.addListener(new AnimatorListenerAdapter() { // from class: moe.codeest.enviews.ENDownloadView.4
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    ENDownloadView.this.f41042c = 1;
                    ENDownloadView.this.m3547a();
                }
            });
            this.f41055p.start();
        }
    }

    /* renamed from: a */
    public final String m3546a(DownloadUnit downloadUnit) {
        int i = C52117.f41064a[downloadUnit.ordinal()];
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
