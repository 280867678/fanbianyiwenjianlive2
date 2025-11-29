package com.cxw.comment.ext.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes3.dex */
public class HorizontalRecyclerview extends RecyclerView {
    public int OooO0Oo;
    public int OooO0o0;

    public HorizontalRecyclerview(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean z = true;
        if (action == 0) {
            this.OooO0Oo = (int) motionEvent.getX();
            this.OooO0o0 = (int) motionEvent.getY();
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (action == 2) {
            int x = (int) motionEvent.getX();
            int abs = Math.abs(x - this.OooO0Oo);
            int abs2 = Math.abs(((int) motionEvent.getY()) - this.OooO0o0);
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) getLayoutManager();
            int findLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
            int findFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
            int itemCount = linearLayoutManager.getItemCount();
            if (abs <= abs2) {
                getParent().requestDisallowInterceptTouchEvent(false);
            } else if (findLastCompletelyVisibleItemPosition != itemCount - 1 || this.OooO0Oo <= x) {
                ViewParent parent = getParent();
                if (findFirstCompletelyVisibleItemPosition == 0 && this.OooO0Oo < x) {
                    z = false;
                }
                parent.requestDisallowInterceptTouchEvent(z);
            } else {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
