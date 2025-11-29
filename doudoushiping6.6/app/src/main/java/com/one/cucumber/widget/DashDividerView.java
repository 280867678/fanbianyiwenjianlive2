package com.one.cucumber.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0237k;
import android.util.AttributeSet;
import android.view.View;
import com.one.cucumber.C8607R;

/* loaded from: classes4.dex */
public class DashDividerView extends View {

    /* renamed from: a */
    public static int f37163a = 0;

    /* renamed from: b */
    public static int f37164b = 1;

    /* renamed from: c */
    private Paint f37165c;

    /* renamed from: d */
    private int f37166d;

    /* renamed from: e */
    private float f37167e;

    /* renamed from: f */
    private float f37168f;

    /* renamed from: g */
    private boolean f37169g;

    public DashDividerView(Context context) {
        this(context, null, 0);
    }

    public DashDividerView(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DashDividerView(Context context, @AbstractC0209ag AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f37167e = 0.0f;
        this.f37168f = 0.0f;
        this.f37169g = false;
        this.f37165c = new Paint();
        this.f37165c.setAntiAlias(true);
        this.f37165c.setStyle(Paint.Style.STROKE);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C8607R.styleable.DashDividerView);
            this.f37167e = obtainStyledAttributes.getFloat(C8607R.styleable.DashDividerView_android_dashGap, 0.0f);
            this.f37168f = obtainStyledAttributes.getFloat(C8607R.styleable.DashDividerView_android_dashWidth, 0.0f);
            this.f37166d = obtainStyledAttributes.getInt(C8607R.styleable.DashDividerView_dividerOrientation, f37163a);
            this.f37165c.setColor(obtainStyledAttributes.getColor(C8607R.styleable.DashDividerView_android_color, -1));
            obtainStyledAttributes.recycle();
            return;
        }
        this.f37166d = f37163a;
        this.f37165c.setColor(-1);
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.f37169g = true;
        if (this.f37166d == f37163a) {
            this.f37165c.setStrokeWidth(getHeight());
        } else {
            this.f37165c.setStrokeWidth(getWidth());
        }
        setDash(this.f37167e, this.f37168f);
    }

    public void setOrientation(int i) {
        if (this.f37166d != i) {
            int i2 = f37163a;
            if (i == i2) {
                this.f37166d = i2;
                int height = getHeight();
                if (height > 0) {
                    this.f37165c.setStrokeWidth(height);
                    invalidate();
                    return;
                }
                return;
            }
            this.f37166d = f37164b;
            int width = getWidth();
            if (width > 0) {
                this.f37165c.setStrokeWidth(width);
                invalidate();
            }
        }
    }

    public void setDash(float f, float f2) {
        float f3;
        float f4;
        this.f37167e = f;
        this.f37168f = f2;
        if (this.f37169g) {
            if (f <= 0.0f || f2 <= 0.0f) {
                float width = this.f37166d == f37163a ? getWidth() : getHeight();
                if (f2 <= 0.0f) {
                    f2 = getResources().getDimension(C8607R.dimen.dp_2);
                    f = ((width - f2) / ((int) (f4 / (2.0f * f2)))) - f2;
                } else {
                    float dimension = getResources().getDimension(C8607R.dimen.dp_2);
                    f2 = ((width + dimension) / ((int) (f3 / (2.0f * dimension)))) - dimension;
                    f = dimension;
                }
            }
            this.f37165c.setPathEffect(new DashPathEffect(new float[]{f, f2}, 0.0f));
            invalidate();
        }
    }

    public void setDashColor(@AbstractC0237k int i) {
        this.f37165c.setColor(i);
        invalidate();
    }

    public void setDashCap(Paint.Cap cap) {
        this.f37165c.setStrokeCap(cap);
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        try {
            if (this.f37166d == f37164b) {
                float width = getWidth() / 2.0f;
                canvas.drawLine(width, 0.0f, width, getHeight(), this.f37165c);
            } else {
                float height = getHeight() / 2.0f;
                canvas.drawLine(0.0f, height, getWidth(), height, this.f37165c);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
