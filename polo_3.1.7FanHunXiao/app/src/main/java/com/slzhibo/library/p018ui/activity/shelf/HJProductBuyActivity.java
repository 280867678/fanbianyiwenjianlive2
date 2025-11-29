package com.slzhibo.library.p018ui.activity.shelf;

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
import com.slzhibo.library.model.HJProductDetailEntity;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.p018ui.adapter.HJProductBuyAdapter;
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
import p067e.p304t.p305a.p316h.p327e.HJProductBuyPresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.IHJProductBuyView;

/* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductBuyActivity */
/* loaded from: classes2.dex */
public class HJProductBuyActivity extends BaseActivity<HJProductBuyPresenter> implements IHJProductBuyView {

    /* renamed from: n */
    public SmartRefreshLayout f5544n;

    /* renamed from: o */
    public RecyclerView f5545o;

    /* renamed from: p */
    public HJProductBuyAdapter f5546p;

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductBuyActivity$a */
    /* loaded from: classes2.dex */
    public class C2197a implements OnRefreshLoadMoreListener {
        public C2197a() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            HJProductBuyActivity hJProductBuyActivity = HJProductBuyActivity.this;
            hJProductBuyActivity.f4606h++;
            hJProductBuyActivity.m17207a(false, false);
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            refreshLayout.resetNoMoreData();
            HJProductBuyActivity.this.m17207a(false, true);
            refreshLayout.finishRefresh();
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductBuyActivity$b */
    /* loaded from: classes2.dex */
    public class C2198b implements StateView.AbstractC2856e {
        public C2198b() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.StateView.AbstractC2856e
        /* renamed from: a */
        public void mo3390a() {
            HJProductBuyActivity.this.m17207a(true, true);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductBuyActivity$c */
    /* loaded from: classes2.dex */
    public class C2199c implements BaseQuickAdapter.OnItemClickListener {
        public C2199c() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            HJProductEntity hJProductEntity = (HJProductEntity) baseQuickAdapter.getItem(i);
            if (hJProductEntity != null && !hJProductEntity.isForbiddenFlag()) {
                if (hJProductEntity.isUpdateFlag()) {
                    ((HJProductBuyPresenter) HJProductBuyActivity.this.f4602d).m3593a(hJProductEntity, i);
                }
                Intent intent = new Intent(HJProductBuyActivity.this.f4601c, HJProductBuyDetailActivity.class);
                intent.putExtra(ConstantUtils.RESULT_ID, hJProductEntity.productId);
                HJProductBuyActivity.this.startActivity(intent);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductBuyActivity$d */
    /* loaded from: classes2.dex */
    public class C2200d implements BaseQuickAdapter.OnItemChildClickListener {
        public C2200d() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
        public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            HJProductEntity hJProductEntity = (HJProductEntity) baseQuickAdapter.getItem(i);
            if (hJProductEntity != null) {
                if (hJProductEntity.isUpdateFlag()) {
                    ((HJProductBuyPresenter) HJProductBuyActivity.this.f4602d).m3593a(hJProductEntity, i);
                }
                LiveEntity liveEntity = new LiveEntity();
                liveEntity.liveId = hJProductEntity.shopLiveId;
                AppUtils.startSLLiveActivity(HJProductBuyActivity.this.f4601c, liveEntity, "2", HJProductBuyActivity.this.getString(R$string.fq_hot_list));
            }
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_activity_hj_product_buy;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHJProductBuyView
    /* renamed from: F */
    public void mo3058F() {
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: G */
    public void mo17092G() {
        super.mo17092G();
        this.f5544n.setOnRefreshLoadMoreListener(new C2197a());
        this.f4604f.setOnRetryClickListener(new C2198b());
        this.f5546p.setOnItemClickListener(new C2199c());
        this.f5546p.setOnItemChildClickListener(new C2200d());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: Q */
    public View mo17146Q() {
        return findViewById(R$id.fl_content_view);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHJProductBuyView
    /* renamed from: a */
    public void mo3057a(HJProductEntity hJProductEntity) {
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHJProductBuyView
    /* renamed from: a */
    public void mo3054a(List<HJProductDetailEntity> list, boolean z, boolean z2, int i) {
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHJProductBuyView
    /* renamed from: e */
    public void mo3052e(boolean z) {
    }

    /* renamed from: h0 */
    public final void m17203h0() {
        this.f5545o.setLayoutManager(new LinearLayoutManager(this.f4601c));
        this.f5546p = new HJProductBuyAdapter(R$layout.fq_item_list_hj_product_buy);
        this.f5545o.setAdapter(this.f5546p);
        this.f5546p.bindToRecyclerView(this.f5545o);
        this.f5546p.setEmptyView(new RecyclerIncomeEmptyView(this.f4601c, 66));
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        m18395i(R$string.fq_hj_buy_product_title);
        this.f5545o = (RecyclerView) findViewById(R$id.recycler_view);
        this.f5544n = (SmartRefreshLayout) findViewById(R$id.refreshLayout);
        m17203h0();
        m17207a(true, true);
    }

    @Override // p067e.p304t.p305a.p311e.BaseView
    public void onResultError(int i) {
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z  reason: avoid collision after fix types in other method */
    public HJProductBuyPresenter mo17085z() {
        return new HJProductBuyPresenter(this.f4601c, this);
    }

    /* renamed from: a */
    public final void m17207a(boolean z, boolean z2) {
        if (z2) {
            this.f4606h = 1;
        }
        ((HJProductBuyPresenter) this.f4602d).m3592a(this.f4604f, z, this.f4606h, z2);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHJProductBuyView
    /* renamed from: a */
    public void mo3055a(List<HJProductEntity> list, boolean z, boolean z2) {
        if (z2) {
            this.f5546p.setNewData(list);
        } else {
            this.f5546p.addData((Collection) list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.f5544n, z, z2);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHJProductBuyView
    /* renamed from: a */
    public void mo3053a(boolean z) {
        if (!z) {
            this.f5544n.finishLoadMore();
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHJProductBuyView
    /* renamed from: a */
    public void mo3056a(HJProductEntity hJProductEntity, int i) {
        hJProductEntity.setUpdateFlag(false);
        this.f5546p.setData(i, hJProductEntity);
    }
}
