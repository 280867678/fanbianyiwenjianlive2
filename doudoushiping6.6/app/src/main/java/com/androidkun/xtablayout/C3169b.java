package com.androidkun.xtablayout;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* renamed from: com.androidkun.xtablayout.b */
/* loaded from: classes2.dex */
public class C3169b extends Drawable {

    /* renamed from: a */
    public static final int f9545a = 0;

    /* renamed from: b */
    public static final int f9546b = 1;

    /* renamed from: c */
    public static final int f9547c = 2;

    /* renamed from: e */
    private RectF f9549e;

    /* renamed from: h */
    private int f9552h;

    /* renamed from: f */
    private int f9550f = -16777216;

    /* renamed from: g */
    private int f9551g = 0;

    /* renamed from: i */
    private int f9553i = 1;

    /* renamed from: d */
    private Paint f9548d = new Paint();

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public C3169b(Context context) {
        this.f9552h = m61467a(context, 2.0f);
        this.f9548d.setColor(this.f9550f);
        this.f9548d.setAntiAlias(true);
    }

    /* renamed from: a */
    public void m61469a(int i) {
        this.f9548d.setColor(i);
    }

    /* renamed from: b */
    public void m61466b(int i) {
        if (i == 0 || i == 1 || i == 2) {
            this.f9553i = i;
            return;
        }
        throw new IllegalArgumentException("Gravity must be one of 0(DividerDrawable.TOP)、1(DividerDrawable.CENTER) and 2(DividerDrawable.BOTTOM)");
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        canvas.drawColor(0);
        int i = this.f9551g;
        if (i == 0 || i >= this.f9549e.bottom) {
            canvas.drawRect(this.f9549e, this.f9548d);
            return;
        }
        int i2 = (int) ((this.f9549e.bottom - this.f9551g) / 2.0f);
        int i3 = this.f9553i;
        if (i3 == 0) {
            canvas.drawRect(this.f9549e.left, this.f9549e.top, this.f9549e.right, this.f9549e.bottom - (i2 * 2), this.f9548d);
        } else if (i3 == 1) {
            float f = i2;
            canvas.drawRect(this.f9549e.left, this.f9549e.top + f, this.f9549e.right, this.f9549e.bottom - f, this.f9548d);
        } else if (i3 == 2) {
            canvas.drawRect(this.f9549e.left, this.f9549e.top + (i2 * 2), this.f9549e.right, this.f9549e.bottom, this.f9548d);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i, int i2, int i3, int i4) {
        super.setBounds(i, i2, i3, i4);
        this.f9549e = new RectF(i, i2, i3, i4);
    }

    /* renamed from: a */
    public void m61468a(int i, int i2) {
        this.f9552h = i;
        this.f9551g = i2;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return super.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f9552h;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f9548d.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f9548d.setColorFilter(colorFilter);
    }

    /* renamed from: a */
    public int m61467a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
