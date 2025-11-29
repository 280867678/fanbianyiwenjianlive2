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
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.model.HJProductSectionEntity;
import com.slzhibo.library.p018ui.adapter.HJProductDynamicAdapter;
import com.slzhibo.library.p018ui.view.widget.StateView;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.ArrayList;
import java.util.List;
import p067e.p304t.p305a.p316h.p327e.HJProductDynamicPresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.IHJProductDynamicView;

/* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductDynamicActivity */
/* loaded from: classes2.dex */
public class HJProductDynamicActivity extends BaseActivity<HJProductDynamicPresenter> implements IHJProductDynamicView {

    /* renamed from: n */
    public RecyclerView f5600n;

    /* renamed from: o */
    public SmartRefreshLayout f5601o;

    /* renamed from: p */
    public HJProductDynamicAdapter f5602p;

    /* renamed from: q */
    public List<HJProductSectionEntity> f5603q;

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductDynamicActivity$a */
    /* loaded from: classes2.dex */
    public class C2223a implements OnRefreshLoadMoreListener {
        public C2223a() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            HJProductDynamicActivity hJProductDynamicActivity = HJProductDynamicActivity.this;
            hJProductDynamicActivity.f4606h++;
            hJProductDynamicActivity.m17143a(false, false);
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            refreshLayout.resetNoMoreData();
            HJProductDynamicActivity.this.m17143a(false, true);
            refreshLayout.finishRefresh();
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductDynamicActivity$b */
    /* loaded from: classes2.dex */
    public class C2224b implements StateView.AbstractC2856e {
        public C2224b() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.StateView.AbstractC2856e
        /* renamed from: a */
        public void mo3390a() {
            HJProductDynamicActivity.this.m17143a(true, true);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductDynamicActivity$c */
    /* loaded from: classes2.dex */
    public class C2225c implements BaseQuickAdapter.OnItemClickListener {
        public C2225c() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            HJProductEntity hJProductEntity;
            HJProductSectionEntity hJProductSectionEntity = (HJProductSectionEntity) baseQuickAdapter.getItem(i);
            if (hJProductSectionEntity != null && !hJProductSectionEntity.isHeader && (hJProductEntity = (HJProductEntity) hJProductSectionEntity.f9733t) != null && !hJProductEntity.isForbiddenFlag()) {
                Intent intent = new Intent(HJProductDynamicActivity.this.f4601c, HJProductBuyDetailActivity.class);
                intent.putExtra(ConstantUtils.RESULT_ID, hJProductEntity.productId);
                HJProductDynamicActivity.this.startActivity(intent);
            }
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_activity_hj_product_dynamic;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: G */
    public void mo17092G() {
        super.mo17092G();
        this.f5601o.setOnRefreshLoadMoreListener(new C2223a());
        this.f4604f.setOnRetryClickListener(new C2224b());
        this.f5602p.setOnItemClickListener(new C2225c());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: Q */
    public View mo17146Q() {
        return findViewById(R$id.fl_content_view);
    }

    /* renamed from: h0 */
    public final void m17142h0() {
        this.f5600n.setLayoutManager(new LinearLayoutManager(this.f4601c));
        this.f5602p = new HJProductDynamicAdapter(R$layout.fq_item_list_hj_subscribe_dynamic, R$layout.fq_item_list_hj_subscribe_dynamic_section, this.f5603q);
        this.f5600n.setAdapter(this.f5602p);
        this.f5602p.bindToRecyclerView(this.f5600n);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        m18395i(R$string.fq_hj_subscribe_dynamic);
        this.f5600n = (RecyclerView) findViewById(R$id.recycler_view);
        this.f5601o = (SmartRefreshLayout) findViewById(R$id.refreshLayout);
        this.f5603q = new ArrayList();
        m17142h0();
        m17143a(true, true);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z  reason: avoid collision after fix types in other method */
    public HJProductDynamicPresenter mo17085z() {
        return new HJProductDynamicPresenter(this.f4601c, this);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHJProductDynamicView
    /* renamed from: a */
    public void mo3038a(List<HJProductSectionEntity> list, boolean z, boolean z2) {
        this.f5602p.setNewData(list);
        AppUtils.updateRefreshLayoutFinishStatus(this.f5601o, z, z2);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHJProductDynamicView
    /* renamed from: a */
    public void mo3037a(boolean z) {
        if (!z) {
            this.f5601o.finishLoadMore();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final void m17143a(boolean z, boolean z2) {
        List data = this.f5602p.getData();
        if (z2) {
            this.f4606h = 1;
            data = new ArrayList();
        }
        ((HJProductDynamicPresenter) this.f4602d).m3541a(this.f4604f, z, this.f4606h, z2, data);
    }
}
