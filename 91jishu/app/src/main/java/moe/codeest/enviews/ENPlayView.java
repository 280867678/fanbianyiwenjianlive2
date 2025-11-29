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
import com.shuyu.gsyvideoplayer.C6230j;

/* loaded from: classes2.dex */
public class ENPlayView extends View {

    /* renamed from: a */
    public static int f30689a = 0;

    /* renamed from: b */
    public static int f30690b = 1;

    /* renamed from: c */
    public static int f30691c = -1;

    /* renamed from: d */
    public static int f30692d = -328966;

    /* renamed from: e */
    public static int f30693e = 4;

    /* renamed from: f */
    public static int f30694f = 4;

    /* renamed from: g */
    public static int f30695g = 1200;

    /* renamed from: h */
    private int f30696h;

    /* renamed from: i */
    private Paint f30697i;

    /* renamed from: j */
    private Paint f30698j;

    /* renamed from: k */
    private int f30699k;

    /* renamed from: l */
    private int f30700l;

    /* renamed from: m */
    private int f30701m;

    /* renamed from: n */
    private int f30702n;

    /* renamed from: o */
    private int f30703o;

    /* renamed from: p */
    private RectF f30704p;

    /* renamed from: q */
    private RectF f30705q;

    /* renamed from: r */
    private float f30706r;

    /* renamed from: s */
    private Path f30707s;

    /* renamed from: t */
    private Path f30708t;

    /* renamed from: u */
    private PathMeasure f30709u;

    /* renamed from: v */
    private float f30710v;

    /* renamed from: w */
    private int f30711w;

