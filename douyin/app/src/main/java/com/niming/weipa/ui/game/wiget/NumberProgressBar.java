package com.niming.weipa.ui.game.wiget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import com.niming.weipa.R;

/* loaded from: classes2.dex */
public class NumberProgressBar extends View {
    private static final String T0 = "saved_instance";
    private static final String U0 = "text_color";
    private static final String V0 = "text_size";
    private static final String W0 = "reached_bar_height";
    private static final String X0 = "reached_bar_color";
    private static final String Y0 = "unreached_bar_height";
    private static final String Z0 = "unreached_bar_color";
    private static final String a1 = "max";
    private static final String b1 = "progress";
    private static final String c1 = "suffix";
    private static final String d1 = "prefix";
    private static final String e1 = "text_visibility";
    private static final int f1 = 0;
    private final int A0;
    private final float B0;
    private final float C0;
    private final float D0;
    private final float E0;
    private float F0;
    private float G0;
    private float H0;
    private String I0;
    private Paint J0;
    private Paint K0;
    private Paint L0;
    private RectF M0;
    private RectF N0;
    private float O0;
    private boolean P0;
    private boolean Q0;
    private boolean R0;
    private a S0;
    private int o0;
    private int p0;
    private int q0;
    private int r0;
    private int s0;
    private float t0;
    private float u0;
    private float v0;
    private String w0;
    private String x0;
    private final int y0;
    private final int z0;

    /* loaded from: classes2.dex */
    public enum ProgressTextVisibility {
        Visible,
        Invisible
    }

    public NumberProgressBar(Context context) {
        this(context, null);
    }

    private int a(int i, boolean z) {
        int i2;
        int i3;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (z) {
            i3 = getPaddingLeft();
            i2 = getPaddingRight();
        } else {
            i3 = getPaddingTop();
            i2 = getPaddingBottom();
        }
        int i4 = i3 + i2;
        if (mode == 1073741824) {
            return size;
        }
        int suggestedMinimumWidth = i4 + (z ? getSuggestedMinimumWidth() : getSuggestedMinimumHeight());
        if (mode != Integer.MIN_VALUE) {
            return suggestedMinimumWidth;
        }
        if (z) {
            return Math.max(suggestedMinimumWidth, size);
        }
        return Math.min(suggestedMinimumWidth, size);
    }

    private void b() {
        this.N0.left = getPaddingLeft();
        this.N0.top = (getHeight() / 2.0f) - (this.u0 / 2.0f);
        this.N0.right = ((((getWidth() - getPaddingLeft()) - getPaddingRight()) / (getMax() * 1.0f)) * getProgress()) + getPaddingLeft();
        this.N0.bottom = (getHeight() / 2.0f) + (this.u0 / 2.0f);
        RectF rectF = this.M0;
        rectF.left = this.N0.right;
        rectF.right = getWidth() - getPaddingRight();
        this.M0.top = (getHeight() / 2.0f) + ((-this.v0) / 2.0f);
        this.M0.bottom = (getHeight() / 2.0f) + (this.v0 / 2.0f);
    }

    private void c() {
        this.J0 = new Paint(1);
        this.J0.setColor(this.q0);
        this.K0 = new Paint(1);
        this.K0.setColor(this.r0);
        this.L0 = new Paint(1);
        this.L0.setColor(this.s0);
        this.L0.setTextSize(this.t0);
    }

    public int getMax() {
        return this.o0;
    }

    public String getPrefix() {
        return this.x0;
    }

    public int getProgress() {
        return this.p0;
    }

    public float getProgressTextSize() {
        return this.t0;
    }

    public boolean getProgressTextVisibility() {
        return this.R0;
    }

    public int getReachedBarColor() {
        return this.q0;
    }

    public float getReachedBarHeight() {
        return this.u0;
    }

