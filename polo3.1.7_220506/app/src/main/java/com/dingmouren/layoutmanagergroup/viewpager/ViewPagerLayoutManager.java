package com.dingmouren.layoutmanagergroup.viewpager;

import android.content.Context;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.PagerSnapHelper;
import android.support.p004v7.widget.RecyclerView;
import android.view.View;
import p067e.p162h.p163a.p166c.OnViewPagerListener;

/* loaded from: classes.dex */
public class ViewPagerLayoutManager extends LinearLayoutManager {

    /* renamed from: b */
    public PagerSnapHelper f2007b;

    /* renamed from: c */
    public OnViewPagerListener f2008c;

    /* renamed from: d */
    public RecyclerView f2009d;

    /* renamed from: e */
    public int f2010e;

    /* renamed from: f */
    public RecyclerView.OnChildAttachStateChangeListener f2011f = new C0932a();

    /* renamed from: com.dingmouren.layoutmanagergroup.viewpager.ViewPagerLayoutManager$a */
    /* loaded from: classes.dex */
    public class C0932a implements RecyclerView.OnChildAttachStateChangeListener {
        public C0932a() {
        }

        @Override // android.support.p004v7.widget.RecyclerView.OnChildAttachStateChangeListener
        public void onChildViewAttachedToWindow(View view) {
            if (ViewPagerLayoutManager.this.f2008c != null && ViewPagerLayoutManager.this.getChildCount() == 1) {
                ViewPagerLayoutManager.this.f2008c.mo8839M();
            }
        }

        @Override // android.support.p004v7.widget.RecyclerView.OnChildAttachStateChangeListener
        public void onChildViewDetachedFromWindow(View view) {
            if (ViewPagerLayoutManager.this.f2010e >= 0) {
                if (ViewPagerLayoutManager.this.f2008c != null) {
                    ViewPagerLayoutManager.this.f2008c.mo8837a(true, ViewPagerLayoutManager.this.getPosition(view));
                }
            } else if (ViewPagerLayoutManager.this.f2008c != null) {
                ViewPagerLayoutManager.this.f2008c.mo8837a(false, ViewPagerLayoutManager.this.getPosition(view));
            }
        }
    }

    public ViewPagerLayoutManager(Context context, int i) {
        super(context, i, false);
        m19914b();
    }

    @Override // android.support.p004v7.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.f2007b.attachToRecyclerView(recyclerView);
        this.f2009d = recyclerView;
        this.f2009d.addOnChildAttachStateChangeListener(this.f2011f);
    }

    @Override // android.support.p004v7.widget.LinearLayoutManager, android.support.p004v7.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        super.onLayoutChildren(recycler, state);
    }

    @Override // android.support.p004v7.widget.RecyclerView.LayoutManager
    public void onScrollStateChanged(int i) {
        boolean z = true;
        if (i == 0) {
            int position = getPosition(this.f2007b.findSnapView(this));
            if (this.f2008c != null && getChildCount() == 1) {
                OnViewPagerListener aVar = this.f2008c;
                if (position != getItemCount() - 1) {
                    z = false;
                }
                aVar.mo8838a(position, z);
            }
        } else if (i == 1) {
            getPosition(this.f2007b.findSnapView(this));
        } else if (i == 2) {
            getPosition(this.f2007b.findSnapView(this));
        }
    }

    @Override // android.support.p004v7.widget.LinearLayoutManager, android.support.p004v7.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        this.f2010e = i;
        return super.scrollHorizontallyBy(i, recycler, state);
    }

    @Override // android.support.p004v7.widget.LinearLayoutManager, android.support.p004v7.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        this.f2010e = i;
        return super.scrollVerticallyBy(i, recycler, state);
    }

    public void setOnViewPagerListener(OnViewPagerListener aVar) {
        this.f2008c = aVar;
    }

    /* renamed from: b */
    public final void m19914b() {
        this.f2007b = new PagerSnapHelper();
    }
}
