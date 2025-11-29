package com.slzhibo.library.p018ui.activity.shelf;

import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.view.View;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.HJProductDetailEntity;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.p018ui.activity.home.VodPlayerActivity;
import com.slzhibo.library.p018ui.adapter.HJProductDetailAdapter;
import com.slzhibo.library.p018ui.view.dialog.HJProductBuyDialog;
import com.slzhibo.library.p018ui.view.divider.RVDividerProductDetail;
import com.slzhibo.library.p018ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.p018ui.view.headview.HJProductDetailHeadView;
import com.slzhibo.library.p018ui.view.widget.StateView;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.Collection;
import java.util.List;
import p067e.p304t.p305a.p316h.p325d.OnHJProductCallback;
import p067e.p304t.p305a.p316h.p325d.p326q.SimpleOnHJProductCallback;
import p067e.p304t.p305a.p316h.p327e.HJProductBuyPresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.IHJProductBuyView;

/* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductBuyDetailActivity */
/* loaded from: classes2.dex */
public class HJProductBuyDetailActivity extends BaseActivity<HJProductBuyPresenter> implements IHJProductBuyView {

    /* renamed from: n */
    public SmartRefreshLayout f5551n;

    /* renamed from: o */
    public RecyclerView f5552o;

    /* renamed from: p */
    public HJProductDetailAdapter f5553p;

    /* renamed from: q */
    public HJProductDetailHeadView f5554q;

    /* renamed from: r */
    public HJProductBuyDialog f5555r;

    /* renamed from: s */
    public String f5556s;

    /* renamed from: u */
    public String f5558u;

    /* renamed from: t */
    public boolean f5557t = true;

