package moe.codeest.enviews;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.AnticipateInterpolator;
import com.shuyu.gsyvideoplayer.C4643R;

/* loaded from: classes.dex */
public class ENPlayView extends View {

    /* renamed from: a */
    public static int f41071a = 0;

    /* renamed from: b */
    public static int f41072b = 1;

    /* renamed from: c */
    public static int f41073c = -1;

    /* renamed from: d */
    public static int f41074d = -328966;

    /* renamed from: e */
    public static int f41075e = 4;

    /* renamed from: f */
    public static int f41076f = 4;

    /* renamed from: g */
    public static int f41077g = 1200;

    /* renamed from: h */
    public int f41078h;

    /* renamed from: i */
    public Paint f41079i;

    /* renamed from: j */
    public Paint f41080j;

    /* renamed from: k */
    public int f41081k;

    /* renamed from: l */
    public int f41082l;

    /* renamed from: m */
    public int f41083m;

    /* renamed from: n */
    public int f41084n;

    /* renamed from: o */
    public int f41085o;

    /* renamed from: p */
    public RectF f41086p;

    /* renamed from: q */
    public RectF f41087q;

    /* renamed from: r */
    public float f41088r;

    /* renamed from: s */
    public Path f41089s;

    /* renamed from: t */
    public Path f41090t;

    /* renamed from: u */
    public PathMeasure f41091u;

    /* renamed from: v */
    public float f41092v;

    /* renamed from: w */
    public int f41093w;

    public ENPlayView(Context context) {
        super(context);
        this.f41078h = f41072b;
        this.f41088r = 1.0f;
    }

