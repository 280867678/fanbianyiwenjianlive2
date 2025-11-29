package com.slzhibo.library.p018ui.activity.mylive;

import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.view.View;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.AppealHistoryEntity;
import com.slzhibo.library.p018ui.activity.mylive.AppealHistoryActivity;
import com.slzhibo.library.p018ui.adapter.AppealHistoryAdapter;
import com.slzhibo.library.p018ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.p018ui.view.widget.StateView;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.Collection;
import java.util.List;
import p067e.p304t.p305a.p316h.p327e.AppealHistoryPresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.IAppealListView;

/* renamed from: com.slzhibo.library.ui.activity.mylive.AppealHistoryActivity */
/* loaded from: classes2.dex */
public class AppealHistoryActivity extends BaseActivity<AppealHistoryPresenter> implements IAppealListView {

    /* renamed from: n */
    public SmartRefreshLayout f5201n;

    /* renamed from: o */
    public RecyclerView f5202o;

    /* renamed from: p */
    public AppealHistoryAdapter f5203p;

    /* renamed from: com.slzhibo.library.ui.activity.mylive.AppealHistoryActivity$a */
    /* loaded from: classes2.dex */
    public class C2118a implements OnRefreshLoadMoreListener {
        public C2118a() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            AppealHistoryActivity appealHistoryActivity = AppealHistoryActivity.this;
            appealHistoryActivity.f4606h++;
            appealHistoryActivity.m17625a(false, false);
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            refreshLayout.resetNoMoreData();
            AppealHistoryActivity appealHistoryActivity = AppealHistoryActivity.this;
            appealHistoryActivity.f4606h = 1;
            appealHistoryActivity.m17625a(false, true);
            refreshLayout.finishRefresh();
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_activity_awards_history;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: G */
    public void mo17092G() {
        super.mo17092G();
        this.f4604f.setOnRetryClickListener(new StateView.AbstractC2856e() { // from class: e.t.a.h.a.c.e
            @Override // com.slzhibo.library.p018ui.view.widget.StateView.AbstractC2856e
            /* renamed from: a */
            public final void mo3390a() {
                AppealHistoryActivity.this.m17623i0();
            }
        });
        this.f5201n.setOnRefreshLoadMoreListener(new C2118a());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: Q */
    public View mo17146Q() {
        return findViewById(R$id.fl_content_view);
    }

    /* renamed from: h0 */
    public final void m17624h0() {
        this.f5202o.setLayoutManager(new LinearLayoutManager(this.f4601c));
        this.f5203p = new AppealHistoryAdapter(R$layout.fq_item_list_awards_history);
        this.f5202o.setAdapter(this.f5203p);
        this.f5203p.bindToRecyclerView(this.f5202o);
        this.f5203p.setEmptyView(new RecyclerIncomeEmptyView(this.f4601c, 55));
        this.f5203p.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.a.c.d
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                AppealHistoryActivity.this.m17626a(baseQuickAdapter, view, i);
            }
        });
    }

    /* renamed from: i0 */
    public /* synthetic */ void m17623i0() {
        m17625a(true, true);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        m18395i(R$string.fq_hd_appeal_history);
        this.f5202o = (RecyclerView) findViewById(R$id.recycler_view);
        this.f5201n = (SmartRefreshLayout) findViewById(R$id.refreshLayout);
        m17624h0();
        m17625a(true, true);
    }

    /* renamed from: a */
    public /* synthetic */ void m17626a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AppealHistoryEntity appealHistoryEntity = (AppealHistoryEntity) baseQuickAdapter.getItem(i);
        if (appealHistoryEntity != null) {
            Intent intent = new Intent(this.f4601c, AppealDetailActivity.class);
            intent.putExtra(ConstantUtils.RESULT_ID, appealHistoryEntity.getId());
            intent.putExtra(ConstantUtils.RESULT_FLAG, appealHistoryEntity.getAppealStatus());
            startActivity(intent);
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z  reason: avoid collision after fix types in other method */
    public AppealHistoryPresenter mo17085z() {
        return new AppealHistoryPresenter(this.f4601c, this);
    }

    /* renamed from: a */
    public final void m17625a(boolean z, boolean z2) {
        ((AppealHistoryPresenter) this.f4602d).m3819a(this.f4604f, this.f4606h, z, z2);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IAppealListView
    /* renamed from: a */
    public void mo3134a(List<AppealHistoryEntity> list, boolean z, boolean z2) {
        if (z2) {
            this.f5203p.setNewData(list);
        } else {
            this.f5203p.addData((Collection) list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.f5201n, z, z2);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IAppealListView
    /* renamed from: a */
    public void mo3133a(boolean z) {
        if (!z) {
            this.f5201n.finishLoadMore();
        }
    }
}
