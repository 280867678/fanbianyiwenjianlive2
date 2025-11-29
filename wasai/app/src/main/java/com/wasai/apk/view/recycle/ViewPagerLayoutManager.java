package com.wasai.apk.view.recycle;

import android.content.Context;
import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.PagerSnapHelper;
import android.support.p036v7.widget.RecyclerView;
import android.view.View;

/* loaded from: classes2.dex */
public class ViewPagerLayoutManager extends LinearLayoutManager {

    /* renamed from: a */
    private PagerSnapHelper f23411a;

    /* renamed from: b */
    private AbstractC6135e f23412b;

    /* renamed from: c */
    private RecyclerView f23413c;

    /* renamed from: d */
    private int f23414d;

    /* renamed from: f */
    private boolean f23416f;

    /* renamed from: e */
    private int f23415e = -1;

    /* renamed from: g */
    private RecyclerView.AbstractC0664k f23417g = new RecyclerView.AbstractC0664k() { // from class: com.wasai.apk.view.recycle.ViewPagerLayoutManager.1
        @Override // android.support.p036v7.widget.RecyclerView.AbstractC0664k
        /* renamed from: a */
        public void mo3509a(View view) {
            if (!ViewPagerLayoutManager.this.f23416f && ViewPagerLayoutManager.this.f23412b != null && ViewPagerLayoutManager.this.getChildCount() == 1) {
                ViewPagerLayoutManager.this.f23416f = true;
                ViewPagerLayoutManager.this.f23412b.mo3474a();
            }
        }

        @Override // android.support.p036v7.widget.RecyclerView.AbstractC0664k
        /* renamed from: b */
        public void mo3508b(View view) {
            if (ViewPagerLayoutManager.this.f23412b != null) {
                ViewPagerLayoutManager.this.f23412b.mo3472a(view);
            }
        }
    };

    public ViewPagerLayoutManager(Context context, int i) {
        super(context, i, false);
        m3515a();
    }

    /* renamed from: a */
    private void m3515a() {
        this.f23411a = new PagerSnapHelper();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.f23411a.m22053a(recyclerView);
        this.f23413c = recyclerView;
        this.f23413c.addOnChildAttachStateChangeListener(this.f23417g);
    }

    @Override // android.support.p036v7.widget.LinearLayoutManager, android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void onLayoutChildren(RecyclerView.C0670p pVar, RecyclerView.C0678u uVar) {
        super.onLayoutChildren(pVar, uVar);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public void onScrollStateChanged(int i) {
        switch (i) {
            case 0:
                int position = getPosition(this.f23411a.mo22056a(this));
                if (this.f23415e != position) {
                    this.f23415e = position;
                    AbstractC6135e eVar = this.f23412b;
                    if (eVar != null) {
                        boolean z = true;
                        if (position != getItemCount() - 1) {
                            z = false;
                        }
                        eVar.mo3473a(position, z);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                getPosition(this.f23411a.mo22056a(this));
                return;
            case 2:
                getPosition(this.f23411a.mo22056a(this));
                return;
            default:
                return;
        }
    }

    @Override // android.support.p036v7.widget.LinearLayoutManager, android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public int scrollVerticallyBy(int i, RecyclerView.C0670p pVar, RecyclerView.C0678u uVar) {
        this.f23414d = i;
        return super.scrollVerticallyBy(i, pVar, uVar);
    }

    @Override // android.support.p036v7.widget.LinearLayoutManager, android.support.p036v7.widget.RecyclerView.AbstractC0658i
    public int scrollHorizontallyBy(int i, RecyclerView.C0670p pVar, RecyclerView.C0678u uVar) {
        this.f23414d = i;
        return super.scrollHorizontallyBy(i, pVar, uVar);
    }

    /* renamed from: a */
    public void m3511a(AbstractC6135e eVar) {
        this.f23412b = eVar;
    }

    /* renamed from: a */
    public void m3514a(int i) {
        this.f23415e = i;
    }
}
