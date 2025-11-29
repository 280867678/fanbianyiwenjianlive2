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
import com.shuyu.gsyvideoplayer.C11627R;

/* loaded from: classes.dex */
public class ENPlayView extends View {

    /* renamed from: a */
    public static int f61121a = 0;

    /* renamed from: b */
    public static int f61122b = 1;

    /* renamed from: c */
    public static int f61123c = -1;

    /* renamed from: d */
    public static int f61124d = -328966;

    /* renamed from: e */
    public static int f61125e = 4;

    /* renamed from: f */
    public static int f61126f = 4;

    /* renamed from: g */
    public static int f61127g = 1200;

    /* renamed from: h */
    private int f61128h;

    /* renamed from: i */
    private Paint f61129i;

    /* renamed from: j */
    private Paint f61130j;

    /* renamed from: k */
    private int f61131k;

    /* renamed from: l */
    private int f61132l;

    /* renamed from: m */
    private int f61133m;

    /* renamed from: n */
    private int f61134n;

    /* renamed from: o */
    private int f61135o;

    /* renamed from: p */
    private RectF f61136p;

    /* renamed from: q */
    private RectF f61137q;

    /* renamed from: r */
    private float f61138r;

    /* renamed from: s */
    private Path f61139s;

    /* renamed from: t */
    private Path f61140t;

    /* renamed from: u */
    private PathMeasure f61141u;

    /* renamed from: v */
    private float f61142v;

    /* renamed from: w */
    private int f61143w;

    public ENPlayView(Context context) {
        super(context);
        this.f61128h = f61122b;
        this.f61138r = 1.0f;
    }

