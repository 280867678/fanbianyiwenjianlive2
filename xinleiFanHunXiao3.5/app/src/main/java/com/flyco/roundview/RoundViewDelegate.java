package com.flyco.roundview;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.StyleRes;

/* loaded from: classes7.dex */
public class RoundViewDelegate {
    private int backgroundColor;
    private int backgroundPressColor;
    private Context context;
    private int cornerRadius;
    private int cornerRadius_BL;
    private int cornerRadius_BR;
    private int cornerRadius_TL;
    private int cornerRadius_TR;
    private int gradientEndColor;
    private int gradientOrientation;
    private int gradientStartColor;
    public Drawable iconDrawable;
    public float imgHeight;
    public int imgIndex;
    public float imgWidth;
    private boolean isGradientEnable;
    private boolean isRadiusHalfHeight;
    private boolean isRippleEnable;
    private boolean isWidthHeightEqual;
    private int strokeColor;
    private int strokePressColor;
    private int strokeWidth;
    private int textPressColor;
    private View view;
    private GradientDrawable gd_background = new GradientDrawable();
    private GradientDrawable gd_background_press = new GradientDrawable();
    public int txtColor = -1;
    public int txtSize = -1;
    private float[] radiusArr = new float[8];

    public RoundViewDelegate(View view, Context context, AttributeSet attributeSet) {
        this.view = view;
        this.context = context;
        obtainAttributes(context, attributeSet);
    }

    private void obtainAttributes(Context context, AttributeSet attributeSet) {
        parseStyle(context.obtainStyledAttributes(attributeSet, C1975R.styleable.RoundTextView));
    }

    public void parseStyle(TypedArray typedArray) {
        this.backgroundColor = typedArray.getColor(C1975R.styleable.RoundTextView_rv_backgroundColor, 0);
        this.backgroundPressColor = typedArray.getColor(C1975R.styleable.RoundTextView_rv_backgroundPressColor, Integer.MAX_VALUE);
        this.cornerRadius = typedArray.getDimensionPixelSize(C1975R.styleable.RoundTextView_rv_cornerRadius, 0);
        this.strokeWidth = typedArray.getDimensionPixelSize(C1975R.styleable.RoundTextView_rv_strokeWidth, 0);
        this.strokeColor = typedArray.getColor(C1975R.styleable.RoundTextView_rv_strokeColor, 0);
        this.strokePressColor = typedArray.getColor(C1975R.styleable.RoundTextView_rv_strokePressColor, Integer.MAX_VALUE);
        this.textPressColor = typedArray.getColor(C1975R.styleable.RoundTextView_rv_textPressColor, Integer.MAX_VALUE);
        this.txtColor = typedArray.getColor(C1975R.styleable.RoundTextView_rv_textColor, -1);
        this.txtSize = typedArray.getDimensionPixelSize(C1975R.styleable.RoundTextView_rv_textSize, -1);
        this.isRadiusHalfHeight = typedArray.getBoolean(C1975R.styleable.RoundTextView_rv_isRadiusHalfHeight, false);
        this.isWidthHeightEqual = typedArray.getBoolean(C1975R.styleable.RoundTextView_rv_isWidthHeightEqual, false);
        this.cornerRadius_TL = typedArray.getDimensionPixelSize(C1975R.styleable.RoundTextView_rv_cornerRadius_TL, 0);
        this.cornerRadius_TR = typedArray.getDimensionPixelSize(C1975R.styleable.RoundTextView_rv_cornerRadius_TR, 0);
        this.cornerRadius_BL = typedArray.getDimensionPixelSize(C1975R.styleable.RoundTextView_rv_cornerRadius_BL, 0);
        this.cornerRadius_BR = typedArray.getDimensionPixelSize(C1975R.styleable.RoundTextView_rv_cornerRadius_BR, 0);
        this.isRippleEnable = typedArray.getBoolean(C1975R.styleable.RoundTextView_rv_isRippleEnable, true);
        this.isGradientEnable = typedArray.getBoolean(C1975R.styleable.RoundTextView_rv_isGradientEnable, false);
        this.gradientOrientation = typedArray.getInt(C1975R.styleable.RoundTextView_rv_gradientOrientation, 0);
        this.gradientStartColor = typedArray.getColor(C1975R.styleable.RoundTextView_rv_gradientStartColor, 0);
        this.gradientEndColor = typedArray.getColor(C1975R.styleable.RoundTextView_rv_gradientEndColor, 0);
        this.iconDrawable = typedArray.getDrawable(C1975R.styleable.RoundTextView_rv_imgSrc);
        this.imgWidth = typedArray.getDimension(C1975R.styleable.RoundTextView_rv_imgWidth, 0.0f);
        this.imgHeight = typedArray.getDimension(C1975R.styleable.RoundTextView_rv_imgHeight, 0.0f);
        this.imgIndex = typedArray.getInt(C1975R.styleable.RoundTextView_rv_imgIndex, 1);
        typedArray.recycle();
    }

