package com.amazonaws.mobile.auth.core.signin.ui.buttons;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.GradientDrawable.Orientation;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ViewGroup.LayoutParams;
import android.widget.ImageView;
import android.widget.ImageView.ScaleType;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.amazonaws.mobile.auth.core.R;
import com.amazonaws.mobile.auth.core.signin.ui.DisplayUtils;

public class SignInButton extends LinearLayout {
    private static final int BORDER_COLOR = -16777216;
    private static final int IMAGE_LEFT_MARGIN = DisplayUtils.dp(8);
    private static final int IMAGE_RIGHT_MARGIN = DisplayUtils.dp(8);
    private static final float MAX_TEXT_SIZE_PX = ((float) DisplayUtils.dp(50));
    private static final float MIN_TEXT_SIZE_SP = 8.0f;
    private static final int TEXT_LEFT_MARGIN = DisplayUtils.dp(2);
    private static final int TEXT_RIGHT_MARGIN = DisplayUtils.dp(8);
    private final SignInButtonAttributes attributes;
    protected Bitmap bitmap;
    protected ImageView imageView;
    protected boolean isSmallStyle = false;
    protected TextView textView;

    public SignInButton(Context context, AttributeSet attributeSet, int i, SignInButtonAttributes signInButtonAttributes) {
        super(context, attributeSet, i);
        this.attributes = signInButtonAttributes;
        setFocusable(true);
        setClickable(true);
        setOrientation(0);
        setGravity(16);
        setBackgroundDrawable(getBackgroundStatesDrawable());
        this.imageView = new ImageView(context);
        this.bitmap = BitmapFactory.decodeResource(getResources(), this.attributes.getImageIconResourceId());
        this.imageView.setImageDrawable(new BitmapDrawable(getResources(), this.bitmap));
        this.imageView.setScaleType(ScaleType.FIT_XY);
        this.imageView.setAdjustViewBounds(true);
        LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(IMAGE_LEFT_MARGIN, 0, IMAGE_RIGHT_MARGIN, 0);
        layoutParams.weight = 0.0f;
        addView(this.imageView, layoutParams);
        this.textView = new TextView(context);
        this.textView.setTextColor(this.attributes.getTextColor());
        CharSequence charSequence = null;
        this.textView.setTypeface(null, 1);
        this.textView.setSingleLine(true);
        this.textView.setGravity(16);
        if (attributeSet != null) {
            context = context.obtainStyledAttributes(attributeSet, R.styleable.SignInButton);
            if (context.getInt(R.styleable.SignInButton_button_style, 0) > null) {
                this.isSmallStyle = true;
            }
            charSequence = context.getString(R.styleable.SignInButton_text);
            context.recycle();
        }
        if (charSequence != null) {
            this.textView.setText(charSequence);
        } else {
            this.textView.setText(this.attributes.getDefaultTextResourceId());
        }
        context = new LinearLayout.LayoutParams(-1, -1);
        context.setMargins(DisplayUtils.dp(TEXT_LEFT_MARGIN), 0, DisplayUtils.dp(TEXT_RIGHT_MARGIN), 0);
        context.weight = 1.0f;
        addView(this.textView, context);
        updateStyle();
        invalidate();
    }

    private Drawable getButtonBackground(int i) {
        int cornerRadius = this.attributes.getCornerRadius();
        i = DisplayUtils.getRoundedRectangleBackground(cornerRadius, i);
        new GradientDrawable(Orientation.LEFT_RIGHT, new int[]{this.attributes.getTopShadowColor(), this.attributes.getTopShadowColor()}).setCornerRadius((float) DisplayUtils.dp(cornerRadius));
        new GradientDrawable(Orientation.LEFT_RIGHT, new int[]{this.attributes.getBottomShadowColor(), this.attributes.getBottomShadowColor()}).setCornerRadius((float) DisplayUtils.dp(cornerRadius));
        Drawable layerDrawable = new LayerDrawable(new Drawable[]{r1, r2, i});
        Drawable drawable = layerDrawable;
        drawable.setLayerInset(0, 0, 0, 0, 0);
        drawable.setLayerInset(1, this.attributes.getTopShadowThickness(), this.attributes.getTopShadowThickness(), 0, 0);
        drawable.setLayerInset(2, this.attributes.getTopShadowThickness(), this.attributes.getTopShadowThickness(), this.attributes.getBottomShadowThickness(), this.attributes.getBottomShadowThickness());
        return layerDrawable;
    }

    private Drawable getBackgroundStatesDrawable() {
        Drawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842919}, getButtonBackground(this.attributes.getBackgroundColorPressed()));
        stateListDrawable.addState(new int[0], getButtonBackground(this.attributes.getBackgroundColor()));
        return stateListDrawable;
    }

    private void updateStyle() {
        if (this.isSmallStyle) {
            this.textView.setVisibility(8);
            setGravity(17);
            return;
        }
        this.textView.setVisibility(0);
        setGravity(16);
    }

    public void setSmallStyle(boolean z) {
        this.isSmallStyle = z;
        updateStyle();
    }

    public void setButtonText(String str) {
        this.textView.setText(str);
        resizeButtonText();
    }

    public void setButtonText(int i) {
        this.textView.setText(i);
        resizeButtonText();
    }

    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        i = this.imageView.getLayoutParams();
        double measuredHeight = (double) getMeasuredHeight();
        Double.isNaN(measuredHeight);
        i2 = (int) (measuredHeight * 0.72d);
        if (i2 > this.bitmap.getHeight()) {
            i2 = this.bitmap.getHeight();
        }
        i.height = i2;
        i.width = i2;
    }

    private boolean doesTextViewFit(float f, RectF rectF) {
        TextPaint textPaint = new TextPaint(this.textView.getPaint());
        textPaint.setTextSize(f);
        f = this.textView.getTransformationMethod();
        if (f == null) {
            f = this.textView.getText().toString();
        } else {
            f = f.getTransformation(this.textView.getText(), this.textView).toString();
        }
        return rectF.contains(new RectF(0.0f, 0.0f, textPaint.measureText(f), textPaint.getFontSpacing()));
    }

    private float findBestSize(float f, float f2, RectF rectF) {
        float f3 = f;
        while (f <= f2) {
            float f4 = (f + f2) / 2.0f;
            if (doesTextViewFit(f4, rectF)) {
                f = f4 + 0.5f;
                f3 = f4;
            } else {
                f2 = f4 - 0.5f;
            }
        }
        return f3;
    }

    private void resizeButtonText() {
        if (getMeasuredWidth() == 0) {
            return;
        }
        if (!this.isSmallStyle) {
            float applyDimension = TypedValue.applyDimension(2, 8.0f, getResources().getDisplayMetrics());
            RectF rectF = new RectF();
            rectF.right = (float) ((this.textView.getMeasuredWidth() - this.textView.getCompoundPaddingLeft()) - this.textView.getCompoundPaddingRight());
            rectF.bottom = (float) ((this.textView.getMeasuredHeight() - this.textView.getCompoundPaddingBottom()) - this.textView.getCompoundPaddingTop());
            this.textView.setTextSize(0, findBestSize(applyDimension, MAX_TEXT_SIZE_PX, rectF));
        }
    }

    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3 || i2 != i4) {
            resizeButtonText();
        }
    }
}
