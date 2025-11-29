package com.cxw.comment.ext.view;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.util.AbstractC1732p;

/* loaded from: classes3.dex */
public class ViewPagerLayoutManager extends LinearLayoutManager {
    public PagerSnapHelper OooO0Oo;
    public int OooO0o;
    public AbstractC1732p OooO0o0;
    public final RecyclerView.OnChildAttachStateChangeListener OooO0oO = new OooO00o();

    /* loaded from: classes3.dex */
    public class OooO00o implements RecyclerView.OnChildAttachStateChangeListener {
        public OooO00o() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
        public void onChildViewAttachedToWindow(@NonNull View view) {
            if (ViewPagerLayoutManager.this.OooO0o0 != null && ViewPagerLayoutManager.this.getChildCount() == 1) {
                ViewPagerLayoutManager.this.OooO0o0.OooO0OO();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
        public void onChildViewDetachedFromWindow(@NonNull View view) {
            if (ViewPagerLayoutManager.this.OooO0o0 != null) {
                ViewPagerLayoutManager.this.OooO0o0.OooO0O0(ViewPagerLayoutManager.this.OooO0o >= 0, ViewPagerLayoutManager.this.getPosition(view));
            }
        }
    }

    public ViewPagerLayoutManager(Context context, int i) {
        super(context, i, false);
        OooO0OO();
    }

    public final void OooO0OO() {
        this.OooO0Oo = new PagerSnapHelper();
    }

    public void OooO0Oo(AbstractC1732p pVar) {
        this.OooO0o0 = pVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.OooO0Oo.attachToRecyclerView(recyclerView);
        recyclerView.addOnChildAttachStateChangeListener(this.OooO0oO);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onScrollStateChanged(int i) {
        View findSnapView;
        if (i == 0 && (findSnapView = this.OooO0Oo.findSnapView(this)) != null) {
            int position = getPosition(findSnapView);
            if (this.OooO0o0 != null && getChildCount() <= 2) {
                AbstractC1732p pVar = this.OooO0o0;
                boolean z = true;
                if (position != getItemCount() - 1) {
                    z = false;
                }
                pVar.OooO00o(position, z);
            }
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        this.OooO0o = i;
        return super.scrollHorizontallyBy(i, recycler, state);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        this.OooO0o = i;
        return super.scrollVerticallyBy(i, recycler, state);
    }
}
