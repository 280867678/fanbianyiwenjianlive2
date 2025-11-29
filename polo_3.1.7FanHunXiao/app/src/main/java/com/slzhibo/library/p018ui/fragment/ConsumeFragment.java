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
import com.slzhibo.library.model.ExpenseMenuEntity;
import com.slzhibo.library.model.TotalAccountEntity;
import com.slzhibo.library.p018ui.activity.mylive.IncomeDetailActivity;
import com.slzhibo.library.p018ui.adapter.IncomeMenuAdapter;
import com.slzhibo.library.p018ui.fragment.ConsumeFragment;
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
import p067e.p304t.p305a.p316h.p327e.ConsumePresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.IConsumeView;
import p067e.p304t.p305a.p432i.C5991i;

/* renamed from: com.slzhibo.library.ui.fragment.ConsumeFragment */
/* loaded from: classes2.dex */
public class ConsumeFragment extends BaseFragment<ConsumePresenter> implements IConsumeView {

    /* renamed from: b */
    public SmartRefreshLayout f5734b;

    /* renamed from: c */
    public RecyclerView f5735c;

    /* renamed from: d */
    public IncomeListHeadView f5736d;

    /* renamed from: e */
    public IncomeMenuAdapter f5737e;

    /* renamed from: f */
    public String f5738f = C5991i.m1480c("yyyy-MM-dd");

    public static ConsumeFragment newInstance() {
        Bundle bundle = new Bundle();
        ConsumeFragment consumeFragment = new ConsumeFragment();
        consumeFragment.setArguments(bundle);
        return consumeFragment;
    }

    /* renamed from: a */
    public /* synthetic */ void m16845a(Date date) {
        this.f5738f = C5991i.m1489a(date, "yyyy-MM-dd");
        ((ConsumePresenter) this.mPresenter).m3660a(this.mStateView, true, this.f5738f);
    }

    /* renamed from: b */
    public final List<TotalAccountEntity> m16844b(ExpenseMenuEntity expenseMenuEntity) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TotalAccountEntity(1, R$drawable.fq_ic_gift, R$string.fq_gift_expend, expenseMenuEntity.getGiftExpensePrice()));
        arrayList.add(new TotalAccountEntity(2, R$drawable.fq_ic_my_live_guard, R$string.fq_guard_expend, expenseMenuEntity.getGuardExpensePrice()));
        arrayList.add(new TotalAccountEntity(5, R$drawable.fq_icons_nobilityxf, R$string.fq_noble_expend, expenseMenuEntity.getNobilityExpensePrice()));
        arrayList.add(new TotalAccountEntity(3, R$drawable.fq_ic_my_live_car, R$string.fq_car_expend, expenseMenuEntity.getCarExpensePrice()));
        arrayList.add(new TotalAccountEntity(4, R$drawable.fq_ic_props, R$string.fq_props_expend, expenseMenuEntity.getPropsExpense()));
        arrayList.add(new TotalAccountEntity(6, R$drawable.fq_ic_turntable_gift, R$string.fq_turntable_gift, expenseMenuEntity.getLuckyGiftExpensePrice()));
        arrayList.add(new TotalAccountEntity(7, R$drawable.fq_ic_score_gift, R$string.fq_score_gift, expenseMenuEntity.getScoreGiftExpensePrice(), false));
        arrayList.add(new TotalAccountEntity(8, R$drawable.fq_ic_paidlive, R$string.fq_paid_live, expenseMenuEntity.getPaidLiveExpensePrice()));
        arrayList.add(new TotalAccountEntity(9, R$drawable.fq_ic_my_live_hj, R$string.fq_hj_product_buy, expenseMenuEntity.getProductExpensePrice()));
        return arrayList;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R$layout.fq_fragment_income;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initListener(View view) {
        super.initListener(view);
        this.f5736d.setOnDateSelectedListener(new IncomeListHeadView.AbstractC2810f() { // from class: e.t.a.h.c.d
            @Override // com.slzhibo.library.p018ui.view.headview.IncomeListHeadView.AbstractC2810f
            /* renamed from: a */
            public final void mo4291a(Date date) {
                ConsumeFragment.this.m16845a(date);
            }
        });
        this.mStateView.setOnRetryClickListener(new StateView.AbstractC2856e() { // from class: e.t.a.h.c.c
            @Override // com.slzhibo.library.p018ui.view.widget.StateView.AbstractC2856e
            /* renamed from: a */
            public final void mo3390a() {
                ConsumeFragment.this.m16842r();
            }
        });
        this.f5734b.setOnRefreshListener(new OnRefreshListener() { // from class: e.t.a.h.c.a
            @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                ConsumeFragment.this.m16847a(refreshLayout);
            }
        });
        this.f5737e.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.c.b
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                ConsumeFragment.this.m16846a(baseQuickAdapter, view2, i);
            }
        });
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        this.f5734b = (SmartRefreshLayout) view.findViewById(R$id.refreshLayout);
        this.f5735c = (RecyclerView) view.findViewById(R$id.recycler_view);
        this.f5736d = (IncomeListHeadView) view.findViewById(R$id.date_query_view);
        this.f5734b.setEnableLoadMore(false);
        this.f5736d.m14538a(-1, true);
        m16843q();
        ((ConsumePresenter) this.mPresenter).m3660a(this.mStateView, true, this.f5738f);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public View injectStateView(View view) {
        return view.findViewById(R$id.fl_content_view);
    }

    /* renamed from: q */
    public final void m16843q() {
        this.f5735c.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.f5737e = new IncomeMenuAdapter(R$layout.fq_item_list_income_menu);
        this.f5735c.setAdapter(this.f5737e);
        this.f5737e.bindToRecyclerView(this.f5735c);
        this.f5737e.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 37));
    }

    /* renamed from: r */
    public /* synthetic */ void m16842r() {
        ((ConsumePresenter) this.mPresenter).m3660a(this.mStateView, true, this.f5738f);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public ConsumePresenter createPresenter() {
        return new ConsumePresenter(this.mContext, this);
    }

    /* renamed from: a */
    public /* synthetic */ void m16847a(RefreshLayout refreshLayout) {
        ((ConsumePresenter) this.mPresenter).m3660a(this.mStateView, false, this.f5738f);
        this.f5734b.finishRefresh();
    }

    /* renamed from: a */
    public /* synthetic */ void m16846a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        TotalAccountEntity totalAccountEntity = (TotalAccountEntity) baseQuickAdapter.getItem(i);
        if (totalAccountEntity != null) {
            Intent intent = new Intent(this.mContext, IncomeDetailActivity.class);
            intent.putExtra(ConstantUtils.RESULT_ITEM, totalAccountEntity.getType());
            intent.putExtra(ConstantUtils.RESULT_FLAG, true);
            intent.putExtra(ConstantUtils.RESULT_DATE, this.f5738f);
            startActivity(intent);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IConsumeView
    /* renamed from: a */
    public void mo3085a(ExpenseMenuEntity expenseMenuEntity) {
        this.f5736d.setCurrentGold(expenseMenuEntity.getTotalExpensePrice());
        this.f5737e.setNewData(m16844b(expenseMenuEntity));
    }
}
