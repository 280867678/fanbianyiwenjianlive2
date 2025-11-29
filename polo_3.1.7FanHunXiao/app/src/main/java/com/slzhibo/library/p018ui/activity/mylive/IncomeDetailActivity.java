package com.slzhibo.library.p018ui.activity.mylive;

import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.StringRes;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.IncomeEntity;
import com.slzhibo.library.model.PaidLiveIncomeExpenseEntity;
import com.slzhibo.library.p018ui.activity.mylive.IncomeDetailActivity;
import com.slzhibo.library.p018ui.adapter.IncomeDetailAdapter;
import com.slzhibo.library.p018ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.p018ui.view.headview.IncomeListHeadView;
import com.slzhibo.library.p018ui.view.widget.StateView;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import p067e.p304t.p305a.p316h.p327e.IncomeDetailPresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.IIncomeDetailView;
import p067e.p304t.p305a.p432i.C5991i;

/* renamed from: com.slzhibo.library.ui.activity.mylive.IncomeDetailActivity */
/* loaded from: classes2.dex */
public class IncomeDetailActivity extends BaseActivity<IncomeDetailPresenter> implements IIncomeDetailView {

    /* renamed from: n */
    public SmartRefreshLayout f5313n;

    /* renamed from: o */
    public RecyclerView f5314o;

    /* renamed from: p */
    public IncomeListHeadView f5315p;

    /* renamed from: q */
    public IncomeDetailAdapter f5316q;

    /* renamed from: r */
    public int f5317r;

    /* renamed from: s */
    public boolean f5318s = false;

    /* renamed from: t */
    public boolean f5319t = true;

    /* renamed from: u */
    public String f5320u = C5991i.m1480c("yyyy-MM-dd");

