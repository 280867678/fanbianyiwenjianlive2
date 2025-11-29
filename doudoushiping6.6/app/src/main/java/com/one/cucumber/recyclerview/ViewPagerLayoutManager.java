package com.one.cucumber.recyclerview;

import android.content.Context;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.PagerSnapHelper;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import com.one.cucumber.utils.C10624ag;

/* loaded from: classes4.dex */
public class ViewPagerLayoutManager extends LinearLayoutManager {

    /* renamed from: a */
    private static final String f30830a = "ViewPagerLayoutManager";

    /* renamed from: b */
    private PagerSnapHelper f30831b;

    /* renamed from: c */
    private AbstractC9278c f30832c;

    /* renamed from: d */
    private RecyclerView f30833d;

    /* renamed from: e */
    private int f30834e;

    /* renamed from: f */
    private int f30835f;

    /* renamed from: g */
    private RecyclerView.OnChildAttachStateChangeListener f30836g = new RecyclerView.OnChildAttachStateChangeListener() { // from class: com.one.cucumber.recyclerview.ViewPagerLayoutManager.1
        @Override // android.support.p022v7.widget.RecyclerView.OnChildAttachStateChangeListener
        public void onChildViewAttachedToWindow(View view) {
            if (ViewPagerLayoutManager.this.f30832c != null && ViewPagerLayoutManager.this.getChildCount() == 1) {
                ViewPagerLayoutManager.this.f30832c.mo37317a();
            }
        }

        @Override // android.support.p022v7.widget.RecyclerView.OnChildAttachStateChangeListener
        public void onChildViewDetachedFromWindow(View view) {
            if (ViewPagerLayoutManager.this.f30834e >= 0) {
                if (ViewPagerLayoutManager.this.f30832c != null) {
                    ViewPagerLayoutManager.this.f30832c.mo37314a(true, ViewPagerLayoutManager.this.getPosition(view));
                }
            } else if (ViewPagerLayoutManager.this.f30832c != null) {
                ViewPagerLayoutManager.this.f30832c.mo37314a(false, ViewPagerLayoutManager.this.getPosition(view));
            }
            if (ViewPagerLayoutManager.this.f30835f >= 0) {
                C10624ag.m36660a("PAPATV", "++++++++mDriftx=" + ViewPagerLayoutManager.this.f30835f);
                return;
            }
            C10624ag.m36660a("PAPATV", "---------mDriftx=" + ViewPagerLayoutManager.this.f30835f);
        }
    };

    public ViewPagerLayoutManager(Context context, int i) {
        super(context, i, false);
        m40585a();
    }

    public ViewPagerLayoutManager(Context context, int i, boolean z) {
        super(context, i, z);
        m40585a();
    }

    /* renamed from: a */
    private void m40585a() {
        this.f30831b = new PagerSnapHelper();
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.f30831b.attachToRecyclerView(recyclerView);
        this.f30833d = recyclerView;
        this.f30833d.addOnChildAttachStateChangeListener(this.f30836g);
    }

    @Override // android.support.p022v7.widget.LinearLayoutManager, android.support.p022v7.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        super.onLayoutChildren(recycler, state);
    }

    @Override // android.support.p022v7.widget.RecyclerView.LayoutManager
    public void onScrollStateChanged(int i) {
        boolean z = true;
        if (i == 0) {
            C10624ag.m36660a("PAPATV", "SCROLL_STATE_IDLE");
            View findSnapView = this.f30831b.findSnapView(this);
            if (findSnapView != null) {
                int position = getPosition(findSnapView);
                C10624ag.m36660a("PAPATV", "getPosition(viewIdle),positionIdle=" + position);
                if (this.f30832c != null && getChildCount() == 1) {
                    AbstractC9278c cVar = this.f30832c;
                    if (position != getItemCount() - 1) {
                        z = false;
                    }
                    cVar.mo37315a(position, z);
                }
            }
        } else if (i == 1) {
            C10624ag.m36660a("PAPATV", "SCROLL_STATE_DRAGGING");
            View findSnapView2 = this.f30831b.findSnapView(this);
            if (findSnapView2 != null) {
                int position2 = getPosition(findSnapView2);
                AbstractC9278c cVar2 = this.f30832c;
                if (cVar2 != null) {
                    cVar2.mo37313b(position2);
                }
            }
        } else if (i == 2) {
            C10624ag.m36660a("PAPATV", "SCROLL_STATE_SETTLING");
            View findSnapView3 = this.f30831b.findSnapView(this);
            if (findSnapView3 != null) {
                int position3 = getPosition(findSnapView3);
                AbstractC9278c cVar3 = this.f30832c;
                if (cVar3 != null) {
                    cVar3.mo37316a(position3);
                }
            }
        }
    }

    @Override // android.support.p022v7.widget.LinearLayoutManager, android.support.p022v7.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        this.f30834e = i;
        return super.scrollVerticallyBy(i, recycler, state);
    }

    @Override // android.support.p022v7.widget.LinearLayoutManager, android.support.p022v7.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        this.f30834e = i;
        return super.scrollHorizontallyBy(i, recycler, state);
    }

    /* renamed from: a */
    public void m40583a(AbstractC9278c cVar) {
        this.f30832c = cVar;
    }
}
