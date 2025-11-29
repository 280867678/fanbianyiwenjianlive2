package com.slzhibo.library.p018ui.activity.mylive;

import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.p001v4.content.ContextCompat;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.GameEntity;
import com.slzhibo.library.p018ui.activity.mylive.BusinessIncomeActivity;
import com.slzhibo.library.p018ui.adapter.YXGameIncomeAdapter;
import com.slzhibo.library.p018ui.view.dialog.CommonRuleTipsDialog;
import com.slzhibo.library.p018ui.view.divider.RVDividerLinear;
import com.slzhibo.library.p018ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.p018ui.view.widget.StateView;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import p067e.p304t.p305a.p316h.p327e.BusinessIncomePresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.IBusinessIncomeView;
import p067e.p304t.p305a.p316h.p328f.p352k.p414x.p416b.TimePickerBuilder;
import p067e.p304t.p305a.p316h.p328f.p352k.p414x.p418d.OnTimeSelectListener;
import p067e.p304t.p305a.p316h.p328f.p352k.p414x.p422h.TimePickerView;
import p067e.p304t.p305a.p432i.C5991i;

/* renamed from: com.slzhibo.library.ui.activity.mylive.BusinessIncomeActivity */
/* loaded from: classes2.dex */
public class BusinessIncomeActivity extends BaseActivity<BusinessIncomePresenter> implements IBusinessIncomeView {

    /* renamed from: n */
    public SmartRefreshLayout f5250n;

    /* renamed from: o */
    public RecyclerView f5251o;

    /* renamed from: p */
    public TextView f5252p;

    /* renamed from: q */
    public TextView f5253q;

    /* renamed from: r */
    public TextView f5254r;

    /* renamed from: s */
    public YXGameIncomeAdapter f5255s;

    /* renamed from: t */
    public TimePickerView f5256t;

    /* renamed from: u */
    public Date f5257u;

    /* renamed from: v */
    public TimePickerView f5258v;

    /* renamed from: w */
    public Date f5259w;

    /* renamed from: x */
    public boolean f5260x = false;

