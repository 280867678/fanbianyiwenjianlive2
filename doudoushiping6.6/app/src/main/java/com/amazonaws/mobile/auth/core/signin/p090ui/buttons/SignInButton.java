package com.amazonaws.mobile.auth.core.signin.p090ui.buttons;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.amazonaws.mobile.auth.core.C2853R;
import com.amazonaws.mobile.auth.core.signin.p090ui.DisplayUtils;

/* renamed from: com.amazonaws.mobile.auth.core.signin.ui.buttons.SignInButton */
/* loaded from: classes2.dex */
public class SignInButton extends LinearLayout {

    /* renamed from: i */
    private static final float f6549i = 8.0f;

    /* renamed from: k */
    private static final int f6551k = -16777216;

    /* renamed from: a */
    protected ImageView f6552a;

    /* renamed from: b */
    protected TextView f6553b;

    /* renamed from: c */
    protected Bitmap f6554c;

    /* renamed from: d */
    protected boolean f6555d;

    /* renamed from: l */
    private final SignInButtonAttributes f6556l;

    /* renamed from: e */
    private static final int f6545e = DisplayUtils.m65699a(8);

    /* renamed from: f */
    private static final int f6546f = DisplayUtils.m65699a(8);

    /* renamed from: g */
    private static final int f6547g = DisplayUtils.m65699a(2);

    /* renamed from: h */
    private static final int f6548h = DisplayUtils.m65699a(8);

    /* renamed from: j */
    private static final float f6550j = DisplayUtils.m65699a(50);

    public SignInButton(Context context, AttributeSet attributeSet, int i, SignInButtonAttributes signInButtonAttributes) {
        super(context, attributeSet, i);
        this.f6555d = false;
        this.f6556l = signInButtonAttributes;
        setFocusable(true);
        setClickable(true);
        setOrientation(0);
        setGravity(16);
        setBackgroundDrawable(getBackgroundStatesDrawable());
        this.f6552a = new ImageView(context);
        this.f6554c = BitmapFactory.decodeResource(getResources(), this.f6556l.m65672j());
        this.f6552a.setImageDrawable(new BitmapDrawable(getResources(), this.f6554c));
        this.f6552a.setScaleType(ImageView.ScaleType.FIT_XY);
        this.f6552a.setAdjustViewBounds(true);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(f6545e, 0, f6546f, 0);
        layoutParams.weight = 0.0f;
        addView(this.f6552a, layoutParams);
        this.f6553b = new TextView(context);
        this.f6553b.setTextColor(this.f6556l.m65676h());
        String str = null;
        this.f6553b.setTypeface(null, 1);
        this.f6553b.setSingleLine(true);
        this.f6553b.setGravity(16);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2853R.styleable.SignInButton);
            if (obtainStyledAttributes.getInt(C2853R.styleable.SignInButton_button_style, 0) > 0) {
                this.f6555d = true;
            }
            str = obtainStyledAttributes.getString(C2853R.styleable.SignInButton_text);
            obtainStyledAttributes.recycle();
        }
        if (str != null) {
            this.f6553b.setText(str);
        } else {
            this.f6553b.setText(this.f6556l.m65674i());
        }
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -1);
        layoutParams2.setMargins(DisplayUtils.m65699a(f6547g), 0, DisplayUtils.m65699a(f6548h), 0);
        layoutParams2.weight = 1.0f;
        addView(this.f6553b, layoutParams2);
        m65695a();
        invalidate();
    }

    /* renamed from: a */
    private Drawable m65692a(int i) {
        int a = this.f6556l.m65690a();
        ShapeDrawable a2 = DisplayUtils.m65698a(a, i);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{this.f6556l.m65684d(), this.f6556l.m65684d()});
        gradientDrawable.setCornerRadius(DisplayUtils.m65699a(a));
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{this.f6556l.m65682e(), this.f6556l.m65682e()});
        gradientDrawable2.setCornerRadius(DisplayUtils.m65699a(a));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable, gradientDrawable2, a2});
        layerDrawable.setLayerInset(0, 0, 0, 0, 0);
        layerDrawable.setLayerInset(1, this.f6556l.m65680f(), this.f6556l.m65680f(), 0, 0);
        layerDrawable.setLayerInset(2, this.f6556l.m65680f(), this.f6556l.m65680f(), this.f6556l.m65678g(), this.f6556l.m65678g());
        return layerDrawable;
    }

    private Drawable getBackgroundStatesDrawable() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842919}, m65692a(this.f6556l.m65686c()));
        stateListDrawable.addState(new int[0], m65692a(this.f6556l.m65688b()));
        return stateListDrawable;
    }

    /* renamed from: a */
    private void m65695a() {
        if (this.f6555d) {
            this.f6553b.setVisibility(8);
            setGravity(17);
            return;
        }
        this.f6553b.setVisibility(0);
        setGravity(16);
    }

    public void setSmallStyle(boolean z) {
        this.f6555d = z;
        m65695a();
    }

    public void setButtonText(String str) {
        this.f6553b.setText(str);
        m65691b();
    }

    public void setButtonText(int i) {
        this.f6553b.setText(i);
        m65691b();
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ViewGroup.LayoutParams layoutParams = this.f6552a.getLayoutParams();
        double measuredHeight = getMeasuredHeight();
        Double.isNaN(measuredHeight);
        int i3 = (int) (measuredHeight * 0.72d);
        if (i3 > this.f6554c.getHeight()) {
            i3 = this.f6554c.getHeight();
        }
        layoutParams.height = i3;
        layoutParams.width = i3;
    }

    /* renamed from: a */
    private boolean m65693a(float f, RectF rectF) {
        String str;
        TextPaint textPaint = new TextPaint(this.f6553b.getPaint());
        textPaint.setTextSize(f);
        TransformationMethod transformationMethod = this.f6553b.getTransformationMethod();
        if (transformationMethod == null) {
            str = this.f6553b.getText().toString();
        } else {
            str = transformationMethod.getTransformation(this.f6553b.getText(), this.f6553b).toString();
        }
        return rectF.contains(new RectF(0.0f, 0.0f, textPaint.measureText(str), textPaint.getFontSpacing()));
    }

    /* renamed from: a */
    private float m65694a(float f, float f2, RectF rectF) {
        float f3 = f;
        while (f <= f2) {
            float f4 = (f + f2) / 2.0f;
            if (m65693a(f4, rectF)) {
                f = f4 + 0.5f;
                f3 = f4;
            } else {
                f2 = f4 - 0.5f;
            }
        }
        return f3;
    }

    /* renamed from: b */
    private void m65691b() {
        if (getMeasuredWidth() != 0 && !this.f6555d) {
            float applyDimension = TypedValue.applyDimension(2, 8.0f, getResources().getDisplayMetrics());
            RectF rectF = new RectF();
            rectF.right = (this.f6553b.getMeasuredWidth() - this.f6553b.getCompoundPaddingLeft()) - this.f6553b.getCompoundPaddingRight();
            rectF.bottom = (this.f6553b.getMeasuredHeight() - this.f6553b.getCompoundPaddingBottom()) - this.f6553b.getCompoundPaddingTop();
            this.f6553b.setTextSize(0, m65694a(applyDimension, f6550j, rectF));
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3 || i2 != i4) {
            m65691b();
        }
    }
}