    /* renamed from: b */
    public void m3531b() {
        int i = this.f41078h;
        int i2 = f41071a;
        if (i != i2) {
            this.f41078h = i2;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 100.0f);
            ofFloat.setDuration(this.f41093w);
            ofFloat.setInterpolator(new AnticipateInterpolator());
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: moe.codeest.enviews.ENPlayView.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    ENPlayView.this.f41088r = 1.0f - valueAnimator.getAnimatedFraction();
                    ENPlayView.this.invalidate();
                }
            });
            if (!ofFloat.isRunning()) {
                ofFloat.start();
            }
        }
    }

    public int getCurrentState() {
        return this.f41078h;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawCircle(this.f41083m, this.f41084n, this.f41081k / 2, this.f41080j);
        float f = this.f41088r;
        if (f < 0.0f) {
            int i = this.f41083m;
            int i2 = this.f41085o;
            int i3 = this.f41084n;
            canvas.drawLine(i + i2, (i3 - (i2 * 1.6f)) + (i2 * 10 * f), i + i2, i3 + (i2 * 1.6f) + (i2 * 10 * f), this.f41079i);
            int i4 = this.f41083m;
            int i5 = this.f41085o;
            int i6 = this.f41084n;
            canvas.drawLine(i4 - i5, i6 - (i5 * 1.6f), i4 - i5, i6 + (i5 * 1.6f), this.f41079i);
            canvas.drawArc(this.f41087q, -105.0f, 360.0f, false, this.f41079i);
        } else if (f <= 0.3d) {
            int i7 = this.f41083m;
            int i8 = this.f41085o;
            int i9 = this.f41084n;
            canvas.drawLine(i7 + i8, (i9 - (i8 * 1.6f)) + (((i8 * 3.2f) / 0.3f) * f), i7 + i8, i9 + (i8 * 1.6f), this.f41079i);
            int i10 = this.f41083m;
            int i11 = this.f41085o;
            int i12 = this.f41084n;
            canvas.drawLine(i10 - i11, i12 - (i11 * 1.6f), i10 - i11, i12 + (i11 * 1.6f), this.f41079i);
            float f2 = this.f41088r;
            if (f2 != 0.0f) {
                canvas.drawArc(this.f41086p, 0.0f, f2 * 600.0f, false, this.f41079i);
            }
            RectF rectF = this.f41087q;
            float f3 = this.f41088r;
            canvas.drawArc(rectF, (f3 * 360.0f) - 105.0f, (1.0f - f3) * 360.0f, false, this.f41079i);
        } else if (f <= 0.6d) {
            canvas.drawArc(this.f41086p, (f - 0.3f) * 600.0f, 180.0f - ((f - 0.3f) * 600.0f), false, this.f41079i);
            this.f41090t.reset();
            PathMeasure pathMeasure = this.f41091u;
            float f4 = this.f41092v;
            pathMeasure.getSegment(0.02f * f4, (0.38f * f4) + (((f4 * 0.42f) / 0.3f) * (this.f41088r - 0.3f)), this.f41090t, true);
            canvas.drawPath(this.f41090t, this.f41079i);
            RectF rectF2 = this.f41087q;
            float f5 = this.f41088r;
            canvas.drawArc(rectF2, (f5 * 360.0f) - 105.0f, (1.0f - f5) * 360.0f, false, this.f41079i);
        } else if (f <= 0.8d) {
            this.f41090t.reset();
            PathMeasure pathMeasure2 = this.f41091u;
            float f6 = this.f41092v;
            float f7 = this.f41088r;
            pathMeasure2.getSegment((0.02f * f6) + (((f6 * 0.2f) / 0.2f) * (f7 - 0.6f)), (0.8f * f6) + (((f6 * 0.2f) / 0.2f) * (f7 - 0.6f)), this.f41090t, true);
            canvas.drawPath(this.f41090t, this.f41079i);
            RectF rectF3 = this.f41087q;
            float f8 = this.f41088r;
            canvas.drawArc(rectF3, (f8 * 360.0f) - 105.0f, (1.0f - f8) * 360.0f, false, this.f41079i);
        } else {
            this.f41090t.reset();
            this.f41091u.getSegment(this.f41085o * 10 * (this.f41088r - 1.0f), this.f41092v, this.f41090t, true);
            canvas.drawPath(this.f41090t, this.f41079i);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f41081k = (i * 9) / 10;
        this.f41082l = (i2 * 9) / 10;
        this.f41085o = this.f41081k / m3533a(4);
        this.f41083m = i / 2;
        this.f41084n = i2 / 2;
        int i5 = this.f41083m;
        int i6 = this.f41085o;
        int i7 = this.f41084n;
        this.f41086p = new RectF(i5 - i6, i7 + (i6 * 0.6f), i5 + i6, i7 + (i6 * 2.6f));
        int i8 = this.f41083m;
        int i9 = this.f41081k;
        int i10 = this.f41084n;
        int i11 = this.f41082l;
        this.f41087q = new RectF(i8 - (i9 / 2), i10 - (i11 / 2), i8 + (i9 / 2), i10 + (i11 / 2));
        Path path = this.f41089s;
        int i12 = this.f41083m;
        int i13 = this.f41085o;
        path.moveTo(i12 - i13, this.f41084n + (i13 * 1.8f));
        Path path2 = this.f41089s;
        int i14 = this.f41083m;
        int i15 = this.f41085o;
        path2.lineTo(i14 - i15, this.f41084n - (i15 * 1.8f));
        this.f41089s.lineTo(this.f41083m + this.f41085o, this.f41084n);
        this.f41089s.close();
        this.f41091u.setPath(this.f41089s, false);
        this.f41092v = this.f41091u.getLength();
    }

    public void setDuration(int i) {
        this.f41093w = i;
    }

    /* renamed from: a */
    public void m3534a() {
        int i = this.f41078h;
        int i2 = f41072b;
        if (i != i2) {
            this.f41078h = i2;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 100.0f);
            ofFloat.setDuration(this.f41093w);
            ofFloat.setInterpolator(new AnticipateInterpolator());
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: moe.codeest.enviews.ENPlayView.2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    ENPlayView.this.f41088r = valueAnimator.getAnimatedFraction();
                    ENPlayView.this.invalidate();
                }
            });
            if (!ofFloat.isRunning()) {
                ofFloat.start();
            }
        }
    }

    public ENPlayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f41078h = f41072b;
        this.f41088r = 1.0f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4643R.styleable.play);
        int color = obtainStyledAttributes.getColor(C4643R.styleable.play_play_line_color, f41073c);
        int color2 = obtainStyledAttributes.getColor(C4643R.styleable.play_play_bg_line_color, f41074d);
        int integer = obtainStyledAttributes.getInteger(C4643R.styleable.play_play_line_width, m3533a(f41075e));
        int integer2 = obtainStyledAttributes.getInteger(C4643R.styleable.play_play_bg_line_width, m3533a(f41076f));
        obtainStyledAttributes.recycle();
        setLayerType(1, null);
        this.f41079i = new Paint(1);
        this.f41079i.setStyle(Paint.Style.STROKE);
        this.f41079i.setStrokeCap(Paint.Cap.ROUND);
        this.f41079i.setColor(color);
        this.f41079i.setStrokeWidth(integer);
        this.f41079i.setPathEffect(new CornerPathEffect(1.0f));
        this.f41080j = new Paint(1);
        this.f41080j.setStyle(Paint.Style.STROKE);
        this.f41080j.setStrokeCap(Paint.Cap.ROUND);
        this.f41080j.setColor(color2);
        this.f41080j.setStrokeWidth(integer2);
        this.f41089s = new Path();
        this.f41090t = new Path();
        this.f41091u = new PathMeasure();
        this.f41093w = f41077g;
    }

    /* renamed from: a */
    public final int m3533a(int i) {
        return (int) TypedValue.applyDimension(1, i, getContext().getResources().getDisplayMetrics());
    }
}