    public void changeStyle(@StyleRes int i) {
        parseStyle(this.context.obtainStyledAttributes(i, C1975R.styleable.RoundTextView));
        setBgSelector();
    }

    public void setBackgroundColor(int i) {
        this.backgroundColor = i;
        setBgSelector();
    }

    public void setBackgroundPressColor(int i) {
        this.backgroundPressColor = i;
        setBgSelector();
    }

    public void setCornerRadius(int i) {
        this.cornerRadius = dp2px(i);
        setBgSelector();
    }

    public void setStrokeWidth(int i) {
        this.strokeWidth = dp2px(i);
        setBgSelector();
    }

    public void setStrokeColor(int i) {
        this.strokeColor = i;
        setBgSelector();
    }

    public void setStrokePressColor(int i) {
        this.strokePressColor = i;
        setBgSelector();
    }

    public void setTextPressColor(int i) {
        this.textPressColor = i;
        setBgSelector();
    }

    public void setIsRadiusHalfHeight(boolean z) {
        this.isRadiusHalfHeight = z;
        setBgSelector();
    }

    public void setIsWidthHeightEqual(boolean z) {
        this.isWidthHeightEqual = z;
        setBgSelector();
    }

    public void setCornerRadius_TL(int i) {
        this.cornerRadius_TL = i;
        setBgSelector();
    }

    public void setCornerRadius_TR(int i) {
        this.cornerRadius_TR = i;
        setBgSelector();
    }

    public void setCornerRadius_BL(int i) {
        this.cornerRadius_BL = i;
        setBgSelector();
    }

    public void setCornerRadius_BR(int i) {
        this.cornerRadius_BR = i;
        setBgSelector();
    }

    public int getBackgroundColor() {
        return this.backgroundColor;
    }

    public int getBackgroundPressColor() {
        return this.backgroundPressColor;
    }

    public int getCornerRadius() {
        return this.cornerRadius;
    }

    public int getStrokeWidth() {
        return this.strokeWidth;
    }

    public int getStrokeColor() {
        return this.strokeColor;
    }

    public int getStrokePressColor() {
        return this.strokePressColor;
    }

    public int getTextPressColor() {
        return this.textPressColor;
    }

    public boolean isRadiusHalfHeight() {
        return this.isRadiusHalfHeight;
    }

    public boolean isWidthHeightEqual() {
        return this.isWidthHeightEqual;
    }

    public int getCornerRadius_TL() {
        return this.cornerRadius_TL;
    }

    public int getCornerRadius_TR() {
        return this.cornerRadius_TR;
    }

    public int getCornerRadius_BL() {
        return this.cornerRadius_BL;
    }

    public int getCornerRadius_BR() {
        return this.cornerRadius_BR;
    }

