package com.slzhibo.library.p018ui.activity.mylive;

import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.p004v7.widget.DefaultItemAnimator;
import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.view.View;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.MyCarEntity;
import com.slzhibo.library.p018ui.activity.home.WebViewActivity;
import com.slzhibo.library.p018ui.activity.mylive.MyCarActivity;
import com.slzhibo.library.p018ui.adapter.MyCarAdapter;
import com.slzhibo.library.p018ui.view.divider.RVDividerCarMall;
import com.slzhibo.library.p018ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.p018ui.view.widget.StateView;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.List;
import p067e.p304t.p305a.p316h.p317a.p320c.C5028k1;
import p067e.p304t.p305a.p316h.p327e.MyCarPresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.IMyCarView;

/* renamed from: com.slzhibo.library.ui.activity.mylive.MyCarActivity */
/* loaded from: classes2.dex */
public class MyCarActivity extends BaseActivity<MyCarPresenter> implements IMyCarView {

    /* renamed from: n */
    public RecyclerView f5342n;

    /* renamed from: o */
    public SmartRefreshLayout f5343o;

    /* renamed from: p */
    public MyCarAdapter f5344p;

    /* renamed from: com.slzhibo.library.ui.activity.mylive.MyCarActivity$a */
    /* loaded from: classes2.dex */
    public class C2148a implements OnRefreshLoadMoreListener {
        public C2148a() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            MyCarActivity myCarActivity = MyCarActivity.this;
            myCarActivity.f4606h++;
            ((MyCarPresenter) myCarActivity.f4602d).m3852a(MyCarActivity.this.f4604f, MyCarActivity.this.f4606h, false, false);
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            refreshLayout.resetNoMoreData();
            MyCarActivity myCarActivity = MyCarActivity.this;
            myCarActivity.f4606h = 1;
            ((MyCarPresenter) myCarActivity.f4602d).m3852a(MyCarActivity.this.f4604f, MyCarActivity.this.f4606h, false, true);
            refreshLayout.finishRefresh();
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m17448b(BaseQuickAdapter baseQuickAdapter, View view, int i) {
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_activity_car_my;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: G */
    public void mo17092G() {
        super.mo17092G();
        this.f4604f.setOnRetryClickListener(new StateView.AbstractC2856e() { // from class: e.t.a.h.a.c.j1
            @Override // com.slzhibo.library.p018ui.view.widget.StateView.AbstractC2856e
            /* renamed from: a */
            public final void mo3390a() {
                MyCarActivity.this.m17444i0();
            }
        });
        this.f5343o.setOnRefreshLoadMoreListener(new C2148a());
        this.f5344p.setOnItemClickListener(C5028k1.f17908a);
        this.f5344p.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: e.t.a.h.a.c.i1
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                MyCarActivity.this.m17450a(baseQuickAdapter, view, i);
            }
        });
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: Q */
    public View mo17146Q() {
        return findViewById(R$id.fl_content_view);
    }

    /* renamed from: h0 */
    public final void m17445h0() {
        ((DefaultItemAnimator) this.f5342n.getItemAnimator()).setSupportsChangeAnimations(false);
        this.f5342n.setLayoutManager(new GridLayoutManager(this.f4601c, 2));
        this.f5342n.addItemDecoration(new RVDividerCarMall(this.f4601c, 17170445));
        this.f5344p = new MyCarAdapter(R$layout.fq_item_list_car_mall);
        this.f5342n.setAdapter(this.f5344p);
        this.f5344p.setEmptyView(new RecyclerIncomeEmptyView(this.f4601c, 41));
        this.f5344p.bindToRecyclerView(this.f5342n);
    }

    /* renamed from: i0 */
    public /* synthetic */ void m17444i0() {
        this.f4606h = 1;
        ((MyCarPresenter) this.f4602d).m3852a(this.f4604f, this.f4606h, true, true);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.f5342n = (RecyclerView) findViewById(R$id.recycler_view);
        this.f5343o = (SmartRefreshLayout) findViewById(R$id.refreshLayout);
        m18409a(getString(R$string.fq_my_live_my_garage), R$drawable.fq_ic_my_live_car_help, new View.OnClickListener() { // from class: e.t.a.h.a.c.l1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyCarActivity.this.m17452a(view);
            }
        });
        m17445h0();
        ((MyCarPresenter) this.f4602d).m3852a(this.f4604f, this.f4606h, true, true);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IMyCarView
    /* renamed from: w */
    public void mo3139w() {
    }

    /* renamed from: a */
    public /* synthetic */ void m17452a(View view) {
        Intent intent = new Intent(this.f4601c, WebViewActivity.class);
        intent.putExtra(ConstantUtils.WEB_VIEW_FROM_SERVICE, true);
        intent.putExtra("url", ConstantUtils.APP_PARAM_CAR_DESC);
        intent.putExtra("title", this.f4601c.getString(R$string.fq_car_desc));
        this.f4601c.startActivity(intent);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z  reason: avoid collision after fix types in other method */
    public MyCarPresenter mo17085z() {
        return new MyCarPresenter(this.f4601c, this);
    }

    /* renamed from: a */
    public /* synthetic */ void m17450a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        MyCarEntity myCarEntity = (MyCarEntity) baseQuickAdapter.getItem(i);
        if (view.getId() == R$id.tv_money && myCarEntity != null) {
            myCarEntity.isUsed = myCarEntity.isEquipage() ? "0" : "1";
            baseQuickAdapter.setData(i, myCarEntity);
            m18393j(myCarEntity.isEquipage() ? R$string.fq_car_equipage_success_tips : R$string.fq_car_equipage_cancel_tips);
            ((MyCarPresenter) this.f4602d).m3853a(myCarEntity);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IMyCarView
    /* renamed from: a */
    public void mo3141a(List<MyCarEntity> list, boolean z, boolean z2) {
        this.f5344p.setNewData(list);
        AppUtils.updateRefreshLayoutFinishStatus(this.f5343o, z, z2);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IMyCarView
    /* renamed from: a */
    public void mo3140a(boolean z) {
        if (!z) {
            this.f5343o.finishLoadMore();
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IMyCarView
    /* renamed from: a */
    public void mo3142a(MyCarEntity myCarEntity) {
        ((MyCarPresenter) this.f4602d).m3852a(this.f4604f, this.f4606h, false, true);
    }
}
