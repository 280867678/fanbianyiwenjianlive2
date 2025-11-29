package com.like;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.core.view.ViewCompat;

/* loaded from: classes.dex */
public class CircleView extends View {

    /* renamed from: a */
    public static final Property<CircleView, Float> f24879a = new Property<CircleView, Float>(Float.class, "innerCircleRadiusProgress") { // from class: com.like.CircleView.1
        /* renamed from: a */
        public Float get(CircleView circleView) {
            return Float.valueOf(circleView.getInnerCircleRadiusProgress());
        }

        /* renamed from: a */
        public void set(CircleView circleView, Float f) {
            circleView.setInnerCircleRadiusProgress(f.floatValue());
        }
    };

    /* renamed from: b */
    public static final Property<CircleView, Float> f24880b = new Property<CircleView, Float>(Float.class, "outerCircleRadiusProgress") { // from class: com.like.CircleView.2
        /* renamed from: a */
        public Float get(CircleView circleView) {
            return Float.valueOf(circleView.getOuterCircleRadiusProgress());
        }

        /* renamed from: a */
        public void set(CircleView circleView, Float f) {
            circleView.setOuterCircleRadiusProgress(f.floatValue());
        }
    };

    /* renamed from: h */
    private Bitmap f24886h;

    /* renamed from: i */
    private Canvas f24887i;

    /* renamed from: n */
    private int f24892n;

    /* renamed from: c */
    private int f24881c = -43230;

    /* renamed from: d */
    private int f24882d = -16121;

    /* renamed from: e */
    private ArgbEvaluator f24883e = new ArgbEvaluator();

    /* renamed from: f */
    private Paint f24884f = new Paint();

    /* renamed from: g */
    private Paint f24885g = new Paint();

    /* renamed from: j */
    private float f24888j = 0.0f;

    /* renamed from: k */
    private float f24889k = 0.0f;

    /* renamed from: l */
    private int f24890l = 0;

    /* renamed from: m */
    private int f24891m = 0;

    public CircleView(Context context) {
        super(context);
        m11794a();
    }

    public CircleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m11794a();
    }

    public CircleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m11794a();
    }

    /* renamed from: a */
    private void m11794a() {
        this.f24884f.setStyle(Paint.Style.FILL);
        this.f24885g.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    /* renamed from: a */
    public void m11793a(int i, int i2) {
        this.f24890l = i;
        this.f24891m = i2;
        invalidate();
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        super.onMeasure(i, i2);
        int i4 = this.f24890l;
        if (i4 != 0 && (i3 = this.f24891m) != 0) {
            setMeasuredDimension(i4, i3);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f24892n = i / 2;
        this.f24886h = Bitmap.createBitmap(getWidth(), getWidth(), Bitmap.Config.ARGB_8888);
        this.f24887i = new Canvas(this.f24886h);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f24887i.drawColor(ViewCompat.f3798r, PorterDuff.Mode.CLEAR);
        this.f24887i.drawCircle(getWidth() / 2, getHeight() / 2, this.f24888j * this.f24892n, this.f24884f);
        this.f24887i.drawCircle(getWidth() / 2, getHeight() / 2, this.f24889k * this.f24892n, this.f24885g);
        canvas.drawBitmap(this.f24886h, 0.0f, 0.0f, (Paint) null);
    }

    public void setInnerCircleRadiusProgress(float f) {
        this.f24889k = f;
        postInvalidate();
    }

    public float getInnerCircleRadiusProgress() {
        return this.f24889k;
    }

    public void setOuterCircleRadiusProgress(float f) {
        this.f24888j = f;
        m11792b();
        postInvalidate();
    }

    /* renamed from: b */
    private void m11792b() {
        this.f24884f.setColor(((Integer) this.f24883e.evaluate((float) C4370d.m11754a((float) C4370d.m11755a(this.f24888j, 0.5d, 1.0d), 0.5d, 1.0d, 0.0d, 1.0d), Integer.valueOf(this.f24881c), Integer.valueOf(this.f24882d))).intValue());
    }

    public float getOuterCircleRadiusProgress() {
        return this.f24888j;
    }

    public void setStartColor(@ColorInt int i) {
        this.f24881c = i;
        invalidate();
    }

    public void setEndColor(@ColorInt int i) {
        this.f24882d = i;
        invalidate();
    }
}
