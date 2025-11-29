package com.seven.movie.commonres.widget;

import android.content.Context;
import android.util.AttributeSet;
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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r4) {
        /*
            r3 = this;
            boolean r0 = super.onTouchEvent(r4)
            int r4 = r4.getActionMasked()
            r1 = 1
            if (r4 == 0) goto L_0x001b
            if (r4 == r1) goto L_0x0014
            r2 = 2
            if (r4 == r2) goto L_0x001b
            r1 = 3
            if (r4 == r1) goto L_0x0014
            goto L_0x001d
        L_0x0014:
            r4 = 0
            r3.mInTouch = r4
            r3.checkScrollStop()
            goto L_0x001d
        L_0x001b:
            r3.mInTouch = r1
        L_0x001d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonres.widget.HLWNestedScrollView.onTouchEvent(android.view.MotionEvent):boolean");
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
