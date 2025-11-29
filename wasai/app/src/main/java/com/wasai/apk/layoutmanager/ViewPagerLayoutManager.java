package com.wasai.apk.layoutmanager;

import android.content.Context;
import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.PagerSnapHelper;
import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import com.wasai.apk.p431f.OnViewPagerListener;

/* loaded from: classes2.dex */
public class ViewPagerLayoutManager extends LinearLayoutManager {

    /* renamed from: a */
    private PagerSnapHelper f23236a;

    /* renamed from: b */
    private OnViewPagerListener f23237b;

    /* renamed from: c */
    private int f23238c;

    /* renamed from: d */
    private RecyclerView.AbstractC0664k f23239d = new RecyclerView.AbstractC0664k() { // from class: com.wasai.apk.layoutmanager.ViewPagerLayoutManager.1
        @Override // android.support.p036v7.widget.RecyclerView.AbstractC0664k
        /* renamed from: a */
        public void mo3509a(View view) {
            if (ViewPagerLayoutManager.this.f23237b != null && ViewPagerLayoutManager.this.getChildCount() == 1) {
                ViewPagerLayoutManager.this.f23237b.mo4111a();
            }
        }

        @Override // android.support.p036v7.widget.RecyclerView.AbstractC0664k
        /* renamed from: b */
        public void mo3508b(View view) {
            if (ViewPagerLayoutManager.this.f23238c >= 0) {
                if (ViewPagerLayoutManager.this.f23237b != null) {
                    ViewPagerLayoutManager.this.f23237b.mo4109a(true, ViewPagerLayoutManager.this.getPosition(view));
                }
            } else if (ViewPagerLayoutManager.this.f23237b != null) {
                ViewPagerLayoutManager.this.f23237b.mo4109a(false, ViewPagerLayoutManager.this.getPosition(view));
            }
        }
    };

    public ViewPagerLayoutManager(Context context, int i) {
        super(context, i, false);
        m3687a();
    }

    /* renamed from: a */
    private void m3687a() {
        this.f23236a = new PagerSnapHelper();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.f23236a.m22053a(recyclerView);
        recyclerView.addOnChildAttachStateChangeListener(this.f23239d);
    }

    @Override // android.support.p036v7.widget.LinearLayoutManager, android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void onLayoutChildren(RecyclerView.C0670p pVar, RecyclerView.C0678u uVar) {
        super.onLayoutChildren(pVar, uVar);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void onScrollStateChanged(int i) {
        switch (i) {
            case 0:
                View a = this.f23236a.mo22056a(this);
                if (a != null) {
                    int position = getPosition(a);
                    if (this.f23237b != null) {
                        boolean z = true;
                        if (getChildCount() == 1) {
                            OnViewPagerListener eVar = this.f23237b;
                            if (position != getItemCount() - 1) {
                                z = false;
                            }
                            eVar.mo4110a(position, z);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
            default:
                return;
        }
    }

    @Override // android.support.p036v7.widget.LinearLayoutManager, android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public int scrollVerticallyBy(int i, RecyclerView.C0670p pVar, RecyclerView.C0678u uVar) {
        this.f23238c = i;
        return super.scrollVerticallyBy(i, pVar, uVar);
    }

    @Override // android.support.p036v7.widget.LinearLayoutManager, android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public int scrollHorizontallyBy(int i, RecyclerView.C0670p pVar, RecyclerView.C0678u uVar) {
        this.f23238c = i;
        return super.scrollHorizontallyBy(i, pVar, uVar);
    }

    /* renamed from: a */
    public void m3686a(OnViewPagerListener eVar) {
        this.f23237b = eVar;
    }
}
