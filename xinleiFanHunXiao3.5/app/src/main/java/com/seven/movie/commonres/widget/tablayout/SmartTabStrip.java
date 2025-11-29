package com.seven.movie.commonres.widget.tablayout;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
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
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes10.dex */
public class SmartTabStrip extends LinearLayout {
    private static final int AUTO_WIDTH = -1;
    private static final byte DEFAULT_BOTTOM_BORDER_COLOR_ALPHA = 38;
    private static final int DEFAULT_BOTTOM_BORDER_THICKNESS_DIPS = 2;
    private static final byte DEFAULT_DIVIDER_COLOR_ALPHA = 32;
    private static final float DEFAULT_DIVIDER_HEIGHT = 0.5f;
    private static final int DEFAULT_DIVIDER_THICKNESS_DIPS = 1;
    private static final boolean DEFAULT_DRAW_DECORATION_AFTER_TAB = false;
    private static final float DEFAULT_INDICATOR_CORNER_RADIUS = 0.0f;
    private static final int DEFAULT_INDICATOR_GRAVITY = 0;
    private static final boolean DEFAULT_INDICATOR_IN_CENTER = false;
    private static final boolean DEFAULT_INDICATOR_IN_FRONT = false;
    private static final boolean DEFAULT_INDICATOR_WITHOUT_PADDING = false;
    private static final int DEFAULT_SELECTED_INDICATOR_COLOR = -13388315;
    private static final byte DEFAULT_TOP_BORDER_COLOR_ALPHA = 38;
    private static final int DEFAULT_TOP_BORDER_THICKNESS_DIPS = 0;
    private static final int GRAVITY_BOTTOM = 0;
    private static final int GRAVITY_CENTER = 2;
    private static final int GRAVITY_TOP = 1;
    private static final int SELECTED_INDICATOR_THICKNESS_DIPS = 8;
    private final Paint borderPaint;
    private final int bottomBorderColor;
    private final int bottomBorderThickness;
    private SmartTabLayout.TabColorizer customTabColorizer;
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

    public void setIndicatorWidth(int i) {
        this.indicatorWidth = i;
        invalidate();
    }

