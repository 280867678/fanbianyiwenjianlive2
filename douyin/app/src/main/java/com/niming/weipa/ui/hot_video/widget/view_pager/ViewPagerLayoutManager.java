package com.niming.weipa.ui.hot_video.widget.view_pager;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.z;

/* loaded from: classes2.dex */
public class ViewPagerLayoutManager extends LinearLayoutManager {
    private static final String f = "ViewPagerLayoutManager";

    /* renamed from: a  reason: collision with root package name */
    private z f8895a;

    /* renamed from: b  reason: collision with root package name */
    private com.niming.weipa.ui.hot_video.widget.view_pager.a f8896b;

    /* renamed from: c  reason: collision with root package name */
    private RecyclerView f8897c;

    /* renamed from: d  reason: collision with root package name */
    private int f8898d;
    private RecyclerView.n e = new a();

    /* loaded from: classes2.dex */
    class a implements RecyclerView.n {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void onChildViewAttachedToWindow(View view) {
            if (ViewPagerLayoutManager.this.f8896b != null && ViewPagerLayoutManager.this.getChildCount() == 1) {
                ViewPagerLayoutManager.this.f8896b.a();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void onChildViewDetachedFromWindow(View view) {
            if (ViewPagerLayoutManager.this.f8898d >= 0) {
                if (ViewPagerLayoutManager.this.f8896b != null) {
                    ViewPagerLayoutManager.this.f8896b.a(true, ViewPagerLayoutManager.this.getPosition(view));
                }
            } else if (ViewPagerLayoutManager.this.f8896b != null) {
                ViewPagerLayoutManager.this.f8896b.a(false, ViewPagerLayoutManager.this.getPosition(view));
            }
        }
    }

    public ViewPagerLayoutManager(Context context, int i) {
        super(context, i, false);
        f();
    }

    private void f() {
        this.f8895a = new z();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.f8895a.attachToRecyclerView(recyclerView);
        this.f8897c = recyclerView;
        this.f8897c.addOnChildAttachStateChangeListener(this.e);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public void onLayoutChildren(RecyclerView.s sVar, RecyclerView.x xVar) {
        super.onLayoutChildren(sVar, xVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void onScrollStateChanged(int i) {
        boolean z = true;
        if (i == 0) {
            int position = getPosition(this.f8895a.findSnapView(this));
            if (this.f8896b != null && getChildCount() == 1) {
                com.niming.weipa.ui.hot_video.widget.view_pager.a aVar = this.f8896b;
                if (position != getItemCount() - 1) {
                    z = false;
                }
                aVar.a(position, z);
            }
        } else if (i == 1) {
            getPosition(this.f8895a.findSnapView(this));
        } else if (i == 2) {
            getPosition(this.f8895a.findSnapView(this));
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public int scrollHorizontallyBy(int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        this.f8898d = i;
        return super.scrollHorizontallyBy(i, sVar, xVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.m
    public int scrollVerticallyBy(int i, RecyclerView.s sVar, RecyclerView.x xVar) {
        this.f8898d = i;
        return super.scrollVerticallyBy(i, sVar, xVar);
    }

    public void a(com.niming.weipa.ui.hot_video.widget.view_pager.a aVar) {
        this.f8896b = aVar;
    }

    public ViewPagerLayoutManager(Context context, int i, boolean z) {
        super(context, i, z);
        f();
    }
}
