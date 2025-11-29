package com.slzhibo.library.ui.view.widget.flexbox;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.View.MeasureSpec;
import android.view.ViewGroup.MarginLayoutParams;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import androidx.recyclerview.widget.RecyclerView.Recycler;
import androidx.recyclerview.widget.RecyclerView.SmoothScroller.ScrollVectorProvider;
import androidx.recyclerview.widget.RecyclerView.State;
import java.util.ArrayList;
import java.util.List;

public class FlexboxLayoutManager extends LayoutManager implements FlexContainer, ScrollVectorProvider {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final boolean DEBUG = false;
    private static final String TAG = "FlexboxLayoutManager";
    private static final Rect TEMP_RECT = new Rect();
    private int mAlignItems;
    private AnchorInfo mAnchorInfo;
    private final Context mContext;
    private int mDirtyPosition;
    private int mFlexDirection;
    private List<FlexLine> mFlexLines;
    private FlexLinesResult mFlexLinesResult;
    private int mFlexWrap;
    private final FlexboxHelper mFlexboxHelper;
    private boolean mFromBottomToTop;
    private boolean mIsRtl;
    private int mJustifyContent;
    private int mLastHeight;
    private int mLastWidth;
    private LayoutState mLayoutState;
    private int mMaxLine;
    private OrientationHelper mOrientationHelper;
    private View mParent;
    private SavedState mPendingSavedState;
    private int mPendingScrollPosition;
    private int mPendingScrollPositionOffset;
    private boolean mRecycleChildrenOnDetach;
    private Recycler mRecycler;
    private State mState;
    private OrientationHelper mSubOrientationHelper;
    private SparseArray<View> mViewCache;

    private class AnchorInfo {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private boolean mAssignedFromSavedState;
        private int mCoordinate;
        private int mFlexLinePosition;
        private boolean mLayoutFromEnd;
        private int mPerpendicularCoordinate;
        private int mPosition;
        private boolean mValid;

        private AnchorInfo() {
            this.mPerpendicularCoordinate = null;
        }

        private void reset() {
            this.mPosition = -1;
            this.mFlexLinePosition = -1;
            this.mCoordinate = Integer.MIN_VALUE;
            boolean z = false;
            this.mValid = false;
            this.mAssignedFromSavedState = false;
            if (FlexboxLayoutManager.this.isMainAxisDirectionHorizontal()) {
                if (FlexboxLayoutManager.this.mFlexWrap == 0) {
                    if (FlexboxLayoutManager.this.mFlexDirection == 1) {
                        z = true;
                    }
                    this.mLayoutFromEnd = z;
                    return;
                }
                if (FlexboxLayoutManager.this.mFlexWrap == 2) {
                    z = true;
                }
                this.mLayoutFromEnd = z;
            } else if (FlexboxLayoutManager.this.mFlexWrap == 0) {
                if (FlexboxLayoutManager.this.mFlexDirection == 3) {
                    z = true;
                }
                this.mLayoutFromEnd = z;
            } else {
                if (FlexboxLayoutManager.this.mFlexWrap == 2) {
                    z = true;
                }
                this.mLayoutFromEnd = z;
            }
        }

        private void assignCoordinateFromPadding() {
            int endAfterPadding;
            if (FlexboxLayoutManager.this.isMainAxisDirectionHorizontal() || !FlexboxLayoutManager.this.mIsRtl) {
                if (this.mLayoutFromEnd) {
                    endAfterPadding = FlexboxLayoutManager.this.mOrientationHelper.getEndAfterPadding();
                } else {
                    endAfterPadding = FlexboxLayoutManager.this.mOrientationHelper.getStartAfterPadding();
                }
                this.mCoordinate = endAfterPadding;
                return;
            }
            if (this.mLayoutFromEnd) {
                endAfterPadding = FlexboxLayoutManager.this.mOrientationHelper.getEndAfterPadding();
            } else {
                endAfterPadding = FlexboxLayoutManager.this.getWidth() - FlexboxLayoutManager.this.mOrientationHelper.getStartAfterPadding();
            }
            this.mCoordinate = endAfterPadding;
        }

        private void assignFromView(View view) {
            if (FlexboxLayoutManager.this.isMainAxisDirectionHorizontal() || !FlexboxLayoutManager.this.mIsRtl) {
                if (this.mLayoutFromEnd) {
                    this.mCoordinate = FlexboxLayoutManager.this.mOrientationHelper.getDecoratedEnd(view) + FlexboxLayoutManager.this.mOrientationHelper.getTotalSpaceChange();
                } else {
                    this.mCoordinate = FlexboxLayoutManager.this.mOrientationHelper.getDecoratedStart(view);
                }
            } else if (this.mLayoutFromEnd) {
                this.mCoordinate = FlexboxLayoutManager.this.mOrientationHelper.getDecoratedStart(view) + FlexboxLayoutManager.this.mOrientationHelper.getTotalSpaceChange();
            } else {
                this.mCoordinate = FlexboxLayoutManager.this.mOrientationHelper.getDecoratedEnd(view);
            }
            this.mPosition = FlexboxLayoutManager.this.getPosition(view);
            view = null;
            this.mAssignedFromSavedState = false;
            int[] iArr = FlexboxLayoutManager.this.mFlexboxHelper.mIndexToFlexLine;
            int i = this.mPosition;
            if (i == -1) {
                i = 0;
            }
            int i2 = iArr[i];
            if (i2 != -1) {
                view = i2;
            }
            this.mFlexLinePosition = view;
            if (FlexboxLayoutManager.this.mFlexLines.size() > this.mFlexLinePosition) {
                this.mPosition = ((FlexLine) FlexboxLayoutManager.this.mFlexLines.get(this.mFlexLinePosition)).mFirstIndex;
            }
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("AnchorInfo{mPosition=");
            stringBuilder.append(this.mPosition);
            stringBuilder.append(", mFlexLinePosition=");
            stringBuilder.append(this.mFlexLinePosition);
            stringBuilder.append(", mCoordinate=");
            stringBuilder.append(this.mCoordinate);
            stringBuilder.append(", mPerpendicularCoordinate=");
            stringBuilder.append(this.mPerpendicularCoordinate);
            stringBuilder.append(", mLayoutFromEnd=");
            stringBuilder.append(this.mLayoutFromEnd);
            stringBuilder.append(", mValid=");
            stringBuilder.append(this.mValid);
            stringBuilder.append(", mAssignedFromSavedState=");
            stringBuilder.append(this.mAssignedFromSavedState);
            stringBuilder.append('}');
            return stringBuilder.toString();
        }
    }

    public static class LayoutParams extends androidx.recyclerview.widget.RecyclerView.LayoutParams implements FlexItem {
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
        private boolean mWrapBefore;

        public int describeContents() {
            return 0;
        }

        public int getOrder() {
            return 1;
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

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
        }

