package com.slzhibo.library.p018ui.view.widget.guideview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;

/* renamed from: com.slzhibo.library.ui.view.widget.guideview.MaskView */
/* loaded from: classes2.dex */
public class MaskView extends ViewGroup {

    /* renamed from: b */
    public final RectF f8653b;

    /* renamed from: c */
    public Bitmap f8654c;

    /* renamed from: d */
    public final RectF f8655d;

    /* renamed from: e */
    public final RectF f8656e;

    /* renamed from: f */
    public final Paint f8657f;

    /* renamed from: g */
    public int f8658g;

    /* renamed from: h */
    public int f8659h;

    /* renamed from: i */
    public int f8660i;

    /* renamed from: j */
    public int f8661j;

    /* renamed from: k */
    public int f8662k;

    /* renamed from: l */
    public boolean f8663l;

    /* renamed from: m */
    public int f8664m;

    /* renamed from: n */
    public int f8665n;

    /* renamed from: o */
    public Paint f8666o;

    /* renamed from: p */
    public Paint f8667p;

    /* renamed from: q */
    public Bitmap f8668q;

    /* renamed from: r */
    public Canvas f8669r;

    /* renamed from: s */
    public boolean f8670s;

    /* renamed from: t */
    public int f8671t;

    /* renamed from: u */
    public int f8672u;

    /* renamed from: v */
    public boolean f8673v;

    /* renamed from: w */
    public PorterDuffXfermode f8674w;

    /* renamed from: com.slzhibo.library.ui.view.widget.guideview.MaskView$LayoutParams */
    /* loaded from: classes2.dex */
    public static class LayoutParams extends ViewGroup.LayoutParams {

        /* renamed from: a */
        public int f8675a = 4;

        /* renamed from: b */
        public int f8676b = 32;

        /* renamed from: c */
        public int f8677c = 0;

        /* renamed from: d */
        public int f8678d = 0;

        public LayoutParams(int i, int i2) {
            super(i, i2);
        }
    }

    public MaskView(Context context) {
        this(context, null, 0);
    }

    /* renamed from: a */
    public final void m13902a(View view, RectF rectF, int i) {
        if (i == 16) {
            rectF.left = this.f8653b.left;
            rectF.right = rectF.left + view.getMeasuredWidth();
        } else if (i == 32) {
            rectF.left = (this.f8653b.width() - view.getMeasuredWidth()) / 2.0f;
            rectF.right = (this.f8653b.width() + view.getMeasuredWidth()) / 2.0f;
            rectF.offset(this.f8653b.left, 0.0f);
        } else if (i == 48) {
            rectF.right = this.f8653b.right;
            rectF.left = rectF.right - view.getMeasuredWidth();
        }
    }

