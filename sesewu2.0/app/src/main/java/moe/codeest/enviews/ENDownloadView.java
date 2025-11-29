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
import tencent.p144dt.C1676b;
import tencent.p583s1.outline;
import tencent.p670uq.C5660e;

/* loaded from: classes.dex */
public class ENDownloadView extends View {

    /* renamed from: a */
    public int f4958a;

    /* renamed from: b */
    public float f4959b;

    /* renamed from: c */
    public double f4960c;

    /* renamed from: d */
    public int f4961d;

    /* renamed from: e */
    public int f4962e;

    /* renamed from: f */
    public EnumC0798c f4963f;

    /* renamed from: g */
    public Paint f4964g;

    /* renamed from: h */
    public Paint f4965h;

    /* renamed from: i */
    public Paint f4966i;

    /* renamed from: j */
    public Path f4967j;

    /* renamed from: k */
    public RectF f4968k;

    /* renamed from: l */
    public RectF f4969l;

    /* renamed from: m */
    public ValueAnimator f4970m;

    /* renamed from: n */
    public float f4971n;

    /* renamed from: o */
    public float f4972o;

    /* renamed from: p */
    public float f4973p;

    /* renamed from: q */
    public float f4974q;

    /* renamed from: r */
    public float f4975r;

    /* renamed from: s */
    public float f4976s;

    /* renamed from: t */
    public float f4977t;

    /* renamed from: u */
    public float f4978u;