        public LayoutParams(MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public LayoutParams(android.view.ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public LayoutParams(androidx.recyclerview.widget.RecyclerView.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public LayoutParams(LayoutParams layoutParams) {
            super(layoutParams);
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

        public void setOrder(int i) {
            throw new UnsupportedOperationException("Setting the order in the FlexboxLayoutManager is not supported. Use FlexboxLayout if you need to reorder using the attribute.");
        }

        public void writeToParcel(Parcel parcel, int i) {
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
            super(-2, -2);
            this.mFlexGrow = parcel.readFloat();
            this.mFlexShrink = parcel.readFloat();
            this.mAlignSelf = parcel.readInt();
            this.mFlexBasisPercent = parcel.readFloat();
            this.mMinWidth = parcel.readInt();
            this.mMinHeight = parcel.readInt();
            this.mMaxWidth = parcel.readInt();
            this.mMaxHeight = parcel.readInt();
            this.mWrapBefore = parcel.readByte() != (byte) 0;
            this.bottomMargin = parcel.readInt();
            this.leftMargin = parcel.readInt();
            this.rightMargin = parcel.readInt();
            this.topMargin = parcel.readInt();
            this.height = parcel.readInt();
            this.width = parcel.readInt();
        }
    }

    private static class LayoutState {
        private static final int ITEM_DIRECTION_TAIL = 1;
        private static final int LAYOUT_END = 1;
        private static final int LAYOUT_START = -1;
        private static final int SCROLLING_OFFSET_NaN = Integer.MIN_VALUE;
        private int mAvailable;
        private int mFlexLinePosition;
        private boolean mInfinite;
        private int mItemDirection;
        private int mLastScrollDelta;
        private int mLayoutDirection;
        private int mOffset;
        private int mPosition;
        private int mScrollingOffset;
        private boolean mShouldRecycle;

        private LayoutState() {
            this.mItemDirection = 1;
            this.mLayoutDirection = 1;
        }

        private boolean hasMore(State state, List<FlexLine> list) {
            int i = this.mPosition;
            if (i >= 0 && i < state.getItemCount()) {
                state = this.mFlexLinePosition;
                if (state >= null && state < list.size()) {
                    return true;
                }
            }
            return null;
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("LayoutState{mAvailable=");
            stringBuilder.append(this.mAvailable);
            stringBuilder.append(", mFlexLinePosition=");
            stringBuilder.append(this.mFlexLinePosition);
            stringBuilder.append(", mPosition=");
            stringBuilder.append(this.mPosition);
            stringBuilder.append(", mOffset=");
            stringBuilder.append(this.mOffset);
            stringBuilder.append(", mScrollingOffset=");
            stringBuilder.append(this.mScrollingOffset);
            stringBuilder.append(", mLastScrollDelta=");
            stringBuilder.append(this.mLastScrollDelta);
            stringBuilder.append(", mItemDirection=");
            stringBuilder.append(this.mItemDirection);
            stringBuilder.append(", mLayoutDirection=");
            stringBuilder.append(this.mLayoutDirection);
            stringBuilder.append('}');
            return stringBuilder.toString();
        }
    }

    private static class SavedState implements Parcelable {
        public static final Creator<SavedState> CREATOR = new Creator<SavedState>() {
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        private int mAnchorOffset;
        private int mAnchorPosition;

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.mAnchorPosition);
            parcel.writeInt(this.mAnchorOffset);
        }

        SavedState() {
        }

        private SavedState(Parcel parcel) {
            this.mAnchorPosition = parcel.readInt();
            this.mAnchorOffset = parcel.readInt();
        }

        private SavedState(SavedState savedState) {
            this.mAnchorPosition = savedState.mAnchorPosition;
            this.mAnchorOffset = savedState.mAnchorOffset;
        }

        private void invalidateAnchor() {
            this.mAnchorPosition = -1;
        }

        private boolean hasValidAnchor(int i) {
            int i2 = this.mAnchorPosition;
            return i2 >= 0 && i2 < i;
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("SavedState{mAnchorPosition=");
            stringBuilder.append(this.mAnchorPosition);
            stringBuilder.append(", mAnchorOffset=");
            stringBuilder.append(this.mAnchorOffset);
            stringBuilder.append('}');
            return stringBuilder.toString();
        }
    }

    public int getAlignContent() {
        return 5;
    }

    public void onNewFlexLineAdded(FlexLine flexLine) {
    }

    public FlexboxLayoutManager(Context context) {
        this(context, 0, 1);
    }

    public FlexboxLayoutManager(Context context, int i) {
        this(context, i, 1);
    }

    public FlexboxLayoutManager(Context context, int i, int i2) {
        this.mMaxLine = -1;
        this.mFlexLines = new ArrayList();
        this.mFlexboxHelper = new FlexboxHelper(this);
        this.mAnchorInfo = new AnchorInfo();
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mLastWidth = Integer.MIN_VALUE;
        this.mLastHeight = Integer.MIN_VALUE;
        this.mViewCache = new SparseArray();
        this.mDirtyPosition = -1;
        this.mFlexLinesResult = new FlexLinesResult();
        setFlexDirection(i);
        setFlexWrap(i2);
        setAlignItems(4);
        setAutoMeasureEnabled(1);
        this.mContext = context;
    }

    public FlexboxLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.mMaxLine = -1;
        this.mFlexLines = new ArrayList();
        this.mFlexboxHelper = new FlexboxHelper(this);
        this.mAnchorInfo = new AnchorInfo();
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mLastWidth = Integer.MIN_VALUE;
        this.mLastHeight = Integer.MIN_VALUE;
        this.mViewCache = new SparseArray();
        this.mDirtyPosition = -1;
        this.mFlexLinesResult = new FlexLinesResult();
        attributeSet = LayoutManager.getProperties(context, attributeSet, i, i2);
        i = attributeSet.orientation;
        if (i != 0) {
            if (i == 1) {
                if (attributeSet.reverseLayout != null) {
                    setFlexDirection(3);
                } else {
                    setFlexDirection(2);
                }
            }
        } else if (attributeSet.reverseLayout != null) {
            setFlexDirection(1);
        } else {
            setFlexDirection(null);
        }
        setFlexWrap(1);
        setAlignItems(4);
        setAutoMeasureEnabled(true);
        this.mContext = context;
    }

    public int getFlexDirection() {
        return this.mFlexDirection;
    }

    public void setFlexDirection(int i) {
        if (this.mFlexDirection != i) {
            removeAllViews();
            this.mFlexDirection = i;
            this.mOrientationHelper = null;
            this.mSubOrientationHelper = null;
            clearFlexLines();
            requestLayout();
        }
    }

    public int getFlexWrap() {
        return this.mFlexWrap;
    }

    public void setFlexWrap(int i) {
        if (i != 2) {
            int i2 = this.mFlexWrap;
            if (i2 != i) {
                if (i2 == 0 || i == 0) {
                    removeAllViews();
                    clearFlexLines();
                }
                this.mFlexWrap = i;
                this.mOrientationHelper = null;
                this.mSubOrientationHelper = null;
                requestLayout();
                return;
            }
            return;
        }
        throw new UnsupportedOperationException("wrap_reverse is not supported in FlexboxLayoutManager");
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
        int i2 = this.mAlignItems;
        if (i2 != i) {
            if (i2 == 4 || i == 4) {
                removeAllViews();
                clearFlexLines();
            }
            this.mAlignItems = i;
            requestLayout();
        }
    }

    public void setAlignContent(int i) {
        throw new UnsupportedOperationException("Setting the alignContent in the FlexboxLayoutManager is not supported. Use FlexboxLayout if you need to use this attribute.");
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
        int size = this.mFlexLines.size();
        for (int i = 0; i < size; i++) {
            FlexLine flexLine = (FlexLine) this.mFlexLines.get(i);
            if (flexLine.getItemCount() != 0) {
                arrayList.add(flexLine);
            }
        }
        return arrayList;
    }

    public int getDecorationLengthMainAxis(View view, int i, int i2) {
        if (isMainAxisDirectionHorizontal() != 0) {
            i = getLeftDecorationWidth(view);
            view = getRightDecorationWidth(view);
        } else {
            i = getTopDecorationHeight(view);
            view = getBottomDecorationHeight(view);
        }
        return i + view;
    }

    public int getDecorationLengthCrossAxis(View view) {
        int topDecorationHeight;
        if (isMainAxisDirectionHorizontal()) {
            topDecorationHeight = getTopDecorationHeight(view);
            view = getBottomDecorationHeight(view);
        } else {
            topDecorationHeight = getLeftDecorationWidth(view);
            view = getRightDecorationWidth(view);
        }
        return topDecorationHeight + view;
    }

    public void onNewFlexItemAdded(View view, int i, int i2, FlexLine flexLine) {
        calculateItemDecorationsForChild(view, TEMP_RECT);
        if (isMainAxisDirectionHorizontal() != 0) {
            i = getLeftDecorationWidth(view) + getRightDecorationWidth(view);
            flexLine.mMainSize += i;
            flexLine.mDividerLengthInMainSize += i;
            return;
        }
        i = getTopDecorationHeight(view) + getBottomDecorationHeight(view);
        flexLine.mMainSize += i;
        flexLine.mDividerLengthInMainSize += i;
    }

    public int getFlexItemCount() {
        return this.mState.getItemCount();
    }

    public View getFlexItemAt(int i) {
        View view = (View) this.mViewCache.get(i);
        if (view != null) {
            return view;
        }
        return this.mRecycler.getViewForPosition(i);
    }

    public View getReorderedFlexItemAt(int i) {
        return getFlexItemAt(i);
    }

    public int getChildWidthMeasureSpec(int i, int i2, int i3) {
        return LayoutManager.getChildMeasureSpec(getWidth(), getWidthMode(), i2, i3, canScrollHorizontally());
    }

    public int getChildHeightMeasureSpec(int i, int i2, int i3) {
        return LayoutManager.getChildMeasureSpec(getHeight(), getHeightMode(), i2, i3, canScrollVertically());
    }

    public int getLargestMainSize() {
        int i = 0;
        if (this.mFlexLines.size() == 0) {
            return 0;
        }
        int i2 = Integer.MIN_VALUE;
        int size = this.mFlexLines.size();
        while (i < size) {
            i2 = Math.max(i2, ((FlexLine) this.mFlexLines.get(i)).mMainSize);
            i++;
        }
        return i2;
    }

    public int getSumOfCrossSize() {
        int i = 0;
        for (int i2 = 0; i2 < this.mFlexLines.size(); i2++) {
            i += ((FlexLine) this.mFlexLines.get(i2)).mCrossSize;
        }
        return i;
    }

    public void setFlexLines(List<FlexLine> list) {
        this.mFlexLines = list;
    }

    public List<FlexLine> getFlexLinesInternal() {
        return this.mFlexLines;
    }

    public void updateViewCache(int i, View view) {
        this.mViewCache.put(i, view);
    }

    public PointF computeScrollVectorForPosition(int i) {
        if (getChildCount() == 0) {
            return 0;
        }
        i = i < getPosition(getChildAt(0)) ? -1 : 1;
        if (isMainAxisDirectionHorizontal()) {
            return new PointF(0.0f, (float) i);
        }
        return new PointF((float) i, 0.0f);
    }

    public androidx.recyclerview.widget.RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    public androidx.recyclerview.widget.RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    public boolean checkLayoutParams(androidx.recyclerview.widget.RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    public void onAdapterChanged(Adapter adapter, Adapter adapter2) {
        removeAllViews();
    }

    public Parcelable onSaveInstanceState() {
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null) {
            return new SavedState(savedState);
        }
        Parcelable savedState2 = new SavedState();
        if (getChildCount() > 0) {
            View childClosestToStart = getChildClosestToStart();
            savedState2.mAnchorPosition = getPosition(childClosestToStart);
            savedState2.mAnchorOffset = this.mOrientationHelper.getDecoratedStart(childClosestToStart) - this.mOrientationHelper.getStartAfterPadding();
        } else {
            savedState2.invalidateAnchor();
        }
        return savedState2;
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.mPendingSavedState = (SavedState) parcelable;
            requestLayout();
        }
    }

    public void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
        super.onItemsAdded(recyclerView, i, i2);
        updateDirtyPosition(i);
    }

    public void onItemsUpdated(RecyclerView recyclerView, int i, int i2, Object obj) {
        super.onItemsUpdated(recyclerView, i, i2, obj);
        updateDirtyPosition(i);
    }

    public void onItemsUpdated(RecyclerView recyclerView, int i, int i2) {
        super.onItemsUpdated(recyclerView, i, i2);
        updateDirtyPosition(i);
    }

