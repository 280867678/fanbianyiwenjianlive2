package com.amazonaws.mobile.auth.core.signin.ui.buttons;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import e.a.q.a.a.b.a.a;

/* loaded from: classes.dex */
public class SignInButton extends LinearLayout {

    /* renamed from: g  reason: collision with root package name */
    public static final float f109g = a.a(50);

    /* renamed from: b  reason: collision with root package name */
    public final e.a.q.a.a.b.a.b.a f110b;

    /* renamed from: c  reason: collision with root package name */
    public ImageView f111c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f112d;

    /* renamed from: e  reason: collision with root package name */
    public Bitmap f113e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f114f;

    static {
        a.a(8);
        a.a(8);
        a.a(2);
        a.a(8);
    }

    private Drawable getBackgroundStatesDrawable() {
        new StateListDrawable();
        new int[1][0] = 16842919;
        this.f110b.a();
        throw null;
    }

    public final boolean a(float f2, RectF rectF) {
        String str;
        TextPaint textPaint = new TextPaint(this.f112d.getPaint());
        textPaint.setTextSize(f2);
        TransformationMethod transformationMethod = this.f112d.getTransformationMethod();
        if (transformationMethod == null) {
            str = this.f112d.getText().toString();
        } else {
            str = transformationMethod.getTransformation(this.f112d.getText(), this.f112d).toString();
        }
        return rectF.contains(new RectF(0.0f, 0.0f, textPaint.measureText(str), textPaint.getFontSpacing()));
    }

    public final void b() {
        if (this.f114f) {
            this.f112d.setVisibility(8);
            setGravity(17);
            return;
        }
        this.f112d.setVisibility(0);
        setGravity(16);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        ViewGroup.LayoutParams layoutParams = this.f111c.getLayoutParams();
        double measuredHeight = getMeasuredHeight();
        Double.isNaN(measuredHeight);
        int i4 = (int) (measuredHeight * 0.72d);
        if (i4 > this.f113e.getHeight()) {
            i4 = this.f113e.getHeight();
        }
        layoutParams.height = i4;
        layoutParams.width = i4;
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (i2 != i4 || i3 != i5) {
            a();
        }
    }

    public void setButtonText(String str) {
        this.f112d.setText(str);
        a();
    }

    public void setSmallStyle(boolean z) {
        this.f114f = z;
        b();
    }

    public void setButtonText(int i2) {
        this.f112d.setText(i2);
        a();
    }

    public final float a(float f2, float f3, RectF rectF) {
        float f4 = f2;
        while (f2 <= f3) {
            float f5 = (f2 + f3) / 2.0f;
            if (a(f5, rectF)) {
                f2 = f5 + 0.5f;
                f4 = f5;
            } else {
                f3 = f5 - 0.5f;
            }
        }
        return f4;
    }

    public final void a() {
        if (getMeasuredWidth() != 0 && !this.f114f) {
            float applyDimension = TypedValue.applyDimension(2, 8.0f, getResources().getDisplayMetrics());
            RectF rectF = new RectF();
            rectF.right = (this.f112d.getMeasuredWidth() - this.f112d.getCompoundPaddingLeft()) - this.f112d.getCompoundPaddingRight();
            rectF.bottom = (this.f112d.getMeasuredHeight() - this.f112d.getCompoundPaddingBottom()) - this.f112d.getCompoundPaddingTop();
            this.f112d.setTextSize(0, a(applyDimension, f109g, rectF));
        }
    }
}
