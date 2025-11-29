package com.slzhibo.library.ui.view.widget.swipeview;

import android.content.Context;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.MeasureSpec;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.widget.Scroller;
import com.slzhibo.library.R;
import java.util.ArrayList;

public class EasySwipeMenuLayout extends ViewGroup {
    private static final String TAG = "EasySwipeMenuLayout";
    private static State mStateCache;
    private static EasySwipeMenuLayout mViewCache;
    private float distanceX;
    private float finalyDistanceX;
    private boolean isSwipeing;
    private boolean mCanLeftSwipe;
    private boolean mCanRightSwipe;
    private View mContentView;
    private MarginLayoutParams mContentViewLp;
    private int mContentViewResID;
    private PointF mFirstP;
    private float mFraction;
    private PointF mLastP;
    private View mLeftView;
    private int mLeftViewResID;
    private final ArrayList<View> mMatchParentChildren;
    private View mRightView;
    private int mRightViewResID;
    private int mScaledTouchSlop;
    private Scroller mScroller;
    State result;

    public EasySwipeMenuLayout(Context context) {
        this(context, null);
    }

    public EasySwipeMenuLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public EasySwipeMenuLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mMatchParentChildren = new ArrayList(1);
        this.mFraction = 0.3f;
        this.mCanLeftSwipe = true;
        this.mCanRightSwipe = true;
        init(context, attributeSet, i);
    }

    private void init(Context context, AttributeSet attributeSet, int i) {
        this.mScaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        this.mScroller = new Scroller(context);
        int i2 = 0;
        context = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.EasySwipeMenuLayout, i, 0);
        try {
            attributeSet = context.getIndexCount();
            while (i2 < attributeSet) {
                i = context.getIndex(i2);
                if (i == R.styleable.EasySwipeMenuLayout_leftMenuView) {
                    this.mLeftViewResID = context.getResourceId(R.styleable.EasySwipeMenuLayout_leftMenuView, -1);
                } else if (i == R.styleable.EasySwipeMenuLayout_rightMenuView) {
                    this.mRightViewResID = context.getResourceId(R.styleable.EasySwipeMenuLayout_rightMenuView, -1);
                } else if (i == R.styleable.EasySwipeMenuLayout_contentView) {
                    this.mContentViewResID = context.getResourceId(R.styleable.EasySwipeMenuLayout_contentView, -1);
                } else if (i == R.styleable.EasySwipeMenuLayout_canLeftSwipe) {
                    this.mCanLeftSwipe = context.getBoolean(R.styleable.EasySwipeMenuLayout_canLeftSwipe, true);
                } else if (i == R.styleable.EasySwipeMenuLayout_canRightSwipe) {
                    this.mCanRightSwipe = context.getBoolean(R.styleable.EasySwipeMenuLayout_canRightSwipe, true);
                } else if (i == R.styleable.EasySwipeMenuLayout_fraction) {
                    this.mFraction = context.getFloat(R.styleable.EasySwipeMenuLayout_fraction, 0.5f);
                }
                i2++;
            }
        } catch (AttributeSet attributeSet2) {
            attributeSet2.printStackTrace();
        } catch (Throwable th) {
            context.recycle();
        }
        context.recycle();
    }

    protected void onMeasure(int i, int i2) {
        Object obj;
        int i3;
        int i4;
        int i5;
        int i6;
        View childAt;
        View view;
        int i7;
        int i8;
        int max;
        int combineMeasuredStates;
        int size;
        MarginLayoutParams marginLayoutParams;
        int i9 = i;
        int i10 = i2;
        super.onMeasure(i, i2);
        setClickable(true);
        int childCount = getChildCount();
        if (MeasureSpec.getMode(i) == 1073741824) {
            if (MeasureSpec.getMode(i2) == 1073741824) {
                obj = null;
                r6.mMatchParentChildren.clear();
                i3 = 0;
                i4 = 0;
                i5 = 0;
                for (i6 = 0; i6 < childCount; i6++) {
                    childAt = getChildAt(i6);
                    if (childAt.getVisibility() == 8) {
                        view = childAt;
                        i7 = i3;
                        i8 = i4;
                        measureChildWithMargins(childAt, i, 0, i2, 0);
                        MarginLayoutParams marginLayoutParams2 = (MarginLayoutParams) view.getLayoutParams();
                        max = Math.max(i8, (view.getMeasuredWidth() + marginLayoutParams2.leftMargin) + marginLayoutParams2.rightMargin);
                        int max2 = Math.max(i5, (view.getMeasuredHeight() + marginLayoutParams2.topMargin) + marginLayoutParams2.bottomMargin);
                        combineMeasuredStates = ViewGroup.combineMeasuredStates(i7, view.getMeasuredState());
                        if (obj != null && (marginLayoutParams2.width == -1 || marginLayoutParams2.height == -1)) {
                            r6.mMatchParentChildren.add(view);
                        }
                        i4 = max;
                        i5 = max2;
                        i3 = combineMeasuredStates;
                    } else {
                        i7 = i3;
                        i8 = i4;
                    }
                }
                i7 = i3;
                setMeasuredDimension(ViewGroup.resolveSizeAndState(Math.max(i4, getSuggestedMinimumWidth()), i9, i7), ViewGroup.resolveSizeAndState(Math.max(i5, getSuggestedMinimumHeight()), i10, i7 << 16));
                size = r6.mMatchParentChildren.size();
                if (size > 1) {
                    for (max = 0; max < size; max++) {
                        childAt = (View) r6.mMatchParentChildren.get(max);
                        marginLayoutParams = (MarginLayoutParams) childAt.getLayoutParams();
                        if (marginLayoutParams.width != -1) {
                            i3 = MeasureSpec.makeMeasureSpec(Math.max(0, (getMeasuredWidth() - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin), 1073741824);
                        } else {
                            i3 = ViewGroup.getChildMeasureSpec(i9, marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, marginLayoutParams.width);
                        }
                        if (marginLayoutParams.height != -1) {
                            combineMeasuredStates = MeasureSpec.makeMeasureSpec(Math.max(0, (getMeasuredHeight() - marginLayoutParams.topMargin) - marginLayoutParams.bottomMargin), 1073741824);
                        } else {
                            combineMeasuredStates = ViewGroup.getChildMeasureSpec(i10, marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
                        }
                        childAt.measure(i3, combineMeasuredStates);
                    }
                }
            }
        }
        obj = 1;
        r6.mMatchParentChildren.clear();
        i3 = 0;
        i4 = 0;
        i5 = 0;
        for (i6 = 0; i6 < childCount; i6++) {
            childAt = getChildAt(i6);
            if (childAt.getVisibility() == 8) {
                i7 = i3;
                i8 = i4;
            } else {
                view = childAt;
                i7 = i3;
                i8 = i4;
                measureChildWithMargins(childAt, i, 0, i2, 0);
                MarginLayoutParams marginLayoutParams22 = (MarginLayoutParams) view.getLayoutParams();
                max = Math.max(i8, (view.getMeasuredWidth() + marginLayoutParams22.leftMargin) + marginLayoutParams22.rightMargin);
                int max22 = Math.max(i5, (view.getMeasuredHeight() + marginLayoutParams22.topMargin) + marginLayoutParams22.bottomMargin);
                combineMeasuredStates = ViewGroup.combineMeasuredStates(i7, view.getMeasuredState());
                r6.mMatchParentChildren.add(view);
                i4 = max;
                i5 = max22;
                i3 = combineMeasuredStates;
            }
        }
        i7 = i3;
        setMeasuredDimension(ViewGroup.resolveSizeAndState(Math.max(i4, getSuggestedMinimumWidth()), i9, i7), ViewGroup.resolveSizeAndState(Math.max(i5, getSuggestedMinimumHeight()), i10, i7 << 16));
        size = r6.mMatchParentChildren.size();
        if (size > 1) {
            for (max = 0; max < size; max++) {
                childAt = (View) r6.mMatchParentChildren.get(max);
                marginLayoutParams = (MarginLayoutParams) childAt.getLayoutParams();
                if (marginLayoutParams.width != -1) {
                    i3 = ViewGroup.getChildMeasureSpec(i9, marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, marginLayoutParams.width);
                } else {
                    i3 = MeasureSpec.makeMeasureSpec(Math.max(0, (getMeasuredWidth() - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin), 1073741824);
                }
                if (marginLayoutParams.height != -1) {
                    combineMeasuredStates = ViewGroup.getChildMeasureSpec(i10, marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
                } else {
                    combineMeasuredStates = MeasureSpec.makeMeasureSpec(Math.max(0, (getMeasuredHeight() - marginLayoutParams.topMargin) - marginLayoutParams.bottomMargin), 1073741824);
                }
                childAt.measure(i3, combineMeasuredStates);
            }
        }
    }

    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new MarginLayoutParams(getContext(), attributeSet);
    }

    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        z = getChildCount();
        i = getPaddingLeft() + 0;
        getPaddingLeft();
        i3 = getPaddingTop() + 0;
        getPaddingTop();
        for (boolean z2 = false; z2 < z; z2++) {
            View childAt = getChildAt(z2);
            if (this.mLeftView == null && childAt.getId() == this.mLeftViewResID) {
                this.mLeftView = childAt;
                this.mLeftView.setClickable(true);
            } else if (this.mRightView == null && childAt.getId() == this.mRightViewResID) {
                this.mRightView = childAt;
                this.mRightView.setClickable(true);
            } else if (this.mContentView == null && childAt.getId() == this.mContentViewResID) {
                this.mContentView = childAt;
                this.mContentView.setClickable(true);
            }
        }
        z = this.mContentView;
        if (z) {
            this.mContentViewLp = (MarginLayoutParams) z.getLayoutParams();
            z = this.mContentViewLp;
            i4 = z.topMargin + i3;
            z = z.leftMargin;
            this.mContentView.layout(i + z, i4, (i + z) + this.mContentView.getMeasuredWidth(), this.mContentView.getMeasuredHeight() + i4);
        }
        z = this.mLeftView;
        if (z) {
            MarginLayoutParams marginLayoutParams = (MarginLayoutParams) z.getLayoutParams();
            i = marginLayoutParams.topMargin + i3;
            i4 = (0 - this.mLeftView.getMeasuredWidth()) + marginLayoutParams.leftMargin;
            z = marginLayoutParams.rightMargin;
            this.mLeftView.layout(i4 + z, i, 0 - z, this.mLeftView.getMeasuredHeight() + i);
        }
        z = this.mRightView;
        if (z) {
            marginLayoutParams = (MarginLayoutParams) z.getLayoutParams();
            i3 += marginLayoutParams.topMargin;
            i = (this.mContentView.getRight() + this.mContentViewLp.rightMargin) + marginLayoutParams.leftMargin;
            this.mRightView.layout(i, i3, this.mRightView.getMeasuredWidth() + i, this.mRightView.getMeasuredHeight() + i3);
        }
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    float rawX = this.mLastP.x - motionEvent.getRawX();
                    float rawY = this.mLastP.y - motionEvent.getRawY();
                    if (Math.abs(rawY) <= ((float) this.mScaledTouchSlop) || Math.abs(rawY) <= Math.abs(rawX)) {
                        scrollBy((int) rawX, 0);
                        if (getScrollX() < 0) {
                            if (this.mCanRightSwipe) {
                                if (this.mLeftView != null) {
                                    if (getScrollX() < this.mLeftView.getLeft()) {
                                        scrollTo(this.mLeftView.getLeft(), 0);
                                    }
                                }
                            }
                            scrollTo(0, 0);
                        } else if (getScrollX() > 0) {
                            if (this.mCanLeftSwipe) {
                                if (this.mRightView != null) {
                                    if (getScrollX() > (this.mRightView.getRight() - this.mContentView.getRight()) - this.mContentViewLp.rightMargin) {
                                        scrollTo((this.mRightView.getRight() - this.mContentView.getRight()) - this.mContentViewLp.rightMargin, 0);
                                    }
                                }
                            }
                            scrollTo(0, 0);
                        }
                        if (Math.abs(rawX) > ((float) this.mScaledTouchSlop)) {
                            getParent().requestDisallowInterceptTouchEvent(true);
                        }
                        this.mLastP.set(motionEvent.getRawX(), motionEvent.getRawY());
                    }
                } else if (action != 3) {
                }
            }
            this.finalyDistanceX = this.mFirstP.x - motionEvent.getRawX();
            if (Math.abs(this.finalyDistanceX) > ((float) this.mScaledTouchSlop)) {
                this.isSwipeing = true;
            }
            this.result = isShouldOpen(getScrollX());
            handlerSwipeMenu(this.result);
        } else {
            this.isSwipeing = false;
            if (this.mLastP == null) {
                this.mLastP = new PointF();
            }
            this.mLastP.set(motionEvent.getRawX(), motionEvent.getRawY());
            if (this.mFirstP == null) {
                this.mFirstP = new PointF();
            }
            this.mFirstP.set(motionEvent.getRawX(), motionEvent.getRawY());
            EasySwipeMenuLayout easySwipeMenuLayout = mViewCache;
            if (easySwipeMenuLayout != null) {
                if (easySwipeMenuLayout != this) {
                    easySwipeMenuLayout.handlerSwipeMenu(State.CLOSE);
                }
                getParent().requestDisallowInterceptTouchEvent(true);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                    }
                } else if (Math.abs(this.finalyDistanceX) > ((float) this.mScaledTouchSlop)) {
                    return true;
                }
            }
            if (this.isSwipeing) {
                this.isSwipeing = null;
                this.finalyDistanceX = null;
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    private void handlerSwipeMenu(State state) {
        if (state == State.LEFTOPEN) {
            this.mScroller.startScroll(getScrollX(), 0, this.mLeftView.getLeft() - getScrollX(), 0);
            mViewCache = this;
            mStateCache = state;
        } else if (state == State.RIGHTOPEN) {
            mViewCache = this;
            this.mScroller.startScroll(getScrollX(), 0, ((this.mRightView.getRight() - this.mContentView.getRight()) - this.mContentViewLp.rightMargin) - getScrollX(), 0);
            mStateCache = state;
        } else {
            this.mScroller.startScroll(getScrollX(), 0, -getScrollX(), 0);
            mViewCache = null;
            mStateCache = null;
        }
        invalidate();
    }

    public void computeScroll() {
        if (this.mScroller.computeScrollOffset()) {
            scrollTo(this.mScroller.getCurrX(), this.mScroller.getCurrY());
            invalidate();
        }
    }

    private State isShouldOpen(int i) {
        if (((float) this.mScaledTouchSlop) >= Math.abs(this.finalyDistanceX)) {
            return mStateCache;
        }
        i = new StringBuilder();
        i.append(">>>finalyDistanceX:");
        i.append(this.finalyDistanceX);
        Log.i(TAG, i.toString());
        i = this.finalyDistanceX;
        if (i < 0) {
            if (getScrollX() < 0) {
                i = this.mLeftView;
                if (i != 0 && Math.abs(((float) i.getWidth()) * this.mFraction) < ((float) Math.abs(getScrollX()))) {
                    return State.LEFTOPEN;
                }
            }
            if (getScrollX() > 0 && this.mRightView != 0) {
                return State.CLOSE;
            }
        } else if (i > 0) {
            if (getScrollX() > 0) {
                i = this.mRightView;
                if (i != 0 && Math.abs(((float) i.getWidth()) * this.mFraction) < ((float) Math.abs(getScrollX()))) {
                    return State.RIGHTOPEN;
                }
            }
            if (getScrollX() < 0 && this.mLeftView != 0) {
                return State.CLOSE;
            }
        }
        return State.CLOSE;
    }

    protected void onDetachedFromWindow() {
        EasySwipeMenuLayout easySwipeMenuLayout = mViewCache;
        if (this == easySwipeMenuLayout) {
            easySwipeMenuLayout.handlerSwipeMenu(State.CLOSE);
        }
        super.onDetachedFromWindow();
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        EasySwipeMenuLayout easySwipeMenuLayout = mViewCache;
        if (this == easySwipeMenuLayout) {
            easySwipeMenuLayout.handlerSwipeMenu(mStateCache);
        }
    }

    public void resetStatus() {
        if (mViewCache != null) {
            State state = mStateCache;
            if (state != null && state != State.CLOSE) {
                Scroller scroller = this.mScroller;
                if (scroller != null) {
                    scroller.startScroll(mViewCache.getScrollX(), 0, -mViewCache.getScrollX(), 0);
                    mViewCache.invalidate();
                    mViewCache = null;
                    mStateCache = null;
                }
            }
        }
    }

    public float getFraction() {
        return this.mFraction;
    }

    public void setFraction(float f) {
        this.mFraction = f;
    }

    public boolean isCanLeftSwipe() {
        return this.mCanLeftSwipe;
    }

    public void setCanLeftSwipe(boolean z) {
        this.mCanLeftSwipe = z;
    }

    public boolean isCanRightSwipe() {
        return this.mCanRightSwipe;
    }

    public void setCanRightSwipe(boolean z) {
        this.mCanRightSwipe = z;
    }

    public static EasySwipeMenuLayout getViewCache() {
        return mViewCache;
    }

    public static State getStateCache() {
        return mStateCache;
    }

    private boolean isLeftToRight() {
        return this.distanceX < 0.0f;
    }
}
