package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.OnScrollListener;
import androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback;
import java.util.Locale;

final class ScrollEventAdapter extends OnScrollListener {
    private static final int NO_POSITION = -1;
    private static final int STATE_IDLE = 0;
    private static final int STATE_IN_PROGRESS_FAKE_DRAG = 4;
    private static final int STATE_IN_PROGRESS_IMMEDIATE_SCROLL = 3;
    private static final int STATE_IN_PROGRESS_MANUAL_DRAG = 1;
    private static final int STATE_IN_PROGRESS_SMOOTH_SCROLL = 2;
    private int mAdapterState;
    private OnPageChangeCallback mCallback;
    private boolean mDataSetChangeHappened;
    private boolean mDispatchSelected;
    private int mDragStartPosition;
    private boolean mFakeDragging;
    @NonNull
    private final LinearLayoutManager mLayoutManager = ((LinearLayoutManager) this.mRecyclerView.getLayoutManager());
    @NonNull
    private final RecyclerView mRecyclerView = this.mViewPager.mRecyclerView;
    private boolean mScrollHappened;
    private int mScrollState;
    private ScrollEventValues mScrollValues = new ScrollEventValues();
    private int mTarget;
    @NonNull
    private final ViewPager2 mViewPager;

    private static final class ScrollEventValues {
        float mOffset;
        int mOffsetPx;
        int mPosition;

        ScrollEventValues() {
        }

        void reset() {
            this.mPosition = -1;
            this.mOffset = 0.0f;
            this.mOffsetPx = 0;
        }
    }

    ScrollEventAdapter(@NonNull ViewPager2 viewPager2) {
        this.mViewPager = viewPager2;
        resetState();
    }

    private void resetState() {
        this.mAdapterState = 0;
        this.mScrollState = 0;
        this.mScrollValues.reset();
        this.mDragStartPosition = -1;
        this.mTarget = -1;
        this.mDispatchSelected = false;
        this.mScrollHappened = false;
        this.mFakeDragging = false;
        this.mDataSetChangeHappened = false;
    }

