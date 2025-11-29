package com.seven.movie.commonres.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.Scroller;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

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

    public void computeScroll() {
        super.computeScroll();
        Scroller scroller = this.mScroller;
        if (scroller != null && scroller.computeScrollOffset()) {
            String str = TAG;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("getCurrX = ");
            stringBuilder.append(this.mScroller.getCurrX());
            Log.d(str, stringBuilder.toString());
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
        i2 = TAG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("fx:");
        stringBuilder.append(i);
        stringBuilder.append("  getfinalx:");
        stringBuilder.append(this.mScroller.getFinalX());
        stringBuilder.append("  dx:");
        stringBuilder.append(finalX);
        Log.i(i2, stringBuilder.toString());
        smoothScrollBy(finalX, i4, i3);
    }

    public void smoothScrollBy(int i, int i2, int i3) {
        if (i3 > 0) {
            Scroller scroller = this.mScroller;
            scroller.startScroll(scroller.getFinalX(), this.mScroller.getFinalY(), i, i2, i3);
        } else {
            i3 = this.mScroller;
            i3.startScroll(i3.getFinalX(), this.mScroller.getFinalY(), i, i2);
        }
        invalidate();
    }

    public void checkAutoAdjust(int i) {
        int childCount = getChildCount();
        int findFirstVisibleItemPosition = ((LinearLayoutManager) getLayoutManager()).findFirstVisibleItemPosition();
        int findLastVisibleItemPosition = ((LinearLayoutManager) getLayoutManager()).findLastVisibleItemPosition();
        String str = TAG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("childcount:");
        stringBuilder.append(childCount);
        stringBuilder.append("  position:");
        stringBuilder.append(i);
        stringBuilder.append("  firstvisiableposition:");
        stringBuilder.append(findFirstVisibleItemPosition);
        stringBuilder.append("  lastvisiableposition:");
        stringBuilder.append(findLastVisibleItemPosition);
        Log.d(str, stringBuilder.toString());
        if (i != findFirstVisibleItemPosition + 1) {
            if (i != findFirstVisibleItemPosition) {
                if (i == findLastVisibleItemPosition - 1 || i == findLastVisibleItemPosition) {
                    rightScrollBy(i, findLastVisibleItemPosition);
                    return;
                }
                return;
            }
        }
        leftScrollBy(i, findFirstVisibleItemPosition);
    }

    private void leftScrollBy(int i, int i2) {
        int i3 = 0;
        View childAt = getChildAt(0);
        if (childAt != null) {
            int left = childAt.getLeft();
            String str = TAG;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("leftChild left:");
            stringBuilder.append(left);
            Log.d(str, stringBuilder.toString());
            if (i == i2) {
                i3 = childAt.getWidth();
            }
            i = TAG;
            i2 = new StringBuilder();
            i2.append("startleft:");
            i2.append(left);
            i2.append(" endleft");
            i2.append(i3);
            Log.d(i, i2.toString());
            autoAdjustScroll(left, i3);
        }
    }

    private void rightScrollBy(int i, int i2) {
        View childAt = getChildAt(getChildCount() - 1);
        if (childAt != null) {
            int right = childAt.getRight();
            int width = right - getWidth();
            String str = TAG;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("rightChild right:");
            stringBuilder.append(right);
            stringBuilder.append(" dx:");
            stringBuilder.append(width);
            Log.d(str, stringBuilder.toString());
            i = i == i2 ? childAt.getWidth() * -1 : 0;
            i2 = TAG;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("startright:");
            stringBuilder2.append(width);
            stringBuilder2.append(" endright:");
            stringBuilder2.append(i);
            Log.d(i2, stringBuilder2.toString());
            autoAdjustScroll(width, i);
        }
    }

    private void autoAdjustScroll(int i, int i2) {
        int abs = this.mPxPerMillsec != 0.0f ? (int) (((float) Math.abs(i2 - i)) / this.mPxPerMillsec) : 0;
        String str = TAG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("duration:");
        stringBuilder.append(abs);
        Log.d(str, stringBuilder.toString());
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
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("count:");
        stringBuilder.append(itemCount);
        Log.i(str, stringBuilder.toString());
        this.mTargetPos = Math.max(0, Math.min(itemCount - 1, i));
        String str2 = TAG;
        stringBuilder = new StringBuilder();
        stringBuilder.append("firstposition:");
        stringBuilder.append(findFirstVisibleItemPosition);
        stringBuilder.append("   lastposition:");
        stringBuilder.append(findLastVisibleItemPosition);
        stringBuilder.append("   position:");
        stringBuilder.append(i);
        stringBuilder.append("   mTargetPos:");
        stringBuilder.append(this.mTargetPos);
        Log.i(str2, stringBuilder.toString());
        i = getChildAt(this.mTargetPos - findFirstVisibleItemPosition);
        View childAt = getChildAt(0);
        View childAt2 = getChildAt(childCount - 1);
        String str3 = TAG;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("first-->left:");
        stringBuilder2.append(childAt.getLeft());
        str = "   right:";
        stringBuilder2.append(str);
        stringBuilder2.append(childAt.getRight());
        Log.i(str3, stringBuilder2.toString());
        String str4 = TAG;
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append("last-->left:");
        stringBuilder3.append(childAt2.getLeft());
        stringBuilder3.append(str);
        stringBuilder3.append(childAt2.getRight());
        Log.i(str4, stringBuilder3.toString());
        int left = i.getLeft();
        int right = i.getRight();
        String str5 = TAG;
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append("target-->left:");
        stringBuilder4.append(i.getLeft());
        stringBuilder4.append(str);
        stringBuilder4.append(i.getRight());
        Log.i(str5, stringBuilder4.toString());
        i = i.getWidth();
        childCount = width / 2;
        findFirstVisibleItemPosition = i / 2;
        findLastVisibleItemPosition = childCount - findFirstVisibleItemPosition;
        childCount += findFirstVisibleItemPosition;
        str4 = TAG;
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append("rv width:");
        stringBuilder2.append(width);
        stringBuilder2.append("   item width:");
        stringBuilder2.append(i);
        stringBuilder2.append("   centerleft:");
        stringBuilder2.append(findLastVisibleItemPosition);
        stringBuilder2.append("   centerRight:");
        stringBuilder2.append(childCount);
        Log.i(str4, stringBuilder2.toString());
        if (left > findLastVisibleItemPosition) {
            this.mLastx = left;
            this.mScroller.startScroll(left, 0, findLastVisibleItemPosition - left, 0, 600);
            postInvalidate();
        } else if (right < childCount) {
            this.mLastx = right;
            this.mScroller.startScroll(right, 0, childCount - right, 0, 600);
            postInvalidate();
        }
    }
}
