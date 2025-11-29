package com.slzhibo.library.ui.view.widget.flexbox;

import android.util.SparseIntArray;
import android.view.View;
import android.view.View.MeasureSpec;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.MarginLayoutParamsCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

class FlexboxHelper {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int INITIAL_CAPACITY = 10;
    private static final long MEASURE_SPEC_WIDTH_MASK = 4294967295L;
    private boolean[] mChildrenFrozen;
    private final FlexContainer mFlexContainer;
    @Nullable
    int[] mIndexToFlexLine;
    @Nullable
    long[] mMeasureSpecCache;
    @Nullable
    private long[] mMeasuredSizeCache;

    static class FlexLinesResult {
        int mChildState;
        List<FlexLine> mFlexLines;

        FlexLinesResult() {
        }

        void reset() {
            this.mFlexLines = null;
            this.mChildState = 0;
        }
    }

    private static class Order implements Comparable<Order> {
        int index;
        int order;

        private Order() {
        }

        public int compareTo(@NonNull Order order) {
            int i = this.order;
            int i2 = order.order;
            if (i != i2) {
                return i - i2;
            }
            return this.index - order.index;
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Order{order=");
            stringBuilder.append(this.order);
            stringBuilder.append(", index=");
            stringBuilder.append(this.index);
            stringBuilder.append('}');
            return stringBuilder.toString();
        }
    }

    int extractHigherInt(long j) {
        return (int) (j >> 32);
    }

    int extractLowerInt(long j) {
        return (int) j;
    }

    @VisibleForTesting
    long makeCombinedLong(int i, int i2) {
        return (((long) i) & 4294967295L) | (((long) i2) << 32);
    }

    FlexboxHelper(FlexContainer flexContainer) {
        this.mFlexContainer = flexContainer;
    }

    int[] createReorderedIndices(View view, int i, LayoutParams layoutParams, SparseIntArray sparseIntArray) {
        int flexItemCount = this.mFlexContainer.getFlexItemCount();
        List createOrders = createOrders(flexItemCount);
        Order order = new Order();
        if (view == null || (layoutParams instanceof FlexItem) == null) {
            order.order = 1;
        } else {
            order.order = ((FlexItem) layoutParams).getOrder();
        }
        if (i != -1) {
            if (i != flexItemCount) {
                if (i < this.mFlexContainer.getFlexItemCount()) {
                    order.index = i;
                    while (i < flexItemCount) {
                        Order order2 = (Order) createOrders.get(i);
                        order2.index += 1;
                        i++;
                    }
                } else {
                    order.index = flexItemCount;
                }
                createOrders.add(order);
                return sortOrdersIntoReorderedIndices(flexItemCount + 1, createOrders, sparseIntArray);
            }
        }
        order.index = flexItemCount;
        createOrders.add(order);
        return sortOrdersIntoReorderedIndices(flexItemCount + 1, createOrders, sparseIntArray);
    }

    int[] createReorderedIndices(SparseIntArray sparseIntArray) {
        int flexItemCount = this.mFlexContainer.getFlexItemCount();
        return sortOrdersIntoReorderedIndices(flexItemCount, createOrders(flexItemCount), sparseIntArray);
    }

    @NonNull
    private List<Order> createOrders(int i) {
        List<Order> arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            FlexItem flexItem = (FlexItem) this.mFlexContainer.getFlexItemAt(i2).getLayoutParams();
            Order order = new Order();
            order.order = flexItem.getOrder();
            order.index = i2;
            arrayList.add(order);
        }
        return arrayList;
    }

