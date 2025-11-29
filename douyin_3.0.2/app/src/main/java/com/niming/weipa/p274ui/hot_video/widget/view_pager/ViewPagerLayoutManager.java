package com.niming.weipa.p274ui.hot_video.widget.view_pager;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: com.niming.weipa.ui.hot_video.widget.view_pager.ViewPagerLayoutManager */
/* loaded from: classes2.dex */
public class ViewPagerLayoutManager extends LinearLayoutManager {

    /* renamed from: a */
    private static final String f28015a = "ViewPagerLayoutManager";

    /* renamed from: b */
    private PagerSnapHelper f28016b;

    /* renamed from: c */
    private OnViewPagerListener f28017c;

    /* renamed from: d */
    private RecyclerView f28018d;

    /* renamed from: e */
    private int f28019e;

    /* renamed from: f */
    private RecyclerView.AbstractC0816h f28020f = new RecyclerView.AbstractC0816h() { // from class: com.niming.weipa.ui.hot_video.widget.view_pager.ViewPagerLayoutManager.1
        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0816h
        /* renamed from: a */
        public void mo7745a(View view) {
            if (ViewPagerLayoutManager.this.f28017c != null && ViewPagerLayoutManager.this.m32825G() == 1) {
                ViewPagerLayoutManager.this.f28017c.m7743a();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0816h
        /* renamed from: b */
        public void mo7744b(View view) {
            if (ViewPagerLayoutManager.this.f28019e >= 0) {
                if (ViewPagerLayoutManager.this.f28017c != null) {
                    ViewPagerLayoutManager.this.f28017c.m7741a(true, ViewPagerLayoutManager.this.m32746e(view));
                }
            } else if (ViewPagerLayoutManager.this.f28017c != null) {
                ViewPagerLayoutManager.this.f28017c.m7741a(false, ViewPagerLayoutManager.this.m32746e(view));
            }
        }
    };

    public ViewPagerLayoutManager(Context context, int i) {
        super(context, i, false);
        m7751b();
    }

    public ViewPagerLayoutManager(Context context, int i, boolean z) {
        super(context, i, z);
        m7751b();
    }

    /* renamed from: b */
    private void m7751b() {
        this.f28016b = new PagerSnapHelper();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: d */
    public void mo7747d(RecyclerView recyclerView) {
        super.mo7747d(recyclerView);
        this.f28016b.mo23810a(recyclerView);
        this.f28018d = recyclerView;
        this.f28018d.m32968a(this.f28020f);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: c */
    public void mo7748c(RecyclerView.C0822m mVar, RecyclerView.C0829r rVar) {
        super.mo7748c(mVar, rVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: m */
    public void mo7746m(int i) {
        switch (i) {
            case 0:
                int e = m32746e(this.f28016b.mo23811a(this));
                if (this.f28017c != null) {
                    boolean z = true;
                    if (m32825G() == 1) {
                        OnViewPagerListener aVar = this.f28017c;
                        if (e != mo28462U() - 1) {
                            z = false;
                        }
                        aVar.m7742a(e, z);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                m32746e(this.f28016b.mo23811a(this));
                return;
            case 2:
                m32746e(this.f28016b.mo23811a(this));
                return;
            default:
                return;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: b */
    public int mo7750b(int i, RecyclerView.C0822m mVar, RecyclerView.C0829r rVar) {
        this.f28019e = i;
        return super.mo7750b(i, mVar, rVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0811g
    /* renamed from: a */
    public int mo7754a(int i, RecyclerView.C0822m mVar, RecyclerView.C0829r rVar) {
        this.f28019e = i;
        return super.mo7754a(i, mVar, rVar);
    }

    /* renamed from: a */
    public void m7752a(OnViewPagerListener aVar) {
        this.f28017c = aVar;
    }
}
