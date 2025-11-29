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
import com.shuyu.gsyvideoplayer.C6705R;

/* loaded from: classes2.dex */
public class ENPlayView extends View {

    /* renamed from: a */
    public static int f36334a = 0;

    /* renamed from: b */
    public static int f36335b = 1;

    /* renamed from: c */
    public static int f36336c = -1;

    /* renamed from: d */
    public static int f36337d = -328966;

    /* renamed from: e */
    public static int f36338e = 4;

    /* renamed from: f */
    public static int f36339f = 4;

    /* renamed from: g */
    public static int f36340g = 1200;

    /* renamed from: h */
    private int f36341h;

    /* renamed from: i */
    private Paint f36342i;

    /* renamed from: j */
    private Paint f36343j;

    /* renamed from: k */
    private int f36344k;

    /* renamed from: l */
    private int f36345l;

    /* renamed from: m */
    private int f36346m;

    /* renamed from: n */
    private int f36347n;

    /* renamed from: o */
    private int f36348o;

    /* renamed from: p */
    private RectF f36349p;

    /* renamed from: q */
    private RectF f36350q;

    /* renamed from: r */
    private float f36351r;

    /* renamed from: s */
    private Path f36352s;

    /* renamed from: t */
    private Path f36353t;

    /* renamed from: u */
    private PathMeasure f36354u;

    /* renamed from: v */
    private float f36355v;

    /* renamed from: w */
    private int f36356w;

    public ENPlayView(Context context) {
        super(context);
        this.f36341h = f36335b;
        this.f36351r = 1.0f;
    }

