package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;

abstract class HeaderBehavior<V extends View> extends ViewOffsetBehavior<V> {
    private static final int INVALID_POINTER = -1;
    private int activePointerId = -1;
    @Nullable
    private Runnable flingRunnable;
    private boolean isBeingDragged;
    private int lastMotionY;
    OverScroller scroller;
    private int touchSlop = -1;
    @Nullable
    private VelocityTracker velocityTracker;

    boolean canDragView(V v) {
        return false;
    }

    void onFlingFinished(CoordinatorLayout coordinatorLayout, V v) {
    }

    public HeaderBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public boolean onInterceptTouchEvent(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull MotionEvent motionEvent) {
        if (this.touchSlop < 0) {
            this.touchSlop = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.isBeingDragged) {
            int i = this.activePointerId;
            if (i == -1) {
                return false;
            }
            i = motionEvent.findPointerIndex(i);
            if (i == -1) {
                return false;
            }
            i = (int) motionEvent.getY(i);
            if (Math.abs(i - this.lastMotionY) > this.touchSlop) {
                this.lastMotionY = i;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.activePointerId = -1;
            int y = (int) motionEvent.getY();
            coordinatorLayout = (!canDragView(v) || coordinatorLayout.isPointInChildBounds(v, (int) motionEvent.getX(), y) == null) ? null : true;
            this.isBeingDragged = coordinatorLayout;
            if (this.isBeingDragged != null) {
                this.lastMotionY = y;
                this.activePointerId = motionEvent.getPointerId(0);
                ensureVelocityTracker();
                coordinatorLayout = this.scroller;
                if (coordinatorLayout != null && coordinatorLayout.isFinished() == null) {
                    this.scroller.abortAnimation();
                    return true;
                }
            }
        }
        coordinatorLayout = this.velocityTracker;
        if (coordinatorLayout != null) {
            coordinatorLayout.addMovement(motionEvent);
        }
        return false;
    }

    public boolean onTouchEvent(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        boolean z = true;
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                actionMasked = motionEvent.findPointerIndex(this.activePointerId);
                if (actionMasked == -1) {
                    return false;
                }
                actionMasked = (int) motionEvent.getY(actionMasked);
                int i = this.lastMotionY - actionMasked;
                this.lastMotionY = actionMasked;
                scroll(coordinatorLayout, v, i, getMaxDragOffset(v), 0);
            } else if (actionMasked != 3) {
                if (actionMasked == 6) {
                    coordinatorLayout = motionEvent.getActionIndex() == null ? true : null;
                    this.activePointerId = motionEvent.getPointerId(coordinatorLayout);
                    this.lastMotionY = (int) (motionEvent.getY(coordinatorLayout) + 1056964608);
                }
            }
            coordinatorLayout = null;
            v = this.velocityTracker;
            if (v != null) {
                v.addMovement(motionEvent);
            }
            if (this.isBeingDragged == null) {
                if (coordinatorLayout != null) {
                    z = false;
                }
            }
            return z;
        }
        VelocityTracker velocityTracker = this.velocityTracker;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
            this.velocityTracker.computeCurrentVelocity(1000);
            fling(coordinatorLayout, v, -getScrollRangeForDragFling(v), 0, this.velocityTracker.getYVelocity(this.activePointerId));
            coordinatorLayout = true;
            this.isBeingDragged = false;
            this.activePointerId = -1;
            v = this.velocityTracker;
            if (v != null) {
                v.recycle();
                this.velocityTracker = null;
            }
            v = this.velocityTracker;
            if (v != null) {
                v.addMovement(motionEvent);
            }
            if (this.isBeingDragged == null) {
                if (coordinatorLayout != null) {
                    z = false;
                }
            }
            return z;
        }
        coordinatorLayout = null;
        this.isBeingDragged = false;
        this.activePointerId = -1;
        v = this.velocityTracker;
        if (v != null) {
            v.recycle();
            this.velocityTracker = null;
        }
        v = this.velocityTracker;
        if (v != null) {
            v.addMovement(motionEvent);
        }
        if (this.isBeingDragged == null) {
            if (coordinatorLayout != null) {
                z = false;
            }
        }
        return z;
    }

    int setHeaderTopBottomOffset(CoordinatorLayout coordinatorLayout, V v, int i) {
        return setHeaderTopBottomOffset(coordinatorLayout, v, i, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    int setHeaderTopBottomOffset(CoordinatorLayout coordinatorLayout, V v, int i, int i2, int i3) {
        V topAndBottomOffset = getTopAndBottomOffset();
        if (i2 != 0 && topAndBottomOffset >= i2 && topAndBottomOffset <= i3) {
            v = MathUtils.clamp(i, i2, i3);
            if (topAndBottomOffset != v) {
                setTopAndBottomOffset(v);
                return topAndBottomOffset - v;
            }
        }
        return null;
    }

    int getTopBottomOffsetForScrollingSibling() {
        return getTopAndBottomOffset();
    }

    final int scroll(CoordinatorLayout coordinatorLayout, V v, int i, int i2, int i3) {
        return setHeaderTopBottomOffset(coordinatorLayout, v, getTopBottomOffsetForScrollingSibling() - i, i2, i3);
    }

    final boolean fling(CoordinatorLayout coordinatorLayout, @NonNull V v, int i, int i2, float f) {
        V v2 = v;
        Runnable runnable = this.flingRunnable;
        if (runnable != null) {
            v.removeCallbacks(runnable);
            r0.flingRunnable = null;
        }
        if (r0.scroller == null) {
            r0.scroller = new OverScroller(v.getContext());
        }
        r0.scroller.fling(0, getTopAndBottomOffset(), 0, Math.round(f), 0, 0, i, i2);
        if (r0.scroller.computeScrollOffset()) {
            CoordinatorLayout coordinatorLayout2 = coordinatorLayout;
            r0.flingRunnable = new HeaderBehavior$FlingRunnable(this, coordinatorLayout, v);
            ViewCompat.postOnAnimation(v, r0.flingRunnable);
            return true;
        }
        coordinatorLayout2 = coordinatorLayout;
        onFlingFinished(coordinatorLayout, v);
        return false;
    }

    int getMaxDragOffset(@NonNull V v) {
        return -v.getHeight();
    }

    int getScrollRangeForDragFling(@NonNull V v) {
        return v.getHeight();
    }

    private void ensureVelocityTracker() {
        if (this.velocityTracker == null) {
            this.velocityTracker = VelocityTracker.obtain();
        }
    }
}
