package com.seven.movie.commonres.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import java.lang.reflect.Field;

/* loaded from: classes10.dex */
public class HLWNestedScrollView extends NestedScrollView {
    private boolean mInTouch;
    private ScrollListener mScrollListener;
    private OverScroller mScroller;

    /* loaded from: classes10.dex */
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
        this.mInTouch = false;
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
        ScrollListener scrollListener;
        boolean booleanValue = ((Boolean) getField(this, "androidx.core.widget.NestedScrollView", "mIsBeingDragged")).booleanValue();
        if (this.mScroller.isFinished() && !booleanValue && !this.mInTouch && (scrollListener = this.mScrollListener) != null) {
            scrollListener.stopScroller();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0011, code lost:
        if (r4 != 3) goto L_0x001d;
     */
    @Override // androidx.core.widget.NestedScrollView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean onTouchEvent = super.onTouchEvent(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                }
            }
            this.mInTouch = false;
            checkScrollStop();
            return onTouchEvent;
        }
        this.mInTouch = true;
        return onTouchEvent;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public void computeScroll() {
        super.computeScroll();
        checkScrollStop();
    }

    public Object getField(Object obj, String str, String str2) {
        try {
            Field declaredField = Class.forName(str).getDeclaredField(str2);
            declaredField.setAccessible(true);
            return declaredField.get(obj);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
            return null;
        } catch (NoSuchFieldException e3) {
            e3.printStackTrace();
            return null;
        }
    }

    public boolean setField(Object obj, String str, String str2, Object obj2) {
        try {
            Field declaredField = Class.forName(str).getDeclaredField(str2);
            declaredField.setAccessible(true);
            declaredField.set(obj, obj2);
            return true;
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            return false;
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
            return false;
        } catch (NoSuchFieldException e3) {
            e3.printStackTrace();
            return false;
        }
    }
}