    public ENPlayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f36341h = f36335b;
        this.f36351r = 1.0f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6705R.styleable.play);
        int color = obtainStyledAttributes.getColor(C6705R.styleable.play_play_line_color, f36336c);
        int color2 = obtainStyledAttributes.getColor(C6705R.styleable.play_play_bg_line_color, f36337d);
        int integer = obtainStyledAttributes.getInteger(C6705R.styleable.play_play_line_width, m1927a(f36338e));
        int integer2 = obtainStyledAttributes.getInteger(C6705R.styleable.play_play_bg_line_width, m1927a(f36339f));
        obtainStyledAttributes.recycle();
        setLayerType(1, null);
        this.f36342i = new Paint(1);
        this.f36342i.setStyle(Paint.Style.STROKE);
        this.f36342i.setStrokeCap(Paint.Cap.ROUND);
        this.f36342i.setColor(color);
        this.f36342i.setStrokeWidth(integer);
        this.f36342i.setPathEffect(new CornerPathEffect(1.0f));
        this.f36343j = new Paint(1);
        this.f36343j.setStyle(Paint.Style.STROKE);
        this.f36343j.setStrokeCap(Paint.Cap.ROUND);
        this.f36343j.setColor(color2);
        this.f36343j.setStrokeWidth(integer2);
        this.f36352s = new Path();
        this.f36353t = new Path();
        this.f36354u = new PathMeasure();
        this.f36356w = f36340g;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f36344k = (i * 9) / 10;
        this.f36345l = (i2 * 9) / 10;
        this.f36348o = this.f36344k / m1927a(4);
        this.f36346m = i / 2;
        this.f36347n = i2 / 2;
        int i5 = this.f36346m;
        int i6 = this.f36348o;
        int i7 = this.f36347n;
        this.f36349p = new RectF(i5 - i6, i7 + (i6 * 0.6f), i5 + i6, i7 + (i6 * 2.6f));
        int i8 = this.f36346m;
        int i9 = this.f36344k;
        int i10 = this.f36347n;
        int i11 = this.f36345l;
        this.f36350q = new RectF(i8 - (i9 / 2), i10 - (i11 / 2), i8 + (i9 / 2), i10 + (i11 / 2));
        Path path = this.f36352s;
        int i12 = this.f36346m;
        int i13 = this.f36348o;
        path.moveTo(i12 - i13, this.f36347n + (i13 * 1.8f));
        Path path2 = this.f36352s;
        int i14 = this.f36346m;
        int i15 = this.f36348o;
        path2.lineTo(i14 - i15, this.f36347n - (i15 * 1.8f));
        this.f36352s.lineTo(this.f36346m + this.f36348o, this.f36347n);
        this.f36352s.close();
        this.f36354u.setPath(this.f36352s, false);
        this.f36355v = this.f36354u.getLength();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawCircle(this.f36346m, this.f36347n, this.f36344k / 2, this.f36343j);
        float f = this.f36351r;
        if (f < 0.0f) {
            int i = this.f36346m;
            int i2 = this.f36348o;
            int i3 = this.f36347n;
            canvas.drawLine(i + i2, (i3 - (i2 * 1.6f)) + (i2 * 10 * f), i + i2, i3 + (i2 * 1.6f) + (i2 * 10 * f), this.f36342i);
            int i4 = this.f36346m;
            int i5 = this.f36348o;
            int i6 = this.f36347n;
            canvas.drawLine(i4 - i5, i6 - (i5 * 1.6f), i4 - i5, i6 + (i5 * 1.6f), this.f36342i);
            canvas.drawArc(this.f36350q, -105.0f, 360.0f, false, this.f36342i);
        } else if (f <= 0.3d) {
            int i7 = this.f36346m;
            int i8 = this.f36348o;
            int i9 = this.f36347n;
            canvas.drawLine(i7 + i8, (i9 - (i8 * 1.6f)) + (((i8 * 3.2f) / 0.3f) * f), i7 + i8, i9 + (i8 * 1.6f), this.f36342i);
            int i10 = this.f36346m;
            int i11 = this.f36348o;
            int i12 = this.f36347n;
            canvas.drawLine(i10 - i11, i12 - (i11 * 1.6f), i10 - i11, i12 + (i11 * 1.6f), this.f36342i);
            float f2 = this.f36351r;
            if (f2 != 0.0f) {
                canvas.drawArc(this.f36349p, 0.0f, f2 * 600.0f, false, this.f36342i);
            }
            RectF rectF = this.f36350q;
            float f3 = this.f36351r;
            canvas.drawArc(rectF, (f3 * 360.0f) - 105.0f, (1.0f - f3) * 360.0f, false, this.f36342i);
        } else if (f <= 0.6d) {
            canvas.drawArc(this.f36349p, (f - 0.3f) * 600.0f, 180.0f - ((f - 0.3f) * 600.0f), false, this.f36342i);
            this.f36353t.reset();
            PathMeasure pathMeasure = this.f36354u;
            float f4 = this.f36355v;
            pathMeasure.getSegment(0.02f * f4, (0.38f * f4) + (((f4 * 0.42f) / 0.3f) * (this.f36351r - 0.3f)), this.f36353t, true);
            canvas.drawPath(this.f36353t, this.f36342i);
            RectF rectF2 = this.f36350q;
            float f5 = this.f36351r;
            canvas.drawArc(rectF2, (f5 * 360.0f) - 105.0f, (1.0f - f5) * 360.0f, false, this.f36342i);
        } else if (f <= 0.8d) {
            this.f36353t.reset();
            PathMeasure pathMeasure2 = this.f36354u;
            float f6 = this.f36355v;
            float f7 = this.f36351r;
            pathMeasure2.getSegment((0.02f * f6) + (((f6 * 0.2f) / 0.2f) * (f7 - 0.6f)), (0.8f * f6) + (((f6 * 0.2f) / 0.2f) * (f7 - 0.6f)), this.f36353t, true);
            canvas.drawPath(this.f36353t, this.f36342i);
            RectF rectF3 = this.f36350q;
            float f8 = this.f36351r;
            canvas.drawArc(rectF3, (f8 * 360.0f) - 105.0f, (1.0f - f8) * 360.0f, false, this.f36342i);
        } else {
            this.f36353t.reset();
            this.f36354u.getSegment(this.f36348o * 10 * (this.f36351r - 1.0f), this.f36355v, this.f36353t, true);
            canvas.drawPath(this.f36353t, this.f36342i);
        }
    }

    /* renamed from: a */
    public void m1928a() {
        int i = this.f36341h;
        int i2 = f36334a;
        if (i != i2) {
            this.f36341h = i2;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 100.0f);
            ofFloat.setDuration(this.f36356w);
            ofFloat.setInterpolator(new AnticipateInterpolator());
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: moe.codeest.enviews.ENPlayView.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    ENPlayView.this.f36351r = 1.0f - valueAnimator.getAnimatedFraction();
                    ENPlayView.this.invalidate();
                }
            });
            if (!ofFloat.isRunning()) {
                ofFloat.start();
            }
        }
    }

    /* renamed from: b */
    public void m1925b() {
        int i = this.f36341h;
        int i2 = f36335b;
        if (i != i2) {
            this.f36341h = i2;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 100.0f);
            ofFloat.setDuration(this.f36356w);
            ofFloat.setInterpolator(new AnticipateInterpolator());
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: moe.codeest.enviews.ENPlayView.2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    ENPlayView.this.f36351r = valueAnimator.getAnimatedFraction();
                    ENPlayView.this.invalidate();
                }
            });
            if (!ofFloat.isRunning()) {
                ofFloat.start();
            }
        }
    }

    public int getCurrentState() {
        return this.f36341h;
    }

    public void setDuration(int i) {
        this.f36356w = i;
    }

    /* renamed from: a */
    private int m1927a(int i) {
        return (int) TypedValue.applyDimension(1, i, getContext().getResources().getDisplayMetrics());
    }
}
