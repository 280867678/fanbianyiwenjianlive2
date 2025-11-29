package com.seven.movie.commonres.widget.tablayout;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.LinearLayout;
import com.ogaclejapan.smarttablayout.R;
import com.seven.movie.commonres.R$styleable;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout.TabColorizer;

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
    private final SimpleTabColorizer defaultTabColorizer;
    private final float dividerHeight;
    private final Paint dividerPaint;
    private int dividerResId;
    private final int dividerThickness;
    private final boolean drawDecorationAfterTab;
    private final int drawDecorationIcon;
    private final boolean drawDecorationIsIcon;
    private SmartTabIndicationInterpolator indicationInterpolator;
    private final boolean indicatorAlwaysInCenter;
    private final float indicatorCornerRadius;
    private final int indicatorGravity;
    private final boolean indicatorInFront;
    private int indicatorPadding;
    private final Paint indicatorPaint;
    private final RectF indicatorRectF = new RectF();
    private int indicatorThickness;
    private int indicatorWidth;
    private final boolean indicatorWithoutPadding;
    private int lastPosition;
    private int selectedPosition;
    private float selectionOffset;
    private int tabIndicatorWithPadding;
    private final int topBorderColor;
    private final int topBorderThickness;

    private static class SimpleTabColorizer implements TabColorizer {
        private int[] dividerColors;
        private int[] indicatorColors;

        private SimpleTabColorizer() {
        }

        public final int getIndicatorColor(int i) {
            int[] iArr = this.indicatorColors;
            return iArr[i % iArr.length];
        }

        public final int getDividerColor(int i) {
            int[] iArr = this.dividerColors;
            return iArr[i % iArr.length];
        }

        void setIndicatorColors(int... iArr) {
            this.indicatorColors = iArr;
        }

        void setDividerColors(int... iArr) {
            this.dividerColors = iArr;
        }
    }

    public void setIndicatorWidth(int i) {
        this.indicatorWidth = i;
        invalidate();
    }

    public void setIndicatorThickness(int i) {
        this.indicatorThickness = i;
        invalidate();
    }

    SmartTabStrip(Context context, AttributeSet attributeSet) {
        int i;
        int[] iArr;
        int i2;
        int[] iArr2;
        super(context);
        setWillNotDraw(false);
        float f = getResources().getDisplayMetrics().density;
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(16842800, typedValue, true);
        int i3 = typedValue.data;
        int i4 = (int) (8.0f * f);
        float f2 = 0.0f * f;
        int colorAlpha = setColorAlpha(i3, (byte) 38);
        int i5 = (int) f2;
        int colorAlpha2 = setColorAlpha(i3, (byte) 38);
        int i6 = (int) (2.0f * f);
        i3 = setColorAlpha(i3, (byte) 32);
        int i7 = (int) (f * 1.0f);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.stl_SmartTabLayout);
        boolean z = obtainStyledAttributes.getBoolean(R$styleable.stl_SmartTabLayout_stl_indicatorAlwaysInCenter, false);
        boolean z2 = obtainStyledAttributes.getBoolean(R$styleable.stl_SmartTabLayout_stl_indicatorWithoutPadding, false);
        boolean z3 = obtainStyledAttributes.getBoolean(R$styleable.stl_SmartTabLayout_stl_indicatorInFront, false);
        int i8 = obtainStyledAttributes.getInt(R$styleable.stl_SmartTabLayout_stl_indicatorInterpolation, 0);
        int i9 = obtainStyledAttributes.getInt(R$styleable.stl_SmartTabLayout_stl_indicatorGravity, 0);
        context = i8;
        int color = obtainStyledAttributes.getColor(R$styleable.stl_SmartTabLayout_stl_indicatorColor, DEFAULT_SELECTED_INDICATOR_COLOR);
        attributeSet = i9;
        i8 = obtainStyledAttributes.getResourceId(R$styleable.stl_SmartTabLayout_stl_indicatorColors, -1);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(R$styleable.stl_SmartTabLayout_stl_indicatorThickness, i4);
        i9 = obtainStyledAttributes.getLayoutDimension(R$styleable.stl_SmartTabLayout_stl_indicatorWidth, -1);
        float dimension = obtainStyledAttributes.getDimension(R$styleable.stl_SmartTabLayout_stl_indicatorCornerRadius, f2);
        int color2 = obtainStyledAttributes.getColor(R$styleable.stl_SmartTabLayout_stl_overlineColor, colorAlpha);
        colorAlpha = obtainStyledAttributes.getDimensionPixelSize(R$styleable.stl_SmartTabLayout_stl_overlineThickness, i5);
        colorAlpha2 = obtainStyledAttributes.getColor(R$styleable.stl_SmartTabLayout_stl_underlineColor, colorAlpha2);
        i5 = obtainStyledAttributes.getDimensionPixelSize(R$styleable.stl_SmartTabLayout_stl_underlineThickness, i6);
        i3 = obtainStyledAttributes.getColor(R$styleable.stl_SmartTabLayout_stl_dividerColor, i3);
        float f3 = dimension;
        i6 = obtainStyledAttributes.getResourceId(R$styleable.stl_SmartTabLayout_stl_dividerColors, -1);
        int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(R$styleable.stl_SmartTabLayout_stl_dividerThickness, i7);
        boolean z4 = obtainStyledAttributes.getBoolean(R$styleable.stl_SmartTabLayout_stl_drawDecorationAfterTab, false);
        int resourceId = obtainStyledAttributes.getResourceId(R$styleable.stl_SmartTabLayout_stl_dividerResId, 0);
        this.tabIndicatorWithPadding = obtainStyledAttributes.getDimensionPixelSize(R$styleable.stl_SmartTabLayout_stl_tabIndicatorWithPadding, 0);
        this.indicatorPadding = obtainStyledAttributes.getDimensionPixelSize(R$styleable.stl_SmartTabLayout_stl_indicatorPadding, 0);
        boolean z5 = obtainStyledAttributes.getBoolean(R.styleable.stl_SmartTabLayout_stl_drawDecorationIsIcon, false);
        i7 = obtainStyledAttributes.getResourceId(R.styleable.stl_SmartTabLayout_stl_drawDecorationIcon, -1);
        obtainStyledAttributes.recycle();
        if (i8 == -1) {
            i = 1;
            iArr = new int[1];
            i2 = 0;
            iArr[0] = color;
        } else {
            i = 1;
            i2 = 0;
            iArr = getResources().getIntArray(i8);
        }
        if (i6 == -1) {
            iArr2 = new int[i];
            iArr2[i2] = i3;
        } else {
            iArr2 = getResources().getIntArray(i6);
        }
        r0.defaultTabColorizer = new SimpleTabColorizer();
        r0.defaultTabColorizer.setIndicatorColors(iArr);
        r0.defaultTabColorizer.setDividerColors(iArr2);
        r0.topBorderThickness = colorAlpha;
        r0.topBorderColor = color2;
        r0.bottomBorderThickness = i5;
        r0.bottomBorderColor = colorAlpha2;
        r0.borderPaint = new Paint(1);
        r0.indicatorAlwaysInCenter = z;
        r0.indicatorWithoutPadding = z2;
        r0.indicatorInFront = z3;
        r0.indicatorThickness = dimensionPixelSize;
        r0.indicatorWidth = i9;
        r0.indicatorPaint = new Paint(1);
        r0.indicatorCornerRadius = f3;
        r0.indicatorGravity = attributeSet;
        r0.dividerHeight = DEFAULT_DIVIDER_HEIGHT;
        r0.dividerPaint = new Paint(1);
        i3 = dimensionPixelSize2;
        r0.dividerPaint.setStrokeWidth((float) i3);
        r0.dividerThickness = i3;
        r0.drawDecorationAfterTab = z4;
        r0.drawDecorationIcon = i7;
        r0.drawDecorationIsIcon = z5;
        r0.dividerResId = resourceId;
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
            int start = Utils.getStart(childAt, r7.indicatorWithoutPadding) - r7.tabIndicatorWithPadding;
            int end = Utils.getEnd(childAt, r7.indicatorWithoutPadding) + r7.tabIndicatorWithPadding;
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
                int start2 = Utils.getStart(childAt2, r7.indicatorWithoutPadding) - r7.tabIndicatorWithPadding;
                int end2 = Utils.getEnd(childAt2, r7.indicatorWithoutPadding) + r7.tabIndicatorWithPadding;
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
            float f2;
            float f3;
            int i6;
            int i7 = this.indicatorGravity;
            if (i7 == 1) {
                f2 = ((float) i5) / 2.0f;
                f /= 2.0f;
                f3 = f2 - f;
                i6 = this.indicatorPadding;
            } else if (i7 != 2) {
                f3 = ((float) i3) - (((float) i5) / 2.0f);
                f /= 2.0f;
                f2 = f3 - f;
                i6 = this.indicatorPadding;
                f = (f3 + f) - ((float) i6);
                f3 = f2 - ((float) i6);
                this.indicatorPaint.setColor(i4);
                if (this.indicatorWidth != -1) {
                    this.indicatorRectF.set((float) i, f3, (float) i2, f);
                } else {
                    i4 = ((float) (Math.abs(i - i2) - this.indicatorWidth)) / 1073741824;
                    this.indicatorRectF.set(((float) i) + i4, f3, ((float) i2) - i4, f);
                }
                if (this.dividerResId == null) {
                    i = BitmapFactory.decodeResource(getResources(), this.dividerResId);
                    canvas.drawBitmap(i, new Rect(0, 0, i.getWidth(), i.getHeight()), this.indicatorRectF, null);
                } else if (this.drawDecorationIsIcon != null || this.drawDecorationIcon == Float.NaN) {
                    i = this.indicatorCornerRadius;
                    if (i <= 0) {
                        canvas.drawRoundRect(this.indicatorRectF, i, i, this.indicatorPaint);
                        return;
                    } else {
                        canvas.drawRect(this.indicatorRectF, this.indicatorPaint);
                        return;
                    }
                } else {
                    f = BitmapFactory.decodeResource(getContext().getResources(), this.drawDecorationIcon);
                    f2 = ((float) f.getHeight()) / 2.0f;
                    canvas.drawBitmap(f, (float) (((i2 + i) / 2) - (f.getWidth() / 2)), (((float) i3) - f2) - f2, null);
                    return;
                }
            } else {
                f2 = ((float) i3) / 2.0f;
                f /= 2.0f;
                f3 = f2 - f;
                i6 = this.indicatorPadding;
            }
            f3 -= (float) i6;
            f = (f2 + f) - ((float) i6);
            this.indicatorPaint.setColor(i4);
            if (this.indicatorWidth != -1) {
                i4 = ((float) (Math.abs(i - i2) - this.indicatorWidth)) / 1073741824;
                this.indicatorRectF.set(((float) i) + i4, f3, ((float) i2) - i4, f);
            } else {
                this.indicatorRectF.set((float) i, f3, (float) i2, f);
            }
            if (this.dividerResId == null) {
                if (this.drawDecorationIsIcon != null) {
                }
                i = this.indicatorCornerRadius;
                if (i <= 0) {
                    canvas.drawRect(this.indicatorRectF, this.indicatorPaint);
                    return;
                } else {
                    canvas.drawRoundRect(this.indicatorRectF, i, i, this.indicatorPaint);
                    return;
                }
            }
            i = BitmapFactory.decodeResource(getResources(), this.dividerResId);
            canvas.drawBitmap(i, new Rect(0, 0, i.getWidth(), i.getHeight()), this.indicatorRectF, null);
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