    /* renamed from: moe.codeest.enviews.ENPlayView$a */
    /* loaded from: classes2.dex */
    class C7780a implements ValueAnimator.AnimatorUpdateListener {
        C7780a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ENPlayView.this.f30706r = 1.0f - valueAnimator.getAnimatedFraction();
            ENPlayView.this.invalidate();
        }
    }

    /* renamed from: moe.codeest.enviews.ENPlayView$b */
    /* loaded from: classes2.dex */
    class C7781b implements ValueAnimator.AnimatorUpdateListener {
        C7781b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ENPlayView.this.f30706r = valueAnimator.getAnimatedFraction();
            ENPlayView.this.invalidate();
        }
    }

    public ENPlayView(Context context) {
        super(context);
        this.f30696h = f30690b;
        this.f30706r = 1.0f;
    }

    public ENPlayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f30696h = f30690b;
        this.f30706r = 1.0f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6230j.f25252Y);
        int color = obtainStyledAttributes.getColor(C6230j.f25257b0, f30691c);
        int color2 = obtainStyledAttributes.getColor(C6230j.f25253Z, f30692d);
        int integer = obtainStyledAttributes.getInteger(C6230j.f25259c0, m194b(f30693e));
        int integer2 = obtainStyledAttributes.getInteger(C6230j.f25255a0, m194b(f30694f));
        obtainStyledAttributes.recycle();
        setLayerType(1, null);
        Paint paint = new Paint(1);
        this.f30697i = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.f30697i.setStrokeCap(Paint.Cap.ROUND);
        this.f30697i.setColor(color);
        this.f30697i.setStrokeWidth(integer);
        this.f30697i.setPathEffect(new CornerPathEffect(1.0f));
        Paint paint2 = new Paint(1);
        this.f30698j = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.f30698j.setStrokeCap(Paint.Cap.ROUND);
        this.f30698j.setColor(color2);
        this.f30698j.setStrokeWidth(integer2);
        this.f30707s = new Path();
        this.f30708t = new Path();
        this.f30709u = new PathMeasure();
        this.f30711w = f30695g;
    }

    /* renamed from: b */
    private int m194b(int i) {
        return (int) TypedValue.applyDimension(1, i, getContext().getResources().getDisplayMetrics());
    }

    /* renamed from: c */
    public void m193c() {
        int i = this.f30696h;
        int i2 = f30690b;
        if (i == i2) {
            return;
        }
        this.f30696h = i2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 100.0f);
        ofFloat.setDuration(this.f30711w);
        ofFloat.setInterpolator(new AnticipateInterpolator());
        ofFloat.addUpdateListener(new C7781b());
        if (ofFloat.isRunning()) {
            return;
        }
        ofFloat.start();
    }

    /* renamed from: d */
    public void m192d() {
        int i = this.f30696h;
        int i2 = f30689a;
        if (i == i2) {
            return;
        }
        this.f30696h = i2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 100.0f);
        ofFloat.setDuration(this.f30711w);
        ofFloat.setInterpolator(new AnticipateInterpolator());
        ofFloat.addUpdateListener(new C7780a());
        if (ofFloat.isRunning()) {
            return;
        }
        ofFloat.start();
    }

    public int getCurrentState() {
        return this.f30696h;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        boolean z;
        RectF rectF;
        float f;
        float f2;
        Paint paint;
        Canvas canvas2;
        super.onDraw(canvas);
        canvas.drawCircle(this.f30701m, this.f30702n, this.f30699k / 2, this.f30698j);
        float f3 = this.f30706r;
        if (f3 < 0.0f) {
            int i = this.f30701m;
            int i2 = this.f30703o;
            int i3 = this.f30702n;
            canvas.drawLine(i + i2, (i3 - (i2 * 1.6f)) + (i2 * 10 * f3), i + i2, i3 + (i2 * 1.6f) + (i2 * 10 * f3), this.f30697i);
            int i4 = this.f30701m;
            int i5 = this.f30703o;
            int i6 = this.f30702n;
            canvas2 = canvas;
            canvas2.drawLine(i4 - i5, i6 - (i5 * 1.6f), i4 - i5, i6 + (i5 * 1.6f), this.f30697i);
            rectF = this.f30705q;
            f = -105.0f;
            f2 = 360.0f;
            z = false;
            paint = this.f30697i;
        } else {
            if (f3 <= 0.3d) {
                int i7 = this.f30701m;
                int i8 = this.f30703o;
                int i9 = this.f30702n;
                canvas.drawLine(i7 + i8, (i9 - (i8 * 1.6f)) + (((i8 * 3.2f) / 0.3f) * f3), i7 + i8, i9 + (i8 * 1.6f), this.f30697i);
                int i10 = this.f30701m;
                int i11 = this.f30703o;
                int i12 = this.f30702n;
                canvas.drawLine(i10 - i11, i12 - (i11 * 1.6f), i10 - i11, i12 + (i11 * 1.6f), this.f30697i);
                float f4 = this.f30706r;
                if (f4 != 0.0f) {
                    canvas.drawArc(this.f30704p, 0.0f, f4 * 600.0f, false, this.f30697i);
                }
            } else if (f3 <= 0.6d) {
                z = false;
                canvas.drawArc(this.f30704p, (f3 - 0.3f) * 600.0f, 180.0f - ((f3 - 0.3f) * 600.0f), false, this.f30697i);
                this.f30708t.reset();
                PathMeasure pathMeasure = this.f30709u;
                float f5 = this.f30710v;
                pathMeasure.getSegment(0.02f * f5, (0.38f * f5) + (((f5 * 0.42f) / 0.3f) * (this.f30706r - 0.3f)), this.f30708t, true);
                canvas.drawPath(this.f30708t, this.f30697i);
                rectF = this.f30705q;
                float f6 = this.f30706r;
                f = (f6 * 360.0f) - 105.0f;
                f2 = (1.0f - f6) * 360.0f;
                paint = this.f30697i;
                canvas2 = canvas;
            } else {
                int i13 = (f3 > 0.8d ? 1 : (f3 == 0.8d ? 0 : -1));
                this.f30708t.reset();
                PathMeasure pathMeasure2 = this.f30709u;
                if (i13 > 0) {
                    pathMeasure2.getSegment(this.f30703o * 10 * (this.f30706r - 1.0f), this.f30710v, this.f30708t, true);
                    canvas.drawPath(this.f30708t, this.f30697i);
                    return;
                }
                float f7 = this.f30710v;
                float f8 = this.f30706r;
                pathMeasure2.getSegment((0.02f * f7) + (((f7 * 0.2f) / 0.2f) * (f8 - 0.6f)), (0.8f * f7) + (((f7 * 0.2f) / 0.2f) * (f8 - 0.6f)), this.f30708t, true);
                canvas.drawPath(this.f30708t, this.f30697i);
            }
            rectF = this.f30705q;
            float f9 = this.f30706r;
            f = (f9 * 360.0f) - 105.0f;
            f2 = (1.0f - f9) * 360.0f;
            z = false;
            paint = this.f30697i;
            canvas2 = canvas;
        }
        canvas2.drawArc(rectF, f, f2, z, paint);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int i5 = (i * 9) / 10;
        this.f30699k = i5;
        this.f30700l = (i2 * 9) / 10;
        this.f30703o = i5 / m194b(4);
        this.f30701m = i / 2;
        this.f30702n = i2 / 2;
        int i6 = this.f30701m;
        int i7 = this.f30703o;
        int i8 = this.f30702n;
        this.f30704p = new RectF(i6 - i7, i8 + (i7 * 0.6f), i6 + i7, i8 + (i7 * 2.6f));
        int i9 = this.f30701m;
        int i10 = this.f30699k;
        int i11 = this.f30702n;
        int i12 = this.f30700l;
        this.f30705q = new RectF(i9 - (i10 / 2), i11 - (i12 / 2), i9 + (i10 / 2), i11 + (i12 / 2));
        Path path = this.f30707s;
        int i13 = this.f30701m;
        int i14 = this.f30703o;
        path.moveTo(i13 - i14, this.f30702n + (i14 * 1.8f));
        Path path2 = this.f30707s;
        int i15 = this.f30701m;
        int i16 = this.f30703o;
        path2.lineTo(i15 - i16, this.f30702n - (i16 * 1.8f));
        this.f30707s.lineTo(this.f30701m + this.f30703o, this.f30702n);
        this.f30707s.close();
        this.f30709u.setPath(this.f30707s, false);
        this.f30710v = this.f30709u.getLength();
    }

    public void setDuration(int i) {
        this.f30711w = i;
    }
}