    public void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
        super.onItemsRemoved(recyclerView, i, i2);
        updateDirtyPosition(i);
    }

    public void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
        super.onItemsMoved(recyclerView, i, i2, i3);
        updateDirtyPosition(Math.min(i, i2));
    }

    private void updateDirtyPosition(int i) {
        int findFirstVisibleItemPosition = findFirstVisibleItemPosition();
        int findLastVisibleItemPosition = findLastVisibleItemPosition();
        if (i < findLastVisibleItemPosition) {
            int childCount = getChildCount();
            this.mFlexboxHelper.ensureMeasureSpecCache(childCount);
            this.mFlexboxHelper.ensureMeasuredSizeCache(childCount);
            this.mFlexboxHelper.ensureIndexToFlexLine(childCount);
            if (i < this.mFlexboxHelper.mIndexToFlexLine.length) {
                this.mDirtyPosition = i;
                View childClosestToStart = getChildClosestToStart();
                if (childClosestToStart != null) {
                    if (findFirstVisibleItemPosition > i || i > findLastVisibleItemPosition) {
                        this.mPendingScrollPosition = getPosition(childClosestToStart);
                        if (isMainAxisDirectionHorizontal() != 0 || this.mIsRtl == 0) {
                            this.mPendingScrollPositionOffset = this.mOrientationHelper.getDecoratedStart(childClosestToStart) - this.mOrientationHelper.getStartAfterPadding();
                        } else {
                            this.mPendingScrollPositionOffset = this.mOrientationHelper.getDecoratedEnd(childClosestToStart) + this.mOrientationHelper.getEndPadding();
                        }
                    }
                }
            }
        }
    }

    public void onLayoutChildren(Recycler recycler, State state) {
        this.mRecycler = recycler;
        this.mState = state;
        int itemCount = state.getItemCount();
        if (itemCount != 0 || !state.isPreLayout()) {
            int access$1000;
            resolveLayoutDirection();
            ensureOrientationHelper();
            ensureLayoutState();
            this.mFlexboxHelper.ensureMeasureSpecCache(itemCount);
            this.mFlexboxHelper.ensureMeasuredSizeCache(itemCount);
            this.mFlexboxHelper.ensureIndexToFlexLine(itemCount);
            this.mLayoutState.mShouldRecycle = false;
            SavedState savedState = this.mPendingSavedState;
            if (savedState != null && savedState.hasValidAnchor(itemCount)) {
                this.mPendingScrollPosition = this.mPendingSavedState.mAnchorPosition;
            }
            if (!(this.mAnchorInfo.mValid && this.mPendingScrollPosition == -1 && this.mPendingSavedState == null)) {
                this.mAnchorInfo.reset();
                updateAnchorInfoForLayout(state, this.mAnchorInfo);
                this.mAnchorInfo.mValid = true;
            }
            detachAndScrapAttachedViews(recycler);
            if (this.mAnchorInfo.mLayoutFromEnd) {
                updateLayoutStateToFillStart(this.mAnchorInfo, false, true);
            } else {
                updateLayoutStateToFillEnd(this.mAnchorInfo, false, true);
            }
            updateFlexLines(itemCount);
            if (this.mAnchorInfo.mLayoutFromEnd) {
                fill(recycler, state, this.mLayoutState);
                itemCount = this.mLayoutState.mOffset;
                updateLayoutStateToFillEnd(this.mAnchorInfo, true, false);
                fill(recycler, state, this.mLayoutState);
                access$1000 = this.mLayoutState.mOffset;
            } else {
                fill(recycler, state, this.mLayoutState);
                access$1000 = this.mLayoutState.mOffset;
                updateLayoutStateToFillStart(this.mAnchorInfo, true, false);
                fill(recycler, state, this.mLayoutState);
                itemCount = this.mLayoutState.mOffset;
            }
            if (getChildCount() > 0) {
                if (this.mAnchorInfo.mLayoutFromEnd) {
                    fixLayoutStartGap(itemCount + fixLayoutEndGap(access$1000, recycler, state, true), recycler, state, false);
                } else {
                    fixLayoutEndGap(access$1000 + fixLayoutStartGap(itemCount, recycler, state, true), recycler, state, false);
                }
            }
        }
    }

    private int fixLayoutStartGap(int i, Recycler recycler, State state, boolean z) {
        int startAfterPadding;
        if (isMainAxisDirectionHorizontal() || !this.mIsRtl) {
            startAfterPadding = i - this.mOrientationHelper.getStartAfterPadding();
            if (startAfterPadding <= 0) {
                return 0;
            }
            recycler = -handleScrollingCrossAxis(startAfterPadding, recycler, state);
        } else {
            startAfterPadding = this.mOrientationHelper.getEndAfterPadding() - i;
            if (startAfterPadding <= 0) {
                return 0;
            }
            recycler = handleScrollingCrossAxis(-startAfterPadding, recycler, state);
        }
        i += recycler;
        if (z) {
            i -= this.mOrientationHelper.getStartAfterPadding();
            if (i > 0) {
                this.mOrientationHelper.offsetChildren(-i);
                recycler -= i;
            }
        }
        return recycler;
    }

    private int fixLayoutEndGap(int i, Recycler recycler, State state, boolean z) {
        Object obj = (isMainAxisDirectionHorizontal() || !this.mIsRtl) ? null : 1;
        int startAfterPadding;
        if (obj != null) {
            startAfterPadding = i - this.mOrientationHelper.getStartAfterPadding();
            if (startAfterPadding <= 0) {
                return 0;
            }
            recycler = handleScrollingCrossAxis(startAfterPadding, recycler, state);
        } else {
            startAfterPadding = this.mOrientationHelper.getEndAfterPadding() - i;
            if (startAfterPadding <= 0) {
                return 0;
            }
            recycler = -handleScrollingCrossAxis(-startAfterPadding, recycler, state);
        }
        i += recycler;
        if (z) {
            state = this.mOrientationHelper.getEndAfterPadding() - i;
            if (state > null) {
                this.mOrientationHelper.offsetChildren(state);
                return state + recycler;
            }
        }
        return recycler;
    }

    private void updateFlexLines(int i) {
        int i2;
        int makeMeasureSpec = MeasureSpec.makeMeasureSpec(getWidth(), getWidthMode());
        int makeMeasureSpec2 = MeasureSpec.makeMeasureSpec(getHeight(), getHeightMode());
        int width = getWidth();
        int height = getHeight();
        Object obj = 1;
        if (isMainAxisDirectionHorizontal()) {
            i2 = this.mLastWidth;
            if (i2 == Integer.MIN_VALUE || i2 == width) {
                obj = null;
            }
            if (this.mLayoutState.mInfinite) {
                i2 = this.mContext.getResources().getDisplayMetrics().heightPixels;
            } else {
                i2 = this.mLayoutState.mAvailable;
            }
        } else {
            i2 = this.mLastHeight;
            if (i2 == Integer.MIN_VALUE || i2 == height) {
                obj = null;
            }
            if (this.mLayoutState.mInfinite) {
                i2 = this.mContext.getResources().getDisplayMetrics().widthPixels;
            } else {
                i2 = this.mLayoutState.mAvailable;
            }
        }
        int i3 = i2;
        this.mLastWidth = width;
        this.mLastHeight = height;
        if (this.mDirtyPosition != -1 || (this.mPendingScrollPosition == -1 && r5 == null)) {
            width = this.mDirtyPosition;
            int min = width != -1 ? Math.min(width, this.mAnchorInfo.mPosition) : this.mAnchorInfo.mPosition;
            this.mFlexLinesResult.reset();
            if (isMainAxisDirectionHorizontal()) {
                if (this.mFlexLines.size() > 0) {
                    this.mFlexboxHelper.clearFlexLines(this.mFlexLines, min);
                    this.mFlexboxHelper.calculateFlexLines(this.mFlexLinesResult, makeMeasureSpec, makeMeasureSpec2, i3, min, this.mAnchorInfo.mPosition, this.mFlexLines);
                } else {
                    this.mFlexboxHelper.ensureIndexToFlexLine(i);
                    this.mFlexboxHelper.calculateHorizontalFlexLines(this.mFlexLinesResult, makeMeasureSpec, makeMeasureSpec2, i3, 0, this.mFlexLines);
                }
            } else if (this.mFlexLines.size() > 0) {
                this.mFlexboxHelper.clearFlexLines(this.mFlexLines, min);
                this.mFlexboxHelper.calculateFlexLines(this.mFlexLinesResult, makeMeasureSpec2, makeMeasureSpec, i3, min, this.mAnchorInfo.mPosition, this.mFlexLines);
            } else {
                this.mFlexboxHelper.ensureIndexToFlexLine(i);
                this.mFlexboxHelper.calculateVerticalFlexLines(this.mFlexLinesResult, makeMeasureSpec, makeMeasureSpec2, i3, 0, this.mFlexLines);
            }
            this.mFlexLines = this.mFlexLinesResult.mFlexLines;
            this.mFlexboxHelper.determineMainSize(makeMeasureSpec, makeMeasureSpec2, min);
            this.mFlexboxHelper.stretchViews(min);
        } else if (this.mAnchorInfo.mLayoutFromEnd == 0) {
            this.mFlexLines.clear();
            this.mFlexLinesResult.reset();
            if (isMainAxisDirectionHorizontal() != 0) {
                this.mFlexboxHelper.calculateHorizontalFlexLinesToIndex(this.mFlexLinesResult, makeMeasureSpec, makeMeasureSpec2, i3, this.mAnchorInfo.mPosition, this.mFlexLines);
            } else {
                this.mFlexboxHelper.calculateVerticalFlexLinesToIndex(this.mFlexLinesResult, makeMeasureSpec, makeMeasureSpec2, i3, this.mAnchorInfo.mPosition, this.mFlexLines);
            }
            this.mFlexLines = this.mFlexLinesResult.mFlexLines;
            this.mFlexboxHelper.determineMainSize(makeMeasureSpec, makeMeasureSpec2);
            this.mFlexboxHelper.stretchViews();
            i = this.mAnchorInfo;
            i.mFlexLinePosition = this.mFlexboxHelper.mIndexToFlexLine[i.mPosition];
            this.mLayoutState.mFlexLinePosition = this.mAnchorInfo.mFlexLinePosition;
        }
    }

    public void onLayoutCompleted(State state) {
        super.onLayoutCompleted(state);
        this.mPendingSavedState = null;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mDirtyPosition = -1;
        this.mAnchorInfo.reset();
        this.mViewCache.clear();
    }

    boolean isLayoutRtl() {
        return this.mIsRtl;
    }

    private void resolveLayoutDirection() {
        int layoutDirection = getLayoutDirection();
        int i = this.mFlexDirection;
        boolean z = false;
        if (i == 0) {
            this.mIsRtl = layoutDirection == 1;
            if (this.mFlexWrap == 2) {
                z = true;
            }
            this.mFromBottomToTop = z;
        } else if (i == 1) {
            this.mIsRtl = layoutDirection != 1;
            if (this.mFlexWrap == 2) {
                z = true;
            }
            this.mFromBottomToTop = z;
        } else if (i == 2) {
            this.mIsRtl = layoutDirection == 1;
            if (this.mFlexWrap == 2) {
                this.mIsRtl ^= true;
            }
            this.mFromBottomToTop = false;
        } else if (i != 3) {
            this.mIsRtl = false;
            this.mFromBottomToTop = false;
        } else {
            if (layoutDirection == 1) {
                z = true;
            }
            this.mIsRtl = z;
            if (this.mFlexWrap == 2) {
                this.mIsRtl ^= true;
            }
            this.mFromBottomToTop = true;
        }
    }

    private void updateAnchorInfoForLayout(State state, AnchorInfo anchorInfo) {
        if (!updateAnchorFromPendingState(state, anchorInfo, this.mPendingSavedState) && updateAnchorFromChildren(state, anchorInfo) == null) {
            anchorInfo.assignCoordinateFromPadding();
            anchorInfo.mPosition = 0;
            anchorInfo.mFlexLinePosition = 0;
        }
    }

    private boolean updateAnchorFromPendingState(State state, AnchorInfo anchorInfo, SavedState savedState) {
        boolean z = false;
        if (!state.isPreLayout()) {
            int i = this.mPendingScrollPosition;
            if (i != -1) {
                if (i >= 0) {
                    if (i < state.getItemCount()) {
                        anchorInfo.mPosition = this.mPendingScrollPosition;
                        anchorInfo.mFlexLinePosition = this.mFlexboxHelper.mIndexToFlexLine[anchorInfo.mPosition];
                        SavedState savedState2 = this.mPendingSavedState;
                        if (savedState2 != null && savedState2.hasValidAnchor(state.getItemCount()) != null) {
                            anchorInfo.mCoordinate = this.mOrientationHelper.getStartAfterPadding() + savedState.mAnchorOffset;
                            anchorInfo.mAssignedFromSavedState = true;
                            anchorInfo.mFlexLinePosition = -1;
                            return true;
                        } else if (this.mPendingScrollPositionOffset == -2147483648) {
                            state = findViewByPosition(this.mPendingScrollPosition);
                            if (state == null) {
                                if (getChildCount() > null) {
                                    if (this.mPendingScrollPosition < getPosition(getChildAt(0))) {
                                        z = true;
                                    }
                                    anchorInfo.mLayoutFromEnd = z;
                                }
                                anchorInfo.assignCoordinateFromPadding();
                            } else if (this.mOrientationHelper.getDecoratedMeasurement(state) > this.mOrientationHelper.getTotalSpace()) {
                                anchorInfo.assignCoordinateFromPadding();
                                return true;
                            } else if (this.mOrientationHelper.getDecoratedStart(state) - this.mOrientationHelper.getStartAfterPadding() < null) {
                                anchorInfo.mCoordinate = this.mOrientationHelper.getStartAfterPadding();
                                anchorInfo.mLayoutFromEnd = false;
                                return true;
                            } else if (this.mOrientationHelper.getEndAfterPadding() - this.mOrientationHelper.getDecoratedEnd(state) < null) {
                                anchorInfo.mCoordinate = this.mOrientationHelper.getEndAfterPadding();
                                anchorInfo.mLayoutFromEnd = true;
                                return true;
                            } else {
                                if (anchorInfo.mLayoutFromEnd != null) {
                                    state = this.mOrientationHelper.getDecoratedEnd(state) + this.mOrientationHelper.getTotalSpaceChange();
                                } else {
                                    state = this.mOrientationHelper.getDecoratedStart(state);
                                }
                                anchorInfo.mCoordinate = state;
                            }
                            return true;
                        } else {
                            if (isMainAxisDirectionHorizontal() != null || this.mIsRtl == null) {
                                anchorInfo.mCoordinate = this.mOrientationHelper.getStartAfterPadding() + this.mPendingScrollPositionOffset;
                            } else {
                                anchorInfo.mCoordinate = this.mPendingScrollPositionOffset - this.mOrientationHelper.getEndPadding();
                            }
                            return true;
                        }
                    }
                }
                this.mPendingScrollPosition = -1;
                this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
            }
        }
        return false;
    }

    private boolean updateAnchorFromChildren(State state, AnchorInfo anchorInfo) {
        boolean z = false;
        if (getChildCount() == 0) {
            return false;
        }
        View findLastReferenceChild;
        if (anchorInfo.mLayoutFromEnd) {
            findLastReferenceChild = findLastReferenceChild(state.getItemCount());
        } else {
            findLastReferenceChild = findFirstReferenceChild(state.getItemCount());
        }
        if (findLastReferenceChild == null) {
            return false;
        }
        anchorInfo.assignFromView(findLastReferenceChild);
        if (state.isPreLayout() == null && supportsPredictiveItemAnimations() != null) {
            if (this.mOrientationHelper.getDecoratedStart(findLastReferenceChild) >= this.mOrientationHelper.getEndAfterPadding() || this.mOrientationHelper.getDecoratedEnd(findLastReferenceChild) < this.mOrientationHelper.getStartAfterPadding()) {
                z = true;
            }
            if (z) {
                if (anchorInfo.mLayoutFromEnd != null) {
                    state = this.mOrientationHelper.getEndAfterPadding();
                } else {
                    state = this.mOrientationHelper.getStartAfterPadding();
                }
                anchorInfo.mCoordinate = state;
            }
        }
        return true;
    }

    private View findFirstReferenceChild(int i) {
        i = findReferenceChild(0, getChildCount(), i);
        if (i == 0) {
            return null;
        }
        int i2 = this.mFlexboxHelper.mIndexToFlexLine[getPosition(i)];
        if (i2 == -1) {
            return null;
        }
        return findFirstReferenceViewInLine(i, (FlexLine) this.mFlexLines.get(i2));
    }

    private View findLastReferenceChild(int i) {
        i = findReferenceChild(getChildCount() - 1, -1, i);
        if (i == 0) {
            return 0;
        }
        return findLastReferenceViewInLine(i, (FlexLine) this.mFlexLines.get(this.mFlexboxHelper.mIndexToFlexLine[getPosition(i)]));
    }

    private View findReferenceChild(int i, int i2, int i3) {
        ensureOrientationHelper();
        ensureLayoutState();
        int startAfterPadding = this.mOrientationHelper.getStartAfterPadding();
        int endAfterPadding = this.mOrientationHelper.getEndAfterPadding();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View childAt = getChildAt(i);
            int position = getPosition(childAt);
            if (position >= 0 && position < i3) {
                if (!((androidx.recyclerview.widget.RecyclerView.LayoutParams) childAt.getLayoutParams()).isItemRemoved()) {
                    if (this.mOrientationHelper.getDecoratedStart(childAt) >= startAfterPadding) {
                        if (this.mOrientationHelper.getDecoratedEnd(childAt) <= endAfterPadding) {
                            return childAt;
                        }
                    }
                    if (view == null) {
                        view = childAt;
                    }
                } else if (view2 == null) {
                    view2 = childAt;
                }
            }
            i += i4;
        }
        if (view == null) {
            view = view2;
        }
        return view;
    }

    private View getChildClosestToStart() {
        return getChildAt(0);
    }

    private int fill(Recycler recycler, State state, LayoutState layoutState) {
        if (layoutState.mScrollingOffset != Integer.MIN_VALUE) {
            if (layoutState.mAvailable < 0) {
                layoutState.mScrollingOffset = layoutState.mScrollingOffset + layoutState.mAvailable;
            }
            recycleByLayoutState(recycler, layoutState);
        }
        int access$1200 = layoutState.mAvailable;
        int access$12002 = layoutState.mAvailable;
        int i = 0;
        boolean isMainAxisDirectionHorizontal = isMainAxisDirectionHorizontal();
        while (true) {
            if ((access$12002 > 0 || this.mLayoutState.mInfinite) && layoutState.hasMore(state, this.mFlexLines)) {
                FlexLine flexLine = (FlexLine) this.mFlexLines.get(layoutState.mFlexLinePosition);
                layoutState.mPosition = flexLine.mFirstIndex;
                i += layoutFlexLine(flexLine, layoutState);
                if (isMainAxisDirectionHorizontal || !this.mIsRtl) {
                    layoutState.mOffset = layoutState.mOffset + (flexLine.getCrossSize() * layoutState.mLayoutDirection);
                } else {
                    layoutState.mOffset = layoutState.mOffset - (flexLine.getCrossSize() * layoutState.mLayoutDirection);
                }
                access$12002 -= flexLine.getCrossSize();
            }
        }
        layoutState.mAvailable = layoutState.mAvailable - i;
        if (layoutState.mScrollingOffset != -2147483648) {
            layoutState.mScrollingOffset = layoutState.mScrollingOffset + i;
            if (layoutState.mAvailable < null) {
                layoutState.mScrollingOffset = layoutState.mScrollingOffset + layoutState.mAvailable;
            }
            recycleByLayoutState(recycler, layoutState);
        }
        return access$1200 - layoutState.mAvailable;
    }

    private void recycleByLayoutState(Recycler recycler, LayoutState layoutState) {
        if (layoutState.mShouldRecycle) {
            if (layoutState.mLayoutDirection == -1) {
                recycleFlexLinesFromEnd(recycler, layoutState);
            } else {
                recycleFlexLinesFromStart(recycler, layoutState);
            }
        }
    }

    private void recycleFlexLinesFromStart(Recycler recycler, LayoutState layoutState) {
        if (layoutState.mScrollingOffset >= 0) {
            int childCount = getChildCount();
            if (childCount != 0) {
                int i = this.mFlexboxHelper.mIndexToFlexLine[getPosition(getChildAt(0))];
                if (i != -1) {
                    FlexLine flexLine = (FlexLine) this.mFlexLines.get(i);
                    int i2 = i;
                    i = 0;
                    int i3 = -1;
                    while (i < childCount) {
                        View childAt = getChildAt(i);
                        if (!canViewBeRecycledFromStart(childAt, layoutState.mScrollingOffset)) {
                            break;
                        }
                        if (flexLine.mLastIndex == getPosition(childAt)) {
                            if (i2 >= this.mFlexLines.size() - 1) {
                                break;
                            }
                            i2 += layoutState.mLayoutDirection;
                            flexLine = (FlexLine) this.mFlexLines.get(i2);
                            i3 = i;
                        }
                        i++;
                    }
                    i = i3;
                    recycleChildren(recycler, 0, i);
                }
            }
        }
    }

    private boolean canViewBeRecycledFromStart(View view, int i) {
        boolean z = true;
        if (isMainAxisDirectionHorizontal() || !this.mIsRtl) {
            if (this.mOrientationHelper.getDecoratedEnd(view) > i) {
                z = false;
            }
            return z;
        }
        if (this.mOrientationHelper.getEnd() - this.mOrientationHelper.getDecoratedStart(view) > i) {
            z = false;
        }
        return z;
    }

    private void recycleFlexLinesFromEnd(Recycler recycler, LayoutState layoutState) {
        if (layoutState.mScrollingOffset >= 0) {
            this.mOrientationHelper.getEnd();
            layoutState.mScrollingOffset;
            int childCount = getChildCount();
            if (childCount != 0) {
                int i = childCount - 1;
                int i2 = this.mFlexboxHelper.mIndexToFlexLine[getPosition(getChildAt(i))];
                if (i2 != -1) {
                    FlexLine flexLine = (FlexLine) this.mFlexLines.get(i2);
                    int i3 = childCount;
                    childCount = i;
                    while (childCount >= 0) {
                        View childAt = getChildAt(childCount);
                        if (!canViewBeRecycledFromEnd(childAt, layoutState.mScrollingOffset)) {
                            break;
                        }
                        if (flexLine.mFirstIndex == getPosition(childAt)) {
                            if (i2 <= 0) {
                                break;
                            }
                            i2 += layoutState.mLayoutDirection;
                            flexLine = (FlexLine) this.mFlexLines.get(i2);
                            i3 = childCount;
                        }
                        childCount--;
                    }
                    childCount = i3;
                    recycleChildren(recycler, childCount, i);
                }
            }
        }
    }

    private boolean canViewBeRecycledFromEnd(View view, int i) {
        boolean z = true;
        if (isMainAxisDirectionHorizontal() || !this.mIsRtl) {
            if (this.mOrientationHelper.getDecoratedStart(view) < this.mOrientationHelper.getEnd() - i) {
                z = false;
            }
            return z;
        }
        if (this.mOrientationHelper.getDecoratedEnd(view) > i) {
            z = false;
        }
        return z;
    }

    private void recycleChildren(Recycler recycler, int i, int i2) {
        while (i2 >= i) {
            removeAndRecycleViewAt(i2, recycler);
            i2--;
        }
    }

    private int layoutFlexLine(FlexLine flexLine, LayoutState layoutState) {
        if (isMainAxisDirectionHorizontal()) {
            return layoutFlexLineMainAxisHorizontal(flexLine, layoutState);
        }
        return layoutFlexLineMainAxisVertical(flexLine, layoutState);
    }

    private int layoutFlexLineMainAxisHorizontal(FlexLine flexLine, LayoutState layoutState) {
        float f;
        float f2;
        float f3;
        float max;
        int itemCount;
        int i;
        MarginLayoutParams marginLayoutParams;
        float leftDecorationWidth;
        float rightDecorationWidth;
        int topDecorationHeight;
        MarginLayoutParams marginLayoutParams2;
        LayoutManager layoutManager = this;
        FlexLine flexLine2 = flexLine;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int width = getWidth();
        int access$1000 = layoutState.mOffset;
        if (layoutState.mLayoutDirection == -1) {
            access$1000 -= flexLine2.mCrossSize;
        }
        int i2 = access$1000;
        int access$2200 = layoutState.mPosition;
        access$1000 = layoutManager.mJustifyContent;
        int i3 = 1;
        View flexItemAt;
        if (access$1000 != 0) {
            if (access$1000 == 1) {
                access$1000 = flexLine2.mMainSize;
                f = (float) (access$1000 - paddingLeft);
                f2 = 0.0f;
                float f4 = (float) ((width - access$1000) + paddingRight);
                f3 = f;
                f = f4;
            } else if (access$1000 == 2) {
                f = (float) paddingLeft;
                access$1000 = flexLine2.mMainSize;
                f += ((float) (width - access$1000)) / 2.0f;
                f3 = ((float) (width - paddingRight)) - (((float) (width - access$1000)) / 2.0f);
            } else if (access$1000 == 3) {
                f = (float) paddingLeft;
                access$1000 = flexLine2.mItemCount;
                f2 = ((float) (width - flexLine2.mMainSize)) / (access$1000 != 1 ? (float) (access$1000 - 1) : 1.0f);
                f3 = (float) (width - paddingRight);
            } else if (access$1000 == 4) {
                access$1000 = flexLine2.mItemCount;
                f2 = access$1000 != 0 ? ((float) (width - flexLine2.mMainSize)) / ((float) access$1000) : 0.0f;
                float f5 = f2 / 2.0f;
                f = ((float) paddingLeft) + f5;
                f3 = ((float) (width - paddingRight)) - f5;
            } else if (access$1000 == 5) {
                access$1000 = flexLine2.mItemCount;
                f2 = access$1000 != 0 ? ((float) (width - flexLine2.mMainSize)) / ((float) (access$1000 + 1)) : 0.0f;
                f = ((float) paddingLeft) + f2;
                f3 = ((float) (width - paddingRight)) - f2;
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Invalid justifyContent is set: ");
                stringBuilder.append(layoutManager.mJustifyContent);
                throw new IllegalStateException(stringBuilder.toString());
            }
            f -= (float) layoutManager.mAnchorInfo.mPerpendicularCoordinate;
            f3 -= (float) layoutManager.mAnchorInfo.mPerpendicularCoordinate;
            max = Math.max(f2, 0.0f);
            width = 0;
            itemCount = flexLine.getItemCount();
            i = access$2200;
            while (i < access$2200 + itemCount) {
                flexItemAt = getFlexItemAt(i);
                if (flexItemAt == null) {
                    if (layoutState.mLayoutDirection != i3) {
                        calculateItemDecorationsForChild(flexItemAt, TEMP_RECT);
                        addView(flexItemAt);
                    } else {
                        calculateItemDecorationsForChild(flexItemAt, TEMP_RECT);
                        addView(flexItemAt, width);
                        width++;
                    }
                    int i4 = width;
                    FlexboxHelper flexboxHelper = layoutManager.mFlexboxHelper;
                    long j = flexboxHelper.mMeasureSpecCache[i];
                    width = flexboxHelper.extractLowerInt(j);
                    access$1000 = layoutManager.mFlexboxHelper.extractHigherInt(j);
                    marginLayoutParams = (LayoutParams) flexItemAt.getLayoutParams();
                    if (shouldMeasureChild(flexItemAt, width, access$1000, marginLayoutParams)) {
                        flexItemAt.measure(width, access$1000);
                    }
                    leftDecorationWidth = f + ((float) (marginLayoutParams.leftMargin + getLeftDecorationWidth(flexItemAt)));
                    rightDecorationWidth = f3 - ((float) (marginLayoutParams.rightMargin + getRightDecorationWidth(flexItemAt)));
                    topDecorationHeight = i2 + getTopDecorationHeight(flexItemAt);
                    if (layoutManager.mIsRtl) {
                        marginLayoutParams2 = marginLayoutParams;
                        layoutManager.mFlexboxHelper.layoutSingleChildHorizontal(flexItemAt, flexLine, Math.round(leftDecorationWidth), topDecorationHeight, Math.round(leftDecorationWidth) + flexItemAt.getMeasuredWidth(), topDecorationHeight + flexItemAt.getMeasuredHeight());
                    } else {
                        marginLayoutParams2 = marginLayoutParams;
                        layoutManager.mFlexboxHelper.layoutSingleChildHorizontal(flexItemAt, flexLine, Math.round(rightDecorationWidth) - flexItemAt.getMeasuredWidth(), topDecorationHeight, Math.round(rightDecorationWidth), topDecorationHeight + flexItemAt.getMeasuredHeight());
                    }
                    width = i4;
                    f = leftDecorationWidth + (((float) ((flexItemAt.getMeasuredWidth() + marginLayoutParams2.rightMargin) + getRightDecorationWidth(flexItemAt))) + max);
                    f3 = rightDecorationWidth - (((float) ((flexItemAt.getMeasuredWidth() + marginLayoutParams2.leftMargin) + getLeftDecorationWidth(flexItemAt))) + max);
                }
                i++;
                i3 = 1;
            }
            layoutState.mFlexLinePosition = layoutState.mFlexLinePosition + layoutManager.mLayoutState.mLayoutDirection;
            return flexLine.getCrossSize();
        }
        f = (float) paddingLeft;
        f3 = (float) (width - paddingRight);
        f2 = 0.0f;
        f -= (float) layoutManager.mAnchorInfo.mPerpendicularCoordinate;
        f3 -= (float) layoutManager.mAnchorInfo.mPerpendicularCoordinate;
        max = Math.max(f2, 0.0f);
        width = 0;
        itemCount = flexLine.getItemCount();
        i = access$2200;
        while (i < access$2200 + itemCount) {
            flexItemAt = getFlexItemAt(i);
            if (flexItemAt == null) {
                if (layoutState.mLayoutDirection != i3) {
                    calculateItemDecorationsForChild(flexItemAt, TEMP_RECT);
                    addView(flexItemAt, width);
                    width++;
                } else {
                    calculateItemDecorationsForChild(flexItemAt, TEMP_RECT);
                    addView(flexItemAt);
                }
                int i42 = width;
                FlexboxHelper flexboxHelper2 = layoutManager.mFlexboxHelper;
                long j2 = flexboxHelper2.mMeasureSpecCache[i];
                width = flexboxHelper2.extractLowerInt(j2);
                access$1000 = layoutManager.mFlexboxHelper.extractHigherInt(j2);
                marginLayoutParams = (LayoutParams) flexItemAt.getLayoutParams();
                if (shouldMeasureChild(flexItemAt, width, access$1000, marginLayoutParams)) {
                    flexItemAt.measure(width, access$1000);
                }
                leftDecorationWidth = f + ((float) (marginLayoutParams.leftMargin + getLeftDecorationWidth(flexItemAt)));
                rightDecorationWidth = f3 - ((float) (marginLayoutParams.rightMargin + getRightDecorationWidth(flexItemAt)));
                topDecorationHeight = i2 + getTopDecorationHeight(flexItemAt);
                if (layoutManager.mIsRtl) {
                    marginLayoutParams2 = marginLayoutParams;
                    layoutManager.mFlexboxHelper.layoutSingleChildHorizontal(flexItemAt, flexLine, Math.round(leftDecorationWidth), topDecorationHeight, Math.round(leftDecorationWidth) + flexItemAt.getMeasuredWidth(), topDecorationHeight + flexItemAt.getMeasuredHeight());
                } else {
                    marginLayoutParams2 = marginLayoutParams;
                    layoutManager.mFlexboxHelper.layoutSingleChildHorizontal(flexItemAt, flexLine, Math.round(rightDecorationWidth) - flexItemAt.getMeasuredWidth(), topDecorationHeight, Math.round(rightDecorationWidth), topDecorationHeight + flexItemAt.getMeasuredHeight());
                }
                width = i42;
                f = leftDecorationWidth + (((float) ((flexItemAt.getMeasuredWidth() + marginLayoutParams2.rightMargin) + getRightDecorationWidth(flexItemAt))) + max);
                f3 = rightDecorationWidth - (((float) ((flexItemAt.getMeasuredWidth() + marginLayoutParams2.leftMargin) + getLeftDecorationWidth(flexItemAt))) + max);
            }
            i++;
            i3 = 1;
        }
        layoutState.mFlexLinePosition = layoutState.mFlexLinePosition + layoutManager.mLayoutState.mLayoutDirection;
        return flexLine.getCrossSize();
    }

    private int layoutFlexLineMainAxisVertical(FlexLine flexLine, LayoutState layoutState) {
        float f;
        float f2;
        float f3;
        float max;
        int itemCount;
        int i;
        View flexItemAt;
        float f4;
        LayoutParams layoutParams;
        float bottomDecorationHeight;
        boolean z;
        View view;
        LayoutManager layoutManager = this;
        FlexLine flexLine2 = flexLine;
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int access$1000 = layoutState.mOffset;
        int access$10002 = layoutState.mOffset;
        if (layoutState.mLayoutDirection == -1) {
            int i2 = flexLine2.mCrossSize;
            access$1000 -= i2;
            access$10002 += i2;
        }
        int i3 = access$1000;
        int i4 = access$10002;
        int access$2200 = layoutState.mPosition;
        access$1000 = layoutManager.mJustifyContent;
        int i5;
        int rightDecorationWidth;
        if (access$1000 != 0) {
            if (access$1000 == 1) {
                access$1000 = flexLine2.mMainSize;
                f = (float) (access$1000 - paddingTop);
                f2 = 0.0f;
                float f5 = (float) ((height - access$1000) + paddingBottom);
                f3 = f;
                f = f5;
            } else if (access$1000 == 2) {
                f = (float) paddingTop;
                access$1000 = flexLine2.mMainSize;
                f += ((float) (height - access$1000)) / 2.0f;
                f3 = ((float) (height - paddingBottom)) - (((float) (height - access$1000)) / 2.0f);
            } else if (access$1000 == 3) {
                f = (float) paddingTop;
                access$1000 = flexLine2.mItemCount;
                f2 = ((float) (height - flexLine2.mMainSize)) / (access$1000 != 1 ? (float) (access$1000 - 1) : 1.0f);
                f3 = (float) (height - paddingBottom);
            } else if (access$1000 == 4) {
                access$1000 = flexLine2.mItemCount;
                f2 = access$1000 != 0 ? ((float) (height - flexLine2.mMainSize)) / ((float) access$1000) : 0.0f;
                float f6 = f2 / 2.0f;
                f = ((float) paddingTop) + f6;
                f3 = ((float) (height - paddingBottom)) - f6;
            } else if (access$1000 == 5) {
                access$1000 = flexLine2.mItemCount;
                f2 = access$1000 != 0 ? ((float) (height - flexLine2.mMainSize)) / ((float) (access$1000 + 1)) : 0.0f;
                f = ((float) paddingTop) + f2;
                f3 = ((float) (height - paddingBottom)) - f2;
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Invalid justifyContent is set: ");
                stringBuilder.append(layoutManager.mJustifyContent);
                throw new IllegalStateException(stringBuilder.toString());
            }
            f -= (float) layoutManager.mAnchorInfo.mPerpendicularCoordinate;
            f3 -= (float) layoutManager.mAnchorInfo.mPerpendicularCoordinate;
            max = Math.max(f2, 0.0f);
            height = 0;
            itemCount = flexLine.getItemCount();
            i = access$2200;
            while (i < access$2200 + itemCount) {
                flexItemAt = getFlexItemAt(i);
                if (flexItemAt != null) {
                    i5 = i;
                    f4 = max;
                } else {
                    FlexboxHelper flexboxHelper = layoutManager.mFlexboxHelper;
                    f4 = max;
                    long j = flexboxHelper.mMeasureSpecCache[i];
                    access$1000 = flexboxHelper.extractLowerInt(j);
                    access$10002 = layoutManager.mFlexboxHelper.extractHigherInt(j);
                    layoutParams = (LayoutParams) flexItemAt.getLayoutParams();
                    if (shouldMeasureChild(flexItemAt, access$1000, access$10002, layoutParams)) {
                        flexItemAt.measure(access$1000, access$10002);
                    }
                    max = f + ((float) (layoutParams.topMargin + getTopDecorationHeight(flexItemAt)));
                    bottomDecorationHeight = f3 - ((float) (layoutParams.rightMargin + getBottomDecorationHeight(flexItemAt)));
                    if (layoutState.mLayoutDirection != 1) {
                        calculateItemDecorationsForChild(flexItemAt, TEMP_RECT);
                        addView(flexItemAt);
                    } else {
                        calculateItemDecorationsForChild(flexItemAt, TEMP_RECT);
                        addView(flexItemAt, height);
                        height++;
                    }
                    int i6 = height;
                    access$10002 = i3 + getLeftDecorationWidth(flexItemAt);
                    rightDecorationWidth = i4 - getRightDecorationWidth(flexItemAt);
                    z = layoutManager.mIsRtl;
                    if (z) {
                        view = flexItemAt;
                        i5 = i;
                        if (layoutManager.mFromBottomToTop) {
                            layoutManager.mFlexboxHelper.layoutSingleChildVertical(view, flexLine, z, access$10002, Math.round(max), access$10002 + view.getMeasuredWidth(), Math.round(max) + view.getMeasuredHeight());
                        } else {
                            layoutManager.mFlexboxHelper.layoutSingleChildVertical(view, flexLine, z, access$10002, Math.round(bottomDecorationHeight) - view.getMeasuredHeight(), access$10002 + view.getMeasuredWidth(), Math.round(bottomDecorationHeight));
                        }
                    } else if (layoutManager.mFromBottomToTop) {
                        view = flexItemAt;
                        i5 = i;
                        layoutManager.mFlexboxHelper.layoutSingleChildVertical(view, flexLine, z, rightDecorationWidth - view.getMeasuredWidth(), Math.round(max), rightDecorationWidth, Math.round(max) + view.getMeasuredHeight());
                    } else {
                        view = flexItemAt;
                        i5 = i;
                        layoutManager.mFlexboxHelper.layoutSingleChildVertical(flexItemAt, flexLine, z, rightDecorationWidth - flexItemAt.getMeasuredWidth(), Math.round(bottomDecorationHeight) - flexItemAt.getMeasuredHeight(), rightDecorationWidth, Math.round(bottomDecorationHeight));
                    }
                    View view2 = view;
                    f = max + (((float) ((view.getMeasuredHeight() + layoutParams.topMargin) + getBottomDecorationHeight(view2))) + f4);
                    height = i6;
                    f3 = bottomDecorationHeight - (((float) ((view2.getMeasuredHeight() + layoutParams.bottomMargin) + getTopDecorationHeight(view2))) + f4);
                }
                i = i5 + 1;
                max = f4;
            }
            layoutState.mFlexLinePosition = layoutState.mFlexLinePosition + layoutManager.mLayoutState.mLayoutDirection;
            return flexLine.getCrossSize();
        }
        f = (float) paddingTop;
        f3 = (float) (height - paddingBottom);
        f2 = 0.0f;
        f -= (float) layoutManager.mAnchorInfo.mPerpendicularCoordinate;
        f3 -= (float) layoutManager.mAnchorInfo.mPerpendicularCoordinate;
        max = Math.max(f2, 0.0f);
        height = 0;
        itemCount = flexLine.getItemCount();
        i = access$2200;
        while (i < access$2200 + itemCount) {
            flexItemAt = getFlexItemAt(i);
            if (flexItemAt != null) {
                FlexboxHelper flexboxHelper2 = layoutManager.mFlexboxHelper;
                f4 = max;
                long j2 = flexboxHelper2.mMeasureSpecCache[i];
                access$1000 = flexboxHelper2.extractLowerInt(j2);
                access$10002 = layoutManager.mFlexboxHelper.extractHigherInt(j2);
                layoutParams = (LayoutParams) flexItemAt.getLayoutParams();
                if (shouldMeasureChild(flexItemAt, access$1000, access$10002, layoutParams)) {
                    flexItemAt.measure(access$1000, access$10002);
                }
                max = f + ((float) (layoutParams.topMargin + getTopDecorationHeight(flexItemAt)));
                bottomDecorationHeight = f3 - ((float) (layoutParams.rightMargin + getBottomDecorationHeight(flexItemAt)));
                if (layoutState.mLayoutDirection != 1) {
                    calculateItemDecorationsForChild(flexItemAt, TEMP_RECT);
                    addView(flexItemAt, height);
                    height++;
                } else {
                    calculateItemDecorationsForChild(flexItemAt, TEMP_RECT);
                    addView(flexItemAt);
                }
                int i62 = height;
                access$10002 = i3 + getLeftDecorationWidth(flexItemAt);
                rightDecorationWidth = i4 - getRightDecorationWidth(flexItemAt);
                z = layoutManager.mIsRtl;
                if (z) {
                    view = flexItemAt;
                    i5 = i;
                    if (layoutManager.mFromBottomToTop) {
                        layoutManager.mFlexboxHelper.layoutSingleChildVertical(view, flexLine, z, access$10002, Math.round(max), access$10002 + view.getMeasuredWidth(), Math.round(max) + view.getMeasuredHeight());
                    } else {
                        layoutManager.mFlexboxHelper.layoutSingleChildVertical(view, flexLine, z, access$10002, Math.round(bottomDecorationHeight) - view.getMeasuredHeight(), access$10002 + view.getMeasuredWidth(), Math.round(bottomDecorationHeight));
                    }
                } else if (layoutManager.mFromBottomToTop) {
                    view = flexItemAt;
                    i5 = i;
                    layoutManager.mFlexboxHelper.layoutSingleChildVertical(view, flexLine, z, rightDecorationWidth - view.getMeasuredWidth(), Math.round(max), rightDecorationWidth, Math.round(max) + view.getMeasuredHeight());
                } else {
                    view = flexItemAt;
                    i5 = i;
                    layoutManager.mFlexboxHelper.layoutSingleChildVertical(flexItemAt, flexLine, z, rightDecorationWidth - flexItemAt.getMeasuredWidth(), Math.round(bottomDecorationHeight) - flexItemAt.getMeasuredHeight(), rightDecorationWidth, Math.round(bottomDecorationHeight));
                }
                View view22 = view;
                f = max + (((float) ((view.getMeasuredHeight() + layoutParams.topMargin) + getBottomDecorationHeight(view22))) + f4);
                height = i62;
                f3 = bottomDecorationHeight - (((float) ((view22.getMeasuredHeight() + layoutParams.bottomMargin) + getTopDecorationHeight(view22))) + f4);
            } else {
                i5 = i;
                f4 = max;
            }
            i = i5 + 1;
            max = f4;
        }
        layoutState.mFlexLinePosition = layoutState.mFlexLinePosition + layoutManager.mLayoutState.mLayoutDirection;
        return flexLine.getCrossSize();
    }

    public boolean isMainAxisDirectionHorizontal() {
        int i = this.mFlexDirection;
        if (i != 0) {
            return i == 1;
        } else {
            return true;
        }
    }

    private void updateLayoutStateToFillEnd(AnchorInfo anchorInfo, boolean z, boolean z2) {
        if (z2) {
            resolveInfiniteAmount();
        } else {
            this.mLayoutState.mInfinite = false;
        }
        if (isMainAxisDirectionHorizontal() || !this.mIsRtl) {
            this.mLayoutState.mAvailable = this.mOrientationHelper.getEndAfterPadding() - anchorInfo.mCoordinate;
        } else {
            this.mLayoutState.mAvailable = anchorInfo.mCoordinate - getPaddingRight();
        }
        this.mLayoutState.mPosition = anchorInfo.mPosition;
        this.mLayoutState.mItemDirection = 1;
        this.mLayoutState.mLayoutDirection = 1;
        this.mLayoutState.mOffset = anchorInfo.mCoordinate;
        this.mLayoutState.mScrollingOffset = Integer.MIN_VALUE;
        this.mLayoutState.mFlexLinePosition = anchorInfo.mFlexLinePosition;
        if (z && this.mFlexLines.size() > true && anchorInfo.mFlexLinePosition < false && anchorInfo.mFlexLinePosition < this.mFlexLines.size() - true) {
            FlexLine flexLine = (FlexLine) this.mFlexLines.get(anchorInfo.mFlexLinePosition);
            this.mLayoutState.mFlexLinePosition = this.mLayoutState.mFlexLinePosition + 1;
            z = this.mLayoutState;
            z.mPosition = z.mPosition + flexLine.getItemCount();
        }
    }

    private void updateLayoutStateToFillStart(AnchorInfo anchorInfo, boolean z, boolean z2) {
        if (z2) {
            resolveInfiniteAmount();
        } else {
            this.mLayoutState.mInfinite = false;
        }
        if (isMainAxisDirectionHorizontal() || !this.mIsRtl) {
            this.mLayoutState.mAvailable = anchorInfo.mCoordinate - this.mOrientationHelper.getStartAfterPadding();
        } else {
            this.mLayoutState.mAvailable = (this.mParent.getWidth() - anchorInfo.mCoordinate) - this.mOrientationHelper.getStartAfterPadding();
        }
        this.mLayoutState.mPosition = anchorInfo.mPosition;
        this.mLayoutState.mItemDirection = 1;
        this.mLayoutState.mLayoutDirection = -1;
        this.mLayoutState.mOffset = anchorInfo.mCoordinate;
        this.mLayoutState.mScrollingOffset = Integer.MIN_VALUE;
        this.mLayoutState.mFlexLinePosition = anchorInfo.mFlexLinePosition;
        if (z && anchorInfo.mFlexLinePosition <= false && this.mFlexLines.size() > anchorInfo.mFlexLinePosition) {
            FlexLine flexLine = (FlexLine) this.mFlexLines.get(anchorInfo.mFlexLinePosition);
            this.mLayoutState.mFlexLinePosition = this.mLayoutState.mFlexLinePosition - 1;
            z = this.mLayoutState;
            z.mPosition = z.mPosition - flexLine.getItemCount();
        }
    }

    private void resolveInfiniteAmount() {
        int heightMode;
        boolean z;
        if (isMainAxisDirectionHorizontal()) {
            heightMode = getHeightMode();
        } else {
            heightMode = getWidthMode();
        }
        LayoutState layoutState = this.mLayoutState;
        if (heightMode != 0) {
            if (heightMode != Integer.MIN_VALUE) {
                z = false;
                layoutState.mInfinite = z;
            }
        }
        z = true;
        layoutState.mInfinite = z;
    }

    private void ensureOrientationHelper() {
        if (this.mOrientationHelper == null) {
            if (isMainAxisDirectionHorizontal()) {
                if (this.mFlexWrap == 0) {
                    this.mOrientationHelper = OrientationHelper.createHorizontalHelper(this);
                    this.mSubOrientationHelper = OrientationHelper.createVerticalHelper(this);
                } else {
                    this.mOrientationHelper = OrientationHelper.createVerticalHelper(this);
                    this.mSubOrientationHelper = OrientationHelper.createHorizontalHelper(this);
                }
            } else if (this.mFlexWrap == 0) {
                this.mOrientationHelper = OrientationHelper.createVerticalHelper(this);
                this.mSubOrientationHelper = OrientationHelper.createHorizontalHelper(this);
            } else {
                this.mOrientationHelper = OrientationHelper.createHorizontalHelper(this);
                this.mSubOrientationHelper = OrientationHelper.createVerticalHelper(this);
            }
        }
    }

    private void ensureLayoutState() {
        if (this.mLayoutState == null) {
            this.mLayoutState = new LayoutState();
        }
    }

    public void scrollToPosition(int i) {
        this.mPendingScrollPosition = i;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        i = this.mPendingSavedState;
        if (i != 0) {
            i.invalidateAnchor();
        }
        requestLayout();
    }

    public void smoothScrollToPosition(RecyclerView recyclerView, State state, int i) {
        state = new LinearSmoothScroller(recyclerView.getContext());
        state.setTargetPosition(i);
        startSmoothScroll(state);
    }

    public boolean getRecycleChildrenOnDetach() {
        return this.mRecycleChildrenOnDetach;
    }

    public void setRecycleChildrenOnDetach(boolean z) {
        this.mRecycleChildrenOnDetach = z;
    }

    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.mParent = (View) recyclerView.getParent();
    }

    public void onDetachedFromWindow(RecyclerView recyclerView, Recycler recycler) {
        super.onDetachedFromWindow(recyclerView, recycler);
        if (this.mRecycleChildrenOnDetach != null) {
            removeAndRecycleAllViews(recycler);
            recycler.clear();
        }
    }

    public boolean canScrollHorizontally() {
        if (isMainAxisDirectionHorizontal()) {
            if (getWidth() <= this.mParent.getWidth()) {
                return false;
            }
        }
        return true;
    }

    public boolean canScrollVertically() {
        if (!isMainAxisDirectionHorizontal()) {
            if (getHeight() <= this.mParent.getHeight()) {
                return false;
            }
        }
        return true;
    }

    public int scrollHorizontallyBy(int i, Recycler recycler, State state) {
        if (isMainAxisDirectionHorizontal()) {
            i = handleScrollingMainAxis(i);
            recycler = this.mAnchorInfo;
            recycler.mPerpendicularCoordinate = recycler.mPerpendicularCoordinate + i;
            this.mSubOrientationHelper.offsetChildren(-i);
            return i;
        }
        i = handleScrollingCrossAxis(i, recycler, state);
        this.mViewCache.clear();
        return i;
    }

    public int scrollVerticallyBy(int i, Recycler recycler, State state) {
        if (isMainAxisDirectionHorizontal()) {
            i = handleScrollingCrossAxis(i, recycler, state);
            this.mViewCache.clear();
            return i;
        }
        i = handleScrollingMainAxis(i);
        recycler = this.mAnchorInfo;
        recycler.mPerpendicularCoordinate = recycler.mPerpendicularCoordinate + i;
        this.mSubOrientationHelper.offsetChildren(-i);
        return i;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int handleScrollingCrossAxis(int r7, androidx.recyclerview.widget.RecyclerView.Recycler r8, androidx.recyclerview.widget.RecyclerView.State r9) {
        /*
        r6 = this;
        r0 = r6.getChildCount();
        r1 = 0;
        if (r0 == 0) goto L_0x0059;
    L_0x0007:
        if (r7 != 0) goto L_0x000a;
    L_0x0009:
        goto L_0x0059;
    L_0x000a:
        r6.ensureOrientationHelper();
        r0 = r6.mLayoutState;
        r2 = 1;
        r0.mShouldRecycle = r2;
        r0 = r6.isMainAxisDirectionHorizontal();
        if (r0 != 0) goto L_0x001f;
    L_0x0019:
        r0 = r6.mIsRtl;
        if (r0 == 0) goto L_0x001f;
    L_0x001d:
        r0 = 1;
        goto L_0x0020;
    L_0x001f:
        r0 = 0;
    L_0x0020:
        r3 = -1;
        if (r0 == 0) goto L_0x0028;
    L_0x0023:
        if (r7 >= 0) goto L_0x0026;
    L_0x0025:
        goto L_0x002a;
    L_0x0026:
        r2 = -1;
        goto L_0x002a;
    L_0x0028:
        if (r7 <= 0) goto L_0x0026;
    L_0x002a:
        r3 = java.lang.Math.abs(r7);
        r6.updateLayoutState(r2, r3);
        r4 = r6.mLayoutState;
        r4 = r4.mScrollingOffset;
        r5 = r6.mLayoutState;
        r8 = r6.fill(r8, r9, r5);
        r4 = r4 + r8;
        if (r4 >= 0) goto L_0x0041;
    L_0x0040:
        return r1;
    L_0x0041:
        if (r0 == 0) goto L_0x0049;
    L_0x0043:
        if (r3 <= r4) goto L_0x004d;
    L_0x0045:
        r7 = -r2;
        r7 = r7 * r4;
        goto L_0x004d;
    L_0x0049:
        if (r3 <= r4) goto L_0x004d;
    L_0x004b:
        r7 = r2 * r4;
    L_0x004d:
        r8 = r6.mOrientationHelper;
        r9 = -r7;
        r8.offsetChildren(r9);
        r8 = r6.mLayoutState;
        r8.mLastScrollDelta = r7;
        return r7;
    L_0x0059:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.flexbox.FlexboxLayoutManager.handleScrollingCrossAxis(int, androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State):int");
    }

    private int handleScrollingMainAxis(int i) {
        int i2 = 0;
        if (getChildCount() != 0) {
            if (i != 0) {
                ensureOrientationHelper();
                boolean isMainAxisDirectionHorizontal = isMainAxisDirectionHorizontal();
                View view = this.mParent;
                int width = isMainAxisDirectionHorizontal ? view.getWidth() : view.getHeight();
                int width2 = isMainAxisDirectionHorizontal ? getWidth() : getHeight();
                if (getLayoutDirection() == 1) {
                    i2 = 1;
                }
                if (i2 != 0) {
                    i2 = Math.abs(i);
                    if (i < 0) {
                        i = Math.min((width2 + this.mAnchorInfo.mPerpendicularCoordinate) - width, i2);
                    } else {
                        if (this.mAnchorInfo.mPerpendicularCoordinate + i > 0) {
                            i = this.mAnchorInfo.mPerpendicularCoordinate;
                        }
                        return i;
                    }
                }
                if (i > 0) {
                    i = Math.min((width2 - this.mAnchorInfo.mPerpendicularCoordinate) - width, i);
                } else if (this.mAnchorInfo.mPerpendicularCoordinate + i < 0) {
                    i = this.mAnchorInfo.mPerpendicularCoordinate;
                }
                return i;
                i = -i;
                return i;
            }
        }
        return 0;
    }

    private void updateLayoutState(int i, int i2) {
        this.mLayoutState.mLayoutDirection = i;
        boolean isMainAxisDirectionHorizontal = isMainAxisDirectionHorizontal();
        int makeMeasureSpec = MeasureSpec.makeMeasureSpec(getWidth(), getWidthMode());
        int makeMeasureSpec2 = MeasureSpec.makeMeasureSpec(getHeight(), getHeightMode());
        int i3 = 0;
        Object obj = (isMainAxisDirectionHorizontal || !this.mIsRtl) ? null : 1;
        if (i == 1) {
            i = getChildAt(getChildCount() - 1);
            this.mLayoutState.mOffset = this.mOrientationHelper.getDecoratedEnd(i);
            int position = getPosition(i);
            i = findLastReferenceViewInLine(i, (FlexLine) this.mFlexLines.get(this.mFlexboxHelper.mIndexToFlexLine[position]));
            this.mLayoutState.mItemDirection = 1;
            LayoutState layoutState = this.mLayoutState;
            layoutState.mPosition = position + layoutState.mItemDirection;
            if (this.mFlexboxHelper.mIndexToFlexLine.length <= this.mLayoutState.mPosition) {
                this.mLayoutState.mFlexLinePosition = -1;
            } else {
                LayoutState layoutState2 = this.mLayoutState;
                layoutState2.mFlexLinePosition = this.mFlexboxHelper.mIndexToFlexLine[layoutState2.mPosition];
            }
            if (obj != null) {
                this.mLayoutState.mOffset = this.mOrientationHelper.getDecoratedStart(i);
                this.mLayoutState.mScrollingOffset = (-this.mOrientationHelper.getDecoratedStart(i)) + this.mOrientationHelper.getStartAfterPadding();
                i = this.mLayoutState;
                if (i.mScrollingOffset >= 0) {
                    i3 = this.mLayoutState.mScrollingOffset;
                }
                i.mScrollingOffset = i3;
            } else {
                this.mLayoutState.mOffset = this.mOrientationHelper.getDecoratedEnd(i);
                this.mLayoutState.mScrollingOffset = this.mOrientationHelper.getDecoratedEnd(i) - this.mOrientationHelper.getEndAfterPadding();
            }
            if ((this.mLayoutState.mFlexLinePosition == -1 || this.mLayoutState.mFlexLinePosition > this.mFlexLines.size() - 1) && this.mLayoutState.mPosition <= getFlexItemCount()) {
                position = i2 - this.mLayoutState.mScrollingOffset;
                this.mFlexLinesResult.reset();
                if (position > 0) {
                    if (isMainAxisDirectionHorizontal) {
                        this.mFlexboxHelper.calculateHorizontalFlexLines(this.mFlexLinesResult, makeMeasureSpec, makeMeasureSpec2, position, this.mLayoutState.mPosition, this.mFlexLines);
                    } else {
                        this.mFlexboxHelper.calculateVerticalFlexLines(this.mFlexLinesResult, makeMeasureSpec, makeMeasureSpec2, position, this.mLayoutState.mPosition, this.mFlexLines);
                    }
                    this.mFlexboxHelper.determineMainSize(makeMeasureSpec, makeMeasureSpec2, this.mLayoutState.mPosition);
                    this.mFlexboxHelper.stretchViews(this.mLayoutState.mPosition);
                }
            }
        } else {
            i = getChildAt(0);
            this.mLayoutState.mOffset = this.mOrientationHelper.getDecoratedStart(i);
            int position2 = getPosition(i);
            i = findFirstReferenceViewInLine(i, (FlexLine) this.mFlexLines.get(this.mFlexboxHelper.mIndexToFlexLine[position2]));
            this.mLayoutState.mItemDirection = 1;
            makeMeasureSpec = this.mFlexboxHelper.mIndexToFlexLine[position2];
            if (makeMeasureSpec == -1) {
                makeMeasureSpec = 0;
            }
            if (makeMeasureSpec > 0) {
                this.mLayoutState.mPosition = position2 - ((FlexLine) this.mFlexLines.get(makeMeasureSpec - 1)).getItemCount();
            } else {
                this.mLayoutState.mPosition = -1;
            }
            this.mLayoutState.mFlexLinePosition = makeMeasureSpec > 0 ? makeMeasureSpec - 1 : 0;
            if (obj != null) {
                this.mLayoutState.mOffset = this.mOrientationHelper.getDecoratedEnd(i);
                this.mLayoutState.mScrollingOffset = this.mOrientationHelper.getDecoratedEnd(i) - this.mOrientationHelper.getEndAfterPadding();
                i = this.mLayoutState;
                if (i.mScrollingOffset >= 0) {
                    i3 = this.mLayoutState.mScrollingOffset;
                }
                i.mScrollingOffset = i3;
            } else {
                this.mLayoutState.mOffset = this.mOrientationHelper.getDecoratedStart(i);
                this.mLayoutState.mScrollingOffset = (-this.mOrientationHelper.getDecoratedStart(i)) + this.mOrientationHelper.getStartAfterPadding();
            }
        }
        i = this.mLayoutState;
        i.mAvailable = i2 - i.mScrollingOffset;
    }

    private View findFirstReferenceViewInLine(View view, FlexLine flexLine) {
        boolean isMainAxisDirectionHorizontal = isMainAxisDirectionHorizontal();
        flexLine = flexLine.mItemCount;
        for (int i = 1; i < flexLine; i++) {
            View childAt = getChildAt(i);
            if (childAt != null) {
                if (childAt.getVisibility() != 8) {
                    if (!this.mIsRtl || isMainAxisDirectionHorizontal) {
                        if (this.mOrientationHelper.getDecoratedStart(view) <= this.mOrientationHelper.getDecoratedStart(childAt)) {
                        }
                    } else if (this.mOrientationHelper.getDecoratedEnd(view) < this.mOrientationHelper.getDecoratedEnd(childAt)) {
                    }
                    view = childAt;
                }
            }
        }
        return view;
    }

    private View findLastReferenceViewInLine(View view, FlexLine flexLine) {
        boolean isMainAxisDirectionHorizontal = isMainAxisDirectionHorizontal();
        int childCount = (getChildCount() - flexLine.mItemCount) - 1;
        for (int childCount2 = getChildCount() - 2; childCount2 > childCount; childCount2--) {
            flexLine = getChildAt(childCount2);
            if (flexLine != null) {
                if (flexLine.getVisibility() != 8) {
                    if (!this.mIsRtl || isMainAxisDirectionHorizontal) {
                        if (this.mOrientationHelper.getDecoratedEnd(view) >= this.mOrientationHelper.getDecoratedEnd(flexLine)) {
                        }
                    } else if (this.mOrientationHelper.getDecoratedStart(view) > this.mOrientationHelper.getDecoratedStart(flexLine)) {
                    }
                    view = flexLine;
                }
            }
        }
        return view;
    }

    public int computeHorizontalScrollExtent(State state) {
        return computeScrollExtent(state);
    }

    public int computeVerticalScrollExtent(State state) {
        return computeScrollExtent(state);
    }

    private int computeScrollExtent(State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        int itemCount = state.getItemCount();
        ensureOrientationHelper();
        View findFirstReferenceChild = findFirstReferenceChild(itemCount);
        View findLastReferenceChild = findLastReferenceChild(itemCount);
        if (!(state.getItemCount() == null || findFirstReferenceChild == null)) {
            if (findLastReferenceChild != null) {
                return Math.min(this.mOrientationHelper.getTotalSpace(), this.mOrientationHelper.getDecoratedEnd(findLastReferenceChild) - this.mOrientationHelper.getDecoratedStart(findFirstReferenceChild));
            }
        }
        return 0;
    }

    public int computeHorizontalScrollOffset(State state) {
        computeScrollOffset(state);
        return computeScrollOffset(state);
    }

    public int computeVerticalScrollOffset(State state) {
        return computeScrollOffset(state);
    }

    private int computeScrollOffset(State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        int itemCount = state.getItemCount();
        View findFirstReferenceChild = findFirstReferenceChild(itemCount);
        View findLastReferenceChild = findLastReferenceChild(itemCount);
        if (!(state.getItemCount() == null || findFirstReferenceChild == null)) {
            if (findLastReferenceChild != null) {
                state = getPosition(findFirstReferenceChild);
                int position = getPosition(findLastReferenceChild);
                itemCount = Math.abs(this.mOrientationHelper.getDecoratedEnd(findLastReferenceChild) - this.mOrientationHelper.getDecoratedStart(findFirstReferenceChild));
                int[] iArr = this.mFlexboxHelper.mIndexToFlexLine;
                state = iArr[state];
                if (state != null) {
                    if (state != -1) {
                        return Math.round((((float) state) * (((float) itemCount) / ((float) ((iArr[position] - state) + 1)))) + ((float) (this.mOrientationHelper.getStartAfterPadding() - this.mOrientationHelper.getDecoratedStart(findFirstReferenceChild))));
                    }
                }
            }
        }
        return 0;
    }

    public int computeHorizontalScrollRange(State state) {
        return computeScrollRange(state);
    }

    public int computeVerticalScrollRange(State state) {
        return computeScrollRange(state);
    }

    private int computeScrollRange(State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        int itemCount = state.getItemCount();
        View findFirstReferenceChild = findFirstReferenceChild(itemCount);
        View findLastReferenceChild = findLastReferenceChild(itemCount);
        if (!(state.getItemCount() == 0 || findFirstReferenceChild == null)) {
            if (findLastReferenceChild != null) {
                int findFirstVisibleItemPosition = findFirstVisibleItemPosition();
                return (int) ((((float) Math.abs(this.mOrientationHelper.getDecoratedEnd(findLastReferenceChild) - this.mOrientationHelper.getDecoratedStart(findFirstReferenceChild))) / ((float) ((findLastVisibleItemPosition() - findFirstVisibleItemPosition) + 1))) * ((float) state.getItemCount()));
            }
        }
        return 0;
    }

    private boolean shouldMeasureChild(View view, int i, int i2, androidx.recyclerview.widget.RecyclerView.LayoutParams layoutParams) {
        if (!(view.isLayoutRequested() || !isMeasurementCacheEnabled() || isMeasurementUpToDate(view.getWidth(), i, layoutParams.width) == 0)) {
            if (isMeasurementUpToDate(view.getHeight(), i2, layoutParams.height) != null) {
                return null;
            }
        }
        return true;
    }

    private static boolean isMeasurementUpToDate(int i, int i2, int i3) {
        int mode = MeasureSpec.getMode(i2);
        i2 = MeasureSpec.getSize(i2);
        boolean z = false;
        if (i3 > 0 && i != i3) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            if (i2 >= i) {
                z = true;
            }
            return z;
        } else if (mode == 0) {
            return true;
        } else {
            if (mode != 1073741824) {
                return false;
            }
            if (i2 == i) {
                z = true;
            }
            return z;
        }
    }

    private void clearFlexLines() {
        this.mFlexLines.clear();
        this.mAnchorInfo.reset();
        this.mAnchorInfo.mPerpendicularCoordinate = 0;
    }

    private int getChildLeft(View view) {
        return getDecoratedLeft(view) - ((androidx.recyclerview.widget.RecyclerView.LayoutParams) view.getLayoutParams()).leftMargin;
    }

    private int getChildRight(View view) {
        return getDecoratedRight(view) + ((androidx.recyclerview.widget.RecyclerView.LayoutParams) view.getLayoutParams()).rightMargin;
    }

    private int getChildTop(View view) {
        return getDecoratedTop(view) - ((androidx.recyclerview.widget.RecyclerView.LayoutParams) view.getLayoutParams()).topMargin;
    }

    private int getChildBottom(View view) {
        return getDecoratedBottom(view) + ((androidx.recyclerview.widget.RecyclerView.LayoutParams) view.getLayoutParams()).bottomMargin;
    }

    private boolean isViewVisible(View view, boolean z) {
        Object obj;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int height = getHeight() - getPaddingBottom();
        int childLeft = getChildLeft(view);
        int childTop = getChildTop(view);
        int childRight = getChildRight(view);
        view = getChildBottom(view);
        boolean z2 = true;
        Object obj2 = (paddingLeft > childLeft || width < childRight) ? null : 1;
        if (childLeft < width) {
            if (childRight < paddingLeft) {
                obj = null;
                Object obj3 = (paddingTop <= childTop || height < view) ? null : 1;
                if (childTop < height) {
                    if (view >= paddingTop) {
                        view = null;
                        if (z) {
                            if (obj != null || r11 == null) {
                                z2 = false;
                            }
                            return z2;
                        }
                        if (obj2 != null || obj3 == null) {
                            z2 = false;
                        }
                        return z2;
                    }
                }
                view = true;
                if (z) {
                    if (obj != null) {
                    }
                    z2 = false;
                    return z2;
                }
                if (obj2 != null) {
                }
                z2 = false;
                return z2;
            }
        }
        obj = 1;
        if (paddingTop <= childTop) {
        }
        if (childTop < height) {
            if (view >= paddingTop) {
                view = null;
                if (z) {
                    if (obj2 != null) {
                    }
                    z2 = false;
                    return z2;
                }
                if (obj != null) {
                }
                z2 = false;
                return z2;
            }
        }
        view = true;
        if (z) {
            if (obj != null) {
            }
            z2 = false;
            return z2;
        }
        if (obj2 != null) {
        }
        z2 = false;
        return z2;
    }

    public int findFirstVisibleItemPosition() {
        View findOneVisibleChild = findOneVisibleChild(0, getChildCount(), false);
        if (findOneVisibleChild == null) {
            return -1;
        }
        return getPosition(findOneVisibleChild);
    }

    public int findFirstCompletelyVisibleItemPosition() {
        View findOneVisibleChild = findOneVisibleChild(0, getChildCount(), true);
        if (findOneVisibleChild == null) {
            return -1;
        }
        return getPosition(findOneVisibleChild);
    }

    public int findLastVisibleItemPosition() {
        View findOneVisibleChild = findOneVisibleChild(getChildCount() - 1, -1, false);
        if (findOneVisibleChild == null) {
            return -1;
        }
        return getPosition(findOneVisibleChild);
    }

    public int findLastCompletelyVisibleItemPosition() {
        View findOneVisibleChild = findOneVisibleChild(getChildCount() - 1, -1, true);
        if (findOneVisibleChild == null) {
            return -1;
        }
        return getPosition(findOneVisibleChild);
    }

    private View findOneVisibleChild(int i, int i2, boolean z) {
        int i3 = i2 > i ? 1 : -1;
        while (i != i2) {
            View childAt = getChildAt(i);
            if (isViewVisible(childAt, z)) {
                return childAt;
            }
            i += i3;
        }
        return 0;
    }

    int getPositionToFlexLineIndex(int i) {
        return this.mFlexboxHelper.mIndexToFlexLine[i];
    }
}
