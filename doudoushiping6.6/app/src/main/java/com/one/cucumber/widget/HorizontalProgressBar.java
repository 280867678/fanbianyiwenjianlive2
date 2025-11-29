package com.one.cucumber.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0213ak;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.one.cucumber.C8607R;
import java.text.DecimalFormat;

/* loaded from: classes4.dex */
public class HorizontalProgressBar extends View {

    /* renamed from: B */
    private int f37347B;

    /* renamed from: C */
    private AbstractC10938a f37348C;

    /* renamed from: b */
    private Paint f37350b;

    /* renamed from: c */
    private Paint f37351c;

    /* renamed from: d */
    private Paint f37352d;

    /* renamed from: e */
    private Paint f37353e;

    /* renamed from: f */
    private int f37354f;

    /* renamed from: g */
    private int f37355g;

    /* renamed from: h */
    private int f37356h;

    /* renamed from: i */
    private float f37357i;

    /* renamed from: k */
    private ValueAnimator f37359k;

    /* renamed from: n */
    private int f37362n;

    /* renamed from: o */
    private int f37363o;

    /* renamed from: p */
    private int f37364p;

    /* renamed from: q */
    private int f37365q;

    /* renamed from: s */
    private int f37367s;

    /* renamed from: t */
    private int f37368t;

    /* renamed from: u */
    private float f37369u;

    /* renamed from: x */
    private int f37372x;

    /* renamed from: j */
    private float f37358j = -1.0f;

    /* renamed from: l */
    private int f37360l = 1000;

    /* renamed from: m */
    private int f37361m = 500;

    /* renamed from: r */
    private Path f37366r = new Path();

    /* renamed from: v */
    private Rect f37370v = new Rect();

    /* renamed from: w */
    private String f37371w = "0";

    /* renamed from: y */
    private int f37373y = -5526613;

    /* renamed from: z */
    private int f37374z = -2050453;

    /* renamed from: A */
    private RectF f37346A = new RectF();

    /* renamed from: a */
    RectF f37349a = new RectF();

    /* renamed from: com.one.cucumber.widget.HorizontalProgressBar$a */
    /* loaded from: classes4.dex */
    public interface AbstractC10938a {
        /* renamed from: a */
        void m35289a(float f);
    }

    /* renamed from: b */
    public static int m35305b(double d) {
        return (int) d;
    }

    public HorizontalProgressBar(Context context) {
        super(context);
    }

    public HorizontalProgressBar(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
        m35293e();
        m35292f();
    }

    /* renamed from: e */
    private void m35293e() {
        this.f37362n = m35303b(4);
        this.f37364p = m35303b(25);
        this.f37365q = m35303b(50);
        this.f37363o = m35303b(1);
        this.f37367s = m35303b(5);
        this.f37347B = m35303b(15);
        this.f37372x = m35297c(14);
        this.f37368t = m35303b(20);
        this.f37356h = this.f37364p + this.f37363o + this.f37367s + this.f37362n + this.f37368t;
    }

    /* renamed from: f */
    private void m35292f() {
        this.f37350b = m35312a(this.f37362n, this.f37373y, Paint.Style.STROKE);
        this.f37351c = m35312a(this.f37362n, this.f37374z, Paint.Style.STROKE);
        this.f37352d = m35312a(this.f37363o, this.f37374z, Paint.Style.FILL);
        m35291g();
    }

    /* renamed from: g */
    private void m35291g() {
        this.f37353e = new Paint(1);
        this.f37353e.setTextSize(this.f37372x);
        this.f37353e.setColor(getResources().getColor(C8607R.color.color_323232));
        this.f37353e.setTextAlign(Paint.Align.CENTER);
        this.f37353e.setAntiAlias(true);
    }

    /* renamed from: a */
    private Paint m35312a(int i, int i2, Paint.Style style) {
        Paint paint = new Paint(1);
        paint.setStrokeWidth(i);
        paint.setColor(i2);
        paint.setAntiAlias(true);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStyle(style);
        return paint;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        setMeasuredDimension(m35313a(View.MeasureSpec.getMode(i), View.MeasureSpec.getSize(i)), m35302b(View.MeasureSpec.getMode(i2), View.MeasureSpec.getSize(i2)));
    }

    /* renamed from: a */
    private int m35313a(int i, int i2) {
        if (!(i == Integer.MIN_VALUE || i == 0 || i != 1073741824)) {
            this.f37354f = i2;
        }
        return this.f37354f;
    }

