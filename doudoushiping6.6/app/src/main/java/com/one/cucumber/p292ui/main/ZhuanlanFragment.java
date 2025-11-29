package com.one.cucumber.p292ui.main;

import android.os.Bundle;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.ChannelRecommendBean;
import com.one.cucumber.base.BaseFragment;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.main.HttpResult;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.NavActivity;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.retrofit.C9314l;
import com.one.cucumber.retrofit.RetrofitException;
import com.one.cucumber.utils.C10724x;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11539b;
import com.scwang.smartrefresh.layout.p317b.AbstractC11541d;
import com.tomatolive.library.http.RequestParams;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.one.cucumber.ui.main.ZhuanlanFragment */
/* loaded from: classes4.dex */
public class ZhuanlanFragment extends BaseFragment {

    /* renamed from: a */
    private ArrayList<ChannelRecommendBean> f32820a;

    /* renamed from: b */
    private BaseQuickAdapter<ChannelRecommendBean, BaseViewHolder> f32821b;

    /* renamed from: c */
    private RecyclerView f32822c;

    /* renamed from: d */
    private SmartRefreshLayout f32823d;

    /* renamed from: e */
    private Gloading.Holder f32824e;

    /* renamed from: f */
    private int f32825f;

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_zhuanlan;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f32822c = (RecyclerView) findViewById(C8607R.C8610id.recyclerView);
        this.f32823d = (SmartRefreshLayout) findViewById(C8607R.C8610id.refreshLayout);
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f32824e = Gloading.getDefault().wrap(super.onCreateView(layoutInflater, viewGroup, bundle)).withRetry(new Runnable() { // from class: com.one.cucumber.ui.main.-$$Lambda$ZhuanlanFragment$7GaFVXqSsEunSP6osCoYGQAuMG8
            @Override // java.lang.Runnable
            public final void run() {
                ZhuanlanFragment.this.m39135d();
            }
        });
        this.f32824e.showLoading();
        this.f32823d.mo33374a(new AbstractC11541d() { // from class: com.one.cucumber.ui.main.-$$Lambda$ZhuanlanFragment$l2gJK0IBGwzx5kZG1dUM_Izz25o
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11541d
            public final void onRefresh(AbstractC11536j jVar) {
                ZhuanlanFragment.this.m39137b(jVar);
            }
        });
        this.f32823d.mo33376a(new AbstractC11539b() { // from class: com.one.cucumber.ui.main.-$$Lambda$ZhuanlanFragment$OaniqCYcLKATz5UbM5p4aAWTr_s
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11539b
            public final void onLoadMore(AbstractC11536j jVar) {
                ZhuanlanFragment.this.m39140a(jVar);
            }
        });
        m39136c();
        return this.f32824e.getWrapper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public /* synthetic */ void m39135d() {
        this.f32824e.showLoading();
        m39138b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m39137b(AbstractC11536j jVar) {
        m39138b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m39140a(AbstractC11536j jVar) {
        m39143a();
    }

    /* renamed from: b */
    private void m39138b() {
        this.f32825f = 1;
        this.f32823d.mo33368b(true);
        m39143a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseFragment
    public void onLazyLoad() {
        super.onLazyLoad();
        m39138b();
    }

    /* renamed from: c */
    private void m39136c() {
        this.f32820a = new ArrayList<>();
        this.f32822c.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f32821b = new BaseQuickAdapter<ChannelRecommendBean, BaseViewHolder>(C8607R.C8611layout.item_zhuanlan_recommend, this.f32820a) { // from class: com.one.cucumber.ui.main.ZhuanlanFragment.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void convert(BaseViewHolder baseViewHolder, ChannelRecommendBean channelRecommendBean) {
                C8930b.m41340a((ImageView) baseViewHolder.getView(C8607R.C8610id.iv_img), channelRecommendBean.getCover(), C8930b.m41352a(10));
                baseViewHolder.setText(C8607R.C8610id.tv_name, channelRecommendBean.getNavName());
                baseViewHolder.setText(C8607R.C8610id.tv_des, channelRecommendBean.getIntro());
            }
        };
        this.f32821b.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.ui.main.-$$Lambda$ZhuanlanFragment$WYObV0P2g3HX8yP8dQ_1IqzZTXY
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                ZhuanlanFragment.this.m39142a(baseQuickAdapter, view, i);
            }
        });
        this.f32822c.setAdapter(this.f32821b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m39142a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        ChannelRecommendBean channelRecommendBean = this.f32820a.get(i);
        NavActivity.m40359a(this.mContext, channelRecommendBean.getId(), 1, channelRecommendBean.getNavName());
        C8932e.m41311a("发现", C9025c.C9066f.C9072f.f29954a, channelRecommendBean.getId() + C10724x.m35987d(channelRecommendBean.getNavName()));
    }

    /* renamed from: a */
    public void m39143a() {
        HashMap hashMap = new HashMap();
        hashMap.put(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(this.f32825f));
        hashMap.put(RequestParams.PAGE_SIZE, 10);
        C9314l.m40425a(this.mContext, C8915i.f29245cH, new TypeToken<HttpResult<ArrayList<ChannelRecommendBean>>>() { // from class: com.one.cucumber.ui.main.ZhuanlanFragment.3
        }.getType(), (Map<String, Object>) hashMap, true, (C9314l.AbstractC9318a) new C9314l.AbstractC9318a<ArrayList<ChannelRecommendBean>>() { // from class: com.one.cucumber.ui.main.ZhuanlanFragment.2
            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35061a(HttpResult<ArrayList<ChannelRecommendBean>> httpResult) {
                ZhuanlanFragment.this.m39139a(httpResult.data);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35060a(RetrofitException.ResponseThrowable responseThrowable) {
                ZhuanlanFragment.this.f32824e.showNetError();
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: b */
            public void mo35059b(HttpResult<ArrayList<ChannelRecommendBean>> httpResult) {
                ZhuanlanFragment.this.m39139a(httpResult.data);
            }

            @Override // com.one.cucumber.retrofit.C9314l.AbstractC9318a
            /* renamed from: a */
            public void mo35062a() {
                ZhuanlanFragment.this.f32824e.showNetError();
            }
        });
    }

    /* renamed from: a */
    public void m39139a(ArrayList<ChannelRecommendBean> arrayList) {
        this.f32824e.showLoadSuccess();
        if (arrayList == null || arrayList.size() == 0) {
            if (this.f32825f == 1) {
                this.f32824e.showEmpty();
            }
            this.f32823d.mo33355f();
            return;
        }
        this.f32823d.mo33366c();
        this.f32823d.mo33363d();
        if (this.f32825f == 1) {
            this.f32820a.clear();
            this.f32821b.setNewData(arrayList);
        } else {
            this.f32821b.addData(arrayList);
        }
        this.f32825f++;
        this.f32820a.addAll(arrayList);
    }
}
