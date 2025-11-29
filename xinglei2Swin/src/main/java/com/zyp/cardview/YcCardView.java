package com.zyp.cardview;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.view.View;
import android.view.View.MeasureSpec;
import android.widget.FrameLayout;

public class YcCardView extends FrameLayout {
    private static final int[] COLOR_BACKGROUND_ATTR = new int[]{16842801};
    private static final YcCardViewImpl IMPL;
    private int endShadowColor;
    private final YcCardViewDelegate mCardViewDelegate = new YcCardViewDelegate() {
        private Drawable mCardBackground;

        public void setCardBackground(Drawable drawable) {
            this.mCardBackground = drawable;
            YcCardView.this.setBackgroundDrawable(drawable);
        }

        public boolean getUseCompatPadding() {
            return YcCardView.this.getUseCompatPadding();
        }

        public boolean getPreventCornerOverlap() {
            return YcCardView.this.getPreventCornerOverlap();
        }

        public void setShadowPadding(int i, int i2, int i3, int i4) {
            YcCardView.this.mShadowBounds.set(i, i2, i3, i4);
            YcCardView ycCardView = YcCardView.this;
            super.setPadding(i + ycCardView.mContentPadding.left, i2 + YcCardView.this.mContentPadding.top, i3 + YcCardView.this.mContentPadding.right, i4 + YcCardView.this.mContentPadding.bottom);
        }

        public void setMinWidthHeightInternal(int i, int i2) {
            if (i > YcCardView.this.mUserSetMinWidth) {
                super.setMinimumWidth(i);
            }
            if (i2 > YcCardView.this.mUserSetMinHeight) {
                super.setMinimumHeight(i2);
            }
        }

        public Drawable getCardBackground() {
            return this.mCardBackground;
        }

        public View getCardView() {
            return YcCardView.this;
        }
    };
    private boolean mCompatPadding;
    private final Rect mContentPadding = new Rect();
    private boolean mPreventCornerOverlap;
    private final Rect mShadowBounds = new Rect();
    private int mUserSetMinHeight;
    private int mUserSetMinWidth;
    private int startShadowColor;

    public void setPadding(int i, int i2, int i3, int i4) {
    }

    public void setPaddingRelative(int i, int i2, int i3, int i4) {
    }

    static {
        if (VERSION.SDK_INT >= 17) {
            IMPL = new YcCardViewJellybeanMr1();
        } else {
            IMPL = new YcCardViewEclairMr1();
        }
        IMPL.initStatic();
    }

    public YcCardView(Context context) {
        super(context);
        initialize(context, null, 0);
    }