    /* renamed from: b */
    private int m35302b(int i, int i2) {
        if (i == Integer.MIN_VALUE || i == 0) {
            this.f37355g = this.f37356h;
        } else if (i == 1073741824) {
            this.f37355g = i2;
        }
        return this.f37355g;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f37358j >= 0.0f) {
            canvas.drawLine(getPaddingLeft(), this.f37364p + this.f37368t, getWidth() - getPaddingRight(), this.f37364p + this.f37368t, this.f37350b);
            float paddingLeft = getPaddingLeft();
            int i = this.f37364p;
            int i2 = this.f37368t;
            canvas.drawLine(paddingLeft, i + i2, this.f37358j, i + i2, this.f37351c);
            m35311a(canvas);
            m35310a(canvas, this.f37371w);
        }
    }

    /* renamed from: a */
    private void m35311a(Canvas canvas) {
        m35301b(canvas);
        m35296c(canvas);
    }

    /* renamed from: b */
    private void m35301b(Canvas canvas) {
        RectF rectF = this.f37346A;
        float f = this.f37369u;
        int i = this.f37365q;
        rectF.set(f - (i / 2), 0.0f, f + (i / 2), this.f37364p);
        RectF rectF2 = this.f37346A;
        int i2 = this.f37347B;
        canvas.drawRoundRect(rectF2, i2, i2, this.f37352d);
    }

    /* renamed from: c */
    private void m35296c(Canvas canvas) {
        Path path = this.f37366r;
        int i = this.f37365q;
        path.moveTo((((i / 2) - this.f37367s) + this.f37369u) - (i / 2), this.f37364p);
        Path path2 = this.f37366r;
        int i2 = this.f37365q;
        path2.lineTo(((i2 / 2) + this.f37369u) - (i2 / 2), this.f37364p + this.f37367s);
        Path path3 = this.f37366r;
        int i3 = this.f37365q;
        path3.lineTo((((i3 / 2) + this.f37367s) + this.f37369u) - (i3 / 2), this.f37364p);
        canvas.drawPath(this.f37366r, this.f37352d);
        this.f37366r.reset();
    }

    /* renamed from: a */
    private void m35310a(Canvas canvas, String str) {
        Rect rect = this.f37370v;
        float f = this.f37369u;
        int i = this.f37365q;
        rect.left = ((int) f) - (i / 2);
        rect.top = 0;
        rect.right = ((int) f) + (i / 2);
        rect.bottom = this.f37364p;
        Paint.FontMetricsInt fontMetricsInt = this.f37353e.getFontMetricsInt();
        canvas.drawText(str, this.f37370v.centerX(), (((this.f37370v.bottom + this.f37370v.top) - fontMetricsInt.bottom) - fontMetricsInt.top) / 2, this.f37353e);
    }

    /* renamed from: h */
    private void m35290h() {
        this.f37359k = ValueAnimator.ofFloat(0.0f, this.f37357i);
        this.f37359k.setDuration(this.f37360l);
        this.f37359k.setStartDelay(this.f37361m);
        this.f37359k.setInterpolator(new LinearInterpolator());
        this.f37359k.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.one.cucumber.widget.HorizontalProgressBar.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                HorizontalProgressBar horizontalProgressBar = HorizontalProgressBar.this;
                horizontalProgressBar.f37358j = ((((horizontalProgressBar.f37354f - HorizontalProgressBar.this.getPaddingLeft()) - HorizontalProgressBar.this.getPaddingRight()) * floatValue) / 100.0f) + HorizontalProgressBar.this.getPaddingLeft();
                if (HorizontalProgressBar.this.f37348C != null) {
                    HorizontalProgressBar.this.f37348C.m35289a(floatValue);
                }
                HorizontalProgressBar horizontalProgressBar2 = HorizontalProgressBar.this;
                horizontalProgressBar2.f37369u = horizontalProgressBar2.f37358j;
                HorizontalProgressBar.this.invalidate();
            }
        });
        this.f37359k.start();
    }

    /* renamed from: a */
    public HorizontalProgressBar m35315a(float f) {
        this.f37357i = f;
        m35290h();
        return this;
    }

    public void setTextString(String str) {
        this.f37371w = str;
    }

    /* renamed from: b */
    public HorizontalProgressBar m35304b(float f) {
        this.f37357i = f;
        this.f37358j = (this.f37354f * f) / 100.0f;
        this.f37371w = m35314a(m35305b(f));
        invalidate();
        return this;
    }

    /* renamed from: a */
    public void m35317a() {
        ValueAnimator valueAnimator = this.f37359k;
        if (valueAnimator != null && !valueAnimator.isRunning() && !this.f37359k.isStarted()) {
            this.f37359k.start();
        }
    }

    @AbstractC0213ak(m72228b = 19)
    /* renamed from: b */
    public void m35306b() {
        ValueAnimator valueAnimator = this.f37359k;
        if (valueAnimator != null) {
            valueAnimator.pause();
        }
    }

    @AbstractC0213ak(m72228b = 19)
    /* renamed from: c */
    public void m35298c() {
        ValueAnimator valueAnimator = this.f37359k;
        if (valueAnimator != null) {
            valueAnimator.resume();
        }
    }

    /* renamed from: d */
    public void m35294d() {
        ValueAnimator valueAnimator = this.f37359k;
        if (valueAnimator != null) {
            valueAnimator.end();
        }
    }

    /* renamed from: a */
    public HorizontalProgressBar m35309a(AbstractC10938a aVar) {
        this.f37348C = aVar;
        return this;
    }

    /* renamed from: a */
    public static String m35316a(double d) {
        return new DecimalFormat("0.00").format(d);
    }

    /* renamed from: a */
    public static String m35314a(int i) {
        return new DecimalFormat("0").format(i);
    }

    /* renamed from: b */
    protected int m35303b(int i) {
        return (int) TypedValue.applyDimension(1, i, getResources().getDisplayMetrics());
    }

    /* renamed from: c */
    protected int m35297c(int i) {
        return (int) TypedValue.applyDimension(2, i, getResources().getDisplayMetrics());
    }
}
