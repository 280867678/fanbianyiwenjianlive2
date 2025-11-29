package com.dingmouren.layoutmanagergroup.viewpager;

import android.content.Context;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.PagerSnapHelper;
import android.support.v7.widget.RecyclerView;
import android.view.View;

/* loaded from: classes.dex */
public class ViewPagerLayoutManager extends LinearLayoutManager {

    /* renamed from: b  reason: collision with root package name */
    public PagerSnapHelper f1259b;

    /* renamed from: c  reason: collision with root package name */
    public e.h.a.c.a f1260c;

    /* renamed from: d  reason: collision with root package name */
    public RecyclerView f1261d;

    /* renamed from: e  reason: collision with root package name */
    public int f1262e;

    /* renamed from: f  reason: collision with root package name */
    public RecyclerView.OnChildAttachStateChangeListener f1263f = new a();

    /* loaded from: classes.dex */
    public class a implements RecyclerView.OnChildAttachStateChangeListener {
        public a() {
        }

        @Override // android.support.v7.widget.RecyclerView.OnChildAttachStateChangeListener
        public void onChildViewAttachedToWindow(View view) {
            if (ViewPagerLayoutManager.this.f1260c != null && ViewPagerLayoutManager.this.getChildCount() == 1) {
                ViewPagerLayoutManager.this.f1260c.M();
            }
        }

        @Override // android.support.v7.widget.RecyclerView.OnChildAttachStateChangeListener
        public void onChildViewDetachedFromWindow(View view) {
            if (ViewPagerLayoutManager.this.f1262e >= 0) {
                if (ViewPagerLayoutManager.this.f1260c != null) {
                    ViewPagerLayoutManager.this.f1260c.a(true, ViewPagerLayoutManager.this.getPosition(view));
                }
            } else if (ViewPagerLayoutManager.this.f1260c != null) {
                ViewPagerLayoutManager.this.f1260c.a(false, ViewPagerLayoutManager.this.getPosition(view));
            }
        }
    }

    public ViewPagerLayoutManager(Context context, int i2) {
        super(context, i2, false);
        b();
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.f1259b.attachToRecyclerView(recyclerView);
        this.f1261d = recyclerView;
        this.f1261d.addOnChildAttachStateChangeListener(this.f1263f);
    }

    @Override // android.support.v7.widget.LinearLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        super.onLayoutChildren(recycler, state);
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public void onScrollStateChanged(int i2) {
        boolean z = true;
        if (i2 == 0) {
            int position = getPosition(this.f1259b.findSnapView(this));
            if (this.f1260c != null && getChildCount() == 1) {
                e.h.a.c.a aVar = this.f1260c;
                if (position != getItemCount() - 1) {
                    z = false;
                }
                aVar.a(position, z);
            }
        } else if (i2 == 1) {
            getPosition(this.f1259b.findSnapView(this));
        } else if (i2 == 2) {
            getPosition(this.f1259b.findSnapView(this));
        }
    }

    @Override // android.support.v7.widget.LinearLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i2, RecyclerView.Recycler recycler, RecyclerView.State state) {
        this.f1262e = i2;
        return super.scrollHorizontallyBy(i2, recycler, state);
    }

    @Override // android.support.v7.widget.LinearLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i2, RecyclerView.Recycler recycler, RecyclerView.State state) {
        this.f1262e = i2;
        return super.scrollVerticallyBy(i2, recycler, state);
    }

    public void setOnViewPagerListener(e.h.a.c.a aVar) {
        this.f1260c = aVar;
    }

    public final void b() {
        this.f1259b = new PagerSnapHelper();
    }
}