    boolean isOrderChangedFromLastMeasurement(SparseIntArray sparseIntArray) {
        int flexItemCount = this.mFlexContainer.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            return true;
        }
        for (int i = 0; i < flexItemCount; i++) {
            View flexItemAt = this.mFlexContainer.getFlexItemAt(i);
            if (flexItemAt != null) {
                if (((FlexItem) flexItemAt.getLayoutParams()).getOrder() != sparseIntArray.get(i)) {
                    return true;
                }
            }
        }
        return false;
    }

    private int[] sortOrdersIntoReorderedIndices(int i, List<Order> list, SparseIntArray sparseIntArray) {
        Collections.sort(list);
        sparseIntArray.clear();
        i = new int[i];
        int i2 = 0;
        for (Order order : list) {
            int i3 = order.index;
            i[i2] = i3;
            sparseIntArray.append(i3, order.order);
            i2++;
        }
        return i;
    }

    void calculateHorizontalFlexLines(FlexLinesResult flexLinesResult, int i, int i2) {
        calculateFlexLines(flexLinesResult, i, i2, Integer.MAX_VALUE, 0, -1, null);
    }

    void calculateHorizontalFlexLines(FlexLinesResult flexLinesResult, int i, int i2, int i3, int i4, @Nullable List<FlexLine> list) {
        calculateFlexLines(flexLinesResult, i, i2, i3, i4, -1, list);
    }

    void calculateHorizontalFlexLinesToIndex(FlexLinesResult flexLinesResult, int i, int i2, int i3, int i4, List<FlexLine> list) {
        calculateFlexLines(flexLinesResult, i, i2, i3, 0, i4, list);
    }

    void calculateVerticalFlexLines(FlexLinesResult flexLinesResult, int i, int i2) {
        calculateFlexLines(flexLinesResult, i2, i, Integer.MAX_VALUE, 0, -1, null);
    }

    void calculateVerticalFlexLines(FlexLinesResult flexLinesResult, int i, int i2, int i3, int i4, @Nullable List<FlexLine> list) {
        calculateFlexLines(flexLinesResult, i2, i, i3, i4, -1, list);
    }

    void calculateVerticalFlexLinesToIndex(FlexLinesResult flexLinesResult, int i, int i2, int i3, int i4, List<FlexLine> list) {
        calculateFlexLines(flexLinesResult, i2, i, i3, 0, i4, list);
    }

    void calculateFlexLines(FlexLinesResult flexLinesResult, int i, int i2, int i3, int i4, int i5, @Nullable List<FlexLine> list) {
        int childHeightMeasureSpec;
        FlexLinesResult flexLinesResult2;
        FlexLinesResult flexLinesResult3 = flexLinesResult;
        int i6 = i;
        int i7 = i2;
        int i8 = i5;
        boolean isMainAxisDirectionHorizontal = this.mFlexContainer.isMainAxisDirectionHorizontal();
        int mode = MeasureSpec.getMode(i);
        int size = MeasureSpec.getSize(i);
        List arrayList = list == null ? new ArrayList() : list;
        flexLinesResult3.mFlexLines = arrayList;
        Object obj = i8 == -1 ? 1 : null;
        int paddingStartMain = getPaddingStartMain(isMainAxisDirectionHorizontal);
        int paddingEndMain = getPaddingEndMain(isMainAxisDirectionHorizontal);
        int paddingStartCross = getPaddingStartCross(isMainAxisDirectionHorizontal);
        int paddingEndCross = getPaddingEndCross(isMainAxisDirectionHorizontal);
        FlexLine flexLine = new FlexLine();
        int i9 = i4;
        flexLine.mFirstIndex = i9;
        paddingEndMain += paddingStartMain;
        flexLine.mMainSize = paddingEndMain;
        paddingStartMain = r10.mFlexContainer.getFlexItemCount();
        Object obj2 = obj;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = Integer.MIN_VALUE;
        while (i9 < paddingStartMain) {
            int i14;
            int i15;
            List list2;
            int i16;
            int i17;
            View reorderedFlexItemAt = r10.mFlexContainer.getReorderedFlexItemAt(i9);
            if (reorderedFlexItemAt == null) {
                if (isLastFlexItem(i9, paddingStartMain, flexLine)) {
                    addFlexLine(arrayList, flexLine, i9, i10);
                }
            } else if (reorderedFlexItemAt.getVisibility() == 8) {
                flexLine.mGoneItemCount++;
                flexLine.mItemCount++;
                if (isLastFlexItem(i9, paddingStartMain, flexLine)) {
                    addFlexLine(arrayList, flexLine, i9, i10);
                }
            } else {
                View view;
                FlexItem flexItem = (FlexItem) reorderedFlexItemAt.getLayoutParams();
                int i18 = paddingStartMain;
                if (flexItem.getAlignSelf() == 4) {
                    flexLine.mIndicesAlignSelfStretch.add(Integer.valueOf(i9));
                }
                paddingStartMain = getFlexItemSizeMain(flexItem, isMainAxisDirectionHorizontal);
                if (flexItem.getFlexBasisPercent() != -1.0f && mode == 1073741824) {
                    paddingStartMain = Math.round(((float) size) * flexItem.getFlexBasisPercent());
                }
                if (isMainAxisDirectionHorizontal) {
                    paddingStartMain = r10.mFlexContainer.getChildWidthMeasureSpec(i6, (paddingEndMain + getFlexItemMarginStartMain(flexItem, true)) + getFlexItemMarginEndMain(flexItem, true), paddingStartMain);
                    i14 = size;
                    i15 = mode;
                    childHeightMeasureSpec = r10.mFlexContainer.getChildHeightMeasureSpec(i7, (((paddingStartCross + paddingEndCross) + getFlexItemMarginStartCross(flexItem, true)) + getFlexItemMarginEndCross(flexItem, true)) + i10, getFlexItemSizeCross(flexItem, true));
                    reorderedFlexItemAt.measure(paddingStartMain, childHeightMeasureSpec);
                    updateMeasureCache(i9, paddingStartMain, childHeightMeasureSpec, reorderedFlexItemAt);
                    mode = paddingStartMain;
                } else {
                    i14 = size;
                    i15 = mode;
                    childHeightMeasureSpec = r10.mFlexContainer.getChildWidthMeasureSpec(i7, (((paddingStartCross + paddingEndCross) + getFlexItemMarginStartCross(flexItem, false)) + getFlexItemMarginEndCross(flexItem, false)) + i10, getFlexItemSizeCross(flexItem, false));
                    paddingStartMain = r10.mFlexContainer.getChildHeightMeasureSpec(i6, (getFlexItemMarginStartMain(flexItem, false) + paddingEndMain) + getFlexItemMarginEndMain(flexItem, false), paddingStartMain);
                    reorderedFlexItemAt.measure(childHeightMeasureSpec, paddingStartMain);
                    updateMeasureCache(i9, childHeightMeasureSpec, paddingStartMain, reorderedFlexItemAt);
                    mode = paddingStartMain;
                }
                r10.mFlexContainer.updateViewCache(i9, reorderedFlexItemAt);
                checkSizeConstraints(reorderedFlexItemAt, i9);
                i11 = View.combineMeasuredStates(i11, reorderedFlexItemAt.getMeasuredState());
                i6 = i10;
                i8 = i18;
                FlexLine flexLine2 = flexLine;
                int i19 = paddingEndMain;
                size = i9;
                View view2 = reorderedFlexItemAt;
                list2 = arrayList;
                i7 = size;
                int i20 = mode;
                if (isWrapRequired(reorderedFlexItemAt, i15, i14, flexLine.mMainSize, getFlexItemMarginEndMain(flexItem, isMainAxisDirectionHorizontal) + (getViewMeasuredSizeMain(reorderedFlexItemAt, isMainAxisDirectionHorizontal) + getFlexItemMarginStartMain(flexItem, isMainAxisDirectionHorizontal)), flexItem, size, i12, arrayList.size())) {
                    if (flexLine2.getItemCountNotGone() > 0) {
                        if (i7 > 0) {
                            i16 = i7 - 1;
                            flexLine = flexLine2;
                        } else {
                            flexLine = flexLine2;
                            i16 = 0;
                        }
                        addFlexLine(list2, flexLine, i16, i6);
                        i10 = flexLine.mCrossSize + i6;
                    } else {
                        i10 = i6;
                    }
                    FlexContainer flexContainer;
                    if (!isMainAxisDirectionHorizontal) {
                        i16 = i2;
                        view = view2;
                        i9 = i7;
                        int i21 = i20;
                        if (flexItem.getWidth() == -1) {
                            flexContainer = r10.mFlexContainer;
                            view.measure(flexContainer.getChildWidthMeasureSpec(i16, (((flexContainer.getPaddingLeft() + r10.mFlexContainer.getPaddingRight()) + flexItem.getMarginLeft()) + flexItem.getMarginRight()) + i10, flexItem.getWidth()), i21);
                            checkSizeConstraints(view, i9);
                        }
                    } else if (flexItem.getHeight() == -1) {
                        flexContainer = r10.mFlexContainer;
                        i16 = i2;
                        i9 = i7;
                        view = view2;
                        view.measure(i20, flexContainer.getChildHeightMeasureSpec(i16, (((flexContainer.getPaddingTop() + r10.mFlexContainer.getPaddingBottom()) + flexItem.getMarginTop()) + flexItem.getMarginBottom()) + i10, flexItem.getHeight()));
                        checkSizeConstraints(view, i9);
                    } else {
                        i16 = i2;
                        view = view2;
                        i9 = i7;
                    }
                    flexLine = new FlexLine();
                    flexLine.mItemCount = 1;
                    i17 = i19;
                    flexLine.mMainSize = i17;
                    flexLine.mFirstIndex = i9;
                    i6 = i10;
                    i10 = 0;
                    paddingStartMain = Integer.MIN_VALUE;
                } else {
                    i16 = i2;
                    view = view2;
                    i9 = i7;
                    flexLine = flexLine2;
                    i17 = i19;
                    flexLine.mItemCount++;
                    i10 = i12 + 1;
                    paddingStartMain = i13;
                }
                int[] iArr = r10.mIndexToFlexLine;
                if (iArr != null) {
                    iArr[i9] = list2.size();
                }
                flexLine.mMainSize += (getViewMeasuredSizeMain(view, isMainAxisDirectionHorizontal) + getFlexItemMarginStartMain(flexItem, isMainAxisDirectionHorizontal)) + getFlexItemMarginEndMain(flexItem, isMainAxisDirectionHorizontal);
                flexLine.mTotalFlexGrow += flexItem.getFlexGrow();
                flexLine.mTotalFlexShrink += flexItem.getFlexShrink();
                r10.mFlexContainer.onNewFlexItemAdded(view, i9, i10, flexLine);
                paddingStartMain = Math.max(paddingStartMain, ((getViewMeasuredSizeCross(view, isMainAxisDirectionHorizontal) + getFlexItemMarginStartCross(flexItem, isMainAxisDirectionHorizontal)) + getFlexItemMarginEndCross(flexItem, isMainAxisDirectionHorizontal)) + r10.mFlexContainer.getDecorationLengthCrossAxis(view));
                flexLine.mCrossSize = Math.max(flexLine.mCrossSize, paddingStartMain);
                if (isMainAxisDirectionHorizontal) {
                    if (r10.mFlexContainer.getFlexWrap() != 2) {
                        flexLine.mMaxBaseline = Math.max(flexLine.mMaxBaseline, view.getBaseline() + flexItem.getMarginTop());
                    } else {
                        flexLine.mMaxBaseline = Math.max(flexLine.mMaxBaseline, (view.getMeasuredHeight() - view.getBaseline()) + flexItem.getMarginBottom());
                    }
                }
                paddingEndMain = i18;
                if (isLastFlexItem(i9, paddingEndMain, flexLine)) {
                    addFlexLine(list2, flexLine, i9, i6);
                    i6 += flexLine.mCrossSize;
                }
                size = i5;
                if (size != -1 && list2.size() > 0) {
                    if (((FlexLine) list2.get(list2.size() - 1)).mLastIndex >= size && i9 >= size && r22 == null) {
                        childHeightMeasureSpec = -flexLine.getCrossSize();
                        obj2 = 1;
                        if (childHeightMeasureSpec <= i3 && r22 != null) {
                            flexLinesResult2 = flexLinesResult;
                            childHeightMeasureSpec = i11;
                            break;
                        }
                        i12 = i10;
                        i13 = paddingStartMain;
                        i10 = childHeightMeasureSpec;
                        i9++;
                        flexLinesResult3 = flexLinesResult;
                        i6 = i;
                        paddingStartMain = paddingEndMain;
                        i7 = i16;
                        paddingEndMain = i17;
                        arrayList = list2;
                        mode = i15;
                        i8 = size;
                        size = i14;
                    }
                }
                childHeightMeasureSpec = i6;
                if (childHeightMeasureSpec <= i3) {
                }
                i12 = i10;
                i13 = paddingStartMain;
                i10 = childHeightMeasureSpec;
                i9++;
                flexLinesResult3 = flexLinesResult;
                i6 = i;
                paddingStartMain = paddingEndMain;
                i7 = i16;
                paddingEndMain = i17;
                arrayList = list2;
                mode = i15;
                i8 = size;
                size = i14;
            }
            i6 = i3;
            i14 = size;
            i15 = mode;
            i16 = i7;
            size = i8;
            list2 = arrayList;
            i17 = paddingEndMain;
            paddingEndMain = paddingStartMain;
            i9++;
            flexLinesResult3 = flexLinesResult;
            i6 = i;
            paddingStartMain = paddingEndMain;
            i7 = i16;
            paddingEndMain = i17;
            arrayList = list2;
            mode = i15;
            i8 = size;
            size = i14;
        }
        childHeightMeasureSpec = i11;
        flexLinesResult2 = flexLinesResult;
        flexLinesResult2.mChildState = childHeightMeasureSpec;
    }

    private int getPaddingStartMain(boolean z) {
        if (z) {
            return this.mFlexContainer.getPaddingStart();
        }
        return this.mFlexContainer.getPaddingTop();
    }

    private int getPaddingEndMain(boolean z) {
        if (z) {
            return this.mFlexContainer.getPaddingEnd();
        }
        return this.mFlexContainer.getPaddingBottom();
    }

    private int getPaddingStartCross(boolean z) {
        if (z) {
            return this.mFlexContainer.getPaddingTop();
        }
        return this.mFlexContainer.getPaddingStart();
    }

    private int getPaddingEndCross(boolean z) {
        if (z) {
            return this.mFlexContainer.getPaddingBottom();
        }
        return this.mFlexContainer.getPaddingEnd();
    }

    private int getViewMeasuredSizeMain(View view, boolean z) {
        if (z) {
            return view.getMeasuredWidth();
        }
        return view.getMeasuredHeight();
    }

    private int getViewMeasuredSizeCross(View view, boolean z) {
        if (z) {
            return view.getMeasuredHeight();
        }
        return view.getMeasuredWidth();
    }

    private int getFlexItemSizeMain(FlexItem flexItem, boolean z) {
        if (z) {
            return flexItem.getWidth();
        }
        return flexItem.getHeight();
    }

    private int getFlexItemSizeCross(FlexItem flexItem, boolean z) {
        if (z) {
            return flexItem.getHeight();
        }
        return flexItem.getWidth();
    }

    private int getFlexItemMarginStartMain(FlexItem flexItem, boolean z) {
        if (z) {
            return flexItem.getMarginLeft();
        }
        return flexItem.getMarginTop();
    }

    private int getFlexItemMarginEndMain(FlexItem flexItem, boolean z) {
        if (z) {
            return flexItem.getMarginRight();
        }
        return flexItem.getMarginBottom();
    }

    private int getFlexItemMarginStartCross(FlexItem flexItem, boolean z) {
        if (z) {
            return flexItem.getMarginTop();
        }
        return flexItem.getMarginLeft();
    }

    private int getFlexItemMarginEndCross(FlexItem flexItem, boolean z) {
        if (z) {
            return flexItem.getMarginBottom();
        }
        return flexItem.getMarginRight();
    }

    private boolean isWrapRequired(View view, int i, int i2, int i3, int i4, FlexItem flexItem, int i5, int i6, int i7) {
        if (this.mFlexContainer.getFlexWrap() == 0) {
            return false;
        }
        boolean z = true;
        if (flexItem.isWrapBefore() != null) {
            return true;
        }
        if (i == 0) {
            return false;
        }
        i = this.mFlexContainer.getMaxLine();
        if (i != -1 && i <= i7 + 1) {
            return false;
        }
        view = this.mFlexContainer.getDecorationLengthMainAxis(view, i5, i6);
        if (view > null) {
            i4 += view;
        }
        if (i2 >= i3 + i4) {
            z = false;
        }
        return z;
    }

    private boolean isLastFlexItem(int i, int i2, FlexLine flexLine) {
        return i == i2 - 1 && flexLine.getItemCountNotGone() != 0;
    }

    private void addFlexLine(List<FlexLine> list, FlexLine flexLine, int i, int i2) {
        flexLine.mSumCrossSizeBefore = i2;
        this.mFlexContainer.onNewFlexLineAdded(flexLine);
        flexLine.mLastIndex = i;
        list.add(flexLine);
    }

    private void checkSizeConstraints(View view, int i) {
        Object obj;
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        Object obj2 = 1;
        if (measuredWidth < flexItem.getMinWidth()) {
            measuredWidth = flexItem.getMinWidth();
        } else if (measuredWidth > flexItem.getMaxWidth()) {
            measuredWidth = flexItem.getMaxWidth();
        } else {
            obj = null;
            if (measuredHeight < flexItem.getMinHeight()) {
                measuredHeight = flexItem.getMinHeight();
            } else if (measuredHeight <= flexItem.getMaxHeight()) {
                measuredHeight = flexItem.getMaxHeight();
            } else {
                obj2 = obj;
            }
            if (obj2 != null) {
                measuredWidth = MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
                int makeMeasureSpec = MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
                view.measure(measuredWidth, makeMeasureSpec);
                updateMeasureCache(i, measuredWidth, makeMeasureSpec, view);
                this.mFlexContainer.updateViewCache(i, view);
            }
        }
        obj = 1;
        if (measuredHeight < flexItem.getMinHeight()) {
            measuredHeight = flexItem.getMinHeight();
        } else if (measuredHeight <= flexItem.getMaxHeight()) {
            obj2 = obj;
        } else {
            measuredHeight = flexItem.getMaxHeight();
        }
        if (obj2 != null) {
            measuredWidth = MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
            int makeMeasureSpec2 = MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
            view.measure(measuredWidth, makeMeasureSpec2);
            updateMeasureCache(i, measuredWidth, makeMeasureSpec2, view);
            this.mFlexContainer.updateViewCache(i, view);
        }
    }

    void determineMainSize(int i, int i2) {
        determineMainSize(i, i2, 0);
    }

    void determineMainSize(int i, int i2, int i3) {
        ensureChildrenFrozen(this.mFlexContainer.getFlexItemCount());
        if (i3 < this.mFlexContainer.getFlexItemCount()) {
            int paddingRight;
            int flexDirection = this.mFlexContainer.getFlexDirection();
            int flexDirection2 = this.mFlexContainer.getFlexDirection();
            if (flexDirection2 == 0 || flexDirection2 == 1) {
                flexDirection = MeasureSpec.getMode(i);
                flexDirection2 = MeasureSpec.getSize(i);
                if (flexDirection != 1073741824) {
                    flexDirection2 = this.mFlexContainer.getLargestMainSize();
                }
                flexDirection = this.mFlexContainer.getPaddingLeft();
                paddingRight = this.mFlexContainer.getPaddingRight();
            } else {
                if (flexDirection2 != 2) {
                    if (flexDirection2 != 3) {
                        i2 = new StringBuilder();
                        i2.append("Invalid flex direction: ");
                        i2.append(flexDirection);
                        throw new IllegalArgumentException(i2.toString());
                    }
                }
                flexDirection = MeasureSpec.getMode(i2);
                flexDirection2 = MeasureSpec.getSize(i2);
                if (flexDirection != 1073741824) {
                    flexDirection2 = this.mFlexContainer.getLargestMainSize();
                }
                flexDirection = this.mFlexContainer.getPaddingTop();
                paddingRight = this.mFlexContainer.getPaddingBottom();
            }
            flexDirection += paddingRight;
            paddingRight = 0;
            int[] iArr = this.mIndexToFlexLine;
            if (iArr != null) {
                paddingRight = iArr[i3];
            }
            i3 = this.mFlexContainer.getFlexLinesInternal();
            int size = i3.size();
            for (int i4 = paddingRight; i4 < size; i4++) {
                FlexLine flexLine = (FlexLine) i3.get(i4);
                if (flexLine.mMainSize < flexDirection2) {
                    expandFlexItems(i, i2, flexLine, flexDirection2, flexDirection, false);
                } else {
                    shrinkFlexItems(i, i2, flexLine, flexDirection2, flexDirection, false);
                }
            }
        }
    }

    private void ensureChildrenFrozen(int i) {
        boolean[] zArr = this.mChildrenFrozen;
        if (zArr == null) {
            if (i < 10) {
                i = 10;
            }
            this.mChildrenFrozen = new boolean[i];
        } else if (zArr.length < i) {
            int length = zArr.length * 2;
            if (length >= i) {
                i = length;
            }
            this.mChildrenFrozen = new boolean[i];
        } else {
            Arrays.fill(zArr, 0);
        }
    }

    private void expandFlexItems(int i, int i2, FlexLine flexLine, int i3, int i4, boolean z) {
        FlexboxHelper flexboxHelper = this;
        FlexLine flexLine2 = flexLine;
        int i5 = i3;
        float f = flexLine2.mTotalFlexGrow;
        float f2 = 0.0f;
        if (f > 0.0f) {
            int i6 = flexLine2.mMainSize;
            if (i5 >= i6) {
                int flexDirection;
                int i7;
                float f3 = ((float) (i5 - i6)) / f;
                flexLine2.mMainSize = i4 + flexLine2.mDividerLengthInMainSize;
                if (!z) {
                    flexLine2.mCrossSize = Integer.MIN_VALUE;
                }
                int i8 = 0;
                Object obj = null;
                float f4 = 0.0f;
                int i9 = 0;
                while (i8 < flexLine2.mItemCount) {
                    int i10 = flexLine2.mFirstIndex + i8;
                    View reorderedFlexItemAt = flexboxHelper.mFlexContainer.getReorderedFlexItemAt(i10);
                    if (reorderedFlexItemAt != null) {
                        if (reorderedFlexItemAt.getVisibility() != 8) {
                            int measuredWidth;
                            int i11;
                            int childWidthMeasureSpecInternal;
                            FlexItem flexItem = (FlexItem) reorderedFlexItemAt.getLayoutParams();
                            flexDirection = flexboxHelper.mFlexContainer.getFlexDirection();
                            if (flexDirection != 0) {
                                if (flexDirection != 1) {
                                    flexDirection = reorderedFlexItemAt.getMeasuredHeight();
                                    long[] jArr = flexboxHelper.mMeasuredSizeCache;
                                    if (jArr != null) {
                                        flexDirection = extractHigherInt(jArr[i10]);
                                    }
                                    measuredWidth = reorderedFlexItemAt.getMeasuredWidth();
                                    jArr = flexboxHelper.mMeasuredSizeCache;
                                    if (jArr != null) {
                                        measuredWidth = extractLowerInt(jArr[i10]);
                                    }
                                    if (flexboxHelper.mChildrenFrozen[i10] || flexItem.getFlexGrow() <= r1) {
                                        i11 = i6;
                                        i6 = i;
                                    } else {
                                        float flexGrow = ((float) flexDirection) + (flexItem.getFlexGrow() * f3);
                                        if (i8 == flexLine2.mItemCount - 1) {
                                            flexGrow += f4;
                                            f4 = 0.0f;
                                        }
                                        measuredWidth = Math.round(flexGrow);
                                        if (measuredWidth > flexItem.getMaxHeight()) {
                                            measuredWidth = flexItem.getMaxHeight();
                                            flexboxHelper.mChildrenFrozen[i10] = true;
                                            flexLine2.mTotalFlexGrow -= flexItem.getFlexGrow();
                                            i11 = i6;
                                            obj = 1;
                                        } else {
                                            f4 += flexGrow - ((float) measuredWidth);
                                            i11 = i6;
                                            double d = (double) f4;
                                            if (d > 1.0d) {
                                                measuredWidth++;
                                                Double.isNaN(d);
                                                d -= 1.0d;
                                            } else if (d < -1.0d) {
                                                measuredWidth--;
                                                Double.isNaN(d);
                                                d += 1.0d;
                                            }
                                            f4 = (float) d;
                                        }
                                        childWidthMeasureSpecInternal = getChildWidthMeasureSpecInternal(i, flexItem, flexLine2.mSumCrossSizeBefore);
                                        flexDirection = MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
                                        reorderedFlexItemAt.measure(childWidthMeasureSpecInternal, flexDirection);
                                        measuredWidth = reorderedFlexItemAt.getMeasuredWidth();
                                        int measuredHeight = reorderedFlexItemAt.getMeasuredHeight();
                                        updateMeasureCache(i10, childWidthMeasureSpecInternal, flexDirection, reorderedFlexItemAt);
                                        flexboxHelper.mFlexContainer.updateViewCache(i10, reorderedFlexItemAt);
                                        flexDirection = measuredHeight;
                                    }
                                    childWidthMeasureSpecInternal = Math.max(i9, ((measuredWidth + flexItem.getMarginLeft()) + flexItem.getMarginRight()) + flexboxHelper.mFlexContainer.getDecorationLengthCrossAxis(reorderedFlexItemAt));
                                    flexLine2.mMainSize += (flexDirection + flexItem.getMarginTop()) + flexItem.getMarginBottom();
                                    flexDirection = i2;
                                    i7 = i11;
                                    flexLine2.mCrossSize = Math.max(flexLine2.mCrossSize, childWidthMeasureSpecInternal);
                                    i9 = childWidthMeasureSpecInternal;
                                    i8++;
                                    i6 = i7;
                                    f2 = 0.0f;
                                }
                            }
                            i11 = i6;
                            i6 = i;
                            childWidthMeasureSpecInternal = reorderedFlexItemAt.getMeasuredWidth();
                            long[] jArr2 = flexboxHelper.mMeasuredSizeCache;
                            if (jArr2 != null) {
                                childWidthMeasureSpecInternal = extractLowerInt(jArr2[i10]);
                            }
                            i6 = reorderedFlexItemAt.getMeasuredHeight();
                            jArr2 = flexboxHelper.mMeasuredSizeCache;
                            i7 = i11;
                            if (jArr2 != null) {
                                i6 = extractHigherInt(jArr2[i10]);
                            }
                            if (flexboxHelper.mChildrenFrozen[i10] || flexItem.getFlexGrow() <= 0.0f) {
                                flexDirection = i2;
                                measuredWidth = childWidthMeasureSpecInternal;
                                i11 = i6;
                            } else {
                                f2 = ((float) childWidthMeasureSpecInternal) + (flexItem.getFlexGrow() * f3);
                                if (i8 == flexLine2.mItemCount - 1) {
                                    f2 += f4;
                                    f4 = 0.0f;
                                }
                                i6 = Math.round(f2);
                                if (i6 > flexItem.getMaxWidth()) {
                                    i6 = flexItem.getMaxWidth();
                                    flexboxHelper.mChildrenFrozen[i10] = true;
                                    flexLine2.mTotalFlexGrow -= flexItem.getFlexGrow();
                                    obj = 1;
                                } else {
                                    f4 += f2 - ((float) i6);
                                    double d2 = (double) f4;
                                    if (d2 > 1.0d) {
                                        i6++;
                                        Double.isNaN(d2);
                                        d2 -= 1.0d;
                                    } else if (d2 < -1.0d) {
                                        i6--;
                                        Double.isNaN(d2);
                                        d2 += 1.0d;
                                    }
                                    f4 = (float) d2;
                                }
                                childWidthMeasureSpecInternal = getChildHeightMeasureSpecInternal(i2, flexItem, flexLine2.mSumCrossSizeBefore);
                                i6 = MeasureSpec.makeMeasureSpec(i6, 1073741824);
                                reorderedFlexItemAt.measure(i6, childWidthMeasureSpecInternal);
                                measuredWidth = reorderedFlexItemAt.getMeasuredWidth();
                                i11 = reorderedFlexItemAt.getMeasuredHeight();
                                updateMeasureCache(i10, i6, childWidthMeasureSpecInternal, reorderedFlexItemAt);
                                flexboxHelper.mFlexContainer.updateViewCache(i10, reorderedFlexItemAt);
                            }
                            childWidthMeasureSpecInternal = Math.max(i9, ((i11 + flexItem.getMarginTop()) + flexItem.getMarginBottom()) + flexboxHelper.mFlexContainer.getDecorationLengthCrossAxis(reorderedFlexItemAt));
                            flexLine2.mMainSize += (measuredWidth + flexItem.getMarginLeft()) + flexItem.getMarginRight();
                            flexLine2.mCrossSize = Math.max(flexLine2.mCrossSize, childWidthMeasureSpecInternal);
                            i9 = childWidthMeasureSpecInternal;
                            i8++;
                            i6 = i7;
                            f2 = 0.0f;
                        }
                    }
                    flexDirection = i2;
                    i7 = i6;
                    i8++;
                    i6 = i7;
                    f2 = 0.0f;
                }
                flexDirection = i2;
                i7 = i6;
                if (obj != null && i7 != flexLine2.mMainSize) {
                    expandFlexItems(i, i2, flexLine, i3, i4, true);
                }
            }
        }
    }

    private void shrinkFlexItems(int i, int i2, FlexLine flexLine, int i3, int i4, boolean z) {
        FlexboxHelper flexboxHelper = this;
        FlexLine flexLine2 = flexLine;
        int i5 = i3;
        int i6 = flexLine2.mMainSize;
        float f = flexLine2.mTotalFlexShrink;
        float f2 = 0.0f;
        if (f <= 0.0f) {
            return;
        }
        if (i5 <= i6) {
            int flexDirection;
            int i7;
            float f3 = ((float) (i6 - i5)) / f;
            flexLine2.mMainSize = i4 + flexLine2.mDividerLengthInMainSize;
            if (!z) {
                flexLine2.mCrossSize = Integer.MIN_VALUE;
            }
            int i8 = 0;
            Object obj = null;
            float f4 = 0.0f;
            int i9 = 0;
            while (i8 < flexLine2.mItemCount) {
                int i10;
                int i11 = flexLine2.mFirstIndex + i8;
                View reorderedFlexItemAt = flexboxHelper.mFlexContainer.getReorderedFlexItemAt(i11);
                if (reorderedFlexItemAt != null) {
                    if (reorderedFlexItemAt.getVisibility() != 8) {
                        int measuredWidth;
                        int measuredHeight;
                        FlexItem flexItem = (FlexItem) reorderedFlexItemAt.getLayoutParams();
                        flexDirection = flexboxHelper.mFlexContainer.getFlexDirection();
                        if (flexDirection != 0) {
                            if (flexDirection != 1) {
                                flexDirection = reorderedFlexItemAt.getMeasuredHeight();
                                long[] jArr = flexboxHelper.mMeasuredSizeCache;
                                if (jArr != null) {
                                    flexDirection = extractHigherInt(jArr[i11]);
                                }
                                measuredWidth = reorderedFlexItemAt.getMeasuredWidth();
                                jArr = flexboxHelper.mMeasuredSizeCache;
                                if (jArr != null) {
                                    measuredWidth = extractLowerInt(jArr[i11]);
                                }
                                if (flexboxHelper.mChildrenFrozen[i11] || flexItem.getFlexShrink() <= r2) {
                                    i7 = i6;
                                    i10 = i8;
                                    i8 = i;
                                } else {
                                    float flexShrink = ((float) flexDirection) - (flexItem.getFlexShrink() * f3);
                                    if (i8 == flexLine2.mItemCount - 1) {
                                        flexShrink += f4;
                                        f4 = 0.0f;
                                    }
                                    measuredWidth = Math.round(flexShrink);
                                    if (measuredWidth < flexItem.getMinHeight()) {
                                        measuredWidth = flexItem.getMinHeight();
                                        flexboxHelper.mChildrenFrozen[i11] = true;
                                        flexLine2.mTotalFlexShrink -= flexItem.getFlexShrink();
                                        i7 = i6;
                                        i10 = i8;
                                        obj = 1;
                                    } else {
                                        f4 += flexShrink - ((float) measuredWidth);
                                        i7 = i6;
                                        i10 = i8;
                                        double d = (double) f4;
                                        if (d > 1.0d) {
                                            measuredWidth++;
                                            f4 -= 1.0f;
                                        } else if (d < -1.0d) {
                                            measuredWidth--;
                                            f4 += 1.0f;
                                        }
                                    }
                                    i6 = getChildWidthMeasureSpecInternal(i, flexItem, flexLine2.mSumCrossSizeBefore);
                                    flexDirection = MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
                                    reorderedFlexItemAt.measure(i6, flexDirection);
                                    measuredWidth = reorderedFlexItemAt.getMeasuredWidth();
                                    measuredHeight = reorderedFlexItemAt.getMeasuredHeight();
                                    updateMeasureCache(i11, i6, flexDirection, reorderedFlexItemAt);
                                    flexboxHelper.mFlexContainer.updateViewCache(i11, reorderedFlexItemAt);
                                    flexDirection = measuredHeight;
                                }
                                i6 = Math.max(i9, ((measuredWidth + flexItem.getMarginLeft()) + flexItem.getMarginRight()) + flexboxHelper.mFlexContainer.getDecorationLengthCrossAxis(reorderedFlexItemAt));
                                flexLine2.mMainSize += (flexDirection + flexItem.getMarginTop()) + flexItem.getMarginBottom();
                                flexDirection = i2;
                                flexLine2.mCrossSize = Math.max(flexLine2.mCrossSize, i6);
                                i9 = i6;
                                i8 = i10 + 1;
                                i6 = i7;
                                f2 = 0.0f;
                            }
                        }
                        i7 = i6;
                        i10 = i8;
                        i8 = i;
                        i6 = reorderedFlexItemAt.getMeasuredWidth();
                        long[] jArr2 = flexboxHelper.mMeasuredSizeCache;
                        if (jArr2 != null) {
                            i6 = extractLowerInt(jArr2[i11]);
                        }
                        i8 = reorderedFlexItemAt.getMeasuredHeight();
                        jArr2 = flexboxHelper.mMeasuredSizeCache;
                        int i12 = i10;
                        if (jArr2 != null) {
                            i8 = extractHigherInt(jArr2[i11]);
                        }
                        if (flexboxHelper.mChildrenFrozen[i11] || flexItem.getFlexShrink() <= 0.0f) {
                            flexDirection = i2;
                            i10 = i12;
                            measuredWidth = i6;
                            measuredHeight = i8;
                        } else {
                            float flexShrink2 = ((float) i6) - (flexItem.getFlexShrink() * f3);
                            i10 = i12;
                            if (i10 == flexLine2.mItemCount - 1) {
                                flexShrink2 += f4;
                                f4 = 0.0f;
                            }
                            i8 = Math.round(flexShrink2);
                            if (i8 < flexItem.getMinWidth()) {
                                i8 = flexItem.getMinWidth();
                                flexboxHelper.mChildrenFrozen[i11] = true;
                                flexLine2.mTotalFlexShrink -= flexItem.getFlexShrink();
                                obj = 1;
                            } else {
                                f4 += flexShrink2 - ((float) i8);
                                double d2 = (double) f4;
                                if (d2 > 1.0d) {
                                    i8++;
                                    f4 -= 1.0f;
                                } else if (d2 < -1.0d) {
                                    i8--;
                                    f4 += 1.0f;
                                }
                            }
                            i6 = getChildHeightMeasureSpecInternal(i2, flexItem, flexLine2.mSumCrossSizeBefore);
                            i8 = MeasureSpec.makeMeasureSpec(i8, 1073741824);
                            reorderedFlexItemAt.measure(i8, i6);
                            measuredWidth = reorderedFlexItemAt.getMeasuredWidth();
                            measuredHeight = reorderedFlexItemAt.getMeasuredHeight();
                            updateMeasureCache(i11, i8, i6, reorderedFlexItemAt);
                            flexboxHelper.mFlexContainer.updateViewCache(i11, reorderedFlexItemAt);
                        }
                        i6 = Math.max(i9, ((measuredHeight + flexItem.getMarginTop()) + flexItem.getMarginBottom()) + flexboxHelper.mFlexContainer.getDecorationLengthCrossAxis(reorderedFlexItemAt));
                        flexLine2.mMainSize += (measuredWidth + flexItem.getMarginLeft()) + flexItem.getMarginRight();
                        flexLine2.mCrossSize = Math.max(flexLine2.mCrossSize, i6);
                        i9 = i6;
                        i8 = i10 + 1;
                        i6 = i7;
                        f2 = 0.0f;
                    }
                }
                flexDirection = i2;
                i7 = i6;
                i10 = i8;
                i8 = i10 + 1;
                i6 = i7;
                f2 = 0.0f;
            }
            flexDirection = i2;
            i7 = i6;
            if (obj != null && i7 != flexLine2.mMainSize) {
                shrinkFlexItems(i, i2, flexLine, i3, i4, true);
            }
        }
    }

    private int getChildWidthMeasureSpecInternal(int i, FlexItem flexItem, int i2) {
        FlexContainer flexContainer = this.mFlexContainer;
        i = flexContainer.getChildWidthMeasureSpec(i, (((flexContainer.getPaddingLeft() + this.mFlexContainer.getPaddingRight()) + flexItem.getMarginLeft()) + flexItem.getMarginRight()) + i2, flexItem.getWidth());
        i2 = MeasureSpec.getSize(i);
        if (i2 > flexItem.getMaxWidth()) {
            return MeasureSpec.makeMeasureSpec(flexItem.getMaxWidth(), MeasureSpec.getMode(i));
        }
        return i2 < flexItem.getMinWidth() ? MeasureSpec.makeMeasureSpec(flexItem.getMinWidth(), MeasureSpec.getMode(i)) : i;
    }

    private int getChildHeightMeasureSpecInternal(int i, FlexItem flexItem, int i2) {
        FlexContainer flexContainer = this.mFlexContainer;
        i = flexContainer.getChildHeightMeasureSpec(i, (((flexContainer.getPaddingTop() + this.mFlexContainer.getPaddingBottom()) + flexItem.getMarginTop()) + flexItem.getMarginBottom()) + i2, flexItem.getHeight());
        i2 = MeasureSpec.getSize(i);
        if (i2 > flexItem.getMaxHeight()) {
            return MeasureSpec.makeMeasureSpec(flexItem.getMaxHeight(), MeasureSpec.getMode(i));
        }
        return i2 < flexItem.getMinHeight() ? MeasureSpec.makeMeasureSpec(flexItem.getMinHeight(), MeasureSpec.getMode(i)) : i;
    }

    void determineCrossSize(int i, int i2, int i3) {
        int flexDirection = this.mFlexContainer.getFlexDirection();
        if (flexDirection == 0 || flexDirection == 1) {
            i = MeasureSpec.getMode(i2);
            i2 = MeasureSpec.getSize(i2);
        } else {
            if (flexDirection != 2) {
                if (flexDirection != 3) {
                    i2 = new StringBuilder();
                    i2.append("Invalid flex direction: ");
                    i2.append(flexDirection);
                    throw new IllegalArgumentException(i2.toString());
                }
            }
            int mode = MeasureSpec.getMode(i);
            i2 = MeasureSpec.getSize(i);
            i = mode;
        }
        List<FlexLine> flexLinesInternal = this.mFlexContainer.getFlexLinesInternal();
        if (i == 1073741824) {
            i = this.mFlexContainer.getSumOfCrossSize() + i3;
            int i4 = 0;
            if (flexLinesInternal.size() == 1) {
                ((FlexLine) flexLinesInternal.get(0)).mCrossSize = i2 - i3;
            } else if (flexLinesInternal.size() >= 2) {
                i3 = this.mFlexContainer.getAlignContent();
                if (i3 == 1) {
                    i2 -= i;
                    i = new FlexLine();
                    i.mCrossSize = i2;
                    flexLinesInternal.add(0, i);
                } else if (i3 == 2) {
                    this.mFlexContainer.setFlexLines(constructFlexLinesForAlignContentCenter(flexLinesInternal, i2, i));
                } else if (i3 != 3) {
                    if (i3 != 4) {
                        if (i3 == 5) {
                            if (i < i2) {
                                i = ((float) (i2 - i)) / ((float) flexLinesInternal.size());
                                i2 = flexLinesInternal.size();
                                i3 = 0;
                                while (i4 < i2) {
                                    FlexLine flexLine = (FlexLine) flexLinesInternal.get(i4);
                                    float f = ((float) flexLine.mCrossSize) + i;
                                    if (i4 == flexLinesInternal.size() - 1) {
                                        f += i3;
                                        i3 = 0;
                                    }
                                    int round = Math.round(f);
                                    i3 += f - ((float) round);
                                    if (i3 > 1065353216) {
                                        round++;
                                        i3 -= 1065353216;
                                    } else if (i3 < -1082130432) {
                                        round--;
                                        i3 += 1065353216;
                                    }
                                    flexLine.mCrossSize = round;
                                    i4++;
                                }
                            }
                        }
                    } else if (i >= i2) {
                        this.mFlexContainer.setFlexLines(constructFlexLinesForAlignContentCenter(flexLinesInternal, i2, i));
                    } else {
                        i2 = (i2 - i) / (flexLinesInternal.size() * 2);
                        i = new ArrayList();
                        i3 = new FlexLine();
                        i3.mCrossSize = i2;
                        for (FlexLine flexLine2 : flexLinesInternal) {
                            i.add(i3);
                            i.add(flexLine2);
                            i.add(i3);
                        }
                        this.mFlexContainer.setFlexLines(i);
                    }
                } else if (i < i2) {
                    i = ((float) (i2 - i)) / ((float) (flexLinesInternal.size() - 1));
                    i2 = new ArrayList();
                    i3 = flexLinesInternal.size();
                    float f2 = 0.0f;
                    while (i4 < i3) {
                        i2.add((FlexLine) flexLinesInternal.get(i4));
                        if (i4 != flexLinesInternal.size() - 1) {
                            FlexLine flexLine3 = new FlexLine();
                            if (i4 == flexLinesInternal.size() - 2) {
                                flexLine3.mCrossSize = Math.round(f2 + i);
                                f2 = 0.0f;
                            } else {
                                flexLine3.mCrossSize = Math.round(i);
                            }
                            int i5 = flexLine3.mCrossSize;
                            f2 += i - ((float) i5);
                            if (f2 > 1.0f) {
                                flexLine3.mCrossSize = i5 + 1;
                                f2 -= 1.0f;
                            } else if (f2 < -1.0f) {
                                flexLine3.mCrossSize = i5 - 1;
                                f2 += 1.0f;
                            }
                            i2.add(flexLine3);
                        }
                        i4++;
                    }
                    this.mFlexContainer.setFlexLines(i2);
                }
            }
        }
    }

    private List<FlexLine> constructFlexLinesForAlignContentCenter(List<FlexLine> list, int i, int i2) {
        i = (i - i2) / 2;
        i2 = new ArrayList();
        FlexLine flexLine = new FlexLine();
        flexLine.mCrossSize = i;
        i = list.size();
        for (int i3 = 0; i3 < i; i3++) {
            if (i3 == 0) {
                i2.add(flexLine);
            }
            i2.add((FlexLine) list.get(i3));
            if (i3 == list.size() - 1) {
                i2.add(flexLine);
            }
        }
        return i2;
    }

    void stretchViews() {
        stretchViews(0);
    }

    void stretchViews(int i) {
        int i2 = i;
        if (i2 < this.mFlexContainer.getFlexItemCount()) {
            int flexDirection = r0.mFlexContainer.getFlexDirection();
            String str = "Invalid flex direction: ";
            StringBuilder stringBuilder;
            if (r0.mFlexContainer.getAlignItems() == 4) {
                int[] iArr = r0.mIndexToFlexLine;
                List flexLinesInternal = r0.mFlexContainer.getFlexLinesInternal();
                int size = flexLinesInternal.size();
                for (i2 = iArr != null ? iArr[i2] : 0; i2 < size; i2++) {
                    FlexLine flexLine = (FlexLine) flexLinesInternal.get(i2);
                    int i3 = flexLine.mItemCount;
                    for (int i4 = 0; i4 < i3; i4++) {
                        int i5 = flexLine.mFirstIndex + i4;
                        if (i4 < r0.mFlexContainer.getFlexItemCount()) {
                            View reorderedFlexItemAt = r0.mFlexContainer.getReorderedFlexItemAt(i5);
                            if (reorderedFlexItemAt == null) {
                                continue;
                            } else if (reorderedFlexItemAt.getVisibility() != 8) {
                                FlexItem flexItem = (FlexItem) reorderedFlexItemAt.getLayoutParams();
                                if (flexItem.getAlignSelf() == -1 || flexItem.getAlignSelf() == 4) {
                                    if (flexDirection == 0 || flexDirection == 1) {
                                        stretchViewVertically(reorderedFlexItemAt, flexLine.mCrossSize, i5);
                                    } else {
                                        if (flexDirection != 2) {
                                            if (flexDirection != 3) {
                                                stringBuilder = new StringBuilder();
                                                stringBuilder.append(str);
                                                stringBuilder.append(flexDirection);
                                                throw new IllegalArgumentException(stringBuilder.toString());
                                            }
                                        }
                                        stretchViewHorizontally(reorderedFlexItemAt, flexLine.mCrossSize, i5);
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                for (FlexLine flexLine2 : r0.mFlexContainer.getFlexLinesInternal()) {
                    for (Integer num : flexLine2.mIndicesAlignSelfStretch) {
                        View reorderedFlexItemAt2 = r0.mFlexContainer.getReorderedFlexItemAt(num.intValue());
                        if (flexDirection == 0 || flexDirection == 1) {
                            stretchViewVertically(reorderedFlexItemAt2, flexLine2.mCrossSize, num.intValue());
                        } else {
                            if (flexDirection != 2) {
                                if (flexDirection != 3) {
                                    stringBuilder = new StringBuilder();
                                    stringBuilder.append(str);
                                    stringBuilder.append(flexDirection);
                                    throw new IllegalArgumentException(stringBuilder.toString());
                                }
                            }
                            stretchViewHorizontally(reorderedFlexItemAt2, flexLine2.mCrossSize, num.intValue());
                        }
                    }
                }
            }
        }
    }

    private void stretchViewVertically(View view, int i, int i2) {
        int extractLowerInt;
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        i = Math.min(Math.max(((i - flexItem.getMarginTop()) - flexItem.getMarginBottom()) - this.mFlexContainer.getDecorationLengthCrossAxis(view), flexItem.getMinHeight()), flexItem.getMaxHeight());
        long[] jArr = this.mMeasuredSizeCache;
        if (jArr != null) {
            extractLowerInt = extractLowerInt(jArr[i2]);
        } else {
            extractLowerInt = view.getMeasuredWidth();
        }
        extractLowerInt = MeasureSpec.makeMeasureSpec(extractLowerInt, 1073741824);
        i = MeasureSpec.makeMeasureSpec(i, 1073741824);
        view.measure(extractLowerInt, i);
        updateMeasureCache(i2, extractLowerInt, i, view);
        this.mFlexContainer.updateViewCache(i2, view);
    }

    private void stretchViewHorizontally(View view, int i, int i2) {
        int extractHigherInt;
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        i = Math.min(Math.max(((i - flexItem.getMarginLeft()) - flexItem.getMarginRight()) - this.mFlexContainer.getDecorationLengthCrossAxis(view), flexItem.getMinWidth()), flexItem.getMaxWidth());
        long[] jArr = this.mMeasuredSizeCache;
        if (jArr != null) {
            extractHigherInt = extractHigherInt(jArr[i2]);
        } else {
            extractHigherInt = view.getMeasuredHeight();
        }
        extractHigherInt = MeasureSpec.makeMeasureSpec(extractHigherInt, 1073741824);
        i = MeasureSpec.makeMeasureSpec(i, 1073741824);
        view.measure(i, extractHigherInt);
        updateMeasureCache(i2, i, extractHigherInt, view);
        this.mFlexContainer.updateViewCache(i2, view);
    }

    void layoutSingleChildHorizontal(View view, FlexLine flexLine, int i, int i2, int i3, int i4) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int alignItems = this.mFlexContainer.getAlignItems();
        if (flexItem.getAlignSelf() != -1) {
            alignItems = flexItem.getAlignSelf();
        }
        int i5 = flexLine.mCrossSize;
        if (alignItems != 0) {
            if (alignItems != 1) {
                if (alignItems == 2) {
                    i5 = (((i5 - view.getMeasuredHeight()) + flexItem.getMarginTop()) - flexItem.getMarginBottom()) / 2;
                    if (this.mFlexContainer.getFlexWrap() != 2) {
                        i2 += i5;
                        view.layout(i, i2, i3, view.getMeasuredHeight() + i2);
                        return;
                    }
                    i2 -= i5;
                    view.layout(i, i2, i3, view.getMeasuredHeight() + i2);
                    return;
                } else if (alignItems != 3) {
                    if (alignItems != 4) {
                        return;
                    }
                } else if (this.mFlexContainer.getFlexWrap() != 2) {
                    flexLine = Math.max(flexLine.mMaxBaseline - view.getBaseline(), flexItem.getMarginTop());
                    view.layout(i, i2 + flexLine, i3, i4 + flexLine);
                    return;
                } else {
                    flexLine = Math.max((flexLine.mMaxBaseline - view.getMeasuredHeight()) + view.getBaseline(), flexItem.getMarginBottom());
                    view.layout(i, i2 - flexLine, i3, i4 - flexLine);
                    return;
                }
            } else if (this.mFlexContainer.getFlexWrap() != 2) {
                i2 += i5;
                view.layout(i, (i2 - view.getMeasuredHeight()) - flexItem.getMarginBottom(), i3, i2 - flexItem.getMarginBottom());
                return;
            } else {
                view.layout(i, ((i2 - i5) + view.getMeasuredHeight()) + flexItem.getMarginTop(), i3, ((i4 - i5) + view.getMeasuredHeight()) + flexItem.getMarginTop());
                return;
            }
        }
        if (this.mFlexContainer.getFlexWrap() != 2) {
            view.layout(i, i2 + flexItem.getMarginTop(), i3, i4 + flexItem.getMarginTop());
        } else {
            view.layout(i, i2 - flexItem.getMarginBottom(), i3, i4 - flexItem.getMarginBottom());
        }
    }

    void layoutSingleChildVertical(View view, FlexLine flexLine, boolean z, int i, int i2, int i3, int i4) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int alignItems = this.mFlexContainer.getAlignItems();
        if (flexItem.getAlignSelf() != -1) {
            alignItems = flexItem.getAlignSelf();
        }
        flexLine = flexLine.mCrossSize;
        if (alignItems != 0) {
            if (alignItems != 1) {
                if (alignItems == 2) {
                    MarginLayoutParams marginLayoutParams = (MarginLayoutParams) view.getLayoutParams();
                    flexLine = (((flexLine - view.getMeasuredWidth()) + MarginLayoutParamsCompat.getMarginStart(marginLayoutParams)) - MarginLayoutParamsCompat.getMarginEnd(marginLayoutParams)) / 2;
                    if (z) {
                        view.layout(i - flexLine, i2, i3 - flexLine, i4);
                        return;
                    } else {
                        view.layout(i + flexLine, i2, i3 + flexLine, i4);
                        return;
                    }
                } else if (!(alignItems == 3 || alignItems == 4)) {
                    return;
                }
            } else if (z) {
                view.layout(((i - flexLine) + view.getMeasuredWidth()) + flexItem.getMarginLeft(), i2, ((i3 - flexLine) + view.getMeasuredWidth()) + flexItem.getMarginLeft(), i4);
                return;
            } else {
                view.layout(((i + flexLine) - view.getMeasuredWidth()) - flexItem.getMarginRight(), i2, ((i3 + flexLine) - view.getMeasuredWidth()) - flexItem.getMarginRight(), i4);
                return;
            }
        }
        if (z) {
            view.layout(i - flexItem.getMarginRight(), i2, i3 - flexItem.getMarginRight(), i4);
        } else {
            view.layout(i + flexItem.getMarginLeft(), i2, i3 + flexItem.getMarginLeft(), i4);
        }
    }

    void ensureMeasuredSizeCache(int i) {
        long[] jArr = this.mMeasuredSizeCache;
        if (jArr == null) {
            if (i < 10) {
                i = 10;
            }
            this.mMeasuredSizeCache = new long[i];
        } else if (jArr.length < i) {
            int length = jArr.length * 2;
            if (length >= i) {
                i = length;
            }
            this.mMeasuredSizeCache = Arrays.copyOf(this.mMeasuredSizeCache, i);
        }
    }

    void ensureMeasureSpecCache(int i) {
        long[] jArr = this.mMeasureSpecCache;
        if (jArr == null) {
            if (i < 10) {
                i = 10;
            }
            this.mMeasureSpecCache = new long[i];
        } else if (jArr.length < i) {
            int length = jArr.length * 2;
            if (length >= i) {
                i = length;
            }
            this.mMeasureSpecCache = Arrays.copyOf(this.mMeasureSpecCache, i);
        }
    }

    private void updateMeasureCache(int i, int i2, int i3, View view) {
        long[] jArr = this.mMeasureSpecCache;
        if (jArr != null) {
            jArr[i] = makeCombinedLong(i2, i3);
        }
        i2 = this.mMeasuredSizeCache;
        if (i2 != 0) {
            i2[i] = makeCombinedLong(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    void ensureIndexToFlexLine(int i) {
        int[] iArr = this.mIndexToFlexLine;
        if (iArr == null) {
            if (i < 10) {
                i = 10;
            }
            this.mIndexToFlexLine = new int[i];
        } else if (iArr.length < i) {
            int length = iArr.length * 2;
            if (length >= i) {
                i = length;
            }
            this.mIndexToFlexLine = Arrays.copyOf(this.mIndexToFlexLine, i);
        }
    }

    void clearFlexLines(List<FlexLine> list, int i) {
        int i2 = this.mIndexToFlexLine[i];
        if (i2 == -1) {
            i2 = 0;
        }
        for (int size = list.size() - 1; size >= i2; size--) {
            list.remove(size);
        }
        list = this.mIndexToFlexLine;
        i2 = list.length - 1;
        if (i > i2) {
            Arrays.fill(list, -1);
        } else {
            Arrays.fill(list, i, i2, -1);
        }
        list = this.mMeasureSpecCache;
        i2 = list.length - 1;
        if (i > i2) {
            Arrays.fill(list, 0);
        } else {
            Arrays.fill(list, i, i2, 0);
        }
    }
}
