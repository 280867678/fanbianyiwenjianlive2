package com.slzhibo.library.ui.view.widget.magicindicator;

import android.util.SparseArray;
import android.util.SparseBooleanArray;

public class NavigatorHelper {
    private int mCurrentIndex;
    private SparseBooleanArray mDeselectedItems = new SparseBooleanArray();
    private int mLastIndex;
    private float mLastPositionOffsetSum;
    private SparseArray<Float> mLeavedPercents = new SparseArray();
    private OnNavigatorScrollListener mNavigatorScrollListener;
    private int mScrollState;
    private boolean mSkimOver;
    private int mTotalCount;

    public interface OnNavigatorScrollListener {
        void onDeselected(int i, int i2);

        void onEnter(int i, int i2, float f, boolean z);

        void onLeave(int i, int i2, float f, boolean z);

        void onSelected(int i, int i2);
    }

    public void onPageScrolled(int i, float f, int i2) {
        i2 = ((float) i) + f;
        boolean z = this.mLastPositionOffsetSum <= i2;
        if (this.mScrollState == 0) {
            for (i = 0; i < this.mTotalCount; i++) {
                if (i != this.mCurrentIndex) {
                    if (this.mDeselectedItems.get(i) == null) {
                        dispatchOnDeselected(i);
                    }
                    if (((Float) this.mLeavedPercents.get(i, Float.valueOf(0.0f))).floatValue() != 1.0f) {
                        dispatchOnLeave(i, 1.0f, false, true);
                    }
                }
            }
            dispatchOnEnter(this.mCurrentIndex, 1.0f, false, true);
            dispatchOnSelected(this.mCurrentIndex);
        } else if (i2 != this.mLastPositionOffsetSum) {
            Object obj;
            int i3 = i + 1;
            if (f == 0.0f && z) {
                i3 = i - 1;
                obj = null;
            } else {
                obj = 1;
            }
            for (int i4 = 0; i4 < this.mTotalCount; i4++) {
                if (i4 != i) {
                    if (i4 != i3) {
                        if (((Float) this.mLeavedPercents.get(i4, Float.valueOf(0.0f))).floatValue() != 1.0f) {
                            dispatchOnLeave(i4, 1.0f, z, true);
                        }
                    }
                }
            }
            float f2;
            if (obj == null) {
                f2 = 1.0f - f;
                dispatchOnLeave(i3, f2, true, false);
                dispatchOnEnter(i, f2, true, false);
            } else if (z) {
                dispatchOnLeave(i, f, true, false);
                dispatchOnEnter(i3, f, true, false);
            } else {
                f2 = 1.0f - f;
                dispatchOnLeave(i3, f2, false, false);
                dispatchOnEnter(i, f2, false, false);
            }
        } else {
            return;
        }
        this.mLastPositionOffsetSum = i2;
    }

    private void dispatchOnEnter(int i, float f, boolean z, boolean z2) {
        if (this.mSkimOver || i == this.mCurrentIndex || this.mScrollState == 1 || z2) {
            z2 = this.mNavigatorScrollListener;
            if (z2) {
                z2.onEnter(i, this.mTotalCount, f, z);
            }
            this.mLeavedPercents.put(i, Float.valueOf(true - f));
        }
    }

    private void dispatchOnLeave(int i, float f, boolean z, boolean z2) {
        if (!(this.mSkimOver || i == this.mLastIndex || this.mScrollState == 1)) {
            int i2 = this.mCurrentIndex;
            if ((!(i == i2 - 1 || i == i2 + 1) || ((Float) this.mLeavedPercents.get(i, Float.valueOf(0.0f))).floatValue() == 1.0f) && !z2) {
                return;
            }
        }
        z2 = this.mNavigatorScrollListener;
        if (z2) {
            z2.onLeave(i, this.mTotalCount, f, z);
        }
        this.mLeavedPercents.put(i, Float.valueOf(f));
    }

    private void dispatchOnSelected(int i) {
        OnNavigatorScrollListener onNavigatorScrollListener = this.mNavigatorScrollListener;
        if (onNavigatorScrollListener != null) {
            onNavigatorScrollListener.onSelected(i, this.mTotalCount);
        }
        this.mDeselectedItems.put(i, false);
    }

    private void dispatchOnDeselected(int i) {
        OnNavigatorScrollListener onNavigatorScrollListener = this.mNavigatorScrollListener;
        if (onNavigatorScrollListener != null) {
            onNavigatorScrollListener.onDeselected(i, this.mTotalCount);
        }
        this.mDeselectedItems.put(i, true);
    }

    public void onPageSelected(int i) {
        this.mLastIndex = this.mCurrentIndex;
        this.mCurrentIndex = i;
        dispatchOnSelected(this.mCurrentIndex);
        for (i = 0; i < this.mTotalCount; i++) {
            if (i != this.mCurrentIndex) {
                if (!this.mDeselectedItems.get(i)) {
                    dispatchOnDeselected(i);
                }
            }
        }
    }

    public void onPageScrollStateChanged(int i) {
        this.mScrollState = i;
    }

    public void setNavigatorScrollListener(OnNavigatorScrollListener onNavigatorScrollListener) {
        this.mNavigatorScrollListener = onNavigatorScrollListener;
    }

    public void setSkimOver(boolean z) {
        this.mSkimOver = z;
    }

    public int getTotalCount() {
        return this.mTotalCount;
    }

    public void setTotalCount(int i) {
        this.mTotalCount = i;
        this.mDeselectedItems.clear();
        this.mLeavedPercents.clear();
    }

    public int getCurrentIndex() {
        return this.mCurrentIndex;
    }

    public int getScrollState() {
        return this.mScrollState;
    }
}
