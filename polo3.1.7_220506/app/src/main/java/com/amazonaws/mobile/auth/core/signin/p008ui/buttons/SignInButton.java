package com.amazonaws.mobile.auth.core.signin.p008ui.buttons;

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
import p067e.p068a.p077q.p078a.p079a.p080b.p081a.DisplayUtils;
import p067e.p068a.p077q.p078a.p079a.p080b.p081a.p082b.SignInButtonAttributes;

/* renamed from: com.amazonaws.mobile.auth.core.signin.ui.buttons.SignInButton */
/* loaded from: classes.dex */
public class SignInButton extends LinearLayout {

    /* renamed from: g */
    public static final float f256g = DisplayUtils.m10766a(50);

    /* renamed from: b */
    public final SignInButtonAttributes f257b;

    /* renamed from: c */
    public ImageView f258c;

    /* renamed from: d */
    public TextView f259d;

    /* renamed from: e */
    public Bitmap f260e;

    /* renamed from: f */
    public boolean f261f;

    static {
        DisplayUtils.m10766a(8);
        DisplayUtils.m10766a(8);
        DisplayUtils.m10766a(2);
        DisplayUtils.m10766a(8);
    }

    private Drawable getBackgroundStatesDrawable() {
        new StateListDrawable();
        new int[1][0] = 16842919;
        this.f257b.m10765a();
        throw null;
    }

    /* renamed from: a */
    public final boolean m21432a(float f, RectF rectF) {
        String str;
        TextPaint textPaint = new TextPaint(this.f259d.getPaint());
        textPaint.setTextSize(f);
        TransformationMethod transformationMethod = this.f259d.getTransformationMethod();
        if (transformationMethod == null) {
            str = this.f259d.getText().toString();
        } else {
            str = transformationMethod.getTransformation(this.f259d.getText(), this.f259d).toString();
        }
        return rectF.contains(new RectF(0.0f, 0.0f, textPaint.measureText(str), textPaint.getFontSpacing()));
    }

    /* renamed from: b */
    public final void m21431b() {
        if (this.f261f) {
            this.f259d.setVisibility(8);
            setGravity(17);
            return;
        }
        this.f259d.setVisibility(0);
        setGravity(16);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ViewGroup.LayoutParams layoutParams = this.f258c.getLayoutParams();
        double measuredHeight = getMeasuredHeight();
        Double.isNaN(measuredHeight);
        int i3 = (int) (measuredHeight * 0.72d);
        if (i3 > this.f260e.getHeight()) {
            i3 = this.f260e.getHeight();
        }
        layoutParams.height = i3;
        layoutParams.width = i3;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3 || i2 != i4) {
            m21434a();
        }
    }

    public void setButtonText(String str) {
        this.f259d.setText(str);
        m21434a();
    }

    public void setSmallStyle(boolean z) {
        this.f261f = z;
        m21431b();
    }

    public void setButtonText(int i) {
        this.f259d.setText(i);
        m21434a();
    }

    /* renamed from: a */
    public final float m21433a(float f, float f2, RectF rectF) {
        float f3 = f;
        while (f <= f2) {
            float f4 = (f + f2) / 2.0f;
            if (m21432a(f4, rectF)) {
                f = f4 + 0.5f;
                f3 = f4;
            } else {
                f2 = f4 - 0.5f;
            }
        }
        return f3;
    }

    /* renamed from: a */
    public final void m21434a() {
        if (getMeasuredWidth() != 0 && !this.f261f) {
            float applyDimension = TypedValue.applyDimension(2, 8.0f, getResources().getDisplayMetrics());
            RectF rectF = new RectF();
            rectF.right = (this.f259d.getMeasuredWidth() - this.f259d.getCompoundPaddingLeft()) - this.f259d.getCompoundPaddingRight();
            rectF.bottom = (this.f259d.getMeasuredHeight() - this.f259d.getCompoundPaddingBottom()) - this.f259d.getCompoundPaddingTop();
            this.f259d.setTextSize(0, m21433a(applyDimension, f256g, rectF));
        }
    }
}