    /* renamed from: com.slzhibo.library.ui.activity.mylive.IncomeDetailActivity$a */
    /* loaded from: classes2.dex */
    public class C2140a implements OnRefreshLoadMoreListener {
        public C2140a() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            IncomeDetailActivity incomeDetailActivity = IncomeDetailActivity.this;
            incomeDetailActivity.f4606h++;
            incomeDetailActivity.m17473a(false, false);
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            refreshLayout.resetNoMoreData();
            IncomeDetailActivity incomeDetailActivity = IncomeDetailActivity.this;
            incomeDetailActivity.f4606h = 1;
            incomeDetailActivity.m17473a(false, true);
            refreshLayout.finishRefresh();
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.mylive.IncomeDetailActivity$b */
    /* loaded from: classes2.dex */
    public class C2141b implements BaseQuickAdapter.OnItemClickListener {
        public C2141b() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            IncomeEntity incomeEntity = (IncomeEntity) baseQuickAdapter.getItem(i);
            if (incomeEntity != null && !IncomeDetailActivity.this.f5318s && IncomeDetailActivity.this.f5317r == 8 && (incomeEntity instanceof PaidLiveIncomeExpenseEntity)) {
                Intent intent = new Intent(IncomeDetailActivity.this.f4601c, UserIncomeDetailActivity.class);
                intent.putExtra(ConstantUtils.RESULT_ITEM, (PaidLiveIncomeExpenseEntity) incomeEntity);
                IncomeDetailActivity.this.startActivity(intent);
            }
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_activity_income_detail;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: G */
    public void mo17092G() {
        super.mo17092G();
        this.f4604f.setOnRetryClickListener(new StateView.AbstractC2856e() { // from class: e.t.a.h.a.c.b1
            @Override // com.slzhibo.library.p018ui.view.widget.StateView.AbstractC2856e
            /* renamed from: a */
            public final void mo3390a() {
                IncomeDetailActivity.this.m17468j0();
            }
        });
        this.f5313n.setOnRefreshLoadMoreListener(new C2140a());
        this.f5315p.setOnDateSelectedListener(new IncomeListHeadView.AbstractC2810f() { // from class: e.t.a.h.a.c.z0
            @Override // com.slzhibo.library.p018ui.view.headview.IncomeListHeadView.AbstractC2810f
            /* renamed from: a */
            public final void mo4291a(Date date) {
                IncomeDetailActivity.this.m17475a(date);
            }
        });
        this.f5315p.setOnPropsDateSelectedListener(new IncomeListHeadView.AbstractC2811g() { // from class: e.t.a.h.a.c.a1
            @Override // com.slzhibo.library.p018ui.view.headview.IncomeListHeadView.AbstractC2811g
            /* renamed from: a */
            public final void mo4309a(Date date, boolean z) {
                IncomeDetailActivity.this.m17474a(date, z);
            }
        });
        this.f5316q.setOnItemClickListener(new C2141b());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: Q */
    public View mo17146Q() {
        return findViewById(R$id.fl_content_view);
    }

    @StringRes
    /* renamed from: h0 */
    public final int m17470h0() {
        switch (this.f5317r) {
            case 1:
                return this.f5318s ? R$string.fq_gift_expend_detail : R$string.fq_gift_income_detail;
            case 2:
                return this.f5318s ? R$string.fq_guard_expend_detail : R$string.fq_guard_income_detail;
            case 3:
                return this.f5318s ? R$string.fq_car_expend_detail : R$string.fq_my_live_consume_detail;
            case 4:
                return this.f5318s ? R$string.fq_props_expend_detail : R$string.fq_props_income_detail;
            case 5:
                return this.f5318s ? R$string.fq_noble_expend : R$string.fq_noble_income;
            case 6:
                boolean z = this.f5318s;
                return R$string.fq_turntable_gift;
            case 7:
                boolean z2 = this.f5318s;
                return R$string.fq_score_gift;
            case 8:
                boolean z3 = this.f5318s;
                return R$string.fq_paid_live;
            case 9:
                return this.f5318s ? R$string.fq_hj_product_buy : R$string.fq_hj_product_sell;
            default:
                return this.f5318s ? R$string.fq_my_live_consume_detail : R$string.fq_my_live_income_detail;
        }
    }

    /* renamed from: i0 */
    public final void m17469i0() {
        this.f5314o.setLayoutManager(new LinearLayoutManager(this.f4601c));
        this.f5316q = new IncomeDetailAdapter(R$layout.fq_item_list_income_detail, this.f5317r, this.f5318s);
        this.f5314o.setAdapter(this.f5316q);
        this.f5316q.bindToRecyclerView(this.f5314o);
        this.f5316q.setEmptyView(new RecyclerIncomeEmptyView(this.f4601c, this.f5318s ? 37 : 32));
        m17473a(true, true);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.f5317r = getIntent().getIntExtra(ConstantUtils.RESULT_ITEM, 1);
        this.f5318s = getIntent().getBooleanExtra(ConstantUtils.RESULT_FLAG, false);
        String stringExtra = getIntent().getStringExtra(ConstantUtils.RESULT_DATE);
        if (!TextUtils.isEmpty(stringExtra)) {
            this.f5320u = stringExtra;
        }
        m18395i(m17470h0());
        this.f5313n = (SmartRefreshLayout) findViewById(R$id.refreshLayout);
        this.f5314o = (RecyclerView) findViewById(R$id.recycler_view);
        this.f5315p = (IncomeListHeadView) findViewById(R$id.date_query_view);
        this.f5315p.m14538a(this.f5317r, this.f5318s);
        m17469i0();
        this.f5315p.setSelectDate(this.f5320u);
    }

    /* renamed from: j0 */
    public /* synthetic */ void m17468j0() {
        this.f4606h = 1;
        m17473a(true, true);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z  reason: avoid collision after fix types in other method */
    public IncomeDetailPresenter mo17085z() {
        return new IncomeDetailPresenter(this.f4601c, this);
    }

    /* renamed from: a */
    public final void m17473a(boolean z, boolean z2) {
        int i = this.f5317r;
        if (i == 4) {
            if (this.f5318s) {
                ((IncomeDetailPresenter) this.f4602d).m3932a(this.f4604f, this.f4606h, z, z2, this.f5320u, this.f5319t);
            } else {
                ((IncomeDetailPresenter) this.f4602d).m3928b(this.f4604f, this.f4606h, z, z2, this.f5320u, this.f5319t);
            }
        } else if (this.f5318s) {
            ((IncomeDetailPresenter) this.f4602d).m3933a(this.f4604f, this.f4606h, z, z2, i, this.f5320u);
        } else {
            ((IncomeDetailPresenter) this.f4602d).m3929b(this.f4604f, this.f4606h, z, z2, i, this.f5320u);
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m17475a(Date date) {
        this.f4606h = 1;
        this.f5320u = C5991i.m1489a(date, "yyyy-MM-dd");
        m17473a(false, true);
    }

    /* renamed from: a */
    public /* synthetic */ void m17474a(Date date, boolean z) {
        this.f5319t = z;
        this.f4606h = 1;
        this.f5320u = C5991i.m1489a(date, "yyyy-MM-dd");
        m17473a(false, true);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IIncomeDetailView
    /* renamed from: a */
    public void mo3174a(List<? extends IncomeEntity> list, boolean z, boolean z2, String str) {
        this.f5315p.setCurrentGold(str);
        if (z2) {
            this.f5316q.replaceData(list);
        } else {
            this.f5316q.addData((Collection) list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.f5313n, z, z2);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IIncomeDetailView
    /* renamed from: a */
    public void mo3173a(boolean z) {
        if (!z) {
            this.f5313n.finishLoadMore();
        }
    }
}
