package com.ogaclejapan.smarttablayout;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.LinearLayout;
import com.ogaclejapan.smarttablayout.SmartTabLayout.TabColorizer;

class SmartTabStrip extends LinearLayout {
    private static final int AUTO_WIDTH = -1;
    private static final byte DEFAULT_BOTTOM_BORDER_COLOR_ALPHA = (byte) 38;
    private static final int DEFAULT_BOTTOM_BORDER_THICKNESS_DIPS = 2;
    private static final byte DEFAULT_DIVIDER_COLOR_ALPHA = (byte) 32;
    private static final float DEFAULT_DIVIDER_HEIGHT = 0.5f;
    private static final int DEFAULT_DIVIDER_THICKNESS_DIPS = 1;
    private static final boolean DEFAULT_DRAW_DECORATION_AFTER_TAB = false;
    private static final float DEFAULT_INDICATOR_CORNER_RADIUS = 0.0f;
    private static final int DEFAULT_INDICATOR_GRAVITY = 0;
    private static final boolean DEFAULT_INDICATOR_IN_CENTER = false;
    private static final boolean DEFAULT_INDICATOR_IN_FRONT = false;
    private static final boolean DEFAULT_INDICATOR_WITHOUT_PADDING = false;
    private static final int DEFAULT_SELECTED_INDICATOR_COLOR = -13388315;
    private static final byte DEFAULT_TOP_BORDER_COLOR_ALPHA = (byte) 38;
    private static final int DEFAULT_TOP_BORDER_THICKNESS_DIPS = 0;
    private static final int GRAVITY_BOTTOM = 0;
    private static final int GRAVITY_CENTER = 2;
    private static final int GRAVITY_TOP = 1;
    private static final int SELECTED_INDICATOR_THICKNESS_DIPS = 8;
    private final Paint borderPaint;
    private final int bottomBorderColor;
    private final int bottomBorderThickness;
    private TabColorizer customTabColorizer;
    private final SmartTabStrip$SimpleTabColorizer defaultTabColorizer;
    private final float dividerHeight;
    private final Paint dividerPaint;
    private final int dividerThickness;
    private final boolean drawDecorationAfterTab;
    private SmartTabIndicationInterpolator indicationInterpolator;
    private final boolean indicatorAlwaysInCenter;
    private final float indicatorCornerRadius;
    private final int indicatorGravity;
    private final boolean indicatorInFront;
    private final Paint indicatorPaint;
    private final RectF indicatorRectF = new RectF();
    private final int indicatorThickness;
    private final int indicatorWidth;
    private final boolean indicatorWithoutPadding;
    private int lastPosition;
    private int selectedPosition;
    private float selectionOffset;
    private final int topBorderColor;
    private final int topBorderThickness;