    /* renamed from: v */
    public boolean f5559v = false;

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductBuyDetailActivity$a */
    /* loaded from: classes2.dex */
    public class C2201a implements OnRefreshLoadMoreListener {
        public C2201a() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            HJProductBuyDetailActivity hJProductBuyDetailActivity = HJProductBuyDetailActivity.this;
            hJProductBuyDetailActivity.f4606h++;
            hJProductBuyDetailActivity.m17199a(false, false);
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            refreshLayout.resetNoMoreData();
            HJProductBuyDetailActivity.this.m17199a(false, true);
            refreshLayout.finishRefresh();
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductBuyDetailActivity$b */
    /* loaded from: classes2.dex */
    public class C2202b implements StateView.AbstractC2856e {
        public C2202b() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.StateView.AbstractC2856e
        /* renamed from: a */
        public void mo3390a() {
            HJProductBuyDetailActivity.this.m17199a(true, true);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductBuyDetailActivity$c */
    /* loaded from: classes2.dex */
    public class C2203c implements BaseQuickAdapter.OnItemClickListener {
        public C2203c() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            HJProductDetailEntity hJProductDetailEntity = (HJProductDetailEntity) baseQuickAdapter.getItem(i);
            if (hJProductDetailEntity != null) {
                if (!HJProductBuyDetailActivity.this.f5559v) {
                    HJProductBuyDetailActivity.this.m17188i0();
                    return;
                }
                Intent intent = new Intent(HJProductBuyDetailActivity.this.f4601c, VodPlayerActivity.class);
                intent.putExtra(ConstantUtils.RESULT_ITEM, hJProductDetailEntity);
                HJProductBuyDetailActivity.this.startActivity(intent);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductBuyDetailActivity$d */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2204d implements View.OnClickListener {
        public View$OnClickListenerC2204d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HJProductBuyDetailActivity.this.m17188i0();
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductBuyDetailActivity$e */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2205e implements View.OnClickListener {
        public View$OnClickListenerC2205e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HJProductBuyDetailActivity hJProductBuyDetailActivity = HJProductBuyDetailActivity.this;
            hJProductBuyDetailActivity.f5557t = !hJProductBuyDetailActivity.f5557t;
            HJProductBuyDetailActivity.this.f5554q.setSortTypeText(HJProductBuyDetailActivity.this.f5557t);
            HJProductBuyDetailActivity.this.m17196b(false, true);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductBuyDetailActivity$f */
    /* loaded from: classes2.dex */
    public class C2206f extends SimpleOnHJProductCallback {
        public C2206f() {
        }

        @Override // p067e.p304t.p305a.p316h.p325d.p326q.SimpleOnHJProductCallback, p067e.p304t.p305a.p316h.p325d.OnHJProductCallback
        /* renamed from: a */
        public void mo4253a() {
            super.mo4253a();
            ((HJProductBuyPresenter) HJProductBuyDetailActivity.this.f4602d).m3588a(HJProductBuyDetailActivity.this.f5556s, HJProductBuyDetailActivity.this.f5558u);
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
        m18393j(R$string.fq_hj_buy_success_tips);
        this.f5559v = true;
        this.f5554q.m14550a(true);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: G */
    public void mo17092G() {
        super.mo17092G();
        this.f5551n.setOnRefreshLoadMoreListener(new C2201a());
        this.f4604f.setOnRetryClickListener(new C2202b());
        this.f5553p.setOnItemClickListener(new C2203c());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: Q */
    public View mo17146Q() {
        return findViewById(R$id.fl_content_view);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHJProductBuyView
    /* renamed from: a */
    public void mo3056a(HJProductEntity hJProductEntity, int i) {
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHJProductBuyView
    /* renamed from: a */
    public void mo3055a(List<HJProductEntity> list, boolean z, boolean z2) {
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHJProductBuyView
    /* renamed from: a */
    public void mo3053a(boolean z) {
    }

    /* renamed from: h0 */
    public final void m17189h0() {
        this.f5554q = new HJProductDetailHeadView(this.f4601c);
        this.f5553p = new HJProductDetailAdapter(R$layout.fq_item_list_hj_live_product_content);
        this.f5552o.setLayoutManager(new GridLayoutManager(this.f4601c, 2));
        this.f5552o.setHasFixedSize(true);
        this.f5552o.addItemDecoration(new RVDividerProductDetail(this.f4601c, R$color.fq_colorBgPrimary_2));
        this.f5552o.setAdapter(this.f5553p);
        this.f5553p.bindToRecyclerView(this.f5552o);
        this.f5553p.addHeaderView(this.f5554q);
        this.f5553p.setEmptyView(new RecyclerIncomeEmptyView(this.f4601c, 65));
        this.f5553p.setHeaderAndEmpty(true);
        this.f5554q.setSubscribeClickListener(new View$OnClickListenerC2204d());
        this.f5554q.setSortTypeClickListener(new View$OnClickListenerC2205e());
    }

    /* renamed from: i0 */
    public final void m17188i0() {
        C2206f fVar = new C2206f();
        if (this.f5555r == null) {
            this.f5555r = HJProductBuyDialog.m15609b(fVar);
            this.f5555r.show(getSupportFragmentManager());
            return;
        }
        this.f5555r.setArguments(new Bundle());
        this.f5555r.m15611a((OnHJProductCallback) fVar);
        this.f5555r.show(getSupportFragmentManager());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.f5556s = getIntent().getStringExtra(ConstantUtils.RESULT_ID);
        m18395i(R$string.fq_hj_buy_product_detial_title);
        this.f5552o = (RecyclerView) findViewById(R$id.recycler_view);
        this.f5551n = (SmartRefreshLayout) findViewById(R$id.refreshLayout);
        m17189h0();
        m17199a(true, true);
    }

    @Override // p067e.p304t.p305a.p311e.BaseView
    public void onResultError(int i) {
        if (i == 210084) {
            finish();
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHJProductBuyView
    /* renamed from: e */
    public void mo3052e(boolean z) {
        if (!z) {
            this.f5551n.finishLoadMore();
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z  reason: avoid collision after fix types in other method */
    public HJProductBuyPresenter mo17085z() {
        return new HJProductBuyPresenter(this.f4601c, this);
    }

    /* renamed from: b */
    public final void m17196b(boolean z, boolean z2) {
        ((HJProductBuyPresenter) this.f4602d).m3591a(this.f4604f, z, this.f4606h, z2, this.f5556s, this.f5557t ? "1" : "2");
    }

    /* renamed from: a */
    public final void m17199a(boolean z, boolean z2) {
        if (z2) {
            this.f4606h = 1;
            ((HJProductBuyPresenter) this.f4602d).m3589a(this.f5556s);
            return;
        }
        m17196b(z, false);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHJProductBuyView
    /* renamed from: a */
    public void mo3057a(HJProductEntity hJProductEntity) {
        this.f5558u = hJProductEntity.getPurchasedPrice();
        this.f5559v = hJProductEntity.isProductPurchasedFlag();
        this.f5554q.m14551a(hJProductEntity, hJProductEntity.isProductPurchasedFlag());
        m17196b(false, true);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHJProductBuyView
    /* renamed from: a */
    public void mo3054a(List<HJProductDetailEntity> list, boolean z, boolean z2, int i) {
        if (z2) {
            this.f5554q.m14553a(i);
            this.f5553p.setNewData(list);
        } else {
            this.f5553p.addData((Collection) list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.f5551n, z, z2);
    }
}
