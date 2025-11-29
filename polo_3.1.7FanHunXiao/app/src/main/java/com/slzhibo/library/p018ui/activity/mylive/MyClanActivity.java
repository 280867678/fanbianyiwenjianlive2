package com.slzhibo.library.p018ui.activity.mylive;

import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.MyClanEntity;
import com.slzhibo.library.p018ui.activity.mylive.MyClanActivity;
import com.slzhibo.library.p018ui.adapter.MyClanAdapter;
import com.slzhibo.library.p018ui.view.divider.RVDividerLinear;
import com.slzhibo.library.p018ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.p018ui.view.widget.StateView;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.Collection;
import java.util.List;
import p067e.p304t.p305a.p316h.p327e.MyClanPresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.IMyClanView;

/* renamed from: com.slzhibo.library.ui.activity.mylive.MyClanActivity */
/* loaded from: classes2.dex */
public class MyClanActivity extends BaseActivity<MyClanPresenter> implements IMyClanView {

    /* renamed from: n */
    public TextView f5346n;

    /* renamed from: o */
    public TextView f5347o;

    /* renamed from: p */
    public TextView f5348p;

    /* renamed from: q */
    public SmartRefreshLayout f5349q;

    /* renamed from: r */
    public RecyclerView f5350r;

    /* renamed from: s */
    public MyClanAdapter f5351s;

    /* renamed from: t */
    public int f5352t = -1;

    /* renamed from: com.slzhibo.library.ui.activity.mylive.MyClanActivity$a */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2149a implements View.OnClickListener {
        public View$OnClickListenerC2149a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!MyClanActivity.this.f5346n.isSelected()) {
                MyClanActivity.this.m17443a(-1, false, true);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.mylive.MyClanActivity$b */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2150b implements View.OnClickListener {
        public View$OnClickListenerC2150b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!MyClanActivity.this.f5347o.isSelected()) {
                MyClanActivity.this.m17443a(1, false, true);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.mylive.MyClanActivity$c */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2151c implements View.OnClickListener {
        public View$OnClickListenerC2151c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!MyClanActivity.this.f5348p.isSelected()) {
                MyClanActivity.this.m17443a(0, false, true);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.mylive.MyClanActivity$d */
    /* loaded from: classes2.dex */
    public class C2152d implements OnRefreshLoadMoreListener {
        public C2152d() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            MyClanActivity myClanActivity = MyClanActivity.this;
            myClanActivity.f4606h++;
            myClanActivity.m17439a(false, false);
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            refreshLayout.resetNoMoreData();
            MyClanActivity myClanActivity = MyClanActivity.this;
            myClanActivity.f4606h = 1;
            myClanActivity.m17439a(false, true);
            refreshLayout.finishRefresh();
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.mylive.MyClanActivity$e */
    /* loaded from: classes2.dex */
    public class C2153e implements BaseQuickAdapter.OnItemClickListener {
        public C2153e() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            MyClanEntity myClanEntity = (MyClanEntity) baseQuickAdapter.getItem(i);
            if (myClanEntity != null) {
                LiveEntity liveEntity = new LiveEntity();
                liveEntity.liveId = myClanEntity.liveId;
                AppUtils.startSLLiveActivity(MyClanActivity.this.f4601c, liveEntity, "2", MyClanActivity.this.getString(R$string.fq_hot_list));
            }
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_activity_my_clan;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: G */
    public void mo17092G() {
        super.mo17092G();
        this.f4604f.setOnRetryClickListener(new StateView.AbstractC2856e() { // from class: e.t.a.h.a.c.m1
            @Override // com.slzhibo.library.p018ui.view.widget.StateView.AbstractC2856e
            /* renamed from: a */
            public final void mo3390a() {
                MyClanActivity.this.m17434i0();
            }
        });
        this.f5346n.setOnClickListener(new View$OnClickListenerC2149a());
        this.f5347o.setOnClickListener(new View$OnClickListenerC2150b());
        this.f5348p.setOnClickListener(new View$OnClickListenerC2151c());
        this.f5349q.setOnRefreshLoadMoreListener(new C2152d());
        this.f5351s.setOnItemClickListener(new C2153e());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: Q */
    public View mo17146Q() {
        return findViewById(R$id.fl_content_view);
    }

    /* renamed from: h0 */
    public final void m17435h0() {
        this.f5350r.setLayoutManager(new LinearLayoutManager(this.f4601c));
        this.f5350r.addItemDecoration(new RVDividerLinear(this.f4601c, R$color.fq_view_divider_color));
        this.f5351s = new MyClanAdapter(R$layout.fq_item_list_my_clan);
        this.f5350r.setAdapter(this.f5351s);
        this.f5351s.bindToRecyclerView(this.f5350r);
        this.f5351s.setEmptyView(new RecyclerIncomeEmptyView(this.f4601c));
        this.f5351s.m16962a(this.f5352t);
    }

    /* renamed from: i0 */
    public /* synthetic */ void m17434i0() {
        this.f4606h = 1;
        m17439a(true, true);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        m18395i(R$string.fq_my_clan);
        this.f5346n = (TextView) findViewById(R$id.tv_all_record);
        this.f5347o = (TextView) findViewById(R$id.tv_already_record);
        this.f5348p = (TextView) findViewById(R$id.tv_not_record);
        this.f5350r = (RecyclerView) findViewById(R$id.recycler_view);
        this.f5349q = (SmartRefreshLayout) findViewById(R$id.refreshLayout);
        String[] stringArray = this.f4601c.getResources().getStringArray(R$array.fq_live_status_menu);
        this.f5346n.setText(stringArray[0]);
        this.f5347o.setText(stringArray[1]);
        this.f5348p.setText(stringArray[2]);
        m17435h0();
        m17443a(-1, true, true);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z  reason: avoid collision after fix types in other method */
    public MyClanPresenter mo17085z() {
        return new MyClanPresenter(this.f4601c, this);
    }

    /* renamed from: a */
    public final void m17443a(int i, boolean z, boolean z2) {
        boolean z3 = true;
        this.f4606h = 1;
        this.f5352t = i;
        this.f5351s.m16962a(i);
        this.f5346n.setSelected(i == -1);
        this.f5347o.setSelected(i == 1);
        TextView textView = this.f5348p;
        if (i != 0) {
            z3 = false;
        }
        textView.setSelected(z3);
        m17439a(z, z2);
    }

    /* renamed from: a */
    public final void m17439a(boolean z, boolean z2) {
        this.f5349q.resetNoMoreData();
        ((MyClanPresenter) this.f4602d).m3839a(this.f4604f, this.f5352t, this.f4606h, z, z2);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IMyClanView
    /* renamed from: a */
    public void mo3132a(List<MyClanEntity> list, boolean z, boolean z2) {
        if (z2) {
            this.f5351s.setNewData(list);
        } else {
            this.f5351s.addData((Collection) list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.f5349q, z, z2);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IMyClanView
    /* renamed from: a */
    public void mo3131a(boolean z) {
        if (!z) {
            this.f5349q.finishLoadMore();
        }
    }
}