    /* renamed from: com.slzhibo.library.ui.activity.mylive.BusinessIncomeActivity$a */
    /* loaded from: classes2.dex */
    public class C2131a implements OnRefreshLoadMoreListener {
        public C2131a() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            BusinessIncomeActivity businessIncomeActivity = BusinessIncomeActivity.this;
            businessIncomeActivity.f4606h++;
            businessIncomeActivity.m17554a(false, false);
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.mylive.BusinessIncomeActivity$b */
    /* loaded from: classes2.dex */
    public class C2132b implements StateView.AbstractC2856e {
        public C2132b() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.StateView.AbstractC2856e
        /* renamed from: a */
        public void mo3390a() {
            BusinessIncomeActivity.this.m17545m0();
            BusinessIncomeActivity.this.m17554a(true, true);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.mylive.BusinessIncomeActivity$c */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2133c implements View.OnClickListener {
        public View$OnClickListenerC2133c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CommonRuleTipsDialog.m15851a(ConstantUtils.APP_PARAM_GAME_INCOME_RULE, BusinessIncomeActivity.this.getString(R$string.fq_yx_settlement_rule), true, BusinessIncomeActivity.this.getString(R$string.fq_yx_i_know), 0.57d).show(BusinessIncomeActivity.this.getSupportFragmentManager());
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_activity_business_income;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: G */
    public void mo17092G() {
        super.mo17092G();
        this.f5252p.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.c.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BusinessIncomeActivity.this.m17559a(view);
            }
        });
        this.f5253q.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.c.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BusinessIncomeActivity.this.m17553b(view);
            }
        });
        this.f5250n.setOnRefreshLoadMoreListener(new C2131a());
        this.f4604f.setOnRetryClickListener(new C2132b());
        findViewById(R$id.tv_help).setOnClickListener(new View$OnClickListenerC2133c());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: Q */
    public View mo17146Q() {
        return findViewById(R$id.fl_content_view);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IBusinessIncomeView
    /* renamed from: Z */
    public void mo3108Z() {
    }

    /* renamed from: b */
    public /* synthetic */ void m17553b(View view) {
        TimePickerView cVar = this.f5258v;
        if (cVar != null) {
            cVar.m1903n();
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IBusinessIncomeView
    /* renamed from: g */
    public void mo3105g(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "0")) {
            this.f5254r.setText("0.00");
        } else {
            this.f5254r.setText(AppUtils.formatDisplayPrice(str, false));
        }
    }

    /* renamed from: h0 */
    public final void m17551h0() {
        this.f5251o.setLayoutManager(new LinearLayoutManager(this.f4601c));
        this.f5251o.addItemDecoration(new RVDividerLinear(this.f4601c, R$color.fq_colorWhite, 14.0f));
        this.f5255s = new YXGameIncomeAdapter(R$layout.fq_item_list_yx_game_income, this.f5260x);
        this.f5251o.setAdapter(this.f5255s);
        this.f5255s.bindToRecyclerView(this.f5251o);
        this.f5255s.setEmptyView(new RecyclerIncomeEmptyView(this.f4601c, 64));
    }

    /* renamed from: i0 */
    public final void m17550i0() {
        this.f5259w = new Date();
        Calendar instance = Calendar.getInstance();
        instance.setTime(this.f5259w);
        m17547k0();
        Calendar instance2 = Calendar.getInstance();
        instance2.set(2021, 0, 1);
        Calendar instance3 = Calendar.getInstance();
        instance3.set(2031, 11, 30);
        TimePickerBuilder bVar = new TimePickerBuilder(this.f4601c, new OnTimeSelectListener() { // from class: e.t.a.h.a.c.y
            @Override // p067e.p304t.p305a.p316h.p328f.p352k.p414x.p418d.OnTimeSelectListener
            /* renamed from: a */
            public final void mo1937a(Date date, View view) {
                BusinessIncomeActivity.this.m17555a(date, view);
            }
        });
        bVar.m1953a(new boolean[]{true, true, true, false, false, false});
        bVar.m1948c(getString(R$string.fq_yx_end_date));
        bVar.m1958a(this.f4601c.getString(R$string.fq_btn_cancel));
        bVar.m1951b(this.f4601c.getString(R$string.fq_done));
        bVar.m1947c(true);
        bVar.m1954a(false);
        bVar.m1944f(ContextCompat.getColor(this.f4601c, R$color.fq_text_black));
        bVar.m1946d(ContextCompat.getColor(this.f4601c, R$color.fq_colorRed));
        bVar.m1952b(ContextCompat.getColor(this.f4601c, R$color.fq_text_black));
        bVar.m1945e(ContextCompat.getColor(this.f4601c, R$color.fq_colorWhite));
        bVar.m1959a(ContextCompat.getColor(this.f4601c, R$color.fq_colorWhite));
        bVar.m1949c(20);
        bVar.m1956a(instance);
        bVar.m1955a(instance2, instance3);
        bVar.m1957a(m17548k(0), m17548k(1), m17548k(2), m17548k(3), m17548k(4), m17548k(5));
        this.f5258v = bVar.m1960a();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.f5260x = getIntent().getBooleanExtra(ConstantUtils.RESULT_FLAG, false);
        m18395i(R$string.fq_yx_business_activity_income);
        this.f5252p = (TextView) findViewById(R$id.tv_start_date);
        this.f5253q = (TextView) findViewById(R$id.tv_end_date);
        this.f5251o = (RecyclerView) findViewById(R$id.recycler_view);
        this.f5250n = (SmartRefreshLayout) findViewById(R$id.refreshLayout);
        this.f5254r = (TextView) findViewById(R$id.tv_income_amount);
        m17551h0();
        m17546l0();
        m17550i0();
        m17545m0();
        m17554a(true, true);
    }

    /* renamed from: j0 */
    public final void m17549j0() {
        this.f5252p.setText(new SimpleDateFormat("yyyy年MM月dd日", Locale.getDefault()).format(this.f5257u));
    }

    /* renamed from: k */
    public final String m17548k(int i) {
        return AppUtils.getTimePickerTimeLabel(this.f4601c, i);
    }

    /* renamed from: k0 */
    public final void m17547k0() {
        this.f5253q.setText(new SimpleDateFormat("yyyy年MM月dd日", Locale.getDefault()).format(this.f5259w));
    }

    /* renamed from: l0 */
    public final void m17546l0() {
        this.f5257u = C5991i.m1490a(new Date(), -1);
        Calendar instance = Calendar.getInstance();
        instance.setTime(this.f5257u);
        m17549j0();
        Calendar instance2 = Calendar.getInstance();
        instance2.set(2021, 0, 1);
        Calendar instance3 = Calendar.getInstance();
        instance3.set(2031, 11, 30);
        TimePickerBuilder bVar = new TimePickerBuilder(this.f4601c, new OnTimeSelectListener() { // from class: e.t.a.h.a.c.z
            @Override // p067e.p304t.p305a.p316h.p328f.p352k.p414x.p418d.OnTimeSelectListener
            /* renamed from: a */
            public final void mo1937a(Date date, View view) {
                BusinessIncomeActivity.this.m17552b(date, view);
            }
        });
        bVar.m1953a(new boolean[]{true, true, true, false, false, false});
        bVar.m1948c(getString(R$string.fq_yx_start_date));
        bVar.m1958a(this.f4601c.getString(R$string.fq_btn_cancel));
        bVar.m1951b(this.f4601c.getString(R$string.fq_done));
        bVar.m1947c(true);
        bVar.m1954a(false);
        bVar.m1944f(ContextCompat.getColor(this.f4601c, R$color.fq_text_black));
        bVar.m1946d(ContextCompat.getColor(this.f4601c, R$color.fq_colorRed));
        bVar.m1952b(ContextCompat.getColor(this.f4601c, R$color.fq_text_black));
        bVar.m1945e(ContextCompat.getColor(this.f4601c, R$color.fq_colorWhite));
        bVar.m1959a(ContextCompat.getColor(this.f4601c, R$color.fq_colorWhite));
        bVar.m1949c(20);
        bVar.m1956a(instance);
        bVar.m1955a(instance2, instance3);
        bVar.m1957a(m17548k(0), m17548k(1), m17548k(2), m17548k(3), m17548k(4), m17548k(5));
        this.f5256t = bVar.m1960a();
    }

    /* renamed from: m0 */
    public final void m17545m0() {
        ((BusinessIncomePresenter) this.f4602d).m3707a(m17556a(this.f5257u), m17556a(this.f5259w), this.f5260x);
    }

    /* renamed from: b */
    public /* synthetic */ void m17552b(Date date, View view) {
        this.f5257u = date;
        m17549j0();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z  reason: avoid collision after fix types in other method */
    public BusinessIncomePresenter mo17085z() {
        return new BusinessIncomePresenter(this.f4601c, this);
    }

    /* renamed from: a */
    public /* synthetic */ void m17559a(View view) {
        TimePickerView cVar = this.f5256t;
        if (cVar != null) {
            cVar.m1903n();
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IBusinessIncomeView
    /* renamed from: a */
    public void mo3107a(List<GameEntity> list, boolean z, boolean z2) {
        if (z2) {
            this.f5255s.setNewData(list);
        } else {
            this.f5255s.addData((Collection) list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.f5250n, z, z2);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IBusinessIncomeView
    /* renamed from: a */
    public void mo3106a(boolean z) {
        if (!z) {
            this.f5250n.finishLoadMore();
        }
    }

    /* renamed from: a */
    public final void m17554a(boolean z, boolean z2) {
        String a = m17556a(this.f5257u);
        String a2 = m17556a(this.f5259w);
        if (z2) {
            this.f4606h = 1;
        }
        ((BusinessIncomePresenter) this.f4602d).m3709a(this.f4604f, z, a, a2, this.f4606h, z2, this.f5260x);
    }

    /* renamed from: a */
    public /* synthetic */ void m17555a(Date date, View view) {
        if (date.getTime() < this.f5257u.getTime()) {
            m18393j(R$string.fq_yx_end_date_select_error_tips);
            return;
        }
        this.f5259w = date;
        m17547k0();
        m17545m0();
        m17554a(false, true);
    }

    /* renamed from: a */
    public final String m17556a(Date date) {
        return C5991i.m1489a(date, "yyyy-MM-dd");
    }
}
