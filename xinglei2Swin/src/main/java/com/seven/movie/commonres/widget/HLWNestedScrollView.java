package com.seven.movie.commonres.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;

public class HLWNestedScrollView extends NestedScrollView {
    private boolean mInTouch;
    private ScrollListener mScrollListener;
    private OverScroller mScroller;

    public interface ScrollListener {
        void stopScroller();
    }

    public HLWNestedScrollView(@NonNull Context context) {
        this(context, null);
    }

    public HLWNestedScrollView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public HLWNestedScrollView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mInTouch = null;
        initView();
    }

    public void initView() {
        this.mScroller = new OverScroller(getContext());
        setField(this, "androidx.core.widget.NestedScrollView", "mScroller", this.mScroller);
    }

    public void setScrollListener(ScrollListener scrollListener) {
        this.mScrollListener = scrollListener;
    }

    private void checkScrollStop() {
        boolean booleanValue = ((Boolean) getField(this, "androidx.core.widget.NestedScrollView", "mIsBeingDragged")).booleanValue();
        if (this.mScroller.isFinished() && !booleanValue && !this.mInTouch) {
            ScrollListener scrollListener = this.mScrollListener;
            if (scrollListener != null) {
                scrollListener.stopScroller();
            }
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean onTouchEvent = super.onTouchEvent(motionEvent);
        motionEvent = motionEvent.getActionMasked();
        if (motionEvent != null) {
            if (motionEvent != 1) {
                if (motionEvent != 2) {
                    if (motionEvent != 3) {
                        return onTouchEvent;
                    }
                }
            }
            this.mInTouch = null;
            checkScrollStop();
            return onTouchEvent;
        }
        this.mInTouch = true;
        return onTouchEvent;
    }

    public void computeScroll() {
        super.computeScroll();
        checkScrollStop();
    }

    public Object getField(Object obj, String str, String str2) {
        try {
            str = Class.forName(str).getDeclaredField(str2);
            str.setAccessible(true);
            return str.get(obj);
        } catch (Object obj2) {
            obj2.printStackTrace();
            return null;
        } catch (Object obj22) {
            obj22.printStackTrace();
            return null;
        } catch (Object obj222) {
            obj222.printStackTrace();
            return null;
        }
    }

    public boolean setField(Object obj, String str, String str2, Object obj2) {
        try {
            str = Class.forName(str).getDeclaredField(str2);
            str.setAccessible(true);
            str.set(obj, obj2);
            return true;
        } catch (Object obj3) {
            obj3.printStackTrace();
            return false;
        } catch (Object obj32) {
            obj32.printStackTrace();
            return false;
        } catch (Object obj322) {
            obj322.printStackTrace();
            return false;
        }
    }
}
