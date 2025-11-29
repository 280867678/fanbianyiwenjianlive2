package com.lxj.xpopup.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.ViewCompat;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.animator.ShadowBgAnimator;
import com.lxj.xpopup.enums.LayoutStatus;
import com.lxj.xpopup.util.XPopupUtils;

public class SmartDragLayout extends FrameLayout implements NestedScrollingParent {
    private static final String TAG = "SmartDragLayout";
    ShadowBgAnimator bgAnimator;
    private View child;
    boolean dismissOnTouchOutside;
    boolean enableDrag;
    boolean hasShadowBg;
    boolean isClose;
    boolean isScrollUp;
    boolean isThreeDrag;
    boolean isUserClose;
    int lastHeight;
    private SmartDragLayout$OnCloseListener listener;
    int maxY;
    int minY;
    OverScroller scroller;
    LayoutStatus status;
    float touchX;
    float touchY;
    VelocityTracker tracker;

    public int getNestedScrollAxes() {
        return 2;
    }

    public boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    public SmartDragLayout(Context context) {
        this(context, null);
    }

    public SmartDragLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SmartDragLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.bgAnimator = new ShadowBgAnimator();
        this.enableDrag = true;
        this.dismissOnTouchOutside = true;
        this.hasShadowBg = true;
        this.isUserClose = false;
        this.isThreeDrag = false;
        this.status = LayoutStatus.Close;
        this.isClose = false;
        if (this.enableDrag != null) {
            this.scroller = new OverScroller(context);
        }
    }

    public void onViewAdded(View view) {
        super.onViewAdded(view);
        this.child = view;
    }

    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.maxY = this.child.getMeasuredHeight();
        this.minY = false;
        z = (getMeasuredWidth() / 2) - (this.child.getMeasuredWidth() / 2);
        if (this.enableDrag != 0) {
            this.child.layout(z, getMeasuredHeight(), this.child.getMeasuredWidth() + z, getMeasuredHeight() + this.maxY);
            if (this.status == LayoutStatus.Open) {
                if (this.isThreeDrag) {
                    scrollTo(getScrollX(), getScrollY() - (this.lastHeight - this.maxY));
                } else {
                    scrollTo(getScrollX(), getScrollY() - (this.lastHeight - this.maxY));
                }
            }
        } else {
            this.child.layout(z, getMeasuredHeight() - this.child.getMeasuredHeight(), this.child.getMeasuredWidth() + z, getMeasuredHeight());
        }
        this.lastHeight = this.maxY;
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.isUserClose = true;
        this.isClose = false;
        return super.dispatchTouchEvent(motionEvent);
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.scroller.computeScrollOffset()) {
            this.touchX = 0.0f;
            this.touchY = 0.0f;
            return null;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                    }
                } else if (this.enableDrag) {
                    this.tracker.addMovement(motionEvent);
                    this.tracker.computeCurrentVelocity(1000);
                    scrollTo(getScrollX(), getScrollY() - ((int) (motionEvent.getY() - this.touchY)));
                    this.touchY = motionEvent.getY();
                }
            }
            Rect rect = new Rect();
            this.child.getGlobalVisibleRect(rect);
            if (!XPopupUtils.isInRect(motionEvent.getRawX(), motionEvent.getRawY(), rect) && this.dismissOnTouchOutside && ((float) Math.sqrt(Math.pow((double) (motionEvent.getX() - this.touchX), 2.0d) + Math.pow((double) (motionEvent.getY() - this.touchY), 2.0d))) < ((float) ViewConfiguration.get(getContext()).getScaledTouchSlop())) {
                performClick();
            }
            if (this.enableDrag != null) {
                if (this.tracker.getYVelocity() <= 1500.0f || this.isThreeDrag != null) {
                    finishScroll();
                } else {
                    close();
                }
                this.tracker.clear();
                this.tracker.recycle();
            }
        } else {
            if (this.enableDrag) {
                this.tracker = VelocityTracker.obtain();
            }
            this.touchX = motionEvent.getX();
            this.touchY = motionEvent.getY();
        }
        return true;
    }

    private void finishScroll() {
        if (this.enableDrag) {
            int scrollY = (getScrollY() > (this.isScrollUp ? this.maxY - this.minY : (this.maxY - this.minY) * 2) / 3 ? this.maxY : this.minY) - getScrollY();
            if (this.isThreeDrag) {
                int scrollY2;
                scrollY = this.maxY / 3;
                float f = (float) scrollY;
                float f2 = 2.5f * f;
                if (((float) getScrollY()) > f2) {
                    scrollY = this.maxY;
                    scrollY2 = getScrollY();
                } else if (((float) getScrollY()) <= f2 && ((float) getScrollY()) > f * 1.5f) {
                    scrollY *= 2;
                    scrollY2 = getScrollY();
                } else if (getScrollY() > scrollY) {
                    scrollY2 = getScrollY();
                } else {
                    scrollY = this.minY;
                    scrollY2 = getScrollY();
                }
                scrollY -= scrollY2;
            }
            this.scroller.startScroll(getScrollX(), getScrollY(), 0, scrollY, XPopup.getAnimationDuration());
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    public void scrollTo(int i, int i2) {
        int i3 = this.maxY;
        if (i2 > i3) {
            i2 = i3;
        }
        i3 = this.minY;
        if (i2 < i3) {
            i2 = i3;
        }
        i3 = this.minY;
        float f = (((float) (i2 - i3)) * 1.0f) / ((float) (this.maxY - i3));
        this.isScrollUp = i2 > getScrollY();
        if (this.hasShadowBg) {
            setBackgroundColor(this.bgAnimator.calculateBgColor(f));
        }
        SmartDragLayout$OnCloseListener smartDragLayout$OnCloseListener = this.listener;
        if (smartDragLayout$OnCloseListener != null) {
            if (this.isUserClose && f == 0.0f) {
                LayoutStatus layoutStatus = this.status;
                LayoutStatus layoutStatus2 = LayoutStatus.Close;
                if (layoutStatus != layoutStatus2) {
                    this.status = layoutStatus2;
                    smartDragLayout$OnCloseListener.onClose();
                }
            }
            if (f == 1.0f) {
                LayoutStatus layoutStatus3 = this.status;
                LayoutStatus layoutStatus4 = LayoutStatus.Open;
                if (layoutStatus3 != layoutStatus4) {
                    this.status = layoutStatus4;
                    this.listener.onOpen();
                }
            }
        }
        super.scrollTo(i, i2);
    }

    public void computeScroll() {
        super.computeScroll();
        if (this.scroller.computeScrollOffset()) {
            scrollTo(this.scroller.getCurrX(), this.scroller.getCurrY());
            ViewCompat.postInvalidateOnAnimation(this);
        }
        if (this.scroller.isFinished() && this.scroller.getCurrY() > 0 && this.scroller.getCurrY() < this.maxY && !this.isClose) {
            this.isClose = true;
            finishScroll();
        }
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.isScrollUp = false;
        this.isUserClose = false;
        setTranslationY(0.0f);
    }

    public void open() {
        this.status = LayoutStatus.Opening;
        post(new SmartDragLayout$1(this));
    }

    public void close() {
        this.isUserClose = true;
        this.status = LayoutStatus.Closing;
        post(new SmartDragLayout$2(this));
    }

    public void smoothScroll(int i, boolean z) {
        post(new SmartDragLayout$3(this, i, z));
    }

    public boolean onStartNestedScroll(View view, View view2, int i) {
        return (i != 2 || this.enableDrag == null) ? null : true;
    }

    public void onNestedScrollAccepted(View view, View view2, int i) {
        this.scroller.abortAnimation();
    }

    public void onStopNestedScroll(View view) {
        finishScroll();
    }

    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        scrollTo(getScrollX(), getScrollY() + i4);
    }

    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        if (i2 > 0) {
            view = getScrollY() + i2;
            if (view < this.maxY) {
                iArr[1] = i2;
            }
            scrollTo(getScrollX(), view);
        }
    }

    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        view = (getScrollY() <= this.minY || getScrollY() >= this.maxY) ? null : true;
        if (view != null && f2 < -1500.0f && this.isThreeDrag == null) {
            close();
        }
        return false;
    }

    public void isThreeDrag(boolean z) {
        this.isThreeDrag = z;
    }

    public void enableDrag(boolean z) {
        this.enableDrag = z;
    }

    public void dismissOnTouchOutside(boolean z) {
        this.dismissOnTouchOutside = z;
    }

    public void hasShadowBg(boolean z) {
        this.hasShadowBg = z;
    }

    public void setOnCloseListener(SmartDragLayout$OnCloseListener smartDragLayout$OnCloseListener) {
        this.listener = smartDragLayout$OnCloseListener;
    }
}
