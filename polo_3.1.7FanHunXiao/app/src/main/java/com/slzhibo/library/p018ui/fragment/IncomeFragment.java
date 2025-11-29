package com.slzhibo.library.p018ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.view.View;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.IncomeMenuEntity;
import com.slzhibo.library.model.TotalAccountEntity;
import com.slzhibo.library.p018ui.activity.mylive.IncomeDetailActivity;
import com.slzhibo.library.p018ui.adapter.IncomeMenuAdapter;
import com.slzhibo.library.p018ui.fragment.IncomeFragment;
import com.slzhibo.library.p018ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.p018ui.view.headview.IncomeListHeadView;
import com.slzhibo.library.p018ui.view.widget.StateView;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import p067e.p304t.p305a.p316h.p327e.IncomePresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.IIncomeView;
import p067e.p304t.p305a.p432i.C5991i;

/* renamed from: com.slzhibo.library.ui.fragment.IncomeFragment */
/* loaded from: classes2.dex */
public class IncomeFragment extends BaseFragment<IncomePresenter> implements IIncomeView {

    /* renamed from: b */
    public SmartRefreshLayout f5782b;

    /* renamed from: c */
    public RecyclerView f5783c;

    /* renamed from: d */
    public IncomeListHeadView f5784d;

    /* renamed from: e */
    public IncomeMenuAdapter f5785e;

    /* renamed from: f */
    public String f5786f = C5991i.m1480c("yyyy-MM-dd");

    public static IncomeFragment newInstance() {
        Bundle bundle = new Bundle();
        IncomeFragment incomeFragment = new IncomeFragment();
        incomeFragment.setArguments(bundle);
        return incomeFragment;
    }

    /* renamed from: a */
    public /* synthetic */ void m16762a(Date date) {
        this.f5786f = C5991i.m1489a(date, "yyyy-MM-dd");
        ((IncomePresenter) this.mPresenter).m3904a(this.mStateView, true, this.f5786f);
    }

    /* renamed from: b */
    public final List<TotalAccountEntity> m16761b(IncomeMenuEntity incomeMenuEntity) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TotalAccountEntity(1, R$drawable.fq_ic_gift, R$string.fq_gift_income, incomeMenuEntity.getGiftIncomePrice()));
        arrayList.add(new TotalAccountEntity(2, R$drawable.fq_ic_my_live_guard, R$string.fq_guard_income, incomeMenuEntity.getGuardIncomePrice()));
        arrayList.add(new TotalAccountEntity(5, R$drawable.fq_icons_nobilityxf, R$string.fq_noble_income, incomeMenuEntity.getNobilityIncomePrice()));
        arrayList.add(new TotalAccountEntity(4, R$drawable.fq_ic_props, R$string.fq_props_income, incomeMenuEntity.getPropsIncome()));
        arrayList.add(new TotalAccountEntity(6, R$drawable.fq_ic_turntable_gift, R$string.fq_turntable_gift, incomeMenuEntity.getLuckyGiftIncomePrice()));
        arrayList.add(new TotalAccountEntity(7, R$drawable.fq_ic_score_gift, R$string.fq_score_gift, incomeMenuEntity.getScoreGiftIncomePrice(), false));
        arrayList.add(new TotalAccountEntity(8, R$drawable.fq_ic_paidlive, R$string.fq_paid_live, incomeMenuEntity.getPaidLiveIncomePrice()));
        arrayList.add(new TotalAccountEntity(9, R$drawable.fq_ic_my_live_hj, R$string.fq_hj_product_sell, incomeMenuEntity.getProductIncomePrice()));
        return arrayList;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R$layout.fq_fragment_income;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initListener(View view) {
        super.initListener(view);
        this.f5784d.setOnDateSelectedListener(new IncomeListHeadView.AbstractC2810f() { // from class: e.t.a.h.c.a0
            @Override // com.slzhibo.library.p018ui.view.headview.IncomeListHeadView.AbstractC2810f
            /* renamed from: a */
            public final void mo4291a(Date date) {
                IncomeFragment.this.m16762a(date);
            }
        });
        this.mStateView.setOnRetryClickListener(new StateView.AbstractC2856e() { // from class: e.t.a.h.c.c0
            @Override // com.slzhibo.library.p018ui.view.widget.StateView.AbstractC2856e
            /* renamed from: a */
            public final void mo3390a() {
                IncomeFragment.this.m16759r();
            }
        });
        this.f5782b.setOnRefreshListener(new OnRefreshListener() { // from class: e.t.a.h.c.d0
            @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                IncomeFragment.this.m16764a(refreshLayout);
            }
        });
        this.f5785e.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.c.b0
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                IncomeFragment.this.m16763a(baseQuickAdapter, view2, i);
            }
        });
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        this.f5782b = (SmartRefreshLayout) view.findViewById(R$id.refreshLayout);
        this.f5783c = (RecyclerView) view.findViewById(R$id.recycler_view);
        this.f5784d = (IncomeListHeadView) view.findViewById(R$id.date_query_view);
        this.f5782b.setEnableLoadMore(false);
        this.f5784d.m14538a(-1, false);
        m16760q();
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public View injectStateView(View view) {
        return view.findViewById(R$id.fl_content_view);
    }

    /* renamed from: q */
    public final void m16760q() {
        this.f5783c.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.f5785e = new IncomeMenuAdapter(R$layout.fq_item_list_income_menu);
        this.f5783c.setAdapter(this.f5785e);
        this.f5785e.bindToRecyclerView(this.f5783c);
        this.f5785e.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 32));
        ((IncomePresenter) this.mPresenter).m3904a(this.mStateView, true, this.f5786f);
    }

    /* renamed from: r */
    public /* synthetic */ void m16759r() {
        ((IncomePresenter) this.mPresenter).m3904a(this.mStateView, true, this.f5786f);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public IncomePresenter createPresenter() {
        return new IncomePresenter(this.mContext, this);
    }

    /* renamed from: a */
    public /* synthetic */ void m16764a(RefreshLayout refreshLayout) {
        ((IncomePresenter) this.mPresenter).m3904a(this.mStateView, false, this.f5786f);
        this.f5782b.finishRefresh();
    }

    /* renamed from: a */
    public /* synthetic */ void m16763a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        TotalAccountEntity totalAccountEntity = (TotalAccountEntity) baseQuickAdapter.getItem(i);
        if (totalAccountEntity != null) {
            Intent intent = new Intent(this.mContext, IncomeDetailActivity.class);
            intent.putExtra(ConstantUtils.RESULT_ITEM, totalAccountEntity.getType());
            intent.putExtra(ConstantUtils.RESULT_FLAG, false);
            intent.putExtra(ConstantUtils.RESULT_DATE, this.f5786f);
            startActivity(intent);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IIncomeView
    /* renamed from: a */
    public void mo3165a(IncomeMenuEntity incomeMenuEntity) {
        this.f5784d.setCurrentGold(incomeMenuEntity.getTotalIncomePrice());
        this.f5785e.setNewData(m16761b(incomeMenuEntity));
    }
}
