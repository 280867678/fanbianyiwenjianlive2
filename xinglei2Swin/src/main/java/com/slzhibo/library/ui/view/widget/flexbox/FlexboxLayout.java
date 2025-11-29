package com.slzhibo.library.ui.view.widget.flexbox;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.View.MeasureSpec;
import android.view.ViewGroup;
import android.view.ViewGroup.MarginLayoutParams;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.slzhibo.library.R;
import java.util.ArrayList;
import java.util.List;

public class FlexboxLayout extends ViewGroup implements FlexContainer {
    public static final int SHOW_DIVIDER_BEGINNING = 1;
    public static final int SHOW_DIVIDER_END = 4;
    public static final int SHOW_DIVIDER_MIDDLE = 2;
    public static final int SHOW_DIVIDER_NONE = 0;
    private int mAlignContent;
    private int mAlignItems;
    @Nullable
    private Drawable mDividerDrawableHorizontal;
    @Nullable
    private Drawable mDividerDrawableVertical;
    private int mDividerHorizontalHeight;
    private int mDividerVerticalWidth;
    private int mFlexDirection;
    private List<FlexLine> mFlexLines;
    private FlexLinesResult mFlexLinesResult;
    private int mFlexWrap;
    private FlexboxHelper mFlexboxHelper;
    private int mJustifyContent;
    private int mMaxLine;
    private SparseIntArray mOrderCache;
    private int[] mReorderedIndices;
    private int mShowDividerHorizontal;
    private int mShowDividerVertical;

    public static class LayoutParams extends MarginLayoutParams implements FlexItem {
        public static final Creator<LayoutParams> CREATOR = new Creator<LayoutParams>() {
            public LayoutParams createFromParcel(Parcel parcel) {
                return new LayoutParams(parcel);
            }

            public LayoutParams[] newArray(int i) {
                return new LayoutParams[i];
            }
        };
        private int mAlignSelf = -1;
        private float mFlexBasisPercent = -1082130432;
        private float mFlexGrow = 0;
        private float mFlexShrink = 1065353216;
        private int mMaxHeight = 16777215;
        private int mMaxWidth = 16777215;
        private int mMinHeight;
        private int mMinWidth;
        private int mOrder = 1;
        private boolean mWrapBefore;

        public int describeContents() {
            return 0;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            context = context.obtainStyledAttributes(attributeSet, R.styleable.FQ_FlexboxLayout_Layout);
            this.mOrder = context.getInt(R.styleable.FQ_FlexboxLayout_Layout_fq_layout_order, 1);
            this.mFlexGrow = context.getFloat(R.styleable.FQ_FlexboxLayout_Layout_fq_layout_flexGrow, 0.0f);
            this.mFlexShrink = context.getFloat(R.styleable.FQ_FlexboxLayout_Layout_fq_layout_flexShrink, 1.0f);
            this.mAlignSelf = context.getInt(R.styleable.FQ_FlexboxLayout_Layout_fq_layout_alignSelf, -1);
            this.mFlexBasisPercent = context.getFraction(R.styleable.FQ_FlexboxLayout_Layout_fq_layout_flexBasisPercent, 1, 1, -1.0f);
            this.mMinWidth = context.getDimensionPixelSize(R.styleable.FQ_FlexboxLayout_Layout_fq_layout_minWidth, 0);
            this.mMinHeight = context.getDimensionPixelSize(R.styleable.FQ_FlexboxLayout_Layout_fq_layout_minHeight, 0);
            this.mMaxWidth = context.getDimensionPixelSize(R.styleable.FQ_FlexboxLayout_Layout_fq_layout_maxWidth, 16777215);
            this.mMaxHeight = context.getDimensionPixelSize(R.styleable.FQ_FlexboxLayout_Layout_fq_layout_maxHeight, 16777215);
            this.mWrapBefore = context.getBoolean(R.styleable.FQ_FlexboxLayout_Layout_fq_layout_wrapBefore, false);
            context.recycle();
        }

        public LayoutParams(LayoutParams layoutParams) {
            super(layoutParams);
            this.mOrder = layoutParams.mOrder;
            this.mFlexGrow = layoutParams.mFlexGrow;
            this.mFlexShrink = layoutParams.mFlexShrink;
            this.mAlignSelf = layoutParams.mAlignSelf;
            this.mFlexBasisPercent = layoutParams.mFlexBasisPercent;
            this.mMinWidth = layoutParams.mMinWidth;
            this.mMinHeight = layoutParams.mMinHeight;
            this.mMaxWidth = layoutParams.mMaxWidth;
            this.mMaxHeight = layoutParams.mMaxHeight;
            this.mWrapBefore = layoutParams.mWrapBefore;
        }

        public LayoutParams(android.view.ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public LayoutParams(int i, int i2) {
            super(new android.view.ViewGroup.LayoutParams(i, i2));
        }

        public LayoutParams(MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public int getWidth() {
            return this.width;
        }

        public void setWidth(int i) {
            this.width = i;
        }

        public int getHeight() {
            return this.height;
        }

        public void setHeight(int i) {
            this.height = i;
        }

        public int getOrder() {
            return this.mOrder;
        }

        public void setOrder(int i) {
            this.mOrder = i;
        }

        public float getFlexGrow() {
            return this.mFlexGrow;
        }

        public void setFlexGrow(float f) {
            this.mFlexGrow = f;
        }

        public float getFlexShrink() {
            return this.mFlexShrink;
        }

        public void setFlexShrink(float f) {
            this.mFlexShrink = f;
        }

        public int getAlignSelf() {
            return this.mAlignSelf;
        }

        public void setAlignSelf(int i) {
            this.mAlignSelf = i;
        }

        public int getMinWidth() {
            return this.mMinWidth;
        }

        public void setMinWidth(int i) {
            this.mMinWidth = i;
        }

        public int getMinHeight() {
            return this.mMinHeight;
        }

        public void setMinHeight(int i) {
            this.mMinHeight = i;
        }

        public int getMaxWidth() {
            return this.mMaxWidth;
        }

        public void setMaxWidth(int i) {
            this.mMaxWidth = i;
        }

        public int getMaxHeight() {
            return this.mMaxHeight;
        }

        public void setMaxHeight(int i) {
            this.mMaxHeight = i;
        }

        public boolean isWrapBefore() {
            return this.mWrapBefore;
        }

        public void setWrapBefore(boolean z) {
            this.mWrapBefore = z;
        }

        public float getFlexBasisPercent() {
            return this.mFlexBasisPercent;
        }

        public void setFlexBasisPercent(float f) {
            this.mFlexBasisPercent = f;
        }

        public int getMarginLeft() {
            return this.leftMargin;
        }

        public int getMarginTop() {
            return this.topMargin;
        }

        public int getMarginRight() {
            return this.rightMargin;
        }

        public int getMarginBottom() {
            return this.bottomMargin;
        }

        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.mOrder);
            parcel.writeFloat(this.mFlexGrow);
            parcel.writeFloat(this.mFlexShrink);
            parcel.writeInt(this.mAlignSelf);
            parcel.writeFloat(this.mFlexBasisPercent);
            parcel.writeInt(this.mMinWidth);
            parcel.writeInt(this.mMinHeight);
            parcel.writeInt(this.mMaxWidth);
            parcel.writeInt(this.mMaxHeight);
            parcel.writeByte(this.mWrapBefore);
            parcel.writeInt(this.bottomMargin);
            parcel.writeInt(this.leftMargin);
            parcel.writeInt(this.rightMargin);
            parcel.writeInt(this.topMargin);
            parcel.writeInt(this.height);
            parcel.writeInt(this.width);
        }

        protected LayoutParams(Parcel parcel) {
            boolean z = false;
            super(0, 0);
            this.mOrder = parcel.readInt();
            this.mFlexGrow = parcel.readFloat();
            this.mFlexShrink = parcel.readFloat();
            this.mAlignSelf = parcel.readInt();
            this.mFlexBasisPercent = parcel.readFloat();
            this.mMinWidth = parcel.readInt();
            this.mMinHeight = parcel.readInt();
            this.mMaxWidth = parcel.readInt();
            this.mMaxHeight = parcel.readInt();
            if (parcel.readByte() != (byte) 0) {
                z = true;
            }
            this.mWrapBefore = z;
            this.bottomMargin = parcel.readInt();
            this.leftMargin = parcel.readInt();
            this.rightMargin = parcel.readInt();
            this.topMargin = parcel.readInt();
            this.height = parcel.readInt();
            this.width = parcel.readInt();
        }
    }

    public int getDecorationLengthCrossAxis(View view) {
        return 0;
    }

    public void updateViewCache(int i, View view) {
    }

    public FlexboxLayout(Context context) {
        this(context, null);
    }