    public String getSuffix() {
        return this.w0;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumHeight() {
        return Math.max((int) this.t0, Math.max((int) this.u0, (int) this.v0));
    }

    @Override // android.view.View
    protected int getSuggestedMinimumWidth() {
        return (int) this.t0;
    }

    public int getTextColor() {
        return this.s0;
    }

    public int getUnreachedBarColor() {
        return this.r0;
    }

    public float getUnreachedBarHeight() {
        return this.v0;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.R0) {
            a();
        } else {
            b();
        }
        if (this.Q0) {
            RectF rectF = this.N0;
            float f = this.u0;
            canvas.drawRoundRect(rectF, f, f, this.J0);
        }
        if (this.P0) {
            RectF rectF2 = this.M0;
            float f2 = this.v0;
            canvas.drawRoundRect(rectF2, f2, f2, this.K0);
        }
        if (this.R0) {
            canvas.drawText(this.I0, this.G0, this.H0, this.L0);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        setMeasuredDimension(a(i, true), a(i2, false));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.s0 = bundle.getInt(U0);
            this.t0 = bundle.getFloat(V0);
            this.u0 = bundle.getFloat(W0);
            this.v0 = bundle.getFloat(Y0);
            this.q0 = bundle.getInt(X0);
            this.r0 = bundle.getInt(Z0);
            c();
            setMax(bundle.getInt(a1));
            setProgress(bundle.getInt("progress"));
            setPrefix(bundle.getString(d1));
            setSuffix(bundle.getString(c1));
            setProgressTextVisibility(bundle.getBoolean(e1) ? ProgressTextVisibility.Visible : ProgressTextVisibility.Invisible);
            super.onRestoreInstanceState(bundle.getParcelable(T0));
            return;
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable(T0, super.onSaveInstanceState());
        bundle.putInt(U0, getTextColor());
        bundle.putFloat(V0, getProgressTextSize());
        bundle.putFloat(W0, getReachedBarHeight());
        bundle.putFloat(Y0, getUnreachedBarHeight());
        bundle.putInt(X0, getReachedBarColor());
        bundle.putInt(Z0, getUnreachedBarColor());
        bundle.putInt(a1, getMax());
        bundle.putInt("progress", getProgress());
        bundle.putString(c1, getSuffix());
        bundle.putString(d1, getPrefix());
        bundle.putBoolean(e1, getProgressTextVisibility());
        return bundle;
    }

    public void setMax(int i) {
        if (i > 0) {
            this.o0 = i;
            invalidate();
        }
    }

    public void setOnProgressBarListener(a aVar) {
        this.S0 = aVar;
    }

    public void setPrefix(String str) {
        if (str == null) {
            this.x0 = "";
        } else {
            this.x0 = str;
        }
    }

    public void setProgress(int i) {
        if (i <= getMax() && i >= 0) {
            this.p0 = i;
            invalidate();
        }
    }

    public void setProgressTextColor(int i) {
        this.s0 = i;
        this.L0.setColor(this.s0);
        invalidate();
    }

    public void setProgressTextSize(float f) {
        this.t0 = f;
        this.L0.setTextSize(this.t0);
        invalidate();
    }

    public void setProgressTextVisibility(ProgressTextVisibility progressTextVisibility) {
        this.R0 = progressTextVisibility == ProgressTextVisibility.Visible;
        invalidate();
    }

    public void setReachedBarColor(int i) {
        this.q0 = i;
        this.J0.setColor(this.q0);
        invalidate();
    }

    public void setReachedBarHeight(float f) {
        this.u0 = f;
    }

    public void setSuffix(String str) {
        if (str == null) {
            this.w0 = "";
        } else {
            this.w0 = str;
        }
    }

    public void setUnreachedBarColor(int i) {
        this.r0 = i;
        this.K0.setColor(this.r0);
        invalidate();
    }

    public void setUnreachedBarHeight(float f) {
        this.v0 = f;
    }

    public NumberProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NumberProgressBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o0 = 100;
        this.p0 = 0;
        this.w0 = "%";
        this.x0 = "";
        this.y0 = Color.rgb(66, 145, 241);
        this.z0 = Color.rgb(66, 145, 241);
        this.A0 = Color.rgb(204, 204, 204);
        this.M0 = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        this.N0 = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        this.P0 = true;
        this.Q0 = true;
        this.R0 = true;
        this.D0 = a(1.5f);
        this.E0 = a(1.0f);
        this.C0 = b(10.0f);
        this.B0 = a(3.0f);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.NumberProgressBar, i, 0);
        this.q0 = obtainStyledAttributes.getColor(3, this.z0);
        this.r0 = obtainStyledAttributes.getColor(9, this.A0);
        this.s0 = obtainStyledAttributes.getColor(4, this.y0);
        this.t0 = obtainStyledAttributes.getDimension(6, this.C0);
        this.u0 = obtainStyledAttributes.getDimension(2, this.D0);
        this.v0 = obtainStyledAttributes.getDimension(8, this.E0);
        this.O0 = obtainStyledAttributes.getDimension(5, this.B0);
        if (obtainStyledAttributes.getInt(7, 0) != 0) {
            this.R0 = false;
        }
        setProgress(obtainStyledAttributes.getInt(0, 0));
        setMax(obtainStyledAttributes.getInt(1, 100));
        obtainStyledAttributes.recycle();
        c();
    }

    private void a() {
        this.I0 = String.format("%d", Integer.valueOf((getProgress() * 100) / getMax()));
        this.I0 = this.x0 + this.I0 + this.w0;
        this.F0 = this.L0.measureText(this.I0);
        if (getProgress() == 0) {
            this.Q0 = false;
            this.G0 = getPaddingLeft();
        } else {
            this.Q0 = true;
            this.N0.left = getPaddingLeft();
            this.N0.top = (getHeight() / 2.0f) - (this.u0 / 2.0f);
            this.N0.right = (((((getWidth() - getPaddingLeft()) - getPaddingRight()) / (getMax() * 1.0f)) * getProgress()) - this.O0) + getPaddingLeft();
            this.N0.bottom = (getHeight() / 2.0f) + (this.u0 / 2.0f);
            this.G0 = this.N0.right + this.O0;
        }
        this.H0 = (int) ((getHeight() / 2.0f) - ((this.L0.descent() + this.L0.ascent()) / 2.0f));
        if (this.G0 + this.F0 >= getWidth() - getPaddingRight()) {
            this.G0 = (getWidth() - getPaddingRight()) - this.F0;
            this.N0.right = this.G0 - this.O0;
        }
        float f = this.G0 + this.F0 + this.O0;
        if (f >= getWidth() - getPaddingRight()) {
            this.P0 = false;
            return;
        }
        this.P0 = true;
        RectF rectF = this.M0;
        rectF.left = f;
        rectF.right = getWidth() - getPaddingRight();
        this.M0.top = (getHeight() / 2.0f) + ((-this.v0) / 2.0f);
        this.M0.bottom = (getHeight() / 2.0f) + (this.v0 / 2.0f);
    }

    public float b(float f) {
        return f * getResources().getDisplayMetrics().scaledDensity;
    }

    public void a(int i) {
        if (i > 0) {
            setProgress(getProgress() + i);
        }
        a aVar = this.S0;
        if (aVar != null) {
            aVar.a(getProgress(), getMax());
        }
    }

    public float a(float f) {
        return (f * getResources().getDisplayMetrics().density) + 0.5f;
    }
}
