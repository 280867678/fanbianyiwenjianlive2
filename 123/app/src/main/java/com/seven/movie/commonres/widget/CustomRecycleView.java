package com.seven.movie.commonres.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.Scroller;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes10.dex */
public class CustomRecycleView extends RecyclerView {
    private static final String TAG = CustomRecycleView.class.getSimpleName();
    private int mLastx = 0;
    private float mPxPerMillsec = 0.0f;
    private Scroller mScroller;
    private int mTargetPos;

    public CustomRecycleView(Context context) {
        super(context);
        init(context);
    }

    public CustomRecycleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context);
    }

    public CustomRecycleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context);
    }

    private void init(Context context) {
        this.mScroller = new Scroller(context);
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        Scroller scroller = this.mScroller;
        if (scroller != null && scroller.computeScrollOffset()) {
            String str = TAG;
            Log.d(str, "getCurrX = " + this.mScroller.getCurrX());
            scrollBy(this.mLastx - this.mScroller.getCurrX(), 0);
            this.mLastx = this.mScroller.getCurrX();
            postInvalidate();
        }
    }

    public void smoothScrollTo(int i, int i2, int i3) {
        int i4 = 0;
        int finalX = i != 0 ? i - this.mScroller.getFinalX() : 0;
        if (i2 != 0) {
            i4 = i2 - this.mScroller.getFinalY();
        }
        String str = TAG;
        Log.i(str, "fx:" + i + "  getfinalx:" + this.mScroller.getFinalX() + "  dx:" + finalX);
        smoothScrollBy(finalX, i4, i3);
    }

    public void smoothScrollBy(int i, int i2, int i3) {
        if (i3 > 0) {
            Scroller scroller = this.mScroller;
            scroller.startScroll(scroller.getFinalX(), this.mScroller.getFinalY(), i, i2, i3);
        } else {
            Scroller scroller2 = this.mScroller;
            scroller2.startScroll(scroller2.getFinalX(), this.mScroller.getFinalY(), i, i2);
        }
        invalidate();
    }

    public void checkAutoAdjust(int i) {
        int childCount = getChildCount();
        int findFirstVisibleItemPosition = ((LinearLayoutManager) getLayoutManager()).findFirstVisibleItemPosition();
        int findLastVisibleItemPosition = ((LinearLayoutManager) getLayoutManager()).findLastVisibleItemPosition();
        String str = TAG;
        Log.d(str, "childcount:" + childCount + "  position:" + i + "  firstvisiableposition:" + findFirstVisibleItemPosition + "  lastvisiableposition:" + findLastVisibleItemPosition);
        if (i == findFirstVisibleItemPosition + 1 || i == findFirstVisibleItemPosition) {
            leftScrollBy(i, findFirstVisibleItemPosition);
        } else if (i == findLastVisibleItemPosition - 1 || i == findLastVisibleItemPosition) {
            rightScrollBy(i, findLastVisibleItemPosition);
        }
    }

    private void leftScrollBy(int i, int i2) {
        int i3 = 0;
        View childAt = getChildAt(0);
        if (childAt != null) {
            int left = childAt.getLeft();
            String str = TAG;
            Log.d(str, "leftChild left:" + left);
            if (i == i2) {
                i3 = childAt.getWidth();
            }
            String str2 = TAG;
            Log.d(str2, "startleft:" + left + " endleft" + i3);
            autoAdjustScroll(left, i3);
        }
    }

    private void rightScrollBy(int i, int i2) {
        View childAt = getChildAt(getChildCount() - 1);
        if (childAt != null) {
            int right = childAt.getRight();
            int width = right - getWidth();
            String str = TAG;
            Log.d(str, "rightChild right:" + right + " dx:" + width);
            int width2 = i == i2 ? childAt.getWidth() * (-1) : 0;
            String str2 = TAG;
            Log.d(str2, "startright:" + width + " endright:" + width2);
            autoAdjustScroll(width, width2);
        }
    }

    private void autoAdjustScroll(int i, int i2) {
        int abs = this.mPxPerMillsec != 0.0f ? (int) (Math.abs(i2 - i) / this.mPxPerMillsec) : 0;
        String str = TAG;
        Log.d(str, "duration:" + abs);
        this.mLastx = i;
        if (abs > 0) {
            this.mScroller.startScroll(i, 0, i2 - i, 0, abs);
        } else {
            this.mScroller.startScroll(i, 0, i2 - i, 0);
        }
        postInvalidate();
    }

    public void smoothToCenter(int i) {
        int width = getWidth();
        int childCount = getChildCount();
        int findFirstVisibleItemPosition = ((LinearLayoutManager) getLayoutManager()).findFirstVisibleItemPosition();
        int findLastVisibleItemPosition = ((LinearLayoutManager) getLayoutManager()).findLastVisibleItemPosition();
        int itemCount = ((LinearLayoutManager) getLayoutManager()).getItemCount();
        String str = TAG;
        Log.i(str, "count:" + itemCount);
        this.mTargetPos = Math.max(0, Math.min(itemCount + (-1), i));
        String str2 = TAG;
        Log.i(str2, "firstposition:" + findFirstVisibleItemPosition + "   lastposition:" + findLastVisibleItemPosition + "   position:" + i + "   mTargetPos:" + this.mTargetPos);
        View childAt = getChildAt(this.mTargetPos - findFirstVisibleItemPosition);
        View childAt2 = getChildAt(0);
        View childAt3 = getChildAt(childCount + (-1));
        String str3 = TAG;
        Log.i(str3, "first-->left:" + childAt2.getLeft() + "   right:" + childAt2.getRight());
        String str4 = TAG;
        Log.i(str4, "last-->left:" + childAt3.getLeft() + "   right:" + childAt3.getRight());
        int left = childAt.getLeft();
        int right = childAt.getRight();
        String str5 = TAG;
        Log.i(str5, "target-->left:" + childAt.getLeft() + "   right:" + childAt.getRight());
        int width2 = childAt.getWidth();
        int i2 = width / 2;
        int i3 = width2 / 2;
        int i4 = i2 - i3;
        int i5 = i2 + i3;
        String str6 = TAG;
        Log.i(str6, "rv width:" + width + "   item width:" + width2 + "   centerleft:" + i4 + "   centerRight:" + i5);
        if (left > i4) {
            this.mLastx = left;
            this.mScroller.startScroll(left, 0, i4 - left, 0, 600);
            postInvalidate();
        } else if (right < i5) {
            this.mLastx = right;
            this.mScroller.startScroll(right, 0, i5 - right, 0, 600);
            postInvalidate();
        }
    }
}