    public FlexboxLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FlexboxLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mMaxLine = -1;
        this.mFlexboxHelper = new FlexboxHelper(this);
        this.mFlexLines = new ArrayList();
        this.mFlexLinesResult = new FlexLinesResult();
        context = context.obtainStyledAttributes(attributeSet, R.styleable.FQ_FlexboxLayout, i, 0);
        this.mFlexDirection = context.getInt(R.styleable.FQ_FlexboxLayout_fq_flexDirection, 0);
        this.mFlexWrap = context.getInt(R.styleable.FQ_FlexboxLayout_fq_flexWrap, 0);
        this.mJustifyContent = context.getInt(R.styleable.FQ_FlexboxLayout_fq_justifyContent, 0);
        this.mAlignItems = context.getInt(R.styleable.FQ_FlexboxLayout_fq_alignItems, 4);
        this.mAlignContent = context.getInt(R.styleable.FQ_FlexboxLayout_fq_alignContent, 5);
        this.mMaxLine = context.getInt(R.styleable.FQ_FlexboxLayout_fq_maxLine, -1);
        attributeSet = context.getDrawable(R.styleable.FQ_FlexboxLayout_fq_dividerDrawable);
        if (attributeSet != null) {
            setDividerDrawableHorizontal(attributeSet);
            setDividerDrawableVertical(attributeSet);
        }
        attributeSet = context.getDrawable(R.styleable.FQ_FlexboxLayout_fq_dividerDrawableHorizontal);
        if (attributeSet != null) {
            setDividerDrawableHorizontal(attributeSet);
        }
        attributeSet = context.getDrawable(R.styleable.FQ_FlexboxLayout_fq_dividerDrawableVertical);
        if (attributeSet != null) {
            setDividerDrawableVertical(attributeSet);
        }
        attributeSet = context.getInt(R.styleable.FQ_FlexboxLayout_fq_showDivider, 0);
        if (attributeSet != null) {
            this.mShowDividerVertical = attributeSet;
            this.mShowDividerHorizontal = attributeSet;
        }
        attributeSet = context.getInt(R.styleable.FQ_FlexboxLayout_fq_showDividerVertical, 0);
        if (attributeSet != null) {
            this.mShowDividerVertical = attributeSet;
        }
        attributeSet = context.getInt(R.styleable.FQ_FlexboxLayout_fq_showDividerHorizontal, 0);
        if (attributeSet != null) {
            this.mShowDividerHorizontal = attributeSet;
        }
        context.recycle();
    }

    protected void onMeasure(int i, int i2) {
        if (this.mOrderCache == null) {
            this.mOrderCache = new SparseIntArray(getChildCount());
        }
        if (this.mFlexboxHelper.isOrderChangedFromLastMeasurement(this.mOrderCache)) {
            this.mReorderedIndices = this.mFlexboxHelper.createReorderedIndices(this.mOrderCache);
        }
        int i3 = this.mFlexDirection;
        if (i3 == 0 || i3 == 1) {
            measureHorizontal(i, i2);
            return;
        }
        if (i3 != 2) {
            if (i3 != 3) {
                i2 = new StringBuilder();
                i2.append("Invalid value for the flex direction is set: ");
                i2.append(this.mFlexDirection);
                throw new IllegalStateException(i2.toString());
            }
        }
        measureVertical(i, i2);
    }

    public int getFlexItemCount() {
        return getChildCount();
    }

    public View getFlexItemAt(int i) {
        return getChildAt(i);
    }

    public View getReorderedChildAt(int i) {
        if (i >= 0) {
            int[] iArr = this.mReorderedIndices;
            if (i < iArr.length) {
                return getChildAt(iArr[i]);
            }
        }
        return 0;
    }

    public View getReorderedFlexItemAt(int i) {
        return getReorderedChildAt(i);
    }

    public void addView(View view, int i, android.view.ViewGroup.LayoutParams layoutParams) {
        if (this.mOrderCache == null) {
            this.mOrderCache = new SparseIntArray(getChildCount());
        }
        this.mReorderedIndices = this.mFlexboxHelper.createReorderedIndices(view, i, layoutParams, this.mOrderCache);
        super.addView(view, i, layoutParams);
    }

    private void measureHorizontal(int i, int i2) {
        this.mFlexLines.clear();
        this.mFlexLinesResult.reset();
        this.mFlexboxHelper.calculateHorizontalFlexLines(this.mFlexLinesResult, i, i2);
        this.mFlexLines = this.mFlexLinesResult.mFlexLines;
        this.mFlexboxHelper.determineMainSize(i, i2);
        if (this.mAlignItems == 3) {
            for (FlexLine flexLine : this.mFlexLines) {
                int i3 = Integer.MIN_VALUE;
                for (int i4 = 0; i4 < flexLine.mItemCount; i4++) {
                    View reorderedChildAt = getReorderedChildAt(flexLine.mFirstIndex + i4);
                    if (reorderedChildAt != null) {
                        if (reorderedChildAt.getVisibility() != 8) {
                            LayoutParams layoutParams = (LayoutParams) reorderedChildAt.getLayoutParams();
                            if (this.mFlexWrap != 2) {
                                i3 = Math.max(i3, (reorderedChildAt.getMeasuredHeight() + Math.max(flexLine.mMaxBaseline - reorderedChildAt.getBaseline(), layoutParams.topMargin)) + layoutParams.bottomMargin);
                            } else {
                                i3 = Math.max(i3, (reorderedChildAt.getMeasuredHeight() + layoutParams.topMargin) + Math.max((flexLine.mMaxBaseline - reorderedChildAt.getMeasuredHeight()) + reorderedChildAt.getBaseline(), layoutParams.bottomMargin));
                            }
                        }
                    }
                }
                flexLine.mCrossSize = i3;
            }
        }
        this.mFlexboxHelper.determineCrossSize(i, i2, getPaddingTop() + getPaddingBottom());
        this.mFlexboxHelper.stretchViews();
        setMeasuredDimensionForFlex(this.mFlexDirection, i, i2, this.mFlexLinesResult.mChildState);
    }

    private void measureVertical(int i, int i2) {
        this.mFlexLines.clear();
        this.mFlexLinesResult.reset();
        this.mFlexboxHelper.calculateVerticalFlexLines(this.mFlexLinesResult, i, i2);
        this.mFlexLines = this.mFlexLinesResult.mFlexLines;
        this.mFlexboxHelper.determineMainSize(i, i2);
        this.mFlexboxHelper.determineCrossSize(i, i2, getPaddingLeft() + getPaddingRight());
        this.mFlexboxHelper.stretchViews();
        setMeasuredDimensionForFlex(this.mFlexDirection, i, i2, this.mFlexLinesResult.mChildState);
    }

    private void setMeasuredDimensionForFlex(int i, int i2, int i3, int i4) {
        int largestMainSize;
        int mode = MeasureSpec.getMode(i2);
        int size = MeasureSpec.getSize(i2);
        int mode2 = MeasureSpec.getMode(i3);
        int size2 = MeasureSpec.getSize(i3);
        if (i == 0 || i == 1) {
            i = (getSumOfCrossSize() + getPaddingTop()) + getPaddingBottom();
            largestMainSize = getLargestMainSize();
        } else {
            if (i != 2) {
                if (i != 3) {
                    i3 = new StringBuilder();
                    i3.append("Invalid flex direction: ");
                    i3.append(i);
                    throw new IllegalArgumentException(i3.toString());
                }
            }
            i = getLargestMainSize();
            largestMainSize = (getSumOfCrossSize() + getPaddingLeft()) + getPaddingRight();
        }
        if (mode == Integer.MIN_VALUE) {
            if (size < largestMainSize) {
                i4 = View.combineMeasuredStates(i4, 16777216);
            } else {
                size = largestMainSize;
            }
            i2 = View.resolveSizeAndState(size, i2, i4);
        } else if (mode == 0) {
            i2 = View.resolveSizeAndState(largestMainSize, i2, i4);
        } else if (mode == 1073741824) {
            if (size < largestMainSize) {
                i4 = View.combineMeasuredStates(i4, 16777216);
            }
            i2 = View.resolveSizeAndState(size, i2, i4);
        } else {
            i2 = new StringBuilder();
            i2.append("Unknown width mode is set: ");
            i2.append(mode);
            throw new IllegalStateException(i2.toString());
        }
        if (mode2 == Integer.MIN_VALUE) {
            if (size2 < i) {
                i4 = View.combineMeasuredStates(i4, 256);
                i = size2;
            }
            i = View.resolveSizeAndState(i, i3, i4);
        } else if (mode2 == 0) {
            i = View.resolveSizeAndState(i, i3, i4);
        } else if (mode2 == 1073741824) {
            if (size2 < i) {
                i4 = View.combineMeasuredStates(i4, 256);
            }
            i = View.resolveSizeAndState(size2, i3, i4);
        } else {
            i2 = new StringBuilder();
            i2.append("Unknown height mode is set: ");
            i2.append(mode2);
            throw new IllegalStateException(i2.toString());
        }
        setMeasuredDimension(i2, i);
    }

    public int getLargestMainSize() {
        int i = Integer.MIN_VALUE;
        for (FlexLine flexLine : this.mFlexLines) {
            i = Math.max(i, flexLine.mMainSize);
        }
        return i;
    }

    public int getSumOfCrossSize() {
        int size = this.mFlexLines.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            int i3;
            FlexLine flexLine = (FlexLine) this.mFlexLines.get(i2);
            if (hasDividerBeforeFlexLine(i2)) {
                if (isMainAxisDirectionHorizontal()) {
                    i3 = this.mDividerHorizontalHeight;
                } else {
                    i3 = this.mDividerVerticalWidth;
                }
                i += i3;
            }
            if (hasEndDividerAfterFlexLine(i2)) {
                if (isMainAxisDirectionHorizontal()) {
                    i3 = this.mDividerHorizontalHeight;
                } else {
                    i3 = this.mDividerVerticalWidth;
                }
                i += i3;
            }
            i += flexLine.mCrossSize;
        }
        return i;
    }

    public boolean isMainAxisDirectionHorizontal() {
        int i = this.mFlexDirection;
        if (i != 0) {
            return i == 1;
        } else {
            return true;
        }
    }

    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int layoutDirection = ViewCompat.getLayoutDirection(this);
        int i5 = this.mFlexDirection;
        boolean z2 = false;
        if (i5 == 0) {
            layoutHorizontal(layoutDirection == 1, i, i2, i3, i4);
        } else if (i5 == 1) {
            layoutHorizontal(layoutDirection != 1, i, i2, i3, i4);
        } else if (i5 == 2) {
            if (layoutDirection == 1) {
                z2 = true;
            }
            layoutVertical(this.mFlexWrap == 2 ? z2 ^ 1 : z2, false, i, i2, i3, i4);
        } else if (i5 == 3) {
            if (layoutDirection == 1) {
                z2 = true;
            }
            layoutVertical(this.mFlexWrap == 2 ? z2 ^ 1 : z2, true, i, i2, i3, i4);
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Invalid flex direction is set: ");
            stringBuilder.append(this.mFlexDirection);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    private void layoutHorizontal(boolean z, int i, int i2, int i3, int i4) {
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int i5 = i3 - i;
        int paddingBottom = (i4 - i2) - getPaddingBottom();
        int paddingTop = getPaddingTop();
        int size = this.mFlexLines.size();
        int i6 = paddingTop;
        paddingTop = paddingBottom;
        paddingBottom = 0;
        while (paddingBottom < size) {
            int i7;
            float f;
            int i8;
            float f2;
            float f3;
            int i9;
            int i10;
            View reorderedChildAt;
            MarginLayoutParams marginLayoutParams;
            float f4;
            float f5;
            int i11;
            float f6;
            int i12;
            int i13;
            int i14;
            MarginLayoutParams marginLayoutParams2;
            FlexLine flexLine = (FlexLine) r0.mFlexLines.get(paddingBottom);
            if (hasDividerBeforeFlexLine(paddingBottom)) {
                i7 = r0.mDividerHorizontalHeight;
                paddingTop -= i7;
                i6 += i7;
            }
            i7 = r0.mJustifyContent;
            if (i7 == 0) {
                f = (float) paddingLeft;
                i8 = i5 - paddingRight;
            } else if (i7 == 1) {
                i8 = flexLine.mMainSize;
                f = (float) ((i5 - i8) + paddingRight);
                i8 -= paddingLeft;
            } else if (i7 != 2) {
                if (i7 == 3) {
                    f = (float) paddingLeft;
                    i8 = flexLine.getItemCountNotGone();
                    f2 = ((float) (i5 - flexLine.mMainSize)) / (i8 != 1 ? (float) (i8 - 1) : 1.0f);
                    f3 = (float) (i5 - paddingRight);
                } else if (i7 == 4) {
                    i8 = flexLine.getItemCountNotGone();
                    f2 = i8 != 0 ? ((float) (i5 - flexLine.mMainSize)) / ((float) i8) : 0.0f;
                    f3 = f2 / 2.0f;
                    f = ((float) paddingLeft) + f3;
                    f3 = ((float) (i5 - paddingRight)) - f3;
                } else if (i7 == 5) {
                    i8 = flexLine.getItemCountNotGone();
                    f2 = i8 != 0 ? ((float) (i5 - flexLine.mMainSize)) / ((float) (i8 + 1)) : 0.0f;
                    f = ((float) paddingLeft) + f2;
                    f3 = ((float) (i5 - paddingRight)) - f2;
                } else {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Invalid justifyContent is set: ");
                    stringBuilder.append(r0.mJustifyContent);
                    throw new IllegalStateException(stringBuilder.toString());
                }
                f2 = Math.max(f2, 0.0f);
                i9 = 0;
                while (i9 < flexLine.mItemCount) {
                    i10 = flexLine.mFirstIndex + i9;
                    reorderedChildAt = getReorderedChildAt(i10);
                    if (reorderedChildAt != null) {
                        if (reorderedChildAt.getVisibility() == 8) {
                            marginLayoutParams = (LayoutParams) reorderedChildAt.getLayoutParams();
                            f += (float) marginLayoutParams.leftMargin;
                            f3 -= (float) marginLayoutParams.rightMargin;
                            if (hasDividerBeforeChildAtAlongMainAxis(i10, i9)) {
                                i10 = r0.mDividerVerticalWidth;
                                f4 = (float) i10;
                                f5 = f + f4;
                                i11 = i10;
                                f6 = f3 - f4;
                            } else {
                                f5 = f;
                                f6 = f3;
                                i11 = 0;
                            }
                            if (i9 != flexLine.mItemCount - 1) {
                                if ((r0.mShowDividerVertical & 4) > 0) {
                                    i12 = r0.mDividerVerticalWidth;
                                    if (r0.mFlexWrap == 2) {
                                        i13 = paddingLeft;
                                        i14 = i9;
                                        marginLayoutParams2 = marginLayoutParams;
                                        if (z) {
                                            r0.mFlexboxHelper.layoutSingleChildHorizontal(reorderedChildAt, flexLine, Math.round(f5), i6, Math.round(f5) + reorderedChildAt.getMeasuredWidth(), i6 + reorderedChildAt.getMeasuredHeight());
                                        } else {
                                            r0.mFlexboxHelper.layoutSingleChildHorizontal(reorderedChildAt, flexLine, Math.round(f6) - reorderedChildAt.getMeasuredWidth(), i6, Math.round(f6), i6 + reorderedChildAt.getMeasuredHeight());
                                        }
                                    } else if (z) {
                                        i13 = paddingLeft;
                                        i14 = i9;
                                        marginLayoutParams2 = marginLayoutParams;
                                        r0.mFlexboxHelper.layoutSingleChildHorizontal(reorderedChildAt, flexLine, Math.round(f5), paddingTop - reorderedChildAt.getMeasuredHeight(), Math.round(f5) + reorderedChildAt.getMeasuredWidth(), paddingTop);
                                    } else {
                                        i14 = i9;
                                        i13 = paddingLeft;
                                        marginLayoutParams2 = marginLayoutParams;
                                        r0.mFlexboxHelper.layoutSingleChildHorizontal(reorderedChildAt, flexLine, Math.round(f6) - reorderedChildAt.getMeasuredWidth(), paddingTop - reorderedChildAt.getMeasuredHeight(), Math.round(f6), paddingTop);
                                    }
                                    f5 += (((float) reorderedChildAt.getMeasuredWidth()) + f2) + ((float) marginLayoutParams2.rightMargin);
                                    f6 -= (((float) reorderedChildAt.getMeasuredWidth()) + f2) + ((float) marginLayoutParams2.leftMargin);
                                    if (z) {
                                        flexLine.updatePositionFromView(reorderedChildAt, i11, 0, i12, 0);
                                    } else {
                                        flexLine.updatePositionFromView(reorderedChildAt, i12, 0, i11, 0);
                                    }
                                    f = f5;
                                    f3 = f6;
                                    i9 = i14 + 1;
                                    paddingLeft = i13;
                                }
                            }
                            i12 = 0;
                            if (r0.mFlexWrap == 2) {
                                i13 = paddingLeft;
                                i14 = i9;
                                marginLayoutParams2 = marginLayoutParams;
                                if (z) {
                                    r0.mFlexboxHelper.layoutSingleChildHorizontal(reorderedChildAt, flexLine, Math.round(f5), i6, Math.round(f5) + reorderedChildAt.getMeasuredWidth(), i6 + reorderedChildAt.getMeasuredHeight());
                                } else {
                                    r0.mFlexboxHelper.layoutSingleChildHorizontal(reorderedChildAt, flexLine, Math.round(f6) - reorderedChildAt.getMeasuredWidth(), i6, Math.round(f6), i6 + reorderedChildAt.getMeasuredHeight());
                                }
                            } else if (z) {
                                i13 = paddingLeft;
                                i14 = i9;
                                marginLayoutParams2 = marginLayoutParams;
                                r0.mFlexboxHelper.layoutSingleChildHorizontal(reorderedChildAt, flexLine, Math.round(f5), paddingTop - reorderedChildAt.getMeasuredHeight(), Math.round(f5) + reorderedChildAt.getMeasuredWidth(), paddingTop);
                            } else {
                                i14 = i9;
                                i13 = paddingLeft;
                                marginLayoutParams2 = marginLayoutParams;
                                r0.mFlexboxHelper.layoutSingleChildHorizontal(reorderedChildAt, flexLine, Math.round(f6) - reorderedChildAt.getMeasuredWidth(), paddingTop - reorderedChildAt.getMeasuredHeight(), Math.round(f6), paddingTop);
                            }
                            f5 += (((float) reorderedChildAt.getMeasuredWidth()) + f2) + ((float) marginLayoutParams2.rightMargin);
                            f6 -= (((float) reorderedChildAt.getMeasuredWidth()) + f2) + ((float) marginLayoutParams2.leftMargin);
                            if (z) {
                                flexLine.updatePositionFromView(reorderedChildAt, i11, 0, i12, 0);
                            } else {
                                flexLine.updatePositionFromView(reorderedChildAt, i12, 0, i11, 0);
                            }
                            f = f5;
                            f3 = f6;
                            i9 = i14 + 1;
                            paddingLeft = i13;
                        }
                    }
                    i13 = paddingLeft;
                    i14 = i9;
                    i9 = i14 + 1;
                    paddingLeft = i13;
                }
                i13 = paddingLeft;
                paddingLeft = flexLine.mCrossSize;
                i6 += paddingLeft;
                paddingTop -= paddingLeft;
                paddingBottom++;
                paddingLeft = i13;
            } else {
                f2 = (float) paddingLeft;
                i7 = flexLine.mMainSize;
                f3 = ((float) (i5 - paddingRight)) - (((float) (i5 - i7)) / 2.0f);
                f = f2 + (((float) (i5 - i7)) / 2.0f);
                f2 = 0.0f;
                f2 = Math.max(f2, 0.0f);
                i9 = 0;
                while (i9 < flexLine.mItemCount) {
                    i10 = flexLine.mFirstIndex + i9;
                    reorderedChildAt = getReorderedChildAt(i10);
                    if (reorderedChildAt != null) {
                        if (reorderedChildAt.getVisibility() == 8) {
                            marginLayoutParams = (LayoutParams) reorderedChildAt.getLayoutParams();
                            f += (float) marginLayoutParams.leftMargin;
                            f3 -= (float) marginLayoutParams.rightMargin;
                            if (hasDividerBeforeChildAtAlongMainAxis(i10, i9)) {
                                f5 = f;
                                f6 = f3;
                                i11 = 0;
                            } else {
                                i10 = r0.mDividerVerticalWidth;
                                f4 = (float) i10;
                                f5 = f + f4;
                                i11 = i10;
                                f6 = f3 - f4;
                            }
                            if (i9 != flexLine.mItemCount - 1) {
                                if ((r0.mShowDividerVertical & 4) > 0) {
                                    i12 = r0.mDividerVerticalWidth;
                                    if (r0.mFlexWrap == 2) {
                                        i13 = paddingLeft;
                                        i14 = i9;
                                        marginLayoutParams2 = marginLayoutParams;
                                        if (z) {
                                            r0.mFlexboxHelper.layoutSingleChildHorizontal(reorderedChildAt, flexLine, Math.round(f6) - reorderedChildAt.getMeasuredWidth(), i6, Math.round(f6), i6 + reorderedChildAt.getMeasuredHeight());
                                        } else {
                                            r0.mFlexboxHelper.layoutSingleChildHorizontal(reorderedChildAt, flexLine, Math.round(f5), i6, Math.round(f5) + reorderedChildAt.getMeasuredWidth(), i6 + reorderedChildAt.getMeasuredHeight());
                                        }
                                    } else if (z) {
                                        i14 = i9;
                                        i13 = paddingLeft;
                                        marginLayoutParams2 = marginLayoutParams;
                                        r0.mFlexboxHelper.layoutSingleChildHorizontal(reorderedChildAt, flexLine, Math.round(f6) - reorderedChildAt.getMeasuredWidth(), paddingTop - reorderedChildAt.getMeasuredHeight(), Math.round(f6), paddingTop);
                                    } else {
                                        i13 = paddingLeft;
                                        i14 = i9;
                                        marginLayoutParams2 = marginLayoutParams;
                                        r0.mFlexboxHelper.layoutSingleChildHorizontal(reorderedChildAt, flexLine, Math.round(f5), paddingTop - reorderedChildAt.getMeasuredHeight(), Math.round(f5) + reorderedChildAt.getMeasuredWidth(), paddingTop);
                                    }
                                    f5 += (((float) reorderedChildAt.getMeasuredWidth()) + f2) + ((float) marginLayoutParams2.rightMargin);
                                    f6 -= (((float) reorderedChildAt.getMeasuredWidth()) + f2) + ((float) marginLayoutParams2.leftMargin);
                                    if (z) {
                                        flexLine.updatePositionFromView(reorderedChildAt, i12, 0, i11, 0);
                                    } else {
                                        flexLine.updatePositionFromView(reorderedChildAt, i11, 0, i12, 0);
                                    }
                                    f = f5;
                                    f3 = f6;
                                    i9 = i14 + 1;
                                    paddingLeft = i13;
                                }
                            }
                            i12 = 0;
                            if (r0.mFlexWrap == 2) {
                                i13 = paddingLeft;
                                i14 = i9;
                                marginLayoutParams2 = marginLayoutParams;
                                if (z) {
                                    r0.mFlexboxHelper.layoutSingleChildHorizontal(reorderedChildAt, flexLine, Math.round(f5), i6, Math.round(f5) + reorderedChildAt.getMeasuredWidth(), i6 + reorderedChildAt.getMeasuredHeight());
                                } else {
                                    r0.mFlexboxHelper.layoutSingleChildHorizontal(reorderedChildAt, flexLine, Math.round(f6) - reorderedChildAt.getMeasuredWidth(), i6, Math.round(f6), i6 + reorderedChildAt.getMeasuredHeight());
                                }
                            } else if (z) {
                                i13 = paddingLeft;
                                i14 = i9;
                                marginLayoutParams2 = marginLayoutParams;
                                r0.mFlexboxHelper.layoutSingleChildHorizontal(reorderedChildAt, flexLine, Math.round(f5), paddingTop - reorderedChildAt.getMeasuredHeight(), Math.round(f5) + reorderedChildAt.getMeasuredWidth(), paddingTop);
                            } else {
                                i14 = i9;
                                i13 = paddingLeft;
                                marginLayoutParams2 = marginLayoutParams;
                                r0.mFlexboxHelper.layoutSingleChildHorizontal(reorderedChildAt, flexLine, Math.round(f6) - reorderedChildAt.getMeasuredWidth(), paddingTop - reorderedChildAt.getMeasuredHeight(), Math.round(f6), paddingTop);
                            }
                            f5 += (((float) reorderedChildAt.getMeasuredWidth()) + f2) + ((float) marginLayoutParams2.rightMargin);
                            f6 -= (((float) reorderedChildAt.getMeasuredWidth()) + f2) + ((float) marginLayoutParams2.leftMargin);
                            if (z) {
                                flexLine.updatePositionFromView(reorderedChildAt, i11, 0, i12, 0);
                            } else {
                                flexLine.updatePositionFromView(reorderedChildAt, i12, 0, i11, 0);
                            }
                            f = f5;
                            f3 = f6;
                            i9 = i14 + 1;
                            paddingLeft = i13;
                        }
                    }
                    i13 = paddingLeft;
                    i14 = i9;
                    i9 = i14 + 1;
                    paddingLeft = i13;
                }
                i13 = paddingLeft;
                paddingLeft = flexLine.mCrossSize;
                i6 += paddingLeft;
                paddingTop -= paddingLeft;
                paddingBottom++;
                paddingLeft = i13;
            }
            f3 = (float) i8;
            f2 = 0.0f;
            f2 = Math.max(f2, 0.0f);
            i9 = 0;
            while (i9 < flexLine.mItemCount) {
                i10 = flexLine.mFirstIndex + i9;
                reorderedChildAt = getReorderedChildAt(i10);
                if (reorderedChildAt != null) {
                    if (reorderedChildAt.getVisibility() == 8) {
                        marginLayoutParams = (LayoutParams) reorderedChildAt.getLayoutParams();
                        f += (float) marginLayoutParams.leftMargin;
                        f3 -= (float) marginLayoutParams.rightMargin;
                        if (hasDividerBeforeChildAtAlongMainAxis(i10, i9)) {
                            i10 = r0.mDividerVerticalWidth;
                            f4 = (float) i10;
                            f5 = f + f4;
                            i11 = i10;
                            f6 = f3 - f4;
                        } else {
                            f5 = f;
                            f6 = f3;
                            i11 = 0;
                        }
                        if (i9 != flexLine.mItemCount - 1) {
                            if ((r0.mShowDividerVertical & 4) > 0) {
                                i12 = r0.mDividerVerticalWidth;
                                if (r0.mFlexWrap == 2) {
                                    i13 = paddingLeft;
                                    i14 = i9;
                                    marginLayoutParams2 = marginLayoutParams;
                                    if (z) {
                                        r0.mFlexboxHelper.layoutSingleChildHorizontal(reorderedChildAt, flexLine, Math.round(f6) - reorderedChildAt.getMeasuredWidth(), i6, Math.round(f6), i6 + reorderedChildAt.getMeasuredHeight());
                                    } else {
                                        r0.mFlexboxHelper.layoutSingleChildHorizontal(reorderedChildAt, flexLine, Math.round(f5), i6, Math.round(f5) + reorderedChildAt.getMeasuredWidth(), i6 + reorderedChildAt.getMeasuredHeight());
                                    }
                                } else if (z) {
                                    i14 = i9;
                                    i13 = paddingLeft;
                                    marginLayoutParams2 = marginLayoutParams;
                                    r0.mFlexboxHelper.layoutSingleChildHorizontal(reorderedChildAt, flexLine, Math.round(f6) - reorderedChildAt.getMeasuredWidth(), paddingTop - reorderedChildAt.getMeasuredHeight(), Math.round(f6), paddingTop);
                                } else {
                                    i13 = paddingLeft;
                                    i14 = i9;
                                    marginLayoutParams2 = marginLayoutParams;
                                    r0.mFlexboxHelper.layoutSingleChildHorizontal(reorderedChildAt, flexLine, Math.round(f5), paddingTop - reorderedChildAt.getMeasuredHeight(), Math.round(f5) + reorderedChildAt.getMeasuredWidth(), paddingTop);
                                }
                                f5 += (((float) reorderedChildAt.getMeasuredWidth()) + f2) + ((float) marginLayoutParams2.rightMargin);
                                f6 -= (((float) reorderedChildAt.getMeasuredWidth()) + f2) + ((float) marginLayoutParams2.leftMargin);
                                if (z) {
                                    flexLine.updatePositionFromView(reorderedChildAt, i12, 0, i11, 0);
                                } else {
                                    flexLine.updatePositionFromView(reorderedChildAt, i11, 0, i12, 0);
                                }
                                f = f5;
                                f3 = f6;
                                i9 = i14 + 1;
                                paddingLeft = i13;
                            }
                        }
                        i12 = 0;
                        if (r0.mFlexWrap == 2) {
                            i13 = paddingLeft;
                            i14 = i9;
                            marginLayoutParams2 = marginLayoutParams;
                            if (z) {
                                r0.mFlexboxHelper.layoutSingleChildHorizontal(reorderedChildAt, flexLine, Math.round(f5), i6, Math.round(f5) + reorderedChildAt.getMeasuredWidth(), i6 + reorderedChildAt.getMeasuredHeight());
                            } else {
                                r0.mFlexboxHelper.layoutSingleChildHorizontal(reorderedChildAt, flexLine, Math.round(f6) - reorderedChildAt.getMeasuredWidth(), i6, Math.round(f6), i6 + reorderedChildAt.getMeasuredHeight());
                            }
                        } else if (z) {
                            i13 = paddingLeft;
                            i14 = i9;
                            marginLayoutParams2 = marginLayoutParams;
                            r0.mFlexboxHelper.layoutSingleChildHorizontal(reorderedChildAt, flexLine, Math.round(f5), paddingTop - reorderedChildAt.getMeasuredHeight(), Math.round(f5) + reorderedChildAt.getMeasuredWidth(), paddingTop);
                        } else {
                            i14 = i9;
                            i13 = paddingLeft;
                            marginLayoutParams2 = marginLayoutParams;
                            r0.mFlexboxHelper.layoutSingleChildHorizontal(reorderedChildAt, flexLine, Math.round(f6) - reorderedChildAt.getMeasuredWidth(), paddingTop - reorderedChildAt.getMeasuredHeight(), Math.round(f6), paddingTop);
                        }
                        f5 += (((float) reorderedChildAt.getMeasuredWidth()) + f2) + ((float) marginLayoutParams2.rightMargin);
                        f6 -= (((float) reorderedChildAt.getMeasuredWidth()) + f2) + ((float) marginLayoutParams2.leftMargin);
                        if (z) {
                            flexLine.updatePositionFromView(reorderedChildAt, i11, 0, i12, 0);
                        } else {
                            flexLine.updatePositionFromView(reorderedChildAt, i12, 0, i11, 0);
                        }
                        f = f5;
                        f3 = f6;
                        i9 = i14 + 1;
                        paddingLeft = i13;
                    }
                }
                i13 = paddingLeft;
                i14 = i9;
                i9 = i14 + 1;
                paddingLeft = i13;
            }
            i13 = paddingLeft;
            paddingLeft = flexLine.mCrossSize;
            i6 += paddingLeft;
            paddingTop -= paddingLeft;
            paddingBottom++;
            paddingLeft = i13;
        }
    }

    private void layoutVertical(boolean z, boolean z2, int i, int i2, int i3, int i4) {
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int paddingRight = getPaddingRight();
        int paddingLeft = getPaddingLeft();
        int i5 = i4 - i2;
        int i6 = (i3 - i) - paddingRight;
        paddingRight = this.mFlexLines.size();
        int i7 = i6;
        i6 = paddingLeft;
        for (paddingLeft = 0; paddingLeft < paddingRight; paddingLeft++) {
            int i8;
            float f;
            int i9;
            float f2;
            float f3;
            float max;
            int i10;
            int i11;
            View reorderedChildAt;
            MarginLayoutParams marginLayoutParams;
            float f4;
            float f5;
            int i12;
            float f6;
            int i13;
            int i14;
            MarginLayoutParams marginLayoutParams2;
            MarginLayoutParams marginLayoutParams3;
            FlexLine flexLine = (FlexLine) r0.mFlexLines.get(paddingLeft);
            if (hasDividerBeforeFlexLine(paddingLeft)) {
                i8 = r0.mDividerVerticalWidth;
                i6 += i8;
                i7 -= i8;
            }
            i8 = r0.mJustifyContent;
            if (i8 == 0) {
                f = (float) paddingTop;
                i9 = i5 - paddingBottom;
            } else if (i8 == 1) {
                i9 = flexLine.mMainSize;
                f = (float) ((i5 - i9) + paddingBottom);
                i9 -= paddingTop;
            } else if (i8 != 2) {
                if (i8 == 3) {
                    f = (float) paddingTop;
                    i9 = flexLine.getItemCountNotGone();
                    f2 = (float) (i5 - paddingBottom);
                    f3 = ((float) (i5 - flexLine.mMainSize)) / (i9 != 1 ? (float) (i9 - 1) : 1.0f);
                } else if (i8 == 4) {
                    i8 = flexLine.getItemCountNotGone();
                    f3 = i8 != 0 ? ((float) (i5 - flexLine.mMainSize)) / ((float) i8) : 0.0f;
                    f2 = f3 / 2.0f;
                    f = ((float) paddingTop) + f2;
                    f2 = ((float) (i5 - paddingBottom)) - f2;
                } else if (i8 == 5) {
                    i8 = flexLine.getItemCountNotGone();
                    f3 = i8 != 0 ? ((float) (i5 - flexLine.mMainSize)) / ((float) (i8 + 1)) : 0.0f;
                    f = ((float) paddingTop) + f3;
                    f2 = ((float) (i5 - paddingBottom)) - f3;
                } else {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Invalid justifyContent is set: ");
                    stringBuilder.append(r0.mJustifyContent);
                    throw new IllegalStateException(stringBuilder.toString());
                }
                max = Math.max(f3, 0.0f);
                f3 = f2;
                i10 = 0;
                while (i10 < flexLine.mItemCount) {
                    i11 = flexLine.mFirstIndex + i10;
                    reorderedChildAt = getReorderedChildAt(i11);
                    if (reorderedChildAt != null) {
                        if (reorderedChildAt.getVisibility() == 8) {
                            marginLayoutParams = (LayoutParams) reorderedChildAt.getLayoutParams();
                            f += (float) marginLayoutParams.topMargin;
                            f3 -= (float) marginLayoutParams.bottomMargin;
                            if (hasDividerBeforeChildAtAlongMainAxis(i11, i10)) {
                                i11 = r0.mDividerHorizontalHeight;
                                f4 = (float) i11;
                                f5 = f3 - f4;
                                i12 = i11;
                                f6 = f + f4;
                            } else {
                                f5 = f3;
                                f6 = f;
                                i12 = 0;
                            }
                            if (i10 != flexLine.mItemCount - 1) {
                                if ((r0.mShowDividerHorizontal & 4) > 0) {
                                    i13 = r0.mDividerHorizontalHeight;
                                    if (z) {
                                        i14 = i10;
                                        marginLayoutParams2 = marginLayoutParams;
                                        if (z2) {
                                            r0.mFlexboxHelper.layoutSingleChildVertical(reorderedChildAt, flexLine, false, i6, Math.round(f6), i6 + reorderedChildAt.getMeasuredWidth(), Math.round(f6) + reorderedChildAt.getMeasuredHeight());
                                        } else {
                                            r0.mFlexboxHelper.layoutSingleChildVertical(reorderedChildAt, flexLine, false, i6, Math.round(f5) - reorderedChildAt.getMeasuredHeight(), i6 + reorderedChildAt.getMeasuredWidth(), Math.round(f5));
                                        }
                                    } else if (z2) {
                                        i14 = i10;
                                        marginLayoutParams2 = marginLayoutParams;
                                        r0.mFlexboxHelper.layoutSingleChildVertical(reorderedChildAt, flexLine, true, i7 - reorderedChildAt.getMeasuredWidth(), Math.round(f6), i7, Math.round(f6) + reorderedChildAt.getMeasuredHeight());
                                    } else {
                                        i14 = i10;
                                        marginLayoutParams2 = marginLayoutParams;
                                        r0.mFlexboxHelper.layoutSingleChildVertical(reorderedChildAt, flexLine, true, i7 - reorderedChildAt.getMeasuredWidth(), Math.round(f5) - reorderedChildAt.getMeasuredHeight(), i7, Math.round(f5));
                                    }
                                    marginLayoutParams3 = marginLayoutParams2;
                                    f6 += (((float) reorderedChildAt.getMeasuredHeight()) + max) + ((float) marginLayoutParams3.bottomMargin);
                                    f5 -= (((float) reorderedChildAt.getMeasuredHeight()) + max) + ((float) marginLayoutParams3.topMargin);
                                    if (z2) {
                                        flexLine.updatePositionFromView(reorderedChildAt, 0, i12, 0, i13);
                                    } else {
                                        flexLine.updatePositionFromView(reorderedChildAt, 0, i13, 0, i12);
                                    }
                                    f = f6;
                                    f3 = f5;
                                    i10 = i14 + 1;
                                }
                            }
                            i13 = 0;
                            if (z) {
                                i14 = i10;
                                marginLayoutParams2 = marginLayoutParams;
                                if (z2) {
                                    r0.mFlexboxHelper.layoutSingleChildVertical(reorderedChildAt, flexLine, false, i6, Math.round(f6), i6 + reorderedChildAt.getMeasuredWidth(), Math.round(f6) + reorderedChildAt.getMeasuredHeight());
                                } else {
                                    r0.mFlexboxHelper.layoutSingleChildVertical(reorderedChildAt, flexLine, false, i6, Math.round(f5) - reorderedChildAt.getMeasuredHeight(), i6 + reorderedChildAt.getMeasuredWidth(), Math.round(f5));
                                }
                            } else if (z2) {
                                i14 = i10;
                                marginLayoutParams2 = marginLayoutParams;
                                r0.mFlexboxHelper.layoutSingleChildVertical(reorderedChildAt, flexLine, true, i7 - reorderedChildAt.getMeasuredWidth(), Math.round(f6), i7, Math.round(f6) + reorderedChildAt.getMeasuredHeight());
                            } else {
                                i14 = i10;
                                marginLayoutParams2 = marginLayoutParams;
                                r0.mFlexboxHelper.layoutSingleChildVertical(reorderedChildAt, flexLine, true, i7 - reorderedChildAt.getMeasuredWidth(), Math.round(f5) - reorderedChildAt.getMeasuredHeight(), i7, Math.round(f5));
                            }
                            marginLayoutParams3 = marginLayoutParams2;
                            f6 += (((float) reorderedChildAt.getMeasuredHeight()) + max) + ((float) marginLayoutParams3.bottomMargin);
                            f5 -= (((float) reorderedChildAt.getMeasuredHeight()) + max) + ((float) marginLayoutParams3.topMargin);
                            if (z2) {
                                flexLine.updatePositionFromView(reorderedChildAt, 0, i12, 0, i13);
                            } else {
                                flexLine.updatePositionFromView(reorderedChildAt, 0, i13, 0, i12);
                            }
                            f = f6;
                            f3 = f5;
                            i10 = i14 + 1;
                        }
                    }
                    i14 = i10;
                    i10 = i14 + 1;
                }
                i9 = flexLine.mCrossSize;
                i6 += i9;
                i7 -= i9;
            } else {
                max = (float) paddingTop;
                i8 = flexLine.mMainSize;
                f = (((float) (i5 - i8)) / 2.0f) + max;
                f2 = ((float) (i5 - paddingBottom)) - (((float) (i5 - i8)) / 2.0f);
                f3 = 0.0f;
                max = Math.max(f3, 0.0f);
                f3 = f2;
                i10 = 0;
                while (i10 < flexLine.mItemCount) {
                    i11 = flexLine.mFirstIndex + i10;
                    reorderedChildAt = getReorderedChildAt(i11);
                    if (reorderedChildAt != null) {
                        if (reorderedChildAt.getVisibility() == 8) {
                            marginLayoutParams = (LayoutParams) reorderedChildAt.getLayoutParams();
                            f += (float) marginLayoutParams.topMargin;
                            f3 -= (float) marginLayoutParams.bottomMargin;
                            if (hasDividerBeforeChildAtAlongMainAxis(i11, i10)) {
                                f5 = f3;
                                f6 = f;
                                i12 = 0;
                            } else {
                                i11 = r0.mDividerHorizontalHeight;
                                f4 = (float) i11;
                                f5 = f3 - f4;
                                i12 = i11;
                                f6 = f + f4;
                            }
                            if (i10 != flexLine.mItemCount - 1) {
                                if ((r0.mShowDividerHorizontal & 4) > 0) {
                                    i13 = r0.mDividerHorizontalHeight;
                                    if (z) {
                                        i14 = i10;
                                        marginLayoutParams2 = marginLayoutParams;
                                        if (z2) {
                                            r0.mFlexboxHelper.layoutSingleChildVertical(reorderedChildAt, flexLine, false, i6, Math.round(f5) - reorderedChildAt.getMeasuredHeight(), i6 + reorderedChildAt.getMeasuredWidth(), Math.round(f5));
                                        } else {
                                            r0.mFlexboxHelper.layoutSingleChildVertical(reorderedChildAt, flexLine, false, i6, Math.round(f6), i6 + reorderedChildAt.getMeasuredWidth(), Math.round(f6) + reorderedChildAt.getMeasuredHeight());
                                        }
                                    } else if (z2) {
                                        i14 = i10;
                                        marginLayoutParams2 = marginLayoutParams;
                                        r0.mFlexboxHelper.layoutSingleChildVertical(reorderedChildAt, flexLine, true, i7 - reorderedChildAt.getMeasuredWidth(), Math.round(f5) - reorderedChildAt.getMeasuredHeight(), i7, Math.round(f5));
                                    } else {
                                        i14 = i10;
                                        marginLayoutParams2 = marginLayoutParams;
                                        r0.mFlexboxHelper.layoutSingleChildVertical(reorderedChildAt, flexLine, true, i7 - reorderedChildAt.getMeasuredWidth(), Math.round(f6), i7, Math.round(f6) + reorderedChildAt.getMeasuredHeight());
                                    }
                                    marginLayoutParams3 = marginLayoutParams2;
                                    f6 += (((float) reorderedChildAt.getMeasuredHeight()) + max) + ((float) marginLayoutParams3.bottomMargin);
                                    f5 -= (((float) reorderedChildAt.getMeasuredHeight()) + max) + ((float) marginLayoutParams3.topMargin);
                                    if (z2) {
                                        flexLine.updatePositionFromView(reorderedChildAt, 0, i13, 0, i12);
                                    } else {
                                        flexLine.updatePositionFromView(reorderedChildAt, 0, i12, 0, i13);
                                    }
                                    f = f6;
                                    f3 = f5;
                                    i10 = i14 + 1;
                                }
                            }
                            i13 = 0;
                            if (z) {
                                i14 = i10;
                                marginLayoutParams2 = marginLayoutParams;
                                if (z2) {
                                    r0.mFlexboxHelper.layoutSingleChildVertical(reorderedChildAt, flexLine, false, i6, Math.round(f6), i6 + reorderedChildAt.getMeasuredWidth(), Math.round(f6) + reorderedChildAt.getMeasuredHeight());
                                } else {
                                    r0.mFlexboxHelper.layoutSingleChildVertical(reorderedChildAt, flexLine, false, i6, Math.round(f5) - reorderedChildAt.getMeasuredHeight(), i6 + reorderedChildAt.getMeasuredWidth(), Math.round(f5));
                                }
                            } else if (z2) {
                                i14 = i10;
                                marginLayoutParams2 = marginLayoutParams;
                                r0.mFlexboxHelper.layoutSingleChildVertical(reorderedChildAt, flexLine, true, i7 - reorderedChildAt.getMeasuredWidth(), Math.round(f6), i7, Math.round(f6) + reorderedChildAt.getMeasuredHeight());
                            } else {
                                i14 = i10;
                                marginLayoutParams2 = marginLayoutParams;
                                r0.mFlexboxHelper.layoutSingleChildVertical(reorderedChildAt, flexLine, true, i7 - reorderedChildAt.getMeasuredWidth(), Math.round(f5) - reorderedChildAt.getMeasuredHeight(), i7, Math.round(f5));
                            }
                            marginLayoutParams3 = marginLayoutParams2;
                            f6 += (((float) reorderedChildAt.getMeasuredHeight()) + max) + ((float) marginLayoutParams3.bottomMargin);
                            f5 -= (((float) reorderedChildAt.getMeasuredHeight()) + max) + ((float) marginLayoutParams3.topMargin);
                            if (z2) {
                                flexLine.updatePositionFromView(reorderedChildAt, 0, i12, 0, i13);
                            } else {
                                flexLine.updatePositionFromView(reorderedChildAt, 0, i13, 0, i12);
                            }
                            f = f6;
                            f3 = f5;
                            i10 = i14 + 1;
                        }
                    }
                    i14 = i10;
                    i10 = i14 + 1;
                }
                i9 = flexLine.mCrossSize;
                i6 += i9;
                i7 -= i9;
            }
            f2 = (float) i9;
            f3 = 0.0f;
            max = Math.max(f3, 0.0f);
            f3 = f2;
            i10 = 0;
            while (i10 < flexLine.mItemCount) {
                i11 = flexLine.mFirstIndex + i10;
                reorderedChildAt = getReorderedChildAt(i11);
                if (reorderedChildAt != null) {
                    if (reorderedChildAt.getVisibility() == 8) {
                        marginLayoutParams = (LayoutParams) reorderedChildAt.getLayoutParams();
                        f += (float) marginLayoutParams.topMargin;
                        f3 -= (float) marginLayoutParams.bottomMargin;
                        if (hasDividerBeforeChildAtAlongMainAxis(i11, i10)) {
                            i11 = r0.mDividerHorizontalHeight;
                            f4 = (float) i11;
                            f5 = f3 - f4;
                            i12 = i11;
                            f6 = f + f4;
                        } else {
                            f5 = f3;
                            f6 = f;
                            i12 = 0;
                        }
                        if (i10 != flexLine.mItemCount - 1) {
                            if ((r0.mShowDividerHorizontal & 4) > 0) {
                                i13 = r0.mDividerHorizontalHeight;
                                if (z) {
                                    i14 = i10;
                                    marginLayoutParams2 = marginLayoutParams;
                                    if (z2) {
                                        r0.mFlexboxHelper.layoutSingleChildVertical(reorderedChildAt, flexLine, false, i6, Math.round(f5) - reorderedChildAt.getMeasuredHeight(), i6 + reorderedChildAt.getMeasuredWidth(), Math.round(f5));
                                    } else {
                                        r0.mFlexboxHelper.layoutSingleChildVertical(reorderedChildAt, flexLine, false, i6, Math.round(f6), i6 + reorderedChildAt.getMeasuredWidth(), Math.round(f6) + reorderedChildAt.getMeasuredHeight());
                                    }
                                } else if (z2) {
                                    i14 = i10;
                                    marginLayoutParams2 = marginLayoutParams;
                                    r0.mFlexboxHelper.layoutSingleChildVertical(reorderedChildAt, flexLine, true, i7 - reorderedChildAt.getMeasuredWidth(), Math.round(f5) - reorderedChildAt.getMeasuredHeight(), i7, Math.round(f5));
                                } else {
                                    i14 = i10;
                                    marginLayoutParams2 = marginLayoutParams;
                                    r0.mFlexboxHelper.layoutSingleChildVertical(reorderedChildAt, flexLine, true, i7 - reorderedChildAt.getMeasuredWidth(), Math.round(f6), i7, Math.round(f6) + reorderedChildAt.getMeasuredHeight());
                                }
                                marginLayoutParams3 = marginLayoutParams2;
                                f6 += (((float) reorderedChildAt.getMeasuredHeight()) + max) + ((float) marginLayoutParams3.bottomMargin);
                                f5 -= (((float) reorderedChildAt.getMeasuredHeight()) + max) + ((float) marginLayoutParams3.topMargin);
                                if (z2) {
                                    flexLine.updatePositionFromView(reorderedChildAt, 0, i13, 0, i12);
                                } else {
                                    flexLine.updatePositionFromView(reorderedChildAt, 0, i12, 0, i13);
                                }
                                f = f6;
                                f3 = f5;
                                i10 = i14 + 1;
                            }
                        }
                        i13 = 0;
                        if (z) {
                            i14 = i10;
                            marginLayoutParams2 = marginLayoutParams;
                            if (z2) {
                                r0.mFlexboxHelper.layoutSingleChildVertical(reorderedChildAt, flexLine, false, i6, Math.round(f6), i6 + reorderedChildAt.getMeasuredWidth(), Math.round(f6) + reorderedChildAt.getMeasuredHeight());
                            } else {
                                r0.mFlexboxHelper.layoutSingleChildVertical(reorderedChildAt, flexLine, false, i6, Math.round(f5) - reorderedChildAt.getMeasuredHeight(), i6 + reorderedChildAt.getMeasuredWidth(), Math.round(f5));
                            }
                        } else if (z2) {
                            i14 = i10;
                            marginLayoutParams2 = marginLayoutParams;
                            r0.mFlexboxHelper.layoutSingleChildVertical(reorderedChildAt, flexLine, true, i7 - reorderedChildAt.getMeasuredWidth(), Math.round(f6), i7, Math.round(f6) + reorderedChildAt.getMeasuredHeight());
                        } else {
                            i14 = i10;
                            marginLayoutParams2 = marginLayoutParams;
                            r0.mFlexboxHelper.layoutSingleChildVertical(reorderedChildAt, flexLine, true, i7 - reorderedChildAt.getMeasuredWidth(), Math.round(f5) - reorderedChildAt.getMeasuredHeight(), i7, Math.round(f5));
                        }
                        marginLayoutParams3 = marginLayoutParams2;
                        f6 += (((float) reorderedChildAt.getMeasuredHeight()) + max) + ((float) marginLayoutParams3.bottomMargin);
                        f5 -= (((float) reorderedChildAt.getMeasuredHeight()) + max) + ((float) marginLayoutParams3.topMargin);
                        if (z2) {
                            flexLine.updatePositionFromView(reorderedChildAt, 0, i12, 0, i13);
                        } else {
                            flexLine.updatePositionFromView(reorderedChildAt, 0, i13, 0, i12);
                        }
                        f = f6;
                        f3 = f5;
                        i10 = i14 + 1;
                    }
                }
                i14 = i10;
                i10 = i14 + 1;
            }
            i9 = flexLine.mCrossSize;
            i6 += i9;
            i7 -= i9;
        }
    }

    protected void onDraw(Canvas canvas) {
        if (this.mDividerDrawableVertical != null || this.mDividerDrawableHorizontal != null) {
            if (this.mShowDividerHorizontal != 0 || this.mShowDividerVertical != 0) {
                int layoutDirection = ViewCompat.getLayoutDirection(this);
                int i = this.mFlexDirection;
                boolean z = false;
                boolean z2 = true;
                boolean z3;
                if (i == 0) {
                    z3 = layoutDirection == 1;
                    if (this.mFlexWrap == 2) {
                        z = true;
                    }
                    drawDividersHorizontal(canvas, z3, z);
                } else if (i == 1) {
                    z3 = layoutDirection != 1;
                    if (this.mFlexWrap == 2) {
                        z = true;
                    }
                    drawDividersHorizontal(canvas, z3, z);
                } else if (i == 2) {
                    if (layoutDirection != 1) {
                        z2 = false;
                    }
                    if (this.mFlexWrap == 2) {
                        z2 ^= 1;
                    }
                    drawDividersVertical(canvas, z2, false);
                } else if (i == 3) {
                    if (layoutDirection == 1) {
                        z = true;
                    }
                    if (this.mFlexWrap == 2) {
                        z ^= 1;
                    }
                    drawDividersVertical(canvas, z, true);
                }
            }
        }
    }

    private void drawDividersHorizontal(Canvas canvas, boolean z, boolean z2) {
        int paddingLeft = getPaddingLeft();
        int max = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.mFlexLines.size();
        for (int i = 0; i < size; i++) {
            int i2;
            FlexLine flexLine = (FlexLine) this.mFlexLines.get(i);
            for (i2 = 0; i2 < flexLine.mItemCount; i2++) {
                int i3 = flexLine.mFirstIndex + i2;
                View reorderedChildAt = getReorderedChildAt(i3);
                if (reorderedChildAt != null) {
                    if (reorderedChildAt.getVisibility() != 8) {
                        LayoutParams layoutParams = (LayoutParams) reorderedChildAt.getLayoutParams();
                        if (hasDividerBeforeChildAtAlongMainAxis(i3, i2)) {
                            if (z) {
                                i3 = reorderedChildAt.getRight() + layoutParams.rightMargin;
                            } else {
                                i3 = (reorderedChildAt.getLeft() - layoutParams.leftMargin) - this.mDividerVerticalWidth;
                            }
                            drawVerticalDivider(canvas, i3, flexLine.mTop, flexLine.mCrossSize);
                        }
                        if (i2 == flexLine.mItemCount - 1 && (this.mShowDividerVertical & 4) > 0) {
                            if (z) {
                                i3 = (reorderedChildAt.getLeft() - layoutParams.leftMargin) - this.mDividerVerticalWidth;
                            } else {
                                i3 = reorderedChildAt.getRight() + layoutParams.rightMargin;
                            }
                            drawVerticalDivider(canvas, i3, flexLine.mTop, flexLine.mCrossSize);
                        }
                    }
                }
            }
            if (hasDividerBeforeFlexLine(i)) {
                if (z2) {
                    i2 = flexLine.mBottom;
                } else {
                    i2 = flexLine.mTop - this.mDividerHorizontalHeight;
                }
                drawHorizontalDivider(canvas, paddingLeft, i2, max);
            }
            if (hasEndDividerAfterFlexLine(i) && (this.mShowDividerHorizontal & 4) > 0) {
                int i4;
                if (z2) {
                    i4 = flexLine.mTop - this.mDividerHorizontalHeight;
                } else {
                    i4 = flexLine.mBottom;
                }
                drawHorizontalDivider(canvas, paddingLeft, i4, max);
            }
        }
    }

    private void drawDividersVertical(Canvas canvas, boolean z, boolean z2) {
        int paddingTop = getPaddingTop();
        int max = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.mFlexLines.size();
        for (int i = 0; i < size; i++) {
            int i2;
            FlexLine flexLine = (FlexLine) this.mFlexLines.get(i);
            for (i2 = 0; i2 < flexLine.mItemCount; i2++) {
                int i3 = flexLine.mFirstIndex + i2;
                View reorderedChildAt = getReorderedChildAt(i3);
                if (reorderedChildAt != null) {
                    if (reorderedChildAt.getVisibility() != 8) {
                        LayoutParams layoutParams = (LayoutParams) reorderedChildAt.getLayoutParams();
                        if (hasDividerBeforeChildAtAlongMainAxis(i3, i2)) {
                            if (z2) {
                                i3 = reorderedChildAt.getBottom() + layoutParams.bottomMargin;
                            } else {
                                i3 = (reorderedChildAt.getTop() - layoutParams.topMargin) - this.mDividerHorizontalHeight;
                            }
                            drawHorizontalDivider(canvas, flexLine.mLeft, i3, flexLine.mCrossSize);
                        }
                        if (i2 == flexLine.mItemCount - 1 && (this.mShowDividerHorizontal & 4) > 0) {
                            if (z2) {
                                i3 = (reorderedChildAt.getTop() - layoutParams.topMargin) - this.mDividerHorizontalHeight;
                            } else {
                                i3 = reorderedChildAt.getBottom() + layoutParams.bottomMargin;
                            }
                            drawHorizontalDivider(canvas, flexLine.mLeft, i3, flexLine.mCrossSize);
                        }
                    }
                }
            }
            if (hasDividerBeforeFlexLine(i)) {
                if (z) {
                    i2 = flexLine.mRight;
                } else {
                    i2 = flexLine.mLeft - this.mDividerVerticalWidth;
                }
                drawVerticalDivider(canvas, i2, paddingTop, max);
            }
            if (hasEndDividerAfterFlexLine(i) && (this.mShowDividerVertical & 4) > 0) {
                int i4;
                if (z) {
                    i4 = flexLine.mLeft - this.mDividerVerticalWidth;
                } else {
                    i4 = flexLine.mRight;
                }
                drawVerticalDivider(canvas, i4, paddingTop, max);
            }
        }
    }

    private void drawVerticalDivider(Canvas canvas, int i, int i2, int i3) {
        Drawable drawable = this.mDividerDrawableVertical;
        if (drawable != null) {
            drawable.setBounds(i, i2, this.mDividerVerticalWidth + i, i3 + i2);
            this.mDividerDrawableVertical.draw(canvas);
        }
    }

    private void drawHorizontalDivider(Canvas canvas, int i, int i2, int i3) {
        Drawable drawable = this.mDividerDrawableHorizontal;
        if (drawable != null) {
            drawable.setBounds(i, i2, i3 + i, this.mDividerHorizontalHeight + i2);
            this.mDividerDrawableHorizontal.draw(canvas);
        }
    }

    protected boolean checkLayoutParams(android.view.ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    protected android.view.ViewGroup.LayoutParams generateLayoutParams(android.view.ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LayoutParams) {
            return new LayoutParams((LayoutParams) layoutParams);
        }
        if (layoutParams instanceof MarginLayoutParams) {
            return new LayoutParams((MarginLayoutParams) layoutParams);
        }
        return new LayoutParams(layoutParams);
    }

    public int getFlexDirection() {
        return this.mFlexDirection;
    }

    public void setFlexDirection(int i) {
        if (this.mFlexDirection != i) {
            this.mFlexDirection = i;
            requestLayout();
        }
    }

    public int getFlexWrap() {
        return this.mFlexWrap;
    }

    public void setFlexWrap(int i) {
        if (this.mFlexWrap != i) {
            this.mFlexWrap = i;
            requestLayout();
        }
    }

    public int getJustifyContent() {
        return this.mJustifyContent;
    }

    public void setJustifyContent(int i) {
        if (this.mJustifyContent != i) {
            this.mJustifyContent = i;
            requestLayout();
        }
    }

    public int getAlignItems() {
        return this.mAlignItems;
    }

    public void setAlignItems(int i) {
        if (this.mAlignItems != i) {
            this.mAlignItems = i;
            requestLayout();
        }
    }

    public int getAlignContent() {
        return this.mAlignContent;
    }

    public void setAlignContent(int i) {
        if (this.mAlignContent != i) {
            this.mAlignContent = i;
            requestLayout();
        }
    }

    public int getMaxLine() {
        return this.mMaxLine;
    }

    public void setMaxLine(int i) {
        if (this.mMaxLine != i) {
            this.mMaxLine = i;
            requestLayout();
        }
    }

    public List<FlexLine> getFlexLines() {
        List<FlexLine> arrayList = new ArrayList(this.mFlexLines.size());
        for (FlexLine flexLine : this.mFlexLines) {
            if (flexLine.getItemCountNotGone() != 0) {
                arrayList.add(flexLine);
            }
        }
        return arrayList;
    }

    public int getDecorationLengthMainAxis(View view, int i, int i2) {
        int i3 = 0;
        if (isMainAxisDirectionHorizontal() != null) {
            if (hasDividerBeforeChildAtAlongMainAxis(i, i2) != null) {
                i3 = 0 + this.mDividerVerticalWidth;
            }
            if ((this.mShowDividerVertical & 4) <= null) {
                return i3;
            }
            view = this.mDividerVerticalWidth;
        } else {
            if (hasDividerBeforeChildAtAlongMainAxis(i, i2) != null) {
                i3 = 0 + this.mDividerHorizontalHeight;
            }
            if ((this.mShowDividerHorizontal & 4) <= null) {
                return i3;
            }
            view = this.mDividerHorizontalHeight;
        }
        return i3 + view;
    }

    public void onNewFlexLineAdded(FlexLine flexLine) {
        int i;
        int i2;
        if (isMainAxisDirectionHorizontal()) {
            if ((this.mShowDividerVertical & 4) > 0) {
                i = flexLine.mMainSize;
                i2 = this.mDividerVerticalWidth;
                flexLine.mMainSize = i + i2;
                flexLine.mDividerLengthInMainSize += i2;
            }
        } else if ((this.mShowDividerHorizontal & 4) > 0) {
            i = flexLine.mMainSize;
            i2 = this.mDividerHorizontalHeight;
            flexLine.mMainSize = i + i2;
            flexLine.mDividerLengthInMainSize += i2;
        }
    }

    public int getChildWidthMeasureSpec(int i, int i2, int i3) {
        return ViewGroup.getChildMeasureSpec(i, i2, i3);
    }

    public int getChildHeightMeasureSpec(int i, int i2, int i3) {
        return ViewGroup.getChildMeasureSpec(i, i2, i3);
    }

    public void onNewFlexItemAdded(View view, int i, int i2, FlexLine flexLine) {
        if (hasDividerBeforeChildAtAlongMainAxis(i, i2) == null) {
            return;
        }
        if (isMainAxisDirectionHorizontal() != null) {
            view = flexLine.mMainSize;
            i = this.mDividerVerticalWidth;
            flexLine.mMainSize = view + i;
            flexLine.mDividerLengthInMainSize += i;
            return;
        }
        view = flexLine.mMainSize;
        i = this.mDividerHorizontalHeight;
        flexLine.mMainSize = view + i;
        flexLine.mDividerLengthInMainSize += i;
    }

    public void setFlexLines(List<FlexLine> list) {
        this.mFlexLines = list;
    }

    public List<FlexLine> getFlexLinesInternal() {
        return this.mFlexLines;
    }

    @Nullable
    public Drawable getDividerDrawableHorizontal() {
        return this.mDividerDrawableHorizontal;
    }

    @Nullable
    public Drawable getDividerDrawableVertical() {
        return this.mDividerDrawableVertical;
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setDividerDrawableHorizontal(@Nullable Drawable drawable) {
        if (drawable != this.mDividerDrawableHorizontal) {
            this.mDividerDrawableHorizontal = drawable;
            if (drawable != null) {
                this.mDividerHorizontalHeight = drawable.getIntrinsicHeight();
            } else {
                this.mDividerHorizontalHeight = null;
            }
            setWillNotDrawFlag();
            requestLayout();
        }
    }

    public void setDividerDrawableVertical(@Nullable Drawable drawable) {
        if (drawable != this.mDividerDrawableVertical) {
            this.mDividerDrawableVertical = drawable;
            if (drawable != null) {
                this.mDividerVerticalWidth = drawable.getIntrinsicWidth();
            } else {
                this.mDividerVerticalWidth = null;
            }
            setWillNotDrawFlag();
            requestLayout();
        }
    }

    public int getShowDividerVertical() {
        return this.mShowDividerVertical;
    }

    public int getShowDividerHorizontal() {
        return this.mShowDividerHorizontal;
    }

    public void setShowDivider(int i) {
        setShowDividerVertical(i);
        setShowDividerHorizontal(i);
    }

    public void setShowDividerVertical(int i) {
        if (i != this.mShowDividerVertical) {
            this.mShowDividerVertical = i;
            requestLayout();
        }
    }

    public void setShowDividerHorizontal(int i) {
        if (i != this.mShowDividerHorizontal) {
            this.mShowDividerHorizontal = i;
            requestLayout();
        }
    }

    private void setWillNotDrawFlag() {
        if (this.mDividerDrawableHorizontal == null && this.mDividerDrawableVertical == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
    }

    private boolean hasDividerBeforeChildAtAlongMainAxis(int i, int i2) {
        i = allViewsAreGoneBefore(i, i2);
        i2 = 0;
        if (i != 0) {
            if (isMainAxisDirectionHorizontal() != 0) {
                if ((this.mShowDividerVertical & 1) != 0) {
                    i2 = 1;
                }
                return i2;
            }
            if ((this.mShowDividerHorizontal & 1) != 0) {
                i2 = 1;
            }
            return i2;
        } else if (isMainAxisDirectionHorizontal() != 0) {
            if ((this.mShowDividerVertical & 2) != 0) {
                i2 = 1;
            }
            return i2;
        } else {
            if ((this.mShowDividerHorizontal & 2) != 0) {
                i2 = 1;
            }
            return i2;
        }
    }

    private boolean allViewsAreGoneBefore(int i, int i2) {
        for (int i3 = 1; i3 <= i2; i3++) {
            View reorderedChildAt = getReorderedChildAt(i - i3);
            if (reorderedChildAt != null && reorderedChildAt.getVisibility() != 8) {
                return false;
            }
        }
        return true;
    }

    private boolean hasDividerBeforeFlexLine(int i) {
        boolean z = false;
        if (i >= 0) {
            if (i < this.mFlexLines.size()) {
                if (allFlexLinesAreDummyBefore(i) != 0) {
                    if (isMainAxisDirectionHorizontal() != 0) {
                        if ((this.mShowDividerHorizontal & 1) != 0) {
                            z = true;
                        }
                        return z;
                    }
                    if ((this.mShowDividerVertical & 1) != 0) {
                        z = true;
                    }
                    return z;
                } else if (isMainAxisDirectionHorizontal() != 0) {
                    if ((this.mShowDividerHorizontal & 2) != 0) {
                        z = true;
                    }
                    return z;
                } else if ((this.mShowDividerVertical & 2) != 0) {
                    z = true;
                }
            }
        }
        return z;
    }

    private boolean allFlexLinesAreDummyBefore(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (((FlexLine) this.mFlexLines.get(i2)).getItemCountNotGone() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean hasEndDividerAfterFlexLine(int i) {
        boolean z = false;
        if (i >= 0) {
            if (i < this.mFlexLines.size()) {
                for (i++; i < this.mFlexLines.size(); i++) {
                    if (((FlexLine) this.mFlexLines.get(i)).getItemCountNotGone() > 0) {
                        return false;
                    }
                }
                if (isMainAxisDirectionHorizontal() != 0) {
                    if ((this.mShowDividerHorizontal & 4) != 0) {
                        z = true;
                    }
                    return z;
                } else if ((this.mShowDividerVertical & 4) != 0) {
                    z = true;
                }
            }
        }
        return z;
    }
}
