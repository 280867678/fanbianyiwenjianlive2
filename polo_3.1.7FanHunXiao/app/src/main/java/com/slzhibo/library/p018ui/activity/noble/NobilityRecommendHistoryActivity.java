package com.slzhibo.library.p018ui.activity.noble;

import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.p004v7.widget.DefaultItemAnimator;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.NobilityRecommendHistoryEntity;
import com.slzhibo.library.p018ui.activity.noble.NobilityRecommendHistoryActivity;
import com.slzhibo.library.p018ui.adapter.NobilityRecommendHistoryAdapter;
import com.slzhibo.library.p018ui.view.divider.RVDividerNobilityOpenRecord;
import com.slzhibo.library.p018ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.p018ui.view.headview.NobilityPrivilegeFooterView;
import com.slzhibo.library.p018ui.view.widget.StateView;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import java.util.Collection;
import java.util.List;
import p067e.p304t.p305a.p316h.p327e.NobilityRecommendHistoryPresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.INobilityRecommendHistoryView;

/* renamed from: com.slzhibo.library.ui.activity.noble.NobilityRecommendHistoryActivity */
/* loaded from: classes2.dex */
public class NobilityRecommendHistoryActivity extends BaseActivity<NobilityRecommendHistoryPresenter> implements INobilityRecommendHistoryView {

    /* renamed from: n */
    public RecyclerView f5479n;

    /* renamed from: o */
    public SmartRefreshLayout f5480o;

    /* renamed from: p */
    public NobilityRecommendHistoryAdapter f5481p;

    /* renamed from: com.slzhibo.library.ui.activity.noble.NobilityRecommendHistoryActivity$a */
    /* loaded from: classes2.dex */
    public class C2177a implements OnRefreshLoadMoreListener {
        public C2177a() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            NobilityRecommendHistoryActivity nobilityRecommendHistoryActivity = NobilityRecommendHistoryActivity.this;
            nobilityRecommendHistoryActivity.f4606h++;
            ((NobilityRecommendHistoryPresenter) nobilityRecommendHistoryActivity.f4602d).m3657a(NobilityRecommendHistoryActivity.this.f4604f, NobilityRecommendHistoryActivity.this.f4606h, false, false);
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            refreshLayout.resetNoMoreData();
            NobilityRecommendHistoryActivity nobilityRecommendHistoryActivity = NobilityRecommendHistoryActivity.this;
            nobilityRecommendHistoryActivity.f4606h = 1;
            ((NobilityRecommendHistoryPresenter) nobilityRecommendHistoryActivity.f4602d).m3657a(NobilityRecommendHistoryActivity.this.f4604f, NobilityRecommendHistoryActivity.this.f4606h, false, true);
            refreshLayout.finishRefresh();
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_activity_nobility_recommend_history;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: G */
    public void mo17092G() {
        super.mo17092G();
        this.f4604f.setOnRetryClickListener(new StateView.AbstractC2856e() { // from class: e.t.a.h.a.d.i
            @Override // com.slzhibo.library.p018ui.view.widget.StateView.AbstractC2856e
            /* renamed from: a */
            public final void mo3390a() {
                NobilityRecommendHistoryActivity.this.m17274i0();
            }
        });
        this.f5480o.setOnRefreshLoadMoreListener(new C2177a());
    }

    /* renamed from: h0 */
    public final void m17275h0() {
        ((DefaultItemAnimator) this.f5479n.getItemAnimator()).setSupportsChangeAnimations(false);
        this.f5479n.setLayoutManager(new LinearLayoutManager(this.f4601c));
        this.f5479n.addItemDecoration(new RVDividerNobilityOpenRecord(this.f4601c, 17170445));
        this.f5481p = new NobilityRecommendHistoryAdapter(R$layout.fq_item_list_nobility_recommend_history);
        this.f5479n.setAdapter(this.f5481p);
        this.f5481p.bindToRecyclerView(this.f5479n);
        this.f5481p.setEmptyView(new RecyclerIncomeEmptyView(this.f4601c));
        this.f5481p.addFooterView(new NobilityPrivilegeFooterView(this.f4601c));
    }

    /* renamed from: i0 */
    public /* synthetic */ void m17274i0() {
        this.f4606h = 1;
        ((NobilityRecommendHistoryPresenter) this.f4602d).m3657a(this.f4604f, this.f4606h, true, true);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        m18395i(R$string.fq_noble_recommend_history);
        this.f5479n = (RecyclerView) findViewById(R$id.recycler_view);
        this.f5480o = (SmartRefreshLayout) findViewById(R$id.refreshLayout);
        m17275h0();
        ((NobilityRecommendHistoryPresenter) this.f4602d).m3657a(this.f4604f, this.f4606h, true, true);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.INobilityRecommendHistoryView
    /* renamed from: a */
    public void mo3079a(List<NobilityRecommendHistoryEntity> list, boolean z, boolean z2) {
        if (z2) {
            this.f5481p.setNewData(list);
        } else {
            this.f5481p.addData((Collection) list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.f5480o, z, z2);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z  reason: avoid collision after fix types in other method */
    public NobilityRecommendHistoryPresenter mo17085z() {
        return new NobilityRecommendHistoryPresenter(this.f4601c, this);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.INobilityRecommendHistoryView
    /* renamed from: a */
    public void mo3078a(boolean z) {
        if (!z) {
            this.f5480o.finishLoadMore();
        }
    }
}