    public void setIndicatorThickness(int i) {
        this.indicatorThickness = i;
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SmartTabStrip(Context context, AttributeSet attributeSet) {
        super(context);
        char c;
        int[] iArr;
        int i;
        int[] iArr2;
        setWillNotDraw(false);
        float f = getResources().getDisplayMetrics().density;
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(16842800, typedValue, true);
        int i2 = typedValue.data;
        float f2 = 0.0f * f;
        int colorAlpha = setColorAlpha(i2, (byte) 38);
        int i3 = (int) f2;
        int colorAlpha2 = setColorAlpha(i2, (byte) 38);
        int colorAlpha3 = setColorAlpha(i2, (byte) 32);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4053R.styleable.stl_SmartTabLayout);
        boolean z = obtainStyledAttributes.getBoolean(C4053R.styleable.stl_SmartTabLayout_stl_indicatorAlwaysInCenter, false);
        boolean z2 = obtainStyledAttributes.getBoolean(C4053R.styleable.stl_SmartTabLayout_stl_indicatorWithoutPadding, false);
        boolean z3 = obtainStyledAttributes.getBoolean(C4053R.styleable.stl_SmartTabLayout_stl_indicatorInFront, false);
        int i4 = obtainStyledAttributes.getInt(C4053R.styleable.stl_SmartTabLayout_stl_indicatorInterpolation, 0);
        int i5 = obtainStyledAttributes.getInt(C4053R.styleable.stl_SmartTabLayout_stl_indicatorGravity, 0);
        int color = obtainStyledAttributes.getColor(C4053R.styleable.stl_SmartTabLayout_stl_indicatorColor, DEFAULT_SELECTED_INDICATOR_COLOR);
        int resourceId = obtainStyledAttributes.getResourceId(C4053R.styleable.stl_SmartTabLayout_stl_indicatorColors, -1);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(C4053R.styleable.stl_SmartTabLayout_stl_indicatorThickness, (int) (8.0f * f));
        int layoutDimension = obtainStyledAttributes.getLayoutDimension(C4053R.styleable.stl_SmartTabLayout_stl_indicatorWidth, -1);
        float dimension = obtainStyledAttributes.getDimension(C4053R.styleable.stl_SmartTabLayout_stl_indicatorCornerRadius, f2);
        int color2 = obtainStyledAttributes.getColor(C4053R.styleable.stl_SmartTabLayout_stl_overlineColor, colorAlpha);
        int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(C4053R.styleable.stl_SmartTabLayout_stl_overlineThickness, i3);
        int color3 = obtainStyledAttributes.getColor(C4053R.styleable.stl_SmartTabLayout_stl_underlineColor, colorAlpha2);
        int dimensionPixelSize3 = obtainStyledAttributes.getDimensionPixelSize(C4053R.styleable.stl_SmartTabLayout_stl_underlineThickness, (int) (2.0f * f));
        int color4 = obtainStyledAttributes.getColor(C4053R.styleable.stl_SmartTabLayout_stl_dividerColor, colorAlpha3);
        int resourceId2 = obtainStyledAttributes.getResourceId(C4053R.styleable.stl_SmartTabLayout_stl_dividerColors, -1);
        int dimensionPixelSize4 = obtainStyledAttributes.getDimensionPixelSize(C4053R.styleable.stl_SmartTabLayout_stl_dividerThickness, (int) (f * 1.0f));
        boolean z4 = obtainStyledAttributes.getBoolean(C4053R.styleable.stl_SmartTabLayout_stl_drawDecorationAfterTab, false);
        int resourceId3 = obtainStyledAttributes.getResourceId(C4053R.styleable.stl_SmartTabLayout_stl_dividerResId, 0);
        this.tabIndicatorWithPadding = obtainStyledAttributes.getDimensionPixelSize(C4053R.styleable.stl_SmartTabLayout_stl_tabIndicatorWithPadding, 0);
        this.indicatorPadding = obtainStyledAttributes.getDimensionPixelSize(C4053R.styleable.stl_SmartTabLayout_stl_indicatorPadding, 0);
        boolean z5 = obtainStyledAttributes.getBoolean(C4053R.styleable.stl_SmartTabLayout_stl_drawDecorationIsIcon, false);
        int resourceId4 = obtainStyledAttributes.getResourceId(C4053R.styleable.stl_SmartTabLayout_stl_drawDecorationIcon, -1);
        obtainStyledAttributes.recycle();
        if (resourceId == -1) {
            i = 1;
            c = 0;
            iArr = new int[]{color};
        } else {
            i = 1;
            c = 0;
            iArr = getResources().getIntArray(resourceId);
        }
        if (resourceId2 == -1) {
            iArr2 = new int[i];
            iArr2[c] = color4;
        } else {
            iArr2 = getResources().getIntArray(resourceId2);
        }
        this.defaultTabColorizer = new SimpleTabColorizer();
        this.defaultTabColorizer.setIndicatorColors(iArr);
        this.defaultTabColorizer.setDividerColors(iArr2);
        this.topBorderThickness = dimensionPixelSize2;
        this.topBorderColor = color2;
        this.bottomBorderThickness = dimensionPixelSize3;
        this.bottomBorderColor = color3;
        this.borderPaint = new Paint(1);
        this.indicatorAlwaysInCenter = z;
        this.indicatorWithoutPadding = z2;
        this.indicatorInFront = z3;
        this.indicatorThickness = dimensionPixelSize;
        this.indicatorWidth = layoutDimension;
        this.indicatorPaint = new Paint(1);
        this.indicatorCornerRadius = dimension;
        this.indicatorGravity = i5;
        this.dividerHeight = DEFAULT_DIVIDER_HEIGHT;
        this.dividerPaint = new Paint(1);
        this.dividerPaint.setStrokeWidth(dimensionPixelSize4);
        this.dividerThickness = dimensionPixelSize4;
        this.drawDecorationAfterTab = z4;
        this.drawDecorationIcon = resourceId4;
        this.drawDecorationIsIcon = z5;
        this.dividerResId = resourceId3;
        this.indicationInterpolator = SmartTabIndicationInterpolator.m1258of(i4);
    }

    private static int setColorAlpha(int i, byte b) {
        return Color.argb((int) b, Color.red(i), Color.green(i), Color.blue(i));
    }