    /* renamed from: moe.codeest.enviews.ENDownloadView$a */
    /* loaded from: classes.dex */
    public class C0796a implements ValueAnimator.AnimatorUpdateListener {
        public C0796a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ENDownloadView.this.f4971n = valueAnimator.getAnimatedFraction();
            ENDownloadView.this.invalidate();
        }
    }

    /* renamed from: moe.codeest.enviews.ENDownloadView$b */
    /* loaded from: classes.dex */
    public class C0797b extends AnimatorListenerAdapter {
        public C0797b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ENDownloadView eNDownloadView = ENDownloadView.this;
            eNDownloadView.f4958a = 1;
            ENDownloadView.m9983a(eNDownloadView);
        }
    }

    /* renamed from: moe.codeest.enviews.ENDownloadView$c */
    /* loaded from: classes.dex */
    public enum EnumC0798c {
        GB,
        MB,
        KB,
        B,
        NONE
    }

    /* renamed from: moe.codeest.enviews.ENDownloadView$d */
    /* loaded from: classes.dex */
    public interface AbstractC0799d {
    }

    public ENDownloadView(Context context) {
        super(context);
    }

    /* renamed from: a */
    public static void m9983a(ENDownloadView eNDownloadView) {
        ValueAnimator valueAnimator = eNDownloadView.f4970m;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            eNDownloadView.f4970m.removeAllUpdateListeners();
            if (eNDownloadView.f4970m.isRunning()) {
                eNDownloadView.f4970m.cancel();
            }
            eNDownloadView.f4970m = null;
        }
        if (eNDownloadView.f4958a == 1) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 100.0f);
            eNDownloadView.f4970m = ofFloat;
            ofFloat.setDuration(eNDownloadView.f4962e);
            eNDownloadView.f4970m.setInterpolator(new LinearInterpolator());
            eNDownloadView.f4970m.addUpdateListener(new tencent.p144dt.ENDownloadView(eNDownloadView));
            eNDownloadView.f4970m.addListener(new C1676b(eNDownloadView));
            eNDownloadView.f4970m.start();
        }
    }

    /* renamed from: b */
    public void m9982b() {
        this.f4971n = 0.0f;
        this.f4958a = 0;
        ValueAnimator valueAnimator = this.f4970m;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f4970m.removeAllUpdateListeners();
            if (this.f4970m.isRunning()) {
                this.f4970m.cancel();
            }
            this.f4970m = null;
        }
    }

    /* renamed from: c */
    public void m9981c() {
        ValueAnimator valueAnimator = this.f4970m;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f4970m.removeAllUpdateListeners();
            if (this.f4970m.isRunning()) {
                this.f4970m.cancel();
            }
            this.f4970m = null;
        }
        this.f4958a = 1;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 100.0f);
        this.f4970m = ofFloat;
        ofFloat.setDuration(1500L);
        this.f4970m.setInterpolator(new OvershootInterpolator());
        this.f4970m.addUpdateListener(new C0796a());
        this.f4970m.addListener(new C0797b());
        this.f4970m.start();
    }

    public int getCurrentState() {
        return this.f4958a;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        EnumC0798c cVar = EnumC0798c.NONE;
        super.onDraw(canvas);
        int i = this.f4958a;
        if (i != 0) {
            if (i == 1) {
                float f = this.f4971n;
                if (f <= 0.2d) {
                    this.f4966i.setTextSize((this.f4961d / 0.2f) * f);
                }
                canvas.drawCircle(this.f4974q, this.f4975r, this.f4977t, this.f4965h);
                canvas.drawArc(this.f4968k, -90.0f, this.f4971n * 359.99f, false, this.f4964g);
                this.f4967j.reset();
                float f2 = this.f4959b + 2.0f;
                this.f4959b = f2;
                float f3 = this.f4974q;
                float f4 = this.f4978u;
                if (f2 > f3 - (6.0f * f4)) {
                    this.f4959b = f3 - (f4 * 10.0f);
                }
                this.f4967j.moveTo(this.f4959b, this.f4975r);
                for (int i2 = 0; i2 < 4; i2++) {
                    Path path = this.f4967j;
                    float f5 = this.f4978u;
                    path.rQuadTo(f5, (-(1.0f - this.f4971n)) * f5, f5 * 2.0f, 0.0f);
                    Path path2 = this.f4967j;
                    float f6 = this.f4978u;
                    path2.rQuadTo(f6, (1.0f - this.f4971n) * f6, f6 * 2.0f, 0.0f);
                }
                canvas.save();
                canvas.clipRect(this.f4969l);
                canvas.drawPath(this.f4967j, this.f4964g);
                canvas.restore();
                EnumC0798c cVar2 = this.f4963f;
            } else if (i == 2) {
                canvas.drawCircle(this.f4974q, this.f4975r, this.f4977t, this.f4964g);
                float f7 = this.f4971n;
                if (f7 <= 0.5d) {
                    Paint paint = this.f4966i;
                    int i3 = this.f4961d;
                    paint.setTextSize(i3 - ((i3 / 0.2f) * f7));
                } else {
                    this.f4966i.setTextSize(0.0f);
                }
                if (this.f4963f != cVar && this.f4960c > 0.0d) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(String.format("%.2f", Double.valueOf(this.f4960c)));
                    int ordinal = this.f4963f.ordinal();
                    sb.append(ordinal != 0 ? ordinal != 1 ? ordinal != 2 ? " b" : " kb" : " mb" : " gb");
                    canvas.drawText(sb.toString(), this.f4974q, (this.f4976s * 1.4f) + this.f4975r, this.f4966i);
                }
                float f8 = this.f4974q;
                float f9 = this.f4976s;
                float f10 = this.f4971n;
                float f11 = this.f4975r;
                canvas.drawLine((f8 - (f9 * 2.2f)) + (1.2f * f9 * f10), f11, f8 - (f9 * 0.5f), (f9 * 0.5f * f10 * 1.3f) + f11, this.f4964g);
                float f12 = this.f4974q;
                float f13 = this.f4976s;
                float f14 = this.f4975r;
                float f15 = this.f4971n;
                canvas.drawLine(f12 - (f13 * 0.5f), (0.5f * f13 * f15 * 1.3f) + f14, ((2.2f * f13) + f12) - (f13 * f15), f14 - ((f13 * f15) * 1.3f), this.f4964g);
            } else if (i == 3) {
                canvas.drawCircle(this.f4974q, this.f4975r, this.f4977t, this.f4965h);
                float f16 = this.f4974q;
                float f17 = this.f4976s;
                float f18 = this.f4975r;
                float f19 = this.f4971n;
                canvas.drawLine(f16 - f17, f18, (f17 * 0.5f * f19) + (f16 - (f17 * 0.5f)), (f17 * 0.35f * f19) + (f17 * 0.65f) + f18, this.f4964g);
                float f20 = this.f4974q;
                float f21 = this.f4976s;
                float f22 = this.f4971n;
                float f23 = this.f4975r;
                canvas.drawLine((f20 - (f21 * 0.5f)) + (f21 * 0.5f * f22), (f21 * 0.65f) + f23 + (f21 * 0.35f * f22), ((1.2f * f21) + f20) - ((0.2f * f21) * f22), (f21 * 1.3f * f22) + (f23 - (f21 * 1.3f)), this.f4964g);
                float f24 = this.f4974q;
                float f25 = this.f4976s;
                float f26 = this.f4971n;
                float f27 = this.f4975r;
                canvas.drawLine((f24 - (f25 * 0.5f)) + (f25 * 0.5f * f26), (f25 * 0.65f) + f27 + (0.35f * f25 * f26), (0.5f * f25 * f26) + (f24 - (f25 * 0.5f)), ((0.65f * f25) + f27) - ((f25 * 2.25f) * f26), this.f4964g);
            }
        } else {
            float f28 = this.f4971n;
            if (f28 <= 0.4d) {
                canvas.drawCircle(this.f4974q, this.f4975r, this.f4977t, this.f4965h);
                float f29 = this.f4974q;
                float f30 = this.f4976s;
                float f31 = this.f4975r;
                canvas.drawLine(f29 - f30, f31, f29, f31 + f30, this.f4964g);
                float f32 = this.f4974q;
                float f33 = this.f4975r;
                float f34 = this.f4976s;
                canvas.drawLine(f32, f33 + f34, f32 + f34, f33, this.f4964g);
                float f35 = this.f4974q;
                float f36 = this.f4975r;
                float f37 = this.f4976s;
                float f38 = this.f4971n;
                canvas.drawLine(f35, (f36 + f37) - (((f37 * 1.3f) / 0.4f) * f38), f35, (((f37 * 1.3f) / 0.4f) * f38) + (f36 - (1.6f * f37)), this.f4964g);
            } else if (f28 <= 0.6d) {
                canvas.drawCircle(this.f4974q, this.f4975r, this.f4977t, this.f4965h);
                canvas.drawCircle(this.f4974q, this.f4975r - (this.f4976s * 0.3f), 2.0f, this.f4964g);
                float f39 = this.f4974q;
                float f40 = this.f4976s;
                float f41 = this.f4971n;
                float f42 = this.f4975r;
                canvas.drawLine((f39 - f40) - ((f41 - 0.4f) * ((f40 * 1.2f) / 0.2f)), f42, f39, (f42 + f40) - ((f41 - 0.4f) * (f40 / 0.2f)), this.f4964g);
                float f43 = this.f4974q;
                float f44 = this.f4975r;
                float f45 = this.f4976s;
                float f46 = this.f4971n;
                canvas.drawLine(f43, (f44 + f45) - ((f46 - 0.4f) * (f45 / 0.2f)), outline.m3639a(f46, 0.4f, (f45 * 1.2f) / 0.2f, f43 + f45), f44, this.f4964g);
            } else if (f28 <= 1.0f) {
                canvas.drawCircle(this.f4974q, this.f4975r, this.f4977t, this.f4965h);
                float f47 = this.f4974q;
                float f48 = this.f4975r;
                float f49 = this.f4976s;
                canvas.drawCircle(f47, (f48 - (f49 * 0.3f)) - ((this.f4971n - 0.6f) * ((this.f4977t - (f49 * 0.3f)) / 0.4f)), 2.0f, this.f4964g);
                float f50 = this.f4974q;
                float f51 = this.f4976s;
                float f52 = this.f4975r;
                canvas.drawLine(f50 - (f51 * 2.2f), f52, (f51 * 2.2f) + f50, f52, this.f4964g);
            } else {
                canvas.drawCircle(this.f4974q, this.f4975r, this.f4977t, this.f4965h);
                canvas.drawCircle(this.f4974q, (this.f4975r - this.f4977t) - ((this.f4971n - 1.0f) * (this.f4976s * 3.0f)), 3.0f, this.f4964g);
                float f53 = this.f4974q;
                float f54 = this.f4976s;
                float f55 = this.f4975r;
                canvas.drawLine(f53 - (f54 * 2.2f), f55, (f54 * 2.2f) + f53, f55, this.f4964g);
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float f = i;
        this.f4972o = f;
        float f2 = i2;
        this.f4973p = f2;
        float f3 = f / 2.0f;
        this.f4974q = f3;
        this.f4975r = f2 / 2.0f;
        float f4 = (f * 5.0f) / 12.0f;
        this.f4977t = f4;
        float f5 = f4 / 3.0f;
        this.f4976s = f5;
        float f6 = (f5 * 4.4f) / 12.0f;
        this.f4978u = f6;
        this.f4959b = f3 - (f6 * 10.0f);
        float f7 = this.f4974q;
        float f8 = this.f4977t;
        float f9 = this.f4975r;
        this.f4968k = new RectF(f7 - f8, f9 - f8, f7 + f8, f9 + f8);
        float f10 = this.f4974q;
        float f11 = this.f4978u;
        this.f4969l = new RectF(f10 - (f11 * 6.0f), 0.0f, (f11 * 6.0f) + f10, this.f4973p);
    }

    public void setOnDownloadStateListener(AbstractC0799d dVar) {
    }

    public ENDownloadView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5660e.f21572a);
        int color = obtainStyledAttributes.getColor(2, -1);
        int color2 = obtainStyledAttributes.getColor(0, -12959931);
        int color3 = obtainStyledAttributes.getColor(4, -1);
        int integer = obtainStyledAttributes.getInteger(3, 9);
        int integer2 = obtainStyledAttributes.getInteger(1, 9);
        int integer3 = obtainStyledAttributes.getInteger(5, 14);
        obtainStyledAttributes.recycle();
        Paint paint = new Paint(1);
        this.f4964g = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.f4964g.setStrokeCap(Paint.Cap.ROUND);
        this.f4964g.setStrokeWidth(integer);
        this.f4964g.setColor(color);
        Paint paint2 = new Paint(1);
        this.f4965h = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.f4965h.setStrokeCap(Paint.Cap.ROUND);
        this.f4965h.setStrokeWidth(integer2);
        this.f4965h.setColor(color2);
        Paint paint3 = new Paint(1);
        this.f4966i = paint3;
        paint3.setColor(color3);
        this.f4966i.setTextSize(integer3);
        this.f4966i.setTextAlign(Paint.Align.CENTER);
        this.f4967j = new Path();
        this.f4961d = integer3;
        this.f4958a = 0;
        this.f4963f = EnumC0798c.B;
        this.f4962e = 2000;
    }
}