    /* renamed from: b */
    public final void m13900b(View view, RectF rectF, int i) {
        if (i == 16) {
            rectF.top = this.f8653b.top;
            rectF.bottom = rectF.top + view.getMeasuredHeight();
        } else if (i == 32) {
            rectF.top = (this.f8653b.width() - view.getMeasuredHeight()) / 2.0f;
            rectF.bottom = (this.f8653b.width() + view.getMeasuredHeight()) / 2.0f;
            rectF.offset(0.0f, this.f8653b.top);
        } else if (i == 48) {
            RectF rectF2 = this.f8653b;
            rectF.bottom = rectF2.bottom;
            rectF.top = rectF2.bottom - view.getMeasuredHeight();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        long drawingTime = getDrawingTime();
        for (int i = 0; i < getChildCount(); i++) {
            try {
                drawChild(canvas, getChildAt(i), drawingTime);
            } catch (NullPointerException unused) {
                return;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            clearFocus();
            this.f8669r.setBitmap(null);
            this.f8668q = null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = this.f8672u;
        if (i != 0) {
            this.f8653b.offset(0.0f, i);
            this.f8671t += this.f8672u;
            this.f8672u = 0;
        }
        this.f8668q.eraseColor(0);
        this.f8669r.drawColor(this.f8657f.getColor());
        if (!this.f8663l) {
            int i2 = this.f8665n;
            if (i2 == 0) {
                Canvas canvas2 = this.f8669r;
                RectF rectF = this.f8653b;
                int i3 = this.f8664m;
                canvas2.drawRoundRect(rectF, i3, i3, this.f8666o);
            } else if (i2 == 1) {
                this.f8669r.drawCircle(this.f8653b.centerX(), this.f8653b.centerY(), this.f8653b.width() / 2.0f, this.f8666o);
            } else if (i2 != 2) {
                Canvas canvas3 = this.f8669r;
                RectF rectF2 = this.f8653b;
                int i4 = this.f8664m;
                canvas3.drawRoundRect(rectF2, i4, i4, this.f8666o);
            } else {
                this.f8653b.inset(-30.0f, -30.0f);
                this.f8667p.setXfermode(this.f8674w);
                this.f8669r.drawOval(this.f8653b, this.f8667p);
                this.f8667p.setXfermode(null);
                this.f8653b.inset(-1.0f, -1.0f);
                this.f8669r.drawBitmap(this.f8654c, (Rect) null, this.f8653b, this.f8667p);
            }
        }
        Bitmap bitmap = this.f8668q;
        RectF rectF3 = this.f8655d;
        canvas.drawBitmap(bitmap, rectF3.left, rectF3.top, (Paint) null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        LayoutParams layoutParams;
        int childCount = getChildCount();
        float f = getResources().getDisplayMetrics().density;
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (!(childAt == null || (layoutParams = (LayoutParams) childAt.getLayoutParams()) == null)) {
                int i6 = layoutParams.f8675a;
                if (i6 == 1) {
                    RectF rectF = this.f8656e;
                    rectF.right = this.f8653b.left;
                    rectF.left = rectF.right - childAt.getMeasuredWidth();
                    m13900b(childAt, this.f8656e, layoutParams.f8676b);
                } else if (i6 == 2) {
                    RectF rectF2 = this.f8656e;
                    rectF2.bottom = this.f8653b.top;
                    rectF2.top = rectF2.bottom - childAt.getMeasuredHeight();
                    m13902a(childAt, this.f8656e, layoutParams.f8676b);
                } else if (i6 == 3) {
                    RectF rectF3 = this.f8656e;
                    rectF3.left = this.f8653b.right;
                    rectF3.right = rectF3.left + childAt.getMeasuredWidth();
                    m13900b(childAt, this.f8656e, layoutParams.f8676b);
                } else if (i6 == 4) {
                    RectF rectF4 = this.f8656e;
                    rectF4.top = this.f8653b.bottom;
                    rectF4.bottom = rectF4.top + childAt.getMeasuredHeight();
                    m13902a(childAt, this.f8656e, layoutParams.f8676b);
                } else if (i6 == 5) {
                    this.f8656e.left = (((int) this.f8653b.width()) - childAt.getMeasuredWidth()) >> 1;
                    this.f8656e.top = (((int) this.f8653b.height()) - childAt.getMeasuredHeight()) >> 1;
                    this.f8656e.right = (((int) this.f8653b.width()) + childAt.getMeasuredWidth()) >> 1;
                    this.f8656e.bottom = (((int) this.f8653b.height()) + childAt.getMeasuredHeight()) >> 1;
                    RectF rectF5 = this.f8656e;
                    RectF rectF6 = this.f8653b;
                    rectF5.offset(rectF6.left, rectF6.top);
                }
                this.f8656e.offset((int) ((layoutParams.f8677c * f) + 0.5f), (int) ((layoutParams.f8678d * f) + 0.5f));
                RectF rectF7 = this.f8656e;
                childAt.layout((int) rectF7.left, (int) rectF7.top, (int) rectF7.right, (int) rectF7.bottom);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (this.f8673v) {
            this.f8671t = size2;
            this.f8673v = false;
        }
        int i3 = this.f8671t;
        if (i3 > size2) {
            this.f8672u = size2 - i3;
        } else if (i3 < size2) {
            this.f8672u = size2 - i3;
        } else {
            this.f8672u = 0;
        }
        setMeasuredDimension(size, size2);
        this.f8655d.set(0.0f, 0.0f, size, size2);
        m13903a();
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt != null) {
                measureChild(childAt, i, i2);
            }
        }
    }

    public void setBitmap(Bitmap bitmap) {
        this.f8654c = bitmap;
    }

    public void setFullingAlpha(int i) {
        this.f8657f.setAlpha(i);
    }

    public void setFullingColor(int i) {
        this.f8657f.setColor(i);
    }

    public void setHighTargetCorner(int i) {
        this.f8664m = i;
    }

    public void setHighTargetGraphStyle(int i) {
        this.f8665n = i;
    }

    public void setOverlayTarget(boolean z) {
        this.f8663l = z;
    }

    public void setPadding(int i) {
        this.f8658g = i;
    }

    public void setPaddingBottom(int i) {
        this.f8662k = i;
    }

    public void setPaddingLeft(int i) {
        this.f8659h = i;
    }

    public void setPaddingRight(int i) {
        this.f8661j = i;
    }

    public void setPaddingTop(int i) {
        this.f8660i = i;
    }

    public void setTargetRect(Rect rect) {
        this.f8653b.set(rect);
    }

    public MaskView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    public MaskView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f8653b = new RectF();
        this.f8655d = new RectF();
        this.f8656e = new RectF();
        this.f8658g = 0;
        this.f8659h = 0;
        this.f8660i = 0;
        this.f8661j = 0;
        this.f8662k = 0;
        this.f8663l = false;
        this.f8664m = 0;
        this.f8665n = 0;
        this.f8672u = 0;
        this.f8673v = true;
        setWillNotDraw(false);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getRealMetrics(displayMetrics);
        int i2 = displayMetrics.widthPixels;
        int i3 = displayMetrics.heightPixels;
        this.f8655d.set(0.0f, 0.0f, i2, i3);
        this.f8668q = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
        this.f8669r = new Canvas(this.f8668q);
        this.f8657f = new Paint();
        this.f8666o = new Paint();
        this.f8666o.setColor(-1);
        this.f8666o.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.f8666o.setFlags(1);
        this.f8674w = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
        this.f8667p = new Paint();
    }

    /* renamed from: a */
    public final void m13903a() {
        m13901b();
    }

    /* renamed from: b */
    public final void m13901b() {
        if (!this.f8670s) {
            int i = this.f8658g;
            if (i != 0 && this.f8659h == 0) {
                this.f8653b.left -= i;
            }
            int i2 = this.f8658g;
            if (i2 != 0 && this.f8660i == 0) {
                this.f8653b.top -= i2;
            }
            int i3 = this.f8658g;
            if (i3 != 0 && this.f8661j == 0) {
                this.f8653b.right += i3;
            }
            int i4 = this.f8658g;
            if (i4 != 0 && this.f8662k == 0) {
                this.f8653b.bottom += i4;
            }
            int i5 = this.f8659h;
            if (i5 != 0) {
                this.f8653b.left -= i5;
            }
            int i6 = this.f8660i;
            if (i6 != 0) {
                this.f8653b.top -= i6;
            }
            int i7 = this.f8661j;
            if (i7 != 0) {
                this.f8653b.right += i7;
            }
            int i8 = this.f8662k;
            if (i8 != 0) {
                this.f8653b.bottom += i8;
            }
            this.f8670s = true;
        }
    }
}