    public ENPlayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f61128h = f61122b;
        this.f61138r = 1.0f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C11627R.styleable.play);
        int color = obtainStyledAttributes.getColor(C11627R.styleable.play_play_line_color, f61123c);
        int color2 = obtainStyledAttributes.getColor(C11627R.styleable.play_play_bg_line_color, f61124d);
        int integer = obtainStyledAttributes.getInteger(C11627R.styleable.play_play_line_width, m8702a(f61125e));
        int integer2 = obtainStyledAttributes.getInteger(C11627R.styleable.play_play_bg_line_width, m8702a(f61126f));
        obtainStyledAttributes.recycle();
        setLayerType(1, null);
        this.f61129i = new Paint(1);
        this.f61129i.setStyle(Paint.Style.STROKE);
        this.f61129i.setStrokeCap(Paint.Cap.ROUND);
        this.f61129i.setColor(color);
        this.f61129i.setStrokeWidth(integer);
        this.f61129i.setPathEffect(new CornerPathEffect(1.0f));
        this.f61130j = new Paint(1);
        this.f61130j.setStyle(Paint.Style.STROKE);
        this.f61130j.setStrokeCap(Paint.Cap.ROUND);
        this.f61130j.setColor(color2);
        this.f61130j.setStrokeWidth(integer2);
        this.f61139s = new Path();
        this.f61140t = new Path();
        this.f61141u = new PathMeasure();
        this.f61143w = f61127g;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f61131k = (i * 9) / 10;
        this.f61132l = (i2 * 9) / 10;
        this.f61135o = this.f61131k / m8702a(4);
        this.f61133m = i / 2;
        this.f61134n = i2 / 2;
        int i5 = this.f61133m;
        int i6 = this.f61135o;
        int i7 = this.f61134n;
        this.f61136p = new RectF(i5 - i6, i7 + (i6 * 0.6f), i5 + i6, i7 + (i6 * 2.6f));
        int i8 = this.f61133m;
        int i9 = this.f61131k;
        int i10 = this.f61134n;
        int i11 = this.f61132l;
        this.f61137q = new RectF(i8 - (i9 / 2), i10 - (i11 / 2), i8 + (i9 / 2), i10 + (i11 / 2));
        Path path = this.f61139s;
        int i12 = this.f61133m;
        int i13 = this.f61135o;
        path.moveTo(i12 - i13, this.f61134n + (i13 * 1.8f));
        Path path2 = this.f61139s;
        int i14 = this.f61133m;
        int i15 = this.f61135o;
        path2.lineTo(i14 - i15, this.f61134n - (i15 * 1.8f));
        this.f61139s.lineTo(this.f61133m + this.f61135o, this.f61134n);
        this.f61139s.close();
        this.f61141u.setPath(this.f61139s, false);
        this.f61142v = this.f61141u.getLength();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawCircle(this.f61133m, this.f61134n, this.f61131k / 2, this.f61130j);
        float f = this.f61138r;
        if (f < 0.0f) {
            int i = this.f61133m;
            int i2 = this.f61135o;
            int i3 = this.f61134n;
            canvas.drawLine(i + i2, (i3 - (i2 * 1.6f)) + (i2 * 10 * f), i + i2, i3 + (i2 * 1.6f) + (i2 * 10 * f), this.f61129i);
            int i4 = this.f61133m;
            int i5 = this.f61135o;
            int i6 = this.f61134n;
            canvas.drawLine(i4 - i5, i6 - (i5 * 1.6f), i4 - i5, i6 + (i5 * 1.6f), this.f61129i);
            canvas.drawArc(this.f61137q, -105.0f, 360.0f, false, this.f61129i);
        } else if (f <= 0.3d) {
            int i7 = this.f61133m;
            int i8 = this.f61135o;
            int i9 = this.f61134n;
            canvas.drawLine(i7 + i8, (i9 - (i8 * 1.6f)) + (((i8 * 3.2f) / 0.3f) * f), i7 + i8, i9 + (i8 * 1.6f), this.f61129i);
            int i10 = this.f61133m;
            int i11 = this.f61135o;
            int i12 = this.f61134n;
            canvas.drawLine(i10 - i11, i12 - (i11 * 1.6f), i10 - i11, i12 + (i11 * 1.6f), this.f61129i);
            float f2 = this.f61138r;
            if (f2 != 0.0f) {
                canvas.drawArc(this.f61136p, 0.0f, f2 * 600.0f, false, this.f61129i);
            }
            RectF rectF = this.f61137q;
            float f3 = this.f61138r;
            canvas.drawArc(rectF, (f3 * 360.0f) - 105.0f, (1.0f - f3) * 360.0f, false, this.f61129i);
        } else if (f <= 0.6d) {
            canvas.drawArc(this.f61136p, (f - 0.3f) * 600.0f, 180.0f - ((f - 0.3f) * 600.0f), false, this.f61129i);
            this.f61140t.reset();
            PathMeasure pathMeasure = this.f61141u;
            float f4 = this.f61142v;
            pathMeasure.getSegment(0.02f * f4, (0.38f * f4) + (((f4 * 0.42f) / 0.3f) * (this.f61138r - 0.3f)), this.f61140t, true);
            canvas.drawPath(this.f61140t, this.f61129i);
            RectF rectF2 = this.f61137q;
            float f5 = this.f61138r;
            canvas.drawArc(rectF2, (f5 * 360.0f) - 105.0f, (1.0f - f5) * 360.0f, false, this.f61129i);
        } else if (f <= 0.8d) {
            this.f61140t.reset();
            PathMeasure pathMeasure2 = this.f61141u;
            float f6 = this.f61142v;
            float f7 = this.f61138r;
            pathMeasure2.getSegment((0.02f * f6) + (((f6 * 0.2f) / 0.2f) * (f7 - 0.6f)), (0.8f * f6) + (((f6 * 0.2f) / 0.2f) * (f7 - 0.6f)), this.f61140t, true);
            canvas.drawPath(this.f61140t, this.f61129i);
            RectF rectF3 = this.f61137q;
            float f8 = this.f61138r;
            canvas.drawArc(rectF3, (f8 * 360.0f) - 105.0f, (1.0f - f8) * 360.0f, false, this.f61129i);
        } else {
            this.f61140t.reset();
            this.f61141u.getSegment(this.f61135o * 10 * (this.f61138r - 1.0f), this.f61142v, this.f61140t, true);
            canvas.drawPath(this.f61140t, this.f61129i);
        }
    }

    /* renamed from: a */
    public void m8703a() {
        int i = this.f61128h;
        int i2 = f61121a;
        if (i != i2) {
            this.f61128h = i2;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 100.0f);
            ofFloat.setDuration(this.f61143w);
            ofFloat.setInterpolator(new AnticipateInterpolator());
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: moe.codeest.enviews.ENPlayView.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    ENPlayView.this.f61138r = 1.0f - valueAnimator.getAnimatedFraction();
                    ENPlayView.this.invalidate();
                }
            });
            if (!ofFloat.isRunning()) {
                ofFloat.start();
            }
        }
    }

    /* renamed from: b */
    public void m8700b() {
        int i = this.f61128h;
        int i2 = f61122b;
        if (i != i2) {
            this.f61128h = i2;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 100.0f);
            ofFloat.setDuration(this.f61143w);
            ofFloat.setInterpolator(new AnticipateInterpolator());
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: moe.codeest.enviews.ENPlayView.2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    ENPlayView.this.f61138r = valueAnimator.getAnimatedFraction();
                    ENPlayView.this.invalidate();
                }
            });
            if (!ofFloat.isRunning()) {
                ofFloat.start();
            }
        }
    }

    public int getCurrentState() {
        return this.f61128h;
    }

    public void setDuration(int i) {
        this.f61143w = i;
    }

    /* renamed from: a */
    private int m8702a(int i) {
        return (int) TypedValue.applyDimension(1, i, getContext().getResources().getDisplayMetrics());
    }
}
