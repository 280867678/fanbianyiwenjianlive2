package com.kwad.components.core.page.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;

/* loaded from: classes6.dex */
public class TextProgressBar extends ProgressBar {

    /* renamed from: a  reason: collision with root package name */
    private String f2729a;

    /* renamed from: b  reason: collision with root package name */
    private Paint f2730b;
    private LinearGradient c;
    private Matrix d;
    private boolean e;
    private int h;
    private int i;
    private Drawable j;
    private int k;
    private int[] m;
    private int n;
    private int o;
    private RectF p;
    private boolean q;
    private boolean f = false;
    private boolean g = true;
    private Rect l = new Rect();

    public TextProgressBar(Context context) {
        super(context);
        a();
    }

    public TextProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    private void a() {
        Paint paint = new Paint();
        this.f2730b = paint;
        paint.setAntiAlias(true);
        this.f2730b.setColor(-1);
        this.f2730b.setTextSize(com.kwad.sdk.b.kwai.a.a(getContext(), 12.0f));
        this.k = com.kwad.sdk.b.kwai.a.a(getContext(), 2.0f);
        this.p = new RectF();
        this.n = -1;
        this.o = -117146;
    }

    private void setProgressText(int i) {
        this.f2729a = String.valueOf((int) (((i * 1.0f) / getMax()) * 100.0f)) + "%";
    }

    public final void a(int i, int i2) {
        this.q = true;
        this.n = i;
        this.o = i2;
        postInvalidate();
    }

    public final void a(String str, int i) {
        this.f2729a = str;
        this.e = true;
        setProgress(i);
        invalidate();
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected synchronized void onDraw(Canvas canvas) {
        int width;
        if (this.f) {
            canvas.save();
            canvas.rotate(90.0f);
            canvas.translate(0.0f, -getWidth());
            super.onDraw(canvas);
            canvas.restore();
        } else {
            super.onDraw(canvas);
        }
        if (!TextUtils.isEmpty(this.f2729a)) {
            Paint paint = this.f2730b;
            String str = this.f2729a;
            paint.getTextBounds(str, 0, str.length(), this.l);
        }
        int height = (getHeight() / 2) - this.l.centerY();
        Drawable drawable = this.j;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = this.j.getIntrinsicHeight();
            int width2 = (((getWidth() - this.l.width()) - intrinsicWidth) - this.k) / 2;
            int i = intrinsicWidth + width2;
            this.j.setBounds(width2, (getHeight() - intrinsicHeight) / 2, i, (getHeight() + intrinsicHeight) / 2);
            this.j.draw(canvas);
            width = i + this.k;
        } else {
            width = (getWidth() / 2) - this.l.centerX();
        }
        if (this.m != null) {
            float progress = ((getProgress() * 1.0f) / getMax()) * getWidth();
            float f = width;
            if (progress >= f) {
                if (this.c == null) {
                    this.c = new LinearGradient(f, 0.0f, width + this.l.width(), 0.0f, this.m, (float[]) null, Shader.TileMode.CLAMP);
                    Matrix matrix = new Matrix();
                    this.d = matrix;
                    this.c.setLocalMatrix(matrix);
                }
                this.f2730b.setShader(this.c);
                this.d.setScale(((progress - f) * 1.0f) / this.l.width(), 1.0f, f, 0.0f);
                this.c.setLocalMatrix(this.d);
            } else {
                this.f2730b.setShader(null);
            }
            canvas.drawText(this.f2729a, f, height, this.f2730b);
            return;
        }
        if (!isIndeterminate() && !this.q) {
            this.f2730b.setColor(this.n);
            String str2 = this.f2729a;
            if (str2 != null) {
                canvas.drawText(str2, width, height, this.f2730b);
            }
            return;
        }
        float width3 = (getWidth() * getProgress()) / getMax();
        int save = canvas.save();
        this.p.set(width3, 0.0f, getWidth(), getHeight());
        canvas.clipRect(this.p);
        this.f2730b.setColor(this.o);
        String str3 = this.f2729a;
        if (str3 != null) {
            canvas.drawText(str3, width, height, this.f2730b);
        }
        canvas.restoreToCount(save);
        int save2 = canvas.save();
        this.p.set(0.0f, 0.0f, width3, getHeight());
        canvas.clipRect(this.p);
        this.f2730b.setColor(this.n);
        String str4 = this.f2729a;
        if (str4 != null) {
            canvas.drawText(str4, width, height, this.f2730b);
        }
        canvas.restoreToCount(save2);
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected synchronized void onMeasure(int i, int i2) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null && !TextUtils.isEmpty(this.f2729a)) {
            Rect rect = new Rect();
            Paint paint = this.f2730b;
            String str = this.f2729a;
            paint.getTextBounds(str, 0, str.length(), rect);
            if (layoutParams.width == -2) {
                layoutParams.width = rect.width() + this.h + this.i;
                i = View.MeasureSpec.makeMeasureSpec(layoutParams.width, 1073741824);
            }
            if (layoutParams.height == -2) {
                layoutParams.height = rect.height();
                i2 = View.MeasureSpec.makeMeasureSpec(layoutParams.height, 1073741824);
            }
        }
        if (!this.f) {
            super.onMeasure(i, i2);
            return;
        }
        super.onMeasure(i2, i);
        setMeasuredDimension(getMeasuredHeight(), getMeasuredWidth());
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        if (this.f) {
            super.onSizeChanged(i2, i, i3, i4);
        } else {
            super.onSizeChanged(i, i2, i3, i4);
        }
    }

    public void setDrawableLeft(Drawable drawable) {
        this.j = drawable;
    }

    public void setDrawablePadding(int i) {
        this.k = i;
    }

    public void setHasProgress(boolean z) {
        this.g = z;
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        this.h = i;
        this.i = i3;
    }

    @Override // android.widget.ProgressBar
    public void setProgress(int i) {
        if (this.g) {
            super.setProgress(i);
        } else {
            super.setProgress(0);
        }
    }

    public void setTextColor(int i) {
        this.q = false;
        this.n = i;
        postInvalidate();
    }

    public void setTextDimen(float f) {
        this.f2730b.setTextSize(f);
    }

    public void setTextDimenSp(int i) {
        this.f2730b.setTextSize(TypedValue.applyDimension(2, i, getResources().getDisplayMetrics()));
    }

    public void setVertical(boolean z) {
        this.f = z;
    }
}