    SmartTabStrip(Context context, AttributeSet attributeSet) {
        int i;
        int[] iArr;
        int[] iArr2;
        super(context);
        setWillNotDraw(false);
        float f = getResources().getDisplayMetrics().density;
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(16842800, typedValue, true);
        int i2 = typedValue.data;
        int i3 = (int) (8.0f * f);
        float f2 = 0.0f * f;
        int colorAlpha = setColorAlpha(i2, (byte) 38);
        int i4 = (int) f2;
        int colorAlpha2 = setColorAlpha(i2, (byte) 38);
        int i5 = (int) (2.0f * f);
        i2 = setColorAlpha(i2, (byte) 32);
        int i6 = (int) (f * 1.0f);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.stl_SmartTabLayout);
        boolean z = obtainStyledAttributes.getBoolean(R.styleable.stl_SmartTabLayout_stl_indicatorAlwaysInCenter, false);
        boolean z2 = obtainStyledAttributes.getBoolean(R.styleable.stl_SmartTabLayout_stl_indicatorWithoutPadding, false);
        boolean z3 = obtainStyledAttributes.getBoolean(R.styleable.stl_SmartTabLayout_stl_indicatorInFront, false);
        int i7 = obtainStyledAttributes.getInt(R.styleable.stl_SmartTabLayout_stl_indicatorInterpolation, 0);
        int i8 = obtainStyledAttributes.getInt(R.styleable.stl_SmartTabLayout_stl_indicatorGravity, 0);
        context = i7;
        int color = obtainStyledAttributes.getColor(R.styleable.stl_SmartTabLayout_stl_indicatorColor, DEFAULT_SELECTED_INDICATOR_COLOR);
        attributeSet = i8;
        i7 = obtainStyledAttributes.getResourceId(R.styleable.stl_SmartTabLayout_stl_indicatorColors, -1);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(R.styleable.stl_SmartTabLayout_stl_indicatorThickness, i3);
        i8 = obtainStyledAttributes.getLayoutDimension(R.styleable.stl_SmartTabLayout_stl_indicatorWidth, -1);
        float dimension = obtainStyledAttributes.getDimension(R.styleable.stl_SmartTabLayout_stl_indicatorCornerRadius, f2);
        int color2 = obtainStyledAttributes.getColor(R.styleable.stl_SmartTabLayout_stl_overlineColor, colorAlpha);
        colorAlpha = obtainStyledAttributes.getDimensionPixelSize(R.styleable.stl_SmartTabLayout_stl_overlineThickness, i4);
        colorAlpha2 = obtainStyledAttributes.getColor(R.styleable.stl_SmartTabLayout_stl_underlineColor, colorAlpha2);
        i4 = obtainStyledAttributes.getDimensionPixelSize(R.styleable.stl_SmartTabLayout_stl_underlineThickness, i5);
        i2 = obtainStyledAttributes.getColor(R.styleable.stl_SmartTabLayout_stl_dividerColor, i2);
        float f3 = dimension;
        i5 = obtainStyledAttributes.getResourceId(R.styleable.stl_SmartTabLayout_stl_dividerColors, -1);
        int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(R.styleable.stl_SmartTabLayout_stl_dividerThickness, i6);
        boolean z4 = obtainStyledAttributes.getBoolean(R.styleable.stl_SmartTabLayout_stl_drawDecorationAfterTab, false);
        obtainStyledAttributes.recycle();
        if (i7 == -1) {
            i = 1;
            iArr = new int[]{color};
        } else {
            i = 1;
            iArr = getResources().getIntArray(i7);
        }
        if (i5 == -1) {
            iArr2 = new int[i];
            iArr2[0] = i2;
        } else {
            iArr2 = getResources().getIntArray(i5);
        }
        r0.defaultTabColorizer = new SmartTabStrip$SimpleTabColorizer(null);
        r0.defaultTabColorizer.setIndicatorColors(iArr);
        r0.defaultTabColorizer.setDividerColors(iArr2);
        r0.topBorderThickness = colorAlpha;
        r0.topBorderColor = color2;
        r0.bottomBorderThickness = i4;
        r0.bottomBorderColor = colorAlpha2;
        r0.borderPaint = new Paint(1);
        r0.indicatorAlwaysInCenter = z;
        r0.indicatorWithoutPadding = z2;
        r0.indicatorInFront = z3;
        r0.indicatorThickness = dimensionPixelSize;
        r0.indicatorWidth = i8;
        r0.indicatorPaint = new Paint(1);
        r0.indicatorCornerRadius = f3;
        r0.indicatorGravity = attributeSet;
        r0.dividerHeight = DEFAULT_DIVIDER_HEIGHT;
        r0.dividerPaint = new Paint(1);
        i6 = dimensionPixelSize2;
        r0.dividerPaint.setStrokeWidth((float) i6);
        r0.dividerThickness = i6;
        r0.drawDecorationAfterTab = z4;
        r0.indicationInterpolator = SmartTabIndicationInterpolator.of(context);
    }

    private static int setColorAlpha(int i, byte b) {
        return Color.argb(b, Color.red(i), Color.green(i), Color.blue(i));
    }

    private static int blendColors(int i, int i2, float f) {
        float f2 = 1.0f - f;
        return Color.rgb((int) ((((float) Color.red(i)) * f) + (((float) Color.red(i2)) * f2)), (int) ((((float) Color.green(i)) * f) + (((float) Color.green(i2)) * f2)), (int) ((((float) Color.blue(i)) * f) + (((float) Color.blue(i2)) * f2)));
    }

    void setIndicationInterpolator(SmartTabIndicationInterpolator smartTabIndicationInterpolator) {
        this.indicationInterpolator = smartTabIndicationInterpolator;
        invalidate();
    }

    void setCustomTabColorizer(TabColorizer tabColorizer) {
        this.customTabColorizer = tabColorizer;
        invalidate();
    }

    void setSelectedIndicatorColors(int... iArr) {
        this.customTabColorizer = null;
        this.defaultTabColorizer.setIndicatorColors(iArr);
        invalidate();
    }

    void setDividerColors(int... iArr) {
        this.customTabColorizer = null;
        this.defaultTabColorizer.setDividerColors(iArr);
        invalidate();
    }

    void onViewPagerPageChanged(int i, float f) {
        this.selectedPosition = i;
        this.selectionOffset = f;
        if (f == 0) {
            i = this.lastPosition;
            int i2 = this.selectedPosition;
            if (i != i2) {
                this.lastPosition = i2;
            }
        }
        invalidate();
    }

    boolean isIndicatorAlwaysInCenter() {
        return this.indicatorAlwaysInCenter;
    }

    TabColorizer getTabColorizer() {
        TabColorizer tabColorizer = this.customTabColorizer;
        return tabColorizer != null ? tabColorizer : this.defaultTabColorizer;
    }

    protected void onDraw(Canvas canvas) {
        if (!this.drawDecorationAfterTab) {
            drawDecoration(canvas);
        }
    }

    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.drawDecorationAfterTab) {
            drawDecoration(canvas);
        }
    }

    private void drawDecoration(Canvas canvas) {
        Canvas canvas2 = canvas;
        int height = getHeight();
        int width = getWidth();
        int childCount = getChildCount();
        TabColorizer tabColorizer = getTabColorizer();
        boolean isLayoutRtl = Utils.isLayoutRtl(this);
        if (this.indicatorInFront) {
            drawOverline(canvas2, 0, width);
            drawUnderline(canvas2, 0, width, height);
        }
        if (childCount > 0) {
            View childAt = getChildAt(r7.selectedPosition);
            int start = Utils.getStart(childAt, r7.indicatorWithoutPadding);
            int end = Utils.getEnd(childAt, r7.indicatorWithoutPadding);
            if (!isLayoutRtl) {
                int i = start;
                start = end;
                end = i;
            }
            int indicatorColor = tabColorizer.getIndicatorColor(r7.selectedPosition);
            float f = (float) r7.indicatorThickness;
            if (r7.selectionOffset > 0.0f && r7.selectedPosition < getChildCount() - 1) {
                int i2;
                int indicatorColor2 = tabColorizer.getIndicatorColor(r7.selectedPosition + 1);
                if (indicatorColor != indicatorColor2) {
                    indicatorColor = blendColors(indicatorColor2, indicatorColor, r7.selectionOffset);
                }
                float leftEdge = r7.indicationInterpolator.getLeftEdge(r7.selectionOffset);
                float rightEdge = r7.indicationInterpolator.getRightEdge(r7.selectionOffset);
                float thickness = r7.indicationInterpolator.getThickness(r7.selectionOffset);
                View childAt2 = getChildAt(r7.selectedPosition + 1);
                int start2 = Utils.getStart(childAt2, r7.indicatorWithoutPadding);
                int end2 = Utils.getEnd(childAt2, r7.indicatorWithoutPadding);
                if (isLayoutRtl) {
                    i2 = (int) ((((float) end2) * rightEdge) + ((1.0f - rightEdge) * ((float) end)));
                    indicatorColor2 = (int) ((((float) start2) * leftEdge) + ((1.0f - leftEdge) * ((float) start)));
                } else {
                    i2 = (int) ((((float) start2) * leftEdge) + ((1.0f - leftEdge) * ((float) end)));
                    indicatorColor2 = (int) ((((float) end2) * rightEdge) + ((1.0f - rightEdge) * ((float) start)));
                }
                f *= thickness;
                start = indicatorColor2;
                end = i2;
            }
            drawIndicator(canvas, end, start, height, f, indicatorColor);
        }
        if (!r7.indicatorInFront) {
            drawOverline(canvas2, 0, width);
            drawUnderline(canvas2, 0, getWidth(), height);
        }
        drawSeparator(canvas2, height, childCount);
    }

    private void drawSeparator(Canvas canvas, int i, int i2) {
        int i3 = i;
        if (this.dividerThickness > 0) {
            int min = (int) (Math.min(Math.max(0.0f, r0.dividerHeight), 1.0f) * ((float) i3));
            TabColorizer tabColorizer = getTabColorizer();
            i3 = (i3 - min) / 2;
            min += i3;
            boolean isLayoutRtl = Utils.isLayoutRtl(this);
            for (int i4 = 0; i4 < i2 - 1; i4++) {
                View childAt = getChildAt(i4);
                int end = Utils.getEnd(childAt);
                int marginEnd = Utils.getMarginEnd(childAt);
                end = isLayoutRtl ? end - marginEnd : end + marginEnd;
                r0.dividerPaint.setColor(tabColorizer.getDividerColor(i4));
                float f = (float) end;
                canvas.drawLine(f, (float) i3, f, (float) min, r0.dividerPaint);
            }
        }
    }

    private void drawIndicator(Canvas canvas, int i, int i2, int i3, float f, int i4) {
        int i5 = this.indicatorThickness;
        if (i5 <= 0) {
            return;
        }
        if (this.indicatorWidth != 0) {
            int i6 = this.indicatorGravity;
            if (i6 == 1) {
                i3 = (float) i5;
                i3 /= 1073741824;
            } else if (i6 != 2) {
                i3 = ((float) i3) - (((float) i5) / 2.0f);
            } else {
                i3 = (float) i3;
                i3 /= 1073741824;
            }
            f /= 2.0f;
            float f2 = i3 - f;
            i3 += f;
            this.indicatorPaint.setColor(i4);
            if (this.indicatorWidth == -1) {
                this.indicatorRectF.set((float) i, f2, (float) i2, i3);
            } else {
                f = ((float) (Math.abs(i - i2) - this.indicatorWidth)) / 2.0f;
                this.indicatorRectF.set(((float) i) + f, f2, ((float) i2) - f, i3);
            }
            i = this.indicatorCornerRadius;
            if (i > 0) {
                canvas.drawRoundRect(this.indicatorRectF, i, i, this.indicatorPaint);
            } else {
                canvas.drawRect(this.indicatorRectF, this.indicatorPaint);
            }
        }
    }

    private void drawOverline(Canvas canvas, int i, int i2) {
        if (this.topBorderThickness > 0) {
            this.borderPaint.setColor(this.topBorderColor);
            canvas.drawRect((float) i, 0.0f, (float) i2, (float) this.topBorderThickness, this.borderPaint);
        }
    }

    private void drawUnderline(Canvas canvas, int i, int i2, int i3) {
        if (this.bottomBorderThickness > 0) {
            this.borderPaint.setColor(this.bottomBorderColor);
            canvas.drawRect((float) i, (float) (i3 - this.bottomBorderThickness), (float) i2, (float) i3, this.borderPaint);
        }
    }
}
