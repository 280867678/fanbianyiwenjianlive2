package com.slzhibo.library.p018ui.activity.noble;

import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.p004v7.widget.DefaultItemAnimator;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.view.View;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.NobilityOpenRecordEntity;
import com.slzhibo.library.p018ui.activity.noble.NobilityOpenRecordActivity;
import com.slzhibo.library.p018ui.adapter.NobilityOpenRecordAdapter;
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
import p067e.p304t.p305a.p316h.p327e.NobilityOpenRecordPresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.INobilityOpenRecordView;

/* renamed from: com.slzhibo.library.ui.activity.noble.NobilityOpenRecordActivity */
/* loaded from: classes2.dex */
public class NobilityOpenRecordActivity extends BaseActivity<NobilityOpenRecordPresenter> implements INobilityOpenRecordView {

    /* renamed from: n */
    public RecyclerView f5464n;

    /* renamed from: o */
    public SmartRefreshLayout f5465o;

    /* renamed from: p */
    public NobilityOpenRecordAdapter f5466p;

    /* renamed from: com.slzhibo.library.ui.activity.noble.NobilityOpenRecordActivity$a */
    /* loaded from: classes2.dex */
    public class C2173a implements OnRefreshLoadMoreListener {
        public C2173a() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            NobilityOpenRecordActivity nobilityOpenRecordActivity = NobilityOpenRecordActivity.this;
            nobilityOpenRecordActivity.f4606h++;
            ((NobilityOpenRecordPresenter) nobilityOpenRecordActivity.f4602d).m3682a(NobilityOpenRecordActivity.this.f4604f, NobilityOpenRecordActivity.this.f4606h, false, false);
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            refreshLayout.resetNoMoreData();
            NobilityOpenRecordActivity nobilityOpenRecordActivity = NobilityOpenRecordActivity.this;
            nobilityOpenRecordActivity.f4606h = 1;
            ((NobilityOpenRecordPresenter) nobilityOpenRecordActivity.f4602d).m3682a(NobilityOpenRecordActivity.this.f4604f, NobilityOpenRecordActivity.this.f4606h, false, true);
            refreshLayout.finishRefresh();
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_activity_nobility_open_record;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: G */
    public void mo17092G() {
        super.mo17092G();
        this.f4604f.setOnRetryClickListener(new StateView.AbstractC2856e() { // from class: e.t.a.h.a.d.f
            @Override // com.slzhibo.library.p018ui.view.widget.StateView.AbstractC2856e
            /* renamed from: a */
            public final void mo3390a() {
                NobilityOpenRecordActivity.this.m17296i0();
            }
        });
        this.f5465o.setOnRefreshLoadMoreListener(new C2173a());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: Q */
    public View mo17146Q() {
        return findViewById(R$id.fl_content_view);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: R */
    public boolean mo17303R() {
        return true;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: U */
    public void mo17302U() {
        super.mo17302U();
        this.f4606h = 1;
        ((NobilityOpenRecordPresenter) this.f4602d).m3682a(this.f4604f, this.f4606h, false, true);
    }

    /* renamed from: h0 */
    public final void m17297h0() {
        ((DefaultItemAnimator) this.f5464n.getItemAnimator()).setSupportsChangeAnimations(false);
        this.f5464n.setLayoutManager(new LinearLayoutManager(this.f4601c));
        this.f5464n.addItemDecoration(new RVDividerNobilityOpenRecord(this.f4601c, 17170445));
        this.f5466p = new NobilityOpenRecordAdapter(R$layout.fq_item_list_nobility_open_record);
        this.f5464n.setAdapter(this.f5466p);
        this.f5466p.bindToRecyclerView(this.f5464n);
        this.f5466p.setEmptyView(new RecyclerIncomeEmptyView(this.f4601c));
        this.f5466p.addFooterView(new NobilityPrivilegeFooterView(this.f4601c));
    }

    /* renamed from: i0 */
    public /* synthetic */ void m17296i0() {
        this.f4606h = 1;
        ((NobilityOpenRecordPresenter) this.f4602d).m3682a(this.f4604f, this.f4606h, true, true);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        m18395i(R$string.fq_nobility_open_record);
        this.f5464n = (RecyclerView) findViewById(R$id.recycler_view);
        this.f5465o = (SmartRefreshLayout) findViewById(R$id.refreshLayout);
        m17297h0();
        ((NobilityOpenRecordPresenter) this.f4602d).m3682a(this.f4604f, this.f4606h, true, true);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.INobilityOpenRecordView
    /* renamed from: a */
    public void mo3095a(List<NobilityOpenRecordEntity> list, boolean z, boolean z2) {
        if (z2) {
            this.f5466p.setNewData(list);
        } else {
            this.f5466p.addData((Collection) list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.f5465o, z, z2);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z  reason: avoid collision after fix types in other method */
    public NobilityOpenRecordPresenter mo17085z() {
        return new NobilityOpenRecordPresenter(this.f4601c, this);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.INobilityOpenRecordView
    /* renamed from: a */
    public void mo3094a(boolean z) {
        if (!z) {
            this.f5465o.finishLoadMore();
        }
    }
}