    private static int blendColors(int i, int i2, float f) {
        float f2 = 1.0f - f;
        return Color.rgb((int) ((Color.red(i) * f) + (Color.red(i2) * f2)), (int) ((Color.green(i) * f) + (Color.green(i2) * f2)), (int) ((Color.blue(i) * f) + (Color.blue(i2) * f2)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setIndicationInterpolator(SmartTabIndicationInterpolator smartTabIndicationInterpolator) {
        this.indicationInterpolator = smartTabIndicationInterpolator;
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setCustomTabColorizer(SmartTabLayout.TabColorizer tabColorizer) {
        this.customTabColorizer = tabColorizer;
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setSelectedIndicatorColors(int... iArr) {
        this.customTabColorizer = null;
        this.defaultTabColorizer.setIndicatorColors(iArr);
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setDividerColors(int... iArr) {
        this.customTabColorizer = null;
        this.defaultTabColorizer.setDividerColors(iArr);
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onViewPagerPageChanged(int i, float f) {
        this.selectedPosition = i;
        this.selectionOffset = f;
        if (f == 0.0f) {
            int i2 = this.lastPosition;
            int i3 = this.selectedPosition;
            if (i2 != i3) {
                this.lastPosition = i3;
            }
        }
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isIndicatorAlwaysInCenter() {
        return this.indicatorAlwaysInCenter;
    }

    SmartTabLayout.TabColorizer getTabColorizer() {
        SmartTabLayout.TabColorizer tabColorizer = this.customTabColorizer;
        return tabColorizer != null ? tabColorizer : this.defaultTabColorizer;
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onDraw(Canvas canvas) {
        if (!this.drawDecorationAfterTab) {
            drawDecoration(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.drawDecorationAfterTab) {
            drawDecoration(canvas);
        }
    }

    private void drawDecoration(Canvas canvas) {
        int height = getHeight();
        int width = getWidth();
        int childCount = getChildCount();
        SmartTabLayout.TabColorizer tabColorizer = getTabColorizer();
        boolean isLayoutRtl = Utils.isLayoutRtl(this);
        if (this.indicatorInFront) {
            drawOverline(canvas, 0, width);
            drawUnderline(canvas, 0, width, height);
        }
        if (childCount > 0) {
            View childAt = getChildAt(this.selectedPosition);
            int start = Utils.getStart(childAt, this.indicatorWithoutPadding) - this.tabIndicatorWithPadding;
            int end = Utils.getEnd(childAt, this.indicatorWithoutPadding) + this.tabIndicatorWithPadding;
            if (!isLayoutRtl) {
                start = end;
                end = start;
            }
            int indicatorColor = tabColorizer.getIndicatorColor(this.selectedPosition);
            float f = this.indicatorThickness;
            if (this.selectionOffset > 0.0f && this.selectedPosition < getChildCount() - 1) {
                int indicatorColor2 = tabColorizer.getIndicatorColor(this.selectedPosition + 1);
                if (indicatorColor != indicatorColor2) {
                    indicatorColor = blendColors(indicatorColor2, indicatorColor, this.selectionOffset);
                }
                float leftEdge = this.indicationInterpolator.getLeftEdge(this.selectionOffset);
                float rightEdge = this.indicationInterpolator.getRightEdge(this.selectionOffset);
                float thickness = this.indicationInterpolator.getThickness(this.selectionOffset);
                View childAt2 = getChildAt(this.selectedPosition + 1);
                int start2 = Utils.getStart(childAt2, this.indicatorWithoutPadding) - this.tabIndicatorWithPadding;
                int end2 = Utils.getEnd(childAt2, this.indicatorWithoutPadding) + this.tabIndicatorWithPadding;
                if (isLayoutRtl) {
                    end = (int) ((end2 * rightEdge) + ((1.0f - rightEdge) * end));
                    start = (int) ((start2 * leftEdge) + ((1.0f - leftEdge) * start));
                } else {
                    end = (int) ((start2 * leftEdge) + ((1.0f - leftEdge) * end));
                    start = (int) ((end2 * rightEdge) + ((1.0f - rightEdge) * start));
                }
                f *= thickness;
            }
            drawIndicator(canvas, end, start, height, f, indicatorColor);
        }
        if (!this.indicatorInFront) {
            drawOverline(canvas, 0, width);
            drawUnderline(canvas, 0, getWidth(), height);
        }
        drawSeparator(canvas, height, childCount);
    }

    private void drawSeparator(Canvas canvas, int i, int i2) {
        if (this.dividerThickness > 0) {
            int min = (int) (Math.min(Math.max(0.0f, this.dividerHeight), 1.0f) * i);
            SmartTabLayout.TabColorizer tabColorizer = getTabColorizer();
            int i3 = (i - min) / 2;
            int i4 = min + i3;
            boolean isLayoutRtl = Utils.isLayoutRtl(this);
            for (int i5 = 0; i5 < i2 - 1; i5++) {
                View childAt = getChildAt(i5);
                int end = Utils.getEnd(childAt);
                int marginEnd = Utils.getMarginEnd(childAt);
                int i6 = isLayoutRtl ? end - marginEnd : end + marginEnd;
                this.dividerPaint.setColor(tabColorizer.getDividerColor(i5));
                float f = i6;
                canvas.drawLine(f, i3, f, i4, this.dividerPaint);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void drawIndicator(Canvas canvas, int i, int i2, int i3, float f, int i4) {
        float f2;
        float f3;
        float f4;
        int i5;
        float f5;
        float f6;
        int i6 = this.indicatorThickness;
        if (i6 > 0 && this.indicatorWidth != 0) {
            int i7 = this.indicatorGravity;
            if (i7 == 1) {
                f6 = i6 / 2.0f;
                f4 = f / 2.0f;
                f5 = f6 - f4;
                i5 = this.indicatorPadding;
            } else if (i7 != 2) {
                float f7 = i3 - (i6 / 2.0f);
                float f8 = f / 2.0f;
                int i8 = this.indicatorPadding;
                f3 = (f7 - f8) - i8;
                f2 = (f7 + f8) - i8;
                this.indicatorPaint.setColor(i4);
                if (this.indicatorWidth != -1) {
                    this.indicatorRectF.set(i, f3, i2, f2);
                } else {
                    float abs = (Math.abs(i - i2) - this.indicatorWidth) / 2.0f;
                    this.indicatorRectF.set(i + abs, f3, i2 - abs, f2);
                }
                if (this.dividerResId == 0) {
                    Bitmap decodeResource = BitmapFactory.decodeResource(getResources(), this.dividerResId);
                    canvas.drawBitmap(decodeResource, new Rect(0, 0, decodeResource.getWidth(), decodeResource.getHeight()), this.indicatorRectF, (Paint) null);
                    return;
                } else if (!this.drawDecorationIsIcon || this.drawDecorationIcon == -1) {
                    float f9 = this.indicatorCornerRadius;
                    if (f9 > 0.0f) {
                        canvas.drawRoundRect(this.indicatorRectF, f9, f9, this.indicatorPaint);
                        return;
                    } else {
                        canvas.drawRect(this.indicatorRectF, this.indicatorPaint);
                        return;
                    }
                } else {
                    Bitmap decodeResource2 = BitmapFactory.decodeResource(getContext().getResources(), this.drawDecorationIcon);
                    float height = decodeResource2.getHeight() / 2.0f;
                    canvas.drawBitmap(decodeResource2, ((i2 + i) / 2) - (decodeResource2.getWidth() / 2), (i3 - height) - height, (Paint) null);
                    return;
                }
            } else {
                f6 = i3 / 2.0f;
                f4 = f / 2.0f;
                f5 = f6 - f4;
                i5 = this.indicatorPadding;
            }
            f3 = f5 - i5;
            f2 = (f6 + f4) - i5;
            this.indicatorPaint.setColor(i4);
            if (this.indicatorWidth != -1) {
            }
            if (this.dividerResId == 0) {
            }
        }
    }

    private void drawOverline(Canvas canvas, int i, int i2) {
        if (this.topBorderThickness > 0) {
            this.borderPaint.setColor(this.topBorderColor);
            canvas.drawRect(i, 0.0f, i2, this.topBorderThickness, this.borderPaint);
        }
    }

    private void drawUnderline(Canvas canvas, int i, int i2, int i3) {
        if (this.bottomBorderThickness > 0) {
            this.borderPaint.setColor(this.bottomBorderColor);
            canvas.drawRect(i, i3 - this.bottomBorderThickness, i2, i3, this.borderPaint);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes10.dex */
    public static class SimpleTabColorizer implements SmartTabLayout.TabColorizer {
        private int[] dividerColors;
        private int[] indicatorColors;

        private SimpleTabColorizer() {
        }

        @Override // com.seven.movie.commonres.widget.tablayout.SmartTabLayout.TabColorizer
        public final int getIndicatorColor(int i) {
            int[] iArr = this.indicatorColors;
            return iArr[i % iArr.length];
        }

        @Override // com.seven.movie.commonres.widget.tablayout.SmartTabLayout.TabColorizer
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
}