    protected int dp2px(float f) {
        return (int) ((f * this.context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    protected int sp2px(float f) {
        return (int) ((f * this.context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    private void setDrawable(GradientDrawable gradientDrawable, int i, int i2) {
        if (this.isGradientEnable) {
            setGradient(gradientDrawable);
        } else {
            gradientDrawable.setColor(i);
        }
        if (this.cornerRadius_TL > 0 || this.cornerRadius_TR > 0 || this.cornerRadius_BR > 0 || this.cornerRadius_BL > 0) {
            float[] fArr = this.radiusArr;
            int i3 = this.cornerRadius_TL;
            fArr[0] = i3;
            fArr[1] = i3;
            int i4 = this.cornerRadius_TR;
            fArr[2] = i4;
            fArr[3] = i4;
            int i5 = this.cornerRadius_BR;
            fArr[4] = i5;
            fArr[5] = i5;
            int i6 = this.cornerRadius_BL;
            fArr[6] = i6;
            fArr[7] = i6;
            gradientDrawable.setCornerRadii(fArr);
        } else {
            gradientDrawable.setCornerRadius(this.cornerRadius);
        }
        gradientDrawable.setStroke(this.strokeWidth, i2);
    }

    private void setGradient(GradientDrawable gradientDrawable) {
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        switch (this.gradientOrientation) {
            case 1:
                orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                break;
            case 2:
                orientation = GradientDrawable.Orientation.TR_BL;
                break;
            case 3:
                orientation = GradientDrawable.Orientation.RIGHT_LEFT;
                break;
            case 4:
                orientation = GradientDrawable.Orientation.BR_TL;
                break;
            case 5:
                orientation = GradientDrawable.Orientation.BOTTOM_TOP;
                break;
            case 6:
                orientation = GradientDrawable.Orientation.BL_TR;
                break;
            case 8:
                orientation = GradientDrawable.Orientation.TL_BR;
                break;
        }
        gradientDrawable.setOrientation(orientation);
        gradientDrawable.setColors(new int[]{this.gradientStartColor, this.gradientEndColor});
    }

    public void setGradient(int i, int i2) {
        this.gradientStartColor = i;
        this.gradientEndColor = i2;
        setBgSelector();
    }

    public void setGradient(int i) {
        TypedArray obtainStyledAttributes = this.context.obtainStyledAttributes(i, C1975R.styleable.RoundTextView);
        this.isGradientEnable = obtainStyledAttributes.getBoolean(C1975R.styleable.RoundTextView_rv_isGradientEnable, false);
        this.gradientStartColor = obtainStyledAttributes.getColor(C1975R.styleable.RoundTextView_rv_gradientStartColor, 0);
        this.gradientEndColor = obtainStyledAttributes.getColor(C1975R.styleable.RoundTextView_rv_gradientEndColor, 0);
        this.gradientOrientation = obtainStyledAttributes.getInt(C1975R.styleable.RoundTextView_rv_gradientOrientation, 0);
        obtainStyledAttributes.recycle();
        setBgSelector();
    }

    public void setBgSelector() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        if (Build.VERSION.SDK_INT < 21 || !this.isRippleEnable) {
            setDrawable(this.gd_background, this.backgroundColor, this.strokeColor);
            stateListDrawable.addState(new int[]{-16842919}, this.gd_background);
            if (!(this.backgroundPressColor == Integer.MAX_VALUE && this.strokePressColor == Integer.MAX_VALUE)) {
                GradientDrawable gradientDrawable = this.gd_background_press;
                int i = this.backgroundPressColor;
                if (i == Integer.MAX_VALUE) {
                    i = this.backgroundColor;
                }
                int i2 = this.strokePressColor;
                if (i2 == Integer.MAX_VALUE) {
                    i2 = this.strokeColor;
                }
                setDrawable(gradientDrawable, i, i2);
                stateListDrawable.addState(new int[]{16842919}, this.gd_background_press);
            }
            if (Build.VERSION.SDK_INT >= 16) {
                this.view.setBackground(stateListDrawable);
            } else {
                this.view.setBackgroundDrawable(stateListDrawable);
            }
        } else {
            setDrawable(this.gd_background, this.backgroundColor, this.strokeColor);
            this.view.setBackground(new RippleDrawable(getPressedColorSelector(this.backgroundColor, this.backgroundPressColor), this.gd_background, null));
        }
        View view = this.view;
        if ((view instanceof TextView) && this.textPressColor != Integer.MAX_VALUE) {
            ((TextView) this.view).setTextColor(new ColorStateList(new int[][]{new int[]{-16842919}, new int[]{16842919}}, new int[]{((TextView) view).getTextColors().getDefaultColor(), this.textPressColor}));
        }
    }

    @TargetApi(11)
    private ColorStateList getPressedColorSelector(int i, int i2) {
        return new ColorStateList(new int[][]{new int[]{16842919}, new int[]{16842908}, new int[]{16843518}, new int[0]}, new int[]{i2, i2, i2, i});
    }
}