    public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
        boolean z = true;
        if (!(this.mAdapterState == 1 && this.mScrollState == 1) && i == 1) {
            startDrag(false);
        } else if (isInAnyDraggingState() == null || i != 2) {
            if (isInAnyDraggingState() != null && i == 0) {
                updateScrollEventValues();
                if (this.mScrollHappened == null) {
                    recyclerView = this.mScrollValues.mPosition;
                    if (recyclerView != -1) {
                        dispatchScrolled(recyclerView, 0.0f, 0);
                    }
                } else {
                    recyclerView = this.mScrollValues;
                    if (recyclerView.mOffsetPx == 0) {
                        int i2 = this.mDragStartPosition;
                        recyclerView = recyclerView.mPosition;
                        if (i2 != recyclerView) {
                            dispatchSelected(recyclerView);
                        }
                    } else {
                        z = false;
                    }
                }
                if (z) {
                    dispatchStateChanged(0);
                    resetState();
                }
            }
            if (this.mAdapterState == 2 && i == 0 && this.mDataSetChangeHappened != null) {
                updateScrollEventValues();
                recyclerView = this.mScrollValues;
                if (recyclerView.mOffsetPx == 0) {
                    i = this.mTarget;
                    recyclerView = recyclerView.mPosition;
                    if (i != recyclerView) {
                        if (recyclerView == -1) {
                            recyclerView = null;
                        }
                        dispatchSelected(recyclerView);
                    }
                    dispatchStateChanged(0);
                    resetState();
                }
            }
        } else {
            if (this.mScrollHappened != null) {
                dispatchStateChanged(2);
                this.mDispatchSelected = true;
            }
        }
    }

    public void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
        this.mScrollHappened = true;
        updateScrollEventValues();
        if (this.mDispatchSelected) {
            this.mDispatchSelected = false;
            if (i2 <= 0) {
                if (i2 == 0) {
                    if ((i < 0 ? 1 : 0) == this.mViewPager.isRtl()) {
                    }
                }
                i = 0;
                if (i != 0) {
                    i = this.mScrollValues;
                    if (i.mOffsetPx != 0) {
                        i = i.mPosition + 1;
                        this.mTarget = i;
                        i = this.mDragStartPosition;
                        i2 = this.mTarget;
                        if (i != i2) {
                            dispatchSelected(i2);
                        }
                    }
                }
                i = this.mScrollValues.mPosition;
                this.mTarget = i;
                i = this.mDragStartPosition;
                i2 = this.mTarget;
                if (i != i2) {
                    dispatchSelected(i2);
                }
            }
            i = 1;
            if (i != 0) {
                i = this.mScrollValues;
                if (i.mOffsetPx != 0) {
                    i = i.mPosition + 1;
                    this.mTarget = i;
                    i = this.mDragStartPosition;
                    i2 = this.mTarget;
                    if (i != i2) {
                        dispatchSelected(i2);
                    }
                }
            }
            i = this.mScrollValues.mPosition;
            this.mTarget = i;
            i = this.mDragStartPosition;
            i2 = this.mTarget;
            if (i != i2) {
                dispatchSelected(i2);
            }
        } else if (this.mAdapterState == 0) {
            i = this.mScrollValues.mPosition;
            if (i == -1) {
                i = 0;
            }
            dispatchSelected(i);
        }
        i = this.mScrollValues.mPosition;
        if (i == -1) {
            i = 0;
        }
        i2 = this.mScrollValues;
        dispatchScrolled(i, i2.mOffset, i2.mOffsetPx);
        i = this.mScrollValues.mPosition;
        i2 = this.mTarget;
        if ((i == i2 || i2 == -1) && this.mScrollValues.mOffsetPx == 0 && this.mScrollState != 1) {
            dispatchStateChanged(0);
            resetState();
        }
    }

    private void updateScrollEventValues() {
        ScrollEventValues scrollEventValues = this.mScrollValues;
        scrollEventValues.mPosition = this.mLayoutManager.findFirstVisibleItemPosition();
        int i = scrollEventValues.mPosition;
        if (i == -1) {
            scrollEventValues.reset();
            return;
        }
        View findViewByPosition = this.mLayoutManager.findViewByPosition(i);
        if (findViewByPosition == null) {
            scrollEventValues.reset();
            return;
        }
        int leftDecorationWidth = this.mLayoutManager.getLeftDecorationWidth(findViewByPosition);
        int rightDecorationWidth = this.mLayoutManager.getRightDecorationWidth(findViewByPosition);
        int topDecorationHeight = this.mLayoutManager.getTopDecorationHeight(findViewByPosition);
        int bottomDecorationHeight = this.mLayoutManager.getBottomDecorationHeight(findViewByPosition);
        LayoutParams layoutParams = findViewByPosition.getLayoutParams();
        if (layoutParams instanceof MarginLayoutParams) {
            MarginLayoutParams marginLayoutParams = (MarginLayoutParams) layoutParams;
            leftDecorationWidth += marginLayoutParams.leftMargin;
            rightDecorationWidth += marginLayoutParams.rightMargin;
            topDecorationHeight += marginLayoutParams.topMargin;
            bottomDecorationHeight += marginLayoutParams.bottomMargin;
        }
        int height = (findViewByPosition.getHeight() + topDecorationHeight) + bottomDecorationHeight;
        rightDecorationWidth += findViewByPosition.getWidth() + leftDecorationWidth;
        if ((this.mLayoutManager.getOrientation() == 0 ? 1 : null) != null) {
            i = (findViewByPosition.getLeft() - leftDecorationWidth) - this.mRecyclerView.getPaddingLeft();
            if (this.mViewPager.isRtl()) {
                i = -i;
            }
        } else {
            i = (findViewByPosition.getTop() - topDecorationHeight) - this.mRecyclerView.getPaddingTop();
            rightDecorationWidth = height;
        }
        scrollEventValues.mOffsetPx = -i;
        i = scrollEventValues.mOffsetPx;
        if (i >= 0) {
            scrollEventValues.mOffset = rightDecorationWidth == 0 ? 0.0f : ((float) i) / ((float) rightDecorationWidth);
        } else if (new AnimateLayoutChangeDetector(this.mLayoutManager).mayHaveInterferingAnimations()) {
            throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
        } else {
            throw new IllegalStateException(String.format(Locale.US, "Page can only be offset by a positive amount, not by %d", new Object[]{Integer.valueOf(scrollEventValues.mOffsetPx)}));
        }
    }

    private void startDrag(boolean z) {
        this.mFakeDragging = z;
        this.mAdapterState = z ? true : true;
        z = this.mTarget;
        if (!z) {
            this.mDragStartPosition = z;
            this.mTarget = -1;
        } else if (this.mDragStartPosition) {
            this.mDragStartPosition = getPosition();
        }
        dispatchStateChanged(1);
    }

    void notifyDataSetChangeHappened() {
        this.mDataSetChangeHappened = true;
    }

    void notifyProgrammaticScroll(int i, boolean z) {
        this.mAdapterState = z ? true : true;
        z = false;
        this.mFakeDragging = false;
        if (this.mTarget != i) {
            z = true;
        }
        this.mTarget = i;
        dispatchStateChanged(2);
        if (z) {
            dispatchSelected(i);
        }
    }

    void notifyBeginFakeDrag() {
        this.mAdapterState = 4;
        startDrag(true);
    }

    void notifyEndFakeDrag() {
        if (!isDragging() || this.mFakeDragging) {
            this.mFakeDragging = false;
            updateScrollEventValues();
            ScrollEventValues scrollEventValues = this.mScrollValues;
            if (scrollEventValues.mOffsetPx == 0) {
                int i = scrollEventValues.mPosition;
                if (i != this.mDragStartPosition) {
                    dispatchSelected(i);
                }
                dispatchStateChanged(0);
                resetState();
            } else {
                dispatchStateChanged(2);
            }
        }
    }

    void setOnPageChangeCallback(OnPageChangeCallback onPageChangeCallback) {
        this.mCallback = onPageChangeCallback;
    }

    int getScrollState() {
        return this.mScrollState;
    }

    boolean isIdle() {
        return this.mScrollState == 0;
    }

    boolean isDragging() {
        return this.mScrollState == 1;
    }

    boolean isFakeDragging() {
        return this.mFakeDragging;
    }

    private boolean isInAnyDraggingState() {
        int i = this.mAdapterState;
        if (i != 1) {
            return i == 4;
        } else {
            return true;
        }
    }

    double getRelativeScrollPosition() {
        updateScrollEventValues();
        ScrollEventValues scrollEventValues = this.mScrollValues;
        double d = (double) scrollEventValues.mPosition;
        double d2 = (double) scrollEventValues.mOffset;
        Double.isNaN(d);
        Double.isNaN(d2);
        return d + d2;
    }

    private void dispatchStateChanged(int i) {
        if ((this.mAdapterState != 3 || this.mScrollState != 0) && this.mScrollState != i) {
            this.mScrollState = i;
            OnPageChangeCallback onPageChangeCallback = this.mCallback;
            if (onPageChangeCallback != null) {
                onPageChangeCallback.onPageScrollStateChanged(i);
            }
        }
    }

    private void dispatchSelected(int i) {
        OnPageChangeCallback onPageChangeCallback = this.mCallback;
        if (onPageChangeCallback != null) {
            onPageChangeCallback.onPageSelected(i);
        }
    }

    private void dispatchScrolled(int i, float f, int i2) {
        OnPageChangeCallback onPageChangeCallback = this.mCallback;
        if (onPageChangeCallback != null) {
            onPageChangeCallback.onPageScrolled(i, f, i2);
        }
    }

    private int getPosition() {
        return this.mLayoutManager.findFirstVisibleItemPosition();
    }
}
