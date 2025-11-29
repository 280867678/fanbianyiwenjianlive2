package com.fanchen.imovie.view;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.RelativeLayout;
import com.aiyouni.sdd67.R;
import us.ljj.vip01.C5413R;

/* loaded from: classes.dex */
public class StatusBarLayout extends RelativeLayout {

    /* renamed from: a */
    public int f12947a;

    /* renamed from: b */
    public Rect f12948b;

    /* renamed from: c */
    public Paint f12949c;

    /* renamed from: d */
    public int f12950d;

    public StatusBarLayout(Context context) {
        super(context);
        this.f12947a = 0;
        m31481b(context);
    }

    /* renamed from: a */
    public int m31483a(Context context) {
        try {
            Class<?> cls = Class.forName("com.android.internal.R$dimen");
            return context.getResources().getDimensionPixelSize(Integer.parseInt(cls.getField("status_bar_height").get(cls.newInstance()).toString()));
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    /* renamed from: b */
    public final void m31481b(Context context) {
        setFitsSystemWindows(true);
        this.f12949c = new Paint();
        if (this.f12947a == 0) {
            this.f12949c.setColor(m31482a(context, R.attr.colorPrimary));
        } else {
            this.f12949c.setColor(getResources().getColor(R.color.colorPrimary));
        }
        this.f12949c.setAntiAlias(true);
        this.f12949c.setStyle(Paint.Style.FILL);
        this.f12948b = new Rect();
        this.f12950d = m31483a(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        try {
            this.f12948b.set(getLeft(), getTop(), getRight(), this.f12950d);
            canvas.drawRect(this.f12948b, this.f12949c);
            super.dispatchDraw(canvas);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setStatusBarColorPaint(int i) {
        this.f12949c.setColor(i);
    }

    public StatusBarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12947a = 0;
        m31481b(context);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5413R.styleable.StatusBarColorLayout);
        this.f12947a = obtainStyledAttributes.getColor(0, 0);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    public int m31482a(Context context, int i) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i, typedValue, true);
        return typedValue.data;
    }

    public StatusBarLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f12947a = 0;
        m31481b(context);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5413R.styleable.StatusBarColorLayout);
        this.f12947a = obtainStyledAttributes.getColor(0, 0);
        obtainStyledAttributes.recycle();
    }

    @TargetApi(21)
    public StatusBarLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f12947a = 0;
        m31481b(context);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5413R.styleable.StatusBarColorLayout);
        this.f12947a = obtainStyledAttributes.getColor(0, 0);
        obtainStyledAttributes.recycle();
    }
}
