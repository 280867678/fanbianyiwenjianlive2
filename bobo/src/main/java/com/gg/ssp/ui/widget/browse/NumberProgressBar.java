package com.gg.ssp.ui.widget.browse;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.v4.app.NotificationCompat;
import android.util.AttributeSet;
import android.view.View;
import com.gg.ssp.R;
import com.tencent.smtt.sdk.TbsListener;

public class NumberProgressBar extends View {
    private float A;
    private boolean B;
    private boolean C;
    private boolean D;
    private int a;
    private int b;
    private int c;
    private int d;
    private int e;
    private float f;
    private float g;
    private float h;
    private String i;
    private String j;
    private final int k;
    private final int l;
    private final int m;
    private final float n;
    private final float o;
    private final float p;
    private final float q;
    private float r;
    private float s;
    private float t;
    private String u;
    private Paint v;
    private Paint w;
    private Paint x;
    private RectF y;
    private RectF z;

    public NumberProgressBar(Context context) {
        this(context, null);
    }

    public NumberProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.style.NumberProgressBar_Default);
    }

    public NumberProgressBar(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.a = 100;
        this.b = 0;
        this.i = "%";
        this.j = "";
        this.k = Color.rgb(66, 145, (int) TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID);
        this.l = Color.rgb(66, 145, (int) TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID);
        this.m = Color.rgb((int) TbsListener.ErrorCode.APK_INVALID, (int) TbsListener.ErrorCode.APK_INVALID, (int) TbsListener.ErrorCode.APK_INVALID);
        this.y = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        this.z = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        this.B = true;
        this.C = true;
        this.D = true;
        this.p = a(1.5f);
        this.q = a(1.0f);
        this.o = b(10.0f);
        this.n = a(3.0f);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.NumberProgressBar, i2, 0);
        this.c = obtainStyledAttributes.getColor(R.styleable.NumberProgressBar_progress_reached_color, this.l);
        this.d = obtainStyledAttributes.getColor(R.styleable.NumberProgressBar_progress_unreached_color, this.m);
        this.e = obtainStyledAttributes.getColor(R.styleable.NumberProgressBar_progress_text_color, this.k);
        this.f = obtainStyledAttributes.getDimension(R.styleable.NumberProgressBar_progress_text_size, this.o);
        this.g = obtainStyledAttributes.getDimension(R.styleable.NumberProgressBar_progress_reached_bar_height, this.p);
        this.h = obtainStyledAttributes.getDimension(R.styleable.NumberProgressBar_progress_unreached_bar_height, this.q);
        this.A = obtainStyledAttributes.getDimension(R.styleable.NumberProgressBar_progress_text_offset, this.n);
        if (obtainStyledAttributes.getInt(R.styleable.NumberProgressBar_progress_text_visibility, 0) != 0) {
            this.D = false;
        }
        setProgress(obtainStyledAttributes.getInt(R.styleable.NumberProgressBar_progress, 0));
        setMax(obtainStyledAttributes.getInt(R.styleable.NumberProgressBar_max, 100));
        obtainStyledAttributes.recycle();
        a();
    }

    /* access modifiers changed from: protected */
    public int getSuggestedMinimumWidth() {
        return (int) this.f;
    }

    /* access modifiers changed from: protected */
    public int getSuggestedMinimumHeight() {
        return Math.max((int) this.f, Math.max((int) this.g, (int) this.h));
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i2, int i3) {
        setMeasuredDimension(a(i2, true), a(i3, false));
    }

    private int a(int i2, boolean z2) {
        int i3;
        int i4;
        int i5;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (z2) {
            i4 = getPaddingLeft();
            i3 = getPaddingRight();
        } else {
            i4 = getPaddingTop();
            i3 = getPaddingBottom();
        }
        int i6 = i4 + i3;
        if (mode == 1073741824) {
            return size;
        }
        if (z2) {
            i5 = getSuggestedMinimumWidth();
        } else {
            i5 = getSuggestedMinimumHeight();
        }
        int i7 = i6 + i5;
        if (mode != Integer.MIN_VALUE) {
            return i7;
        }
        if (z2) {
            return Math.max(i7, size);
        }
        return Math.min(i7, size);
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        if (this.D) {
            c();
        } else {
            b();
        }
        if (this.C) {
            canvas.drawRect(this.z, this.v);
        }
        if (this.B) {
            canvas.drawRect(this.y, this.w);
        }
        if (this.D) {
            canvas.drawText(this.u, this.s, this.t, this.x);
        }
    }

    private void a() {
        this.v = new Paint(1);
        this.v.setColor(this.c);
        this.w = new Paint(1);
        this.w.setColor(this.d);
        this.x = new Paint(1);
        this.x.setColor(this.e);
        this.x.setTextSize(this.f);
    }

    private void b() {
        this.z.left = (float) getPaddingLeft();
        this.z.top = (((float) getHeight()) / 2.0f) - (this.g / 2.0f);
        this.z.right = ((((float) ((getWidth() - getPaddingLeft()) - getPaddingRight())) / (((float) getMax()) * 1.0f)) * ((float) getProgress())) + ((float) getPaddingLeft());
        this.z.bottom = (((float) getHeight()) / 2.0f) + (this.g / 2.0f);
        this.y.left = this.z.right;
        this.y.right = (float) (getWidth() - getPaddingRight());
        this.y.top = (((float) getHeight()) / 2.0f) + ((-this.h) / 2.0f);
        this.y.bottom = (((float) getHeight()) / 2.0f) + (this.h / 2.0f);
    }

    private void c() {
        this.u = String.format("%d", Integer.valueOf((getProgress() * 100) / getMax()));
        this.u = this.j + this.u + this.i;
        this.r = this.x.measureText(this.u);
        if (getProgress() == 0) {
            this.C = false;
            this.s = (float) getPaddingLeft();
        } else {
            this.C = true;
            this.z.left = (float) getPaddingLeft();
            this.z.top = (((float) getHeight()) / 2.0f) - (this.g / 2.0f);
            this.z.right = (((((float) ((getWidth() - getPaddingLeft()) - getPaddingRight())) / (((float) getMax()) * 1.0f)) * ((float) getProgress())) - this.A) + ((float) getPaddingLeft());
            this.z.bottom = (((float) getHeight()) / 2.0f) + (this.g / 2.0f);
            this.s = this.z.right + this.A;
        }
        this.t = (float) ((int) ((((float) getHeight()) / 2.0f) - ((this.x.descent() + this.x.ascent()) / 2.0f)));
        if (this.s + this.r >= ((float) (getWidth() - getPaddingRight()))) {
            this.s = ((float) (getWidth() - getPaddingRight())) - this.r;
            this.z.right = this.s - this.A;
        }
        float f2 = this.s + this.r + this.A;
        if (f2 >= ((float) (getWidth() - getPaddingRight()))) {
            this.B = false;
            return;
        }
        RectF rectF = this.y;
        rectF.left = f2;
        rectF.right = (float) (getWidth() - getPaddingRight());
        this.y.top = (((float) getHeight()) / 2.0f) + ((-this.h) / 2.0f);
        this.y.bottom = (((float) getHeight()) / 2.0f) + (this.h / 2.0f);
    }

    public int getTextColor() {
        return this.e;
    }

    public float getProgressTextSize() {
        return this.f;
    }

    public void setUnreachedBarDrawStatus(boolean z2) {
        this.B = z2;
    }

    public int getUnreachedBarColor() {
        return this.d;
    }

    public int getReachedBarColor() {
        return this.c;
    }

    public int getProgress() {
        return this.b;
    }

    public int getMax() {
        return this.a;
    }

    public float getReachedBarHeight() {
        return this.g;
    }

    public float getUnreachedBarHeight() {
        return this.h;
    }

    public void setProgressTextSize(float f2) {
        this.f = f2;
        this.x.setTextSize(this.f);
        invalidate();
    }

    public void setProgressTextColor(int i2) {
        this.e = i2;
        this.x.setColor(this.e);
        invalidate();
    }

    public void setUnreachedBarColor(int i2) {
        this.d = i2;
        this.w.setColor(this.d);
        invalidate();
    }

    public void setReachedBarColor(int i2) {
        this.c = i2;
        this.v.setColor(this.c);
        invalidate();
    }

    public void setReachedBarHeight(float f2) {
        this.g = f2;
    }

    public void setUnreachedBarHeight(float f2) {
        this.h = f2;
    }

    public void setMax(int i2) {
        if (i2 > 0) {
            this.a = i2;
            invalidate();
        }
    }

    public void setSuffix(String str) {
        if (str == null) {
            this.i = "";
        } else {
            this.i = str;
        }
    }

    public String getSuffix() {
        return this.i;
    }

    public void setPrefix(String str) {
        if (str == null) {
            this.j = "";
        } else {
            this.j = str;
        }
    }

    public String getPrefix() {
        return this.j;
    }

    public void setProgress(int i2) {
        if (i2 <= getMax() && i2 >= 0) {
            this.b = i2;
            invalidate();
        }
    }

    public void setProgressTextVisibility(m mVar) {
        this.D = mVar == m.Visible;
        invalidate();
    }

    public boolean getProgressTextVisibility() {
        return this.D;
    }

    /* access modifiers changed from: protected */
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("saved_instance", super.onSaveInstanceState());
        bundle.putInt("text_color", getTextColor());
        bundle.putFloat("text_size", getProgressTextSize());
        bundle.putFloat("reached_bar_height", getReachedBarHeight());
        bundle.putFloat("unreached_bar_height", getUnreachedBarHeight());
        bundle.putInt("reached_bar_color", getReachedBarColor());
        bundle.putInt("unreached_bar_color", getUnreachedBarColor());
        bundle.putInt("max", getMax());
        bundle.putInt(NotificationCompat.CATEGORY_PROGRESS, getProgress());
        bundle.putString("suffix", getSuffix());
        bundle.putString("prefix", getPrefix());
        bundle.putBoolean("text_visibility", getProgressTextVisibility());
        return bundle;
    }

    /* access modifiers changed from: protected */
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.e = bundle.getInt("text_color");
            this.f = bundle.getFloat("text_size");
            this.g = bundle.getFloat("reached_bar_height");
            this.h = bundle.getFloat("unreached_bar_height");
            this.c = bundle.getInt("reached_bar_color");
            this.d = bundle.getInt("unreached_bar_color");
            a();
            setMax(bundle.getInt("max"));
            setProgress(bundle.getInt(NotificationCompat.CATEGORY_PROGRESS));
            setPrefix(bundle.getString("prefix"));
            setSuffix(bundle.getString("suffix"));
            setProgressTextVisibility(bundle.getBoolean("text_visibility") ? m.Visible : m.Invisible);
            super.onRestoreInstanceState(bundle.getParcelable("saved_instance"));
            return;
        }
        super.onRestoreInstanceState(parcelable);
    }

    public float a(float f2) {
        return (f2 * getResources().getDisplayMetrics().density) + 0.5f;
    }

    public float b(float f2) {
        return f2 * getResources().getDisplayMetrics().scaledDensity;
    }
}
