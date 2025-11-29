package com.niming.weipa.p298ui.hot_video.widget.view_pager;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: com.niming.weipa.ui.hot_video.widget.view_pager.ViewPagerLayoutManager */
/* loaded from: classes2.dex */
public class ViewPagerLayoutManager extends LinearLayoutManager {

    /* renamed from: a */
    private static final String f31026a = "ViewPagerLayoutManager";

    /* renamed from: b */
    private PagerSnapHelper f31027b;

    /* renamed from: c */
    private OnViewPagerListener f31028c;

    /* renamed from: d */
    private RecyclerView f31029d;

    /* renamed from: e */
    private int f31030e;

    /* renamed from: f */
    private RecyclerView.AbstractC0943g f31031f = new RecyclerView.AbstractC0943g() { // from class: com.niming.weipa.ui.hot_video.widget.view_pager.ViewPagerLayoutManager.1
        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0943g
        public void onChildViewAttachedToWindow(View view) {
            if (ViewPagerLayoutManager.this.f31028c != null && ViewPagerLayoutManager.this.getChildCount() == 1) {
                ViewPagerLayoutManager.this.f31028c.m8753a();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0943g
        public void onChildViewDetachedFromWindow(View view) {
            if (ViewPagerLayoutManager.this.f31030e >= 0) {
                if (ViewPagerLayoutManager.this.f31028c != null) {
                    ViewPagerLayoutManager.this.f31028c.m8751a(true, ViewPagerLayoutManager.this.getPosition(view));
                }
            } else if (ViewPagerLayoutManager.this.f31028c != null) {
                ViewPagerLayoutManager.this.f31028c.m8751a(false, ViewPagerLayoutManager.this.getPosition(view));
            }
        }
    };

    public ViewPagerLayoutManager(Context context, int i) {
        super(context, i, false);
        m8757a();
    }

    public ViewPagerLayoutManager(Context context, int i, boolean z) {
        super(context, i, z);
        m8757a();
    }

    /* renamed from: a */
    private void m8757a() {
        this.f31027b = new PagerSnapHelper();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.f31027b.attachToRecyclerView(recyclerView);
        this.f31029d = recyclerView;
        this.f31029d.addOnChildAttachStateChangeListener(this.f31031f);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onLayoutChildren(RecyclerView.C0949l lVar, RecyclerView.C0956q qVar) {
        super.onLayoutChildren(lVar, qVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public void onScrollStateChanged(int i) {
        switch (i) {
            case 0:
                int position = getPosition(this.f31027b.findSnapView(this));
                if (this.f31028c != null) {
                    boolean z = true;
                    if (getChildCount() == 1) {
                        OnViewPagerListener aVar = this.f31028c;
                        if (position != getItemCount() - 1) {
                            z = false;
                        }
                        aVar.m8752a(position, z);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                getPosition(this.f31027b.findSnapView(this));
                return;
            case 2:
                getPosition(this.f31027b.findSnapView(this));
                return;
            default:
                return;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public int scrollVerticallyBy(int i, RecyclerView.C0949l lVar, RecyclerView.C0956q qVar) {
        this.f31030e = i;
        return super.scrollVerticallyBy(i, lVar, qVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0938f
    public int scrollHorizontallyBy(int i, RecyclerView.C0949l lVar, RecyclerView.C0956q qVar) {
        this.f31030e = i;
        return super.scrollHorizontallyBy(i, lVar, qVar);
    }

    /* renamed from: a */
    public void m8755a(OnViewPagerListener aVar) {
        this.f31028c = aVar;
    }
}