    public YcCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initialize(context, attributeSet, 0);
    }

    public YcCardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initialize(context, attributeSet, i);
    }

    public boolean getUseCompatPadding() {
        return this.mCompatPadding;
    }

    public void setUseCompatPadding(boolean z) {
        if (this.mCompatPadding != z) {
            this.mCompatPadding = z;
            IMPL.onCompatPaddingChanged(this.mCardViewDelegate);
        }
    }

    public void setContentPadding(int i, int i2, int i3, int i4) {
        this.mContentPadding.set(i, i2, i3, i4);
        IMPL.updatePadding(this.mCardViewDelegate);
    }

    protected void onMeasure(int i, int i2) {
        if (IMPL instanceof YcCardViewApi21) {
            super.onMeasure(i, i2);
            return;
        }
        int mode = MeasureSpec.getMode(i);
        if (mode == Integer.MIN_VALUE || mode == 1073741824) {
            i = MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil((double) IMPL.getMinWidth(this.mCardViewDelegate)), MeasureSpec.getSize(i)), mode);
        }
        mode = MeasureSpec.getMode(i2);
        if (mode == Integer.MIN_VALUE || mode == 1073741824) {
            i2 = MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil((double) IMPL.getMinHeight(this.mCardViewDelegate)), MeasureSpec.getSize(i2)), mode);
        }
        super.onMeasure(i, i2);
    }

    private void initialize(Context context, AttributeSet attributeSet, int i) {
        int color;
        attributeSet = context.obtainStyledAttributes(attributeSet, R.styleable.YcCardView, i, R.style.YcCardView);
        if (attributeSet.hasValue(R.styleable.YcCardView_ycCardBackgroundColor) != 0) {
            i = attributeSet.getColor(R.styleable.YcCardView_ycCardBackgroundColor, 0);
        } else {
            i = getContext().obtainStyledAttributes(COLOR_BACKGROUND_ATTR);
            color = i.getColor(0, 0);
            i.recycle();
            i = new float[3];
            Color.colorToHSV(color, i);
            if (i[2] > 1056964608) {
                i = getResources().getColor(R.color.yc_cardview_light_background);
            } else {
                i = getResources().getColor(R.color.yc_cardview_dark_background);
            }
        }
        int i2 = i;
        this.startShadowColor = attributeSet.getColor(R.styleable.YcCardView_ycStartShadowColor, 0);
        this.endShadowColor = attributeSet.getColor(R.styleable.YcCardView_ycEndShadowColor, 0);
        float dimension = attributeSet.getDimension(R.styleable.YcCardView_ycCardCornerRadius, 0.0f);
        float dimension2 = attributeSet.getDimension(R.styleable.YcCardView_ycCardElevation, 0.0f);
        i = attributeSet.getDimension(R.styleable.YcCardView_ycCardMaxElevation, 0.0f);
        this.mCompatPadding = attributeSet.getBoolean(R.styleable.YcCardView_ycCardUseCompatPadding, false);
        this.mPreventCornerOverlap = attributeSet.getBoolean(R.styleable.YcCardView_ycCardPreventCornerOverlap, true);
        color = attributeSet.getDimensionPixelSize(R.styleable.YcCardView_ycContentPadding, 0);
        this.mContentPadding.left = attributeSet.getDimensionPixelSize(R.styleable.YcCardView_ycContentPaddingLeft, color);
        this.mContentPadding.top = attributeSet.getDimensionPixelSize(R.styleable.YcCardView_ycContentPaddingTop, color);
        this.mContentPadding.right = attributeSet.getDimensionPixelSize(R.styleable.YcCardView_ycContentPaddingRight, color);
        this.mContentPadding.bottom = attributeSet.getDimensionPixelSize(R.styleable.YcCardView_contentPaddingBottom, color);
        float f = dimension2 > i ? dimension2 : i;
        this.mUserSetMinWidth = attributeSet.getDimensionPixelSize(R.styleable.YcCardView_android_minWidth, 0);
        this.mUserSetMinHeight = attributeSet.getDimensionPixelSize(R.styleable.YcCardView_android_minHeight, 0);
        attributeSet.recycle();
        IMPL.initialize(this.mCardViewDelegate, context, i2, dimension, dimension2, f, this.startShadowColor, this.endShadowColor);
    }

    public void setMinimumWidth(int i) {
        this.mUserSetMinWidth = i;
        super.setMinimumWidth(i);
    }

    public void setMinimumHeight(int i) {
        this.mUserSetMinHeight = i;
        super.setMinimumHeight(i);
    }

    public void setCardBackgroundColor(int i) {
        IMPL.setBackgroundColor(this.mCardViewDelegate, i);
    }

    public int getContentPaddingLeft() {
        return this.mContentPadding.left;
    }

    public int getContentPaddingRight() {
        return this.mContentPadding.right;
    }

    public int getContentPaddingTop() {
        return this.mContentPadding.top;
    }

    public int getContentPaddingBottom() {
        return this.mContentPadding.bottom;
    }

    public void setRadius(float f) {
        IMPL.setRadius(this.mCardViewDelegate, f);
    }

    public float getRadius() {
        return IMPL.getRadius(this.mCardViewDelegate);
    }

    public void setCardElevation(float f) {
        IMPL.setElevation(this.mCardViewDelegate, f);
    }

    public float getCardElevation() {
        return IMPL.getElevation(this.mCardViewDelegate);
    }

    public void setMaxCardElevation(float f) {
        IMPL.setMaxElevation(this.mCardViewDelegate, f);
    }

    public float getMaxCardElevation() {
        return IMPL.getMaxElevation(this.mCardViewDelegate);
    }

    public boolean getPreventCornerOverlap() {
        return this.mPreventCornerOverlap;
    }

    public void setPreventCornerOverlap(boolean z) {
        if (z != this.mPreventCornerOverlap) {
            this.mPreventCornerOverlap = z;
            IMPL.onPreventCornerOverlapChanged(this.mCardViewDelegate);
        }
    }
}
