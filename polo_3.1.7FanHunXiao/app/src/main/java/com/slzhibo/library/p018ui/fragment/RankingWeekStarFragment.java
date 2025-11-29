package com.slzhibo.library.p018ui.fragment;

import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.WeekStarAnchorEntity;
import com.slzhibo.library.model.WeekStarRankingEntity;
import com.slzhibo.library.model.event.WeekStarAnchorEvent;
import com.slzhibo.library.p018ui.adapter.WeekStarRankingAdapter;
import com.slzhibo.library.p018ui.view.dialog.CommonRuleTipsDialog;
import com.slzhibo.library.p018ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.p018ui.view.widget.StateView;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.ArrayList;
import java.util.List;
import p067e.p304t.p305a.p316h.p327e.WeekStarRankingPresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.IWeekStarRankingView;
import p522h.p523a.p524a.EventBus;

/* renamed from: com.slzhibo.library.ui.fragment.RankingWeekStarFragment */
/* loaded from: classes2.dex */
public class RankingWeekStarFragment extends BaseFragment<WeekStarRankingPresenter> implements IWeekStarRankingView {

    /* renamed from: b */
    public SmartRefreshLayout f5851b;

    /* renamed from: c */
    public RecyclerView f5852c;

    /* renamed from: d */
    public WeekStarRankingAdapter f5853d;

    /* renamed from: e */
    public List<WeekStarRankingEntity> f5854e = new ArrayList();

    /* renamed from: com.slzhibo.library.ui.fragment.RankingWeekStarFragment$a */
    /* loaded from: classes2.dex */
    public class C2276a implements OnRefreshListener {
        public C2276a() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            ((WeekStarRankingPresenter) RankingWeekStarFragment.this.mPresenter).m3753a(RankingWeekStarFragment.this.mStateView, false, true);
            RankingWeekStarFragment.this.f5851b.finishRefresh();
        }
    }

    /* renamed from: com.slzhibo.library.ui.fragment.RankingWeekStarFragment$b */
    /* loaded from: classes2.dex */
    public class C2277b implements StateView.AbstractC2856e {
        public C2277b() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.StateView.AbstractC2856e
        /* renamed from: a */
        public void mo3390a() {
            ((WeekStarRankingPresenter) RankingWeekStarFragment.this.mPresenter).m3753a(RankingWeekStarFragment.this.mStateView, true, false);
        }
    }

    /* renamed from: com.slzhibo.library.ui.fragment.RankingWeekStarFragment$c */
    /* loaded from: classes2.dex */
    public class C2278c implements WeekStarRankingAdapter.AbstractC2255c {
        public C2278c() {
        }

        @Override // com.slzhibo.library.p018ui.adapter.WeekStarRankingAdapter.AbstractC2255c
        /* renamed from: a */
        public void mo16688a() {
            CommonRuleTipsDialog.m15853a(ConstantUtils.APP_PARAM_WEEK_STAR_DESC, RankingWeekStarFragment.this.getString(R$string.fq_week_star_rule_description)).show(RankingWeekStarFragment.this.getChildFragmentManager());
        }

        @Override // com.slzhibo.library.p018ui.adapter.WeekStarRankingAdapter.AbstractC2255c
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            WeekStarAnchorEntity weekStarAnchorEntity = (WeekStarAnchorEntity) baseQuickAdapter.getItem(i);
            if (weekStarAnchorEntity != null && !TextUtils.isEmpty(weekStarAnchorEntity.liveId)) {
                AppUtils.startSLLiveActivity(RankingWeekStarFragment.this.mContext, AppUtils.formatLiveEntity(AppUtils.formatLiveEntity(weekStarAnchorEntity)), "2", RankingWeekStarFragment.this.getString(R$string.fq_live_enter_source_week_star_ranking));
            }
        }
    }

    public static RankingWeekStarFragment newInstance() {
        Bundle bundle = new Bundle();
        RankingWeekStarFragment rankingWeekStarFragment = new RankingWeekStarFragment();
        rankingWeekStarFragment.setArguments(bundle);
        return rankingWeekStarFragment;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IWeekStarRankingView
    /* renamed from: a */
    public void mo3129a(boolean z) {
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R$layout.fq_fragment_ranking_week_star;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initListener(View view) {
        super.initListener(view);
        this.f5851b.setOnRefreshListener(new C2276a());
        this.mStateView.setOnRetryClickListener(new C2277b());
        this.f5853d.setListener(new C2278c());
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        this.f5851b = (SmartRefreshLayout) view.findViewById(R$id.refreshLayout);
        this.f5852c = (RecyclerView) view.findViewById(R$id.recycler_view);
        m16689q();
        ((WeekStarRankingPresenter) this.mPresenter).m3753a(this.mStateView, true, false);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public View injectStateView(View view) {
        return view.findViewById(R$id.fl_content_view);
    }

    /* renamed from: q */
    public final void m16689q() {
        this.f5852c.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.f5853d = new WeekStarRankingAdapter(getChildFragmentManager(), this.f5854e);
        this.f5852c.setAdapter(this.f5853d);
        this.f5853d.bindToRecyclerView(this.f5852c);
        this.f5853d.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 42));
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IWeekStarRankingView
    /* renamed from: a */
    public void mo3130a(List<WeekStarRankingEntity> list, boolean z) {
        this.f5854e = list;
        this.f5853d.setNewData(this.f5854e);
        if (z) {
            String b = this.f5853d.m16868b();
            if (!TextUtils.isEmpty(b)) {
                EventBus.m309d().m320a(new WeekStarAnchorEvent(b));
            }
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public WeekStarRankingPresenter createPresenter() {
        return new WeekStarRankingPresenter(this.mContext, this);
    }
}
