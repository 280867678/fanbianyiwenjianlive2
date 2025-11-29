package com.google.android.exoplayer2.util;

import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.shencoder.pagergridlayoutmanager.PagerGridLayoutManager;

/* renamed from: com.google.android.exoplayer2.util.qr */
/* loaded from: classes3.dex */
public class C1794qr extends RecyclerView.SimpleOnItemTouchListener {
    public final PagerGridLayoutManager OooO00o;
    public final RecyclerView OooO0O0;
    public int OooO0OO;
    public int OooO0Oo;
    public int OooO0o0;

    public C1794qr(PagerGridLayoutManager pagerGridLayoutManager, RecyclerView recyclerView) {
        this.OooO00o = pagerGridLayoutManager;
        this.OooO0O0 = recyclerView;
    }

    public final void OooO00o(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.OooO0OO) {
            int i = actionIndex == 0 ? 1 : 0;
            this.OooO0OO = motionEvent.getPointerId(i);
            this.OooO0Oo = (int) (motionEvent.getX(i) + 0.5f);
            this.OooO0o0 = (int) (motionEvent.getY(i) + 0.5f);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SimpleOnItemTouchListener, androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public boolean onInterceptTouchEvent(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (PagerGridLayoutManager.OooOoo0) {
            String str = "onInterceptTouchEvent-actionMasked: " + actionMasked + ", actionIndex: " + actionIndex;
        }
        if (actionMasked != 0) {
            if (actionMasked == 2) {
                int findPointerIndex = motionEvent.findPointerIndex(this.OooO0OO);
                if (findPointerIndex < 0) {
                    return false;
                }
                int x = ((int) (motionEvent.getX(findPointerIndex) + 0.5f)) - this.OooO0Oo;
                int y = ((int) (motionEvent.getY(findPointerIndex) + 0.5f)) - this.OooO0o0;
                if (this.OooO00o.canScrollHorizontally()) {
                    this.OooO0O0.getParent().requestDisallowInterceptTouchEvent(this.OooO0O0.canScrollHorizontally(-x));
                }
                if (this.OooO00o.canScrollVertically()) {
                    this.OooO0O0.getParent().requestDisallowInterceptTouchEvent(this.OooO0O0.canScrollVertically(-y));
                }
            } else if (actionMasked != 5) {
                if (actionMasked == 6) {
                    OooO00o(motionEvent);
                }
            }
            return false;
        }
        this.OooO0OO = motionEvent.getPointerId(actionIndex);
        this.OooO0Oo = (int) (motionEvent.getX(actionIndex) + 0.5f);
        this.OooO0o0 = (int) (motionEvent.getY(actionIndex) + 0.5f);
        this.OooO0O0.getParent().requestDisallowInterceptTouchEvent(true);
        return false;
    }
}
