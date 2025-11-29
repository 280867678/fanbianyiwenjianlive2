package com.one.cucumber.p292ui.favo;

import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseFragment;
import com.one.cucumber.loading.Gloading;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11539b;
import com.scwang.smartrefresh.layout.p317b.AbstractC11541d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: com.one.cucumber.ui.favo.BaseRvFragment */
/* loaded from: classes4.dex */
public abstract class BaseRvFragment<T> extends BaseFragment {

    /* renamed from: a */
    protected int f31706a;

    /* renamed from: b */
    protected int f31707b = 20;

    /* renamed from: c */
    protected Gloading.Holder f31708c;

    /* renamed from: d */
    protected RecyclerView f31709d;

    /* renamed from: e */
    protected SmartRefreshLayout f31710e;

    /* renamed from: f */
    protected BaseQuickAdapter f31711f;

    /* renamed from: a */
    protected abstract int mo39171a();

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public abstract void m39954d(BaseQuickAdapter baseQuickAdapter, View view, int i);

    /* renamed from: a */
    protected abstract void mo39167a(BaseViewHolder baseViewHolder, T t);

    /* renamed from: a */
    protected abstract void mo39166a(BaseViewHolder baseViewHolder, T t, Integer num);

    /* renamed from: b */
    protected abstract int mo39163b();

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public abstract void m39955c(BaseQuickAdapter baseQuickAdapter, View view, int i);

    /* renamed from: c */
    protected abstract int mo39161c();

    /* renamed from: d */
    protected abstract int mo39160d();

    /* renamed from: e */
    protected abstract int mo39159e();

    /* renamed from: f */
    protected abstract void mo39158f();

    /* renamed from: g */
    protected abstract void mo39157g();

    /* renamed from: h */
    protected abstract boolean mo39156h();

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return mo39163b() > 0 ? mo39163b() : C8607R.C8611layout.fragment_list;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f31709d = (RecyclerView) findViewById(C8607R.C8610id.recyclerView);
        this.f31710e = (SmartRefreshLayout) findViewById(C8607R.C8610id.refreshLayout);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseFragment
    public void onLazyLoad() {
        super.onLazyLoad();
        if (mo39156h()) {
            m39953i();
        }
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f31708c = Gloading.getDefault().wrap(super.onCreateView(layoutInflater, viewGroup, bundle)).withRetry(new Runnable() { // from class: com.one.cucumber.ui.favo.-$$Lambda$BaseRvFragment$YCZpqBA2AJcRdq_fq8323meBhME
            @Override // java.lang.Runnable
            public final void run() {
                BaseRvFragment.this.m39949m();
            }
        });
        this.f31710e.mo33374a(new AbstractC11541d() { // from class: com.one.cucumber.ui.favo.-$$Lambda$BaseRvFragment$8GRQNwKyuPxQuXGVg4yY3hgyOS0
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11541d
            public final void onRefresh(AbstractC11536j jVar) {
                BaseRvFragment.this.m39956b(jVar);
            }
        });
        this.f31710e.mo33376a(new AbstractC11539b() { // from class: com.one.cucumber.ui.favo.-$$Lambda$BaseRvFragment$YSYF6juUVhba44E40MrIyl4zcGY
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11539b
            public final void onLoadMore(AbstractC11536j jVar) {
                BaseRvFragment.this.m39958a(jVar);
            }
        });
        this.f31708c.showLoading();
        m39951k();
        if (!mo39156h()) {
            m39953i();
        }
        return this.f31708c.getWrapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public /* synthetic */ void m39949m() {
        this.f31708c.showLoading();
        m39953i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m39956b(AbstractC11536j jVar) {
        m39953i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m39958a(AbstractC11536j jVar) {
        mo39158f();
    }

    /* renamed from: k */
    private void m39951k() {
        this.f31709d.setLayoutManager(new GridLayoutManager(this.mContext, mo39171a() > 0 ? mo39171a() : 1));
        this.f31711f = new BaseAdapter(mo39161c());
        this.f31711f.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.ui.favo.-$$Lambda$BaseRvFragment$9cwyCZ6s-1aX2iyJZUFWE1qDPjk
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                BaseRvFragment.this.m39954d(baseQuickAdapter, view, i);
            }
        });
        this.f31711f.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.one.cucumber.ui.favo.-$$Lambda$BaseRvFragment$cu0LH5Durcr1YowWD2DdRWVPNSU
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                BaseRvFragment.this.m39955c(baseQuickAdapter, view, i);
            }
        });
        this.f31709d.setAdapter(this.f31711f);
    }

    /* renamed from: i */
    protected void m39953i() {
        this.f31706a = 1;
        this.f31710e.mo33368b(true);
        mo39158f();
    }

    /* renamed from: l */
    private void m39950l() {
        mo39157g();
        int i = C8607R.C8609drawable.interaction_page_video_empty_img;
        int i2 = C8607R.string.txt_empty;
        if (mo39160d() > 0 || mo39159e() > 0) {
            if (mo39160d() > 0) {
                i = mo39160d();
            }
            if (mo39159e() > 0) {
                i2 = mo39159e();
            }
            this.f31708c.showEmpty(i, i2);
            return;
        }
        this.f31708c.showEmpty();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: j */
    public void m39952j() {
        if (this.f31706a == 1) {
            this.f31708c.showNetError();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m39957a(ArrayList<T> arrayList) {
        if (this.f31706a == 1) {
            this.f31710e.mo33366c();
        } else if (arrayList.size() <= this.f31706a) {
            this.f31710e.mo33355f();
        } else {
            this.f31710e.mo33363d();
        }
        if (arrayList != null && arrayList.size() != 0) {
            if (this.f31706a == 1) {
                this.f31711f.setNewData(arrayList);
            } else {
                this.f31711f.addData((Collection) arrayList);
            }
            this.f31706a++;
            this.f31708c.showLoadSuccess();
        } else if (this.f31706a == 1) {
            m39950l();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m39960a(int i, int i2) {
        this.f31711f.notifyItemChanged(i, Integer.valueOf(i2));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m39959a(int i, int i2, int i3) {
        this.f31711f.notifyItemRangeChanged(i, i2, Integer.valueOf(i3));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.one.cucumber.ui.favo.BaseRvFragment$BaseAdapter */
    /* loaded from: classes4.dex */
    public class BaseAdapter extends BaseQuickAdapter<T, BaseViewHolder> {
        @Override // com.chad.library.adapter.base.BaseQuickAdapter
        protected void convert(BaseViewHolder baseViewHolder, T t) {
        }

        public BaseAdapter(int i) {
            super(i, null);
        }

        /* renamed from: a */
        public void onBindViewHolder(@AbstractC0208af BaseViewHolder baseViewHolder, int i, @AbstractC0208af List<Object> list) {
            super.onBindViewHolder(baseViewHolder, i, list);
            if (list.isEmpty()) {
                BaseRvFragment.this.mo39167a(baseViewHolder, (BaseViewHolder) getData().get(i));
            } else if (list.get(0) instanceof Integer) {
                BaseRvFragment.this.mo39166a(baseViewHolder, (BaseViewHolder) getData().get(i), (Integer) list.get(0));
            }
        }
    }
}
