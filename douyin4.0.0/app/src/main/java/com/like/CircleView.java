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

/* loaded from: classes2.dex */
public class CircleView extends View {

    /* renamed from: a */
    public static final Property<CircleView, Float> f27063a = new Property<CircleView, Float>(Float.class, "innerCircleRadiusProgress") { // from class: com.like.CircleView.1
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
    public static final Property<CircleView, Float> f27064b = new Property<CircleView, Float>(Float.class, "outerCircleRadiusProgress") { // from class: com.like.CircleView.2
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
    private Bitmap f27070h;

    /* renamed from: i */
    private Canvas f27071i;

    /* renamed from: n */
    private int f27076n;

    /* renamed from: c */
    private int f27065c = -43230;

    /* renamed from: d */
    private int f27066d = -16121;

    /* renamed from: e */
    private ArgbEvaluator f27067e = new ArgbEvaluator();

    /* renamed from: f */
    private Paint f27068f = new Paint();

    /* renamed from: g */
    private Paint f27069g = new Paint();

    /* renamed from: j */
    private float f27072j = 0.0f;

    /* renamed from: k */
    private float f27073k = 0.0f;

    /* renamed from: l */
    private int f27074l = 0;

    /* renamed from: m */
    private int f27075m = 0;

    public CircleView(Context context) {
        super(context);
        m14196a();
    }

    public CircleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m14196a();
    }

    public CircleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m14196a();
    }

    /* renamed from: a */
    private void m14196a() {
        this.f27068f.setStyle(Paint.Style.FILL);
        this.f27069g.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    /* renamed from: a */
    public void m14195a(int i, int i2) {
        this.f27074l = i;
        this.f27075m = i2;
        invalidate();
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        super.onMeasure(i, i2);
        int i4 = this.f27074l;
        if (i4 != 0 && (i3 = this.f27075m) != 0) {
            setMeasuredDimension(i4, i3);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f27076n = i / 2;
        this.f27070h = Bitmap.createBitmap(getWidth(), getWidth(), Bitmap.Config.ARGB_8888);
        this.f27071i = new Canvas(this.f27070h);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f27071i.drawColor(ViewCompat.f5178r, PorterDuff.Mode.CLEAR);
        this.f27071i.drawCircle(getWidth() / 2, getHeight() / 2, this.f27072j * this.f27076n, this.f27068f);
        this.f27071i.drawCircle(getWidth() / 2, getHeight() / 2, this.f27073k * this.f27076n, this.f27069g);
        canvas.drawBitmap(this.f27070h, 0.0f, 0.0f, (Paint) null);
    }

    public void setInnerCircleRadiusProgress(float f) {
        this.f27073k = f;
        postInvalidate();
    }

    public float getInnerCircleRadiusProgress() {
        return this.f27073k;
    }

    public void setOuterCircleRadiusProgress(float f) {
        this.f27072j = f;
        m14194b();
        postInvalidate();
    }

    /* renamed from: b */
    private void m14194b() {
        this.f27068f.setColor(((Integer) this.f27067e.evaluate((float) C4759d.m14156a((float) C4759d.m14157a(this.f27072j, 0.5d, 1.0d), 0.5d, 1.0d, 0.0d, 1.0d), Integer.valueOf(this.f27065c), Integer.valueOf(this.f27066d))).intValue());
    }

    public float getOuterCircleRadiusProgress() {
        return this.f27072j;
    }

    public void setStartColor(@ColorInt int i) {
        this.f27065c = i;
        invalidate();
    }

    public void setEndColor(@ColorInt int i) {
        this.f27066d = i;
        invalidate();
    }
}
