package com.slzhibo.library.p018ui.activity.mylive;

import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.p001v4.content.ContextCompat;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.MyTicketEntity;
import com.slzhibo.library.p018ui.activity.mylive.MyTicketActivity;
import com.slzhibo.library.p018ui.adapter.MyTicketAdapter;
import com.slzhibo.library.p018ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.p018ui.view.widget.StateView;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import p067e.p099b.p100a.p102b.BarUtils;
import p067e.p304t.p305a.p316h.p327e.MyTicketPresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.IMyTicketView;
import p067e.p304t.p305a.p316h.p328f.p352k.p414x.p416b.TimePickerBuilder;
import p067e.p304t.p305a.p316h.p328f.p352k.p414x.p418d.OnTimeSelectListener;
import p067e.p304t.p305a.p316h.p328f.p352k.p414x.p422h.TimePickerView;
import p067e.p304t.p305a.p432i.C5991i;

/* renamed from: com.slzhibo.library.ui.activity.mylive.MyTicketActivity */
/* loaded from: classes2.dex */
public class MyTicketActivity extends BaseActivity<MyTicketPresenter> implements IMyTicketView {

    /* renamed from: n */
    public TextView f5381n;

    /* renamed from: o */
    public TextView f5382o;

    /* renamed from: p */
    public TextView f5383p;

    /* renamed from: q */
    public SmartRefreshLayout f5384q;

    /* renamed from: r */
    public RecyclerView f5385r;

    /* renamed from: s */
    public TimePickerView f5386s;

    /* renamed from: u */
    public MyTicketAdapter f5388u;

    /* renamed from: t */
    public boolean f5387t = true;

    /* renamed from: v */
    public String f5389v = C5991i.m1480c("yyyy-MM-dd");

    /* renamed from: com.slzhibo.library.ui.activity.mylive.MyTicketActivity$a */
    /* loaded from: classes2.dex */
    public class C2158a implements OnRefreshLoadMoreListener {
        public C2158a() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            MyTicketActivity myTicketActivity = MyTicketActivity.this;
            myTicketActivity.f4606h++;
            myTicketActivity.m17392a(false, false);
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.mylive.MyTicketActivity$b */
    /* loaded from: classes2.dex */
    public class C2159b implements OnTimeSelectListener {
        public C2159b() {
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p414x.p418d.OnTimeSelectListener
        /* renamed from: a */
        public void mo1937a(Date date, View view) {
            MyTicketActivity.this.f5383p.setText(C5991i.m1489a(date, "yyyy年MM月dd日"));
            MyTicketActivity.this.f5389v = C5991i.m1489a(date, "yyyy-MM-dd");
            MyTicketActivity myTicketActivity = MyTicketActivity.this;
            myTicketActivity.f4606h = 1;
            myTicketActivity.m17392a(false, true);
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_activity_my_ticket;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: G */
    public void mo17092G() {
        super.mo17092G();
        this.f4604f.setOnRetryClickListener(new StateView.AbstractC2856e() { // from class: e.t.a.h.a.c.p2
            @Override // com.slzhibo.library.p018ui.view.widget.StateView.AbstractC2856e
            /* renamed from: a */
            public final void mo3390a() {
                MyTicketActivity.this.m17386j0();
            }
        });
        this.f5381n.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.c.o2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyTicketActivity.this.m17396a(view);
            }
        });
        this.f5382o.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.c.m2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyTicketActivity.this.m17390b(view);
            }
        });
        this.f5383p.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.c.n2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyTicketActivity.this.m17389c(view);
            }
        });
        this.f5384q.setOnRefreshLoadMoreListener(new C2158a());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: Q */
    public View mo17146Q() {
        return findViewById(R$id.fl_content_view);
    }

    /* renamed from: b */
    public /* synthetic */ void m17390b(View view) {
        m17391a(false, false, true);
    }

    /* renamed from: c */
    public /* synthetic */ void m17389c(View view) {
        TimePickerView cVar = this.f5386s;
        if (cVar != null) {
            cVar.m1903n();
        }
    }

    /* renamed from: h0 */
    public final void m17388h0() {
        this.f5385r.setLayoutManager(new LinearLayoutManager(this.f4601c));
        this.f5388u = new MyTicketAdapter(R$layout.fq_item_list_lottery_my_ticket, this.f5387t);
        this.f5385r.setAdapter(this.f5388u);
        this.f5388u.bindToRecyclerView(this.f5385r);
        this.f5388u.setEmptyView(new RecyclerIncomeEmptyView(this.f4601c));
    }

    /* renamed from: i0 */
    public final void m17387i0() {
        Calendar instance = Calendar.getInstance();
        Calendar instance2 = Calendar.getInstance();
        instance2.set(2017, 0, 1);
        Calendar instance3 = Calendar.getInstance();
        instance3.set(2030, 11, 1);
        TimePickerBuilder bVar = new TimePickerBuilder(this.f4601c, new C2159b());
        bVar.m1953a(new boolean[]{true, true, true, false, false, false});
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
        bVar.m1957a(m17385k(0), m17385k(1), m17385k(2), m17385k(3), m17385k(4), m17385k(5));
        this.f5386s = bVar.m1960a();
        if (BarUtils.m10409b()) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f5386s.m1911e().getLayoutParams();
            layoutParams.bottomMargin = BarUtils.m10412a();
            this.f5386s.m1911e().setLayoutParams(layoutParams);
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        m18395i(R$string.fq_lottery_my_ticket);
        this.f5381n = (TextView) findViewById(R$id.tv_get_record);
        this.f5382o = (TextView) findViewById(R$id.tv_use_record);
        this.f5383p = (TextView) findViewById(R$id.tv_calendar);
        this.f5385r = (RecyclerView) findViewById(R$id.recycler_view);
        this.f5384q = (SmartRefreshLayout) findViewById(R$id.refreshLayout);
        this.f5383p.setText(C5991i.m1480c("yyyy年MM月dd日"));
        m17388h0();
        m17387i0();
        m17391a(true, true, true);
    }

    /* renamed from: j0 */
    public /* synthetic */ void m17386j0() {
        m17392a(true, true);
    }

    /* renamed from: k */
    public final String m17385k(int i) {
        return AppUtils.getTimePickerTimeLabel(this.f4601c, i);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z  reason: avoid collision after fix types in other method */
    public MyTicketPresenter mo17085z() {
        return new MyTicketPresenter(this.f4601c, this);
    }

    /* renamed from: a */
    public final void m17392a(boolean z, boolean z2) {
        this.f5384q.resetNoMoreData();
        ((MyTicketPresenter) this.f4602d).m3734a(this.f4604f, this.f5389v, this.f5387t ? 1 : 2, this.f4606h, z, z2);
    }

    /* renamed from: a */
    public /* synthetic */ void m17396a(View view) {
        m17391a(true, false, true);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IMyTicketView
    /* renamed from: a */
    public void mo3110a(List<MyTicketEntity> list, boolean z, boolean z2) {
        if (z2) {
            this.f5388u.setNewData(list);
        } else {
            this.f5388u.addData((Collection) list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.f5384q, z, z2);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IMyTicketView
    /* renamed from: a */
    public void mo3109a(boolean z) {
        if (!z) {
            this.f5384q.finishLoadMore();
        }
    }

    /* renamed from: a */
    public final void m17391a(boolean z, boolean z2, boolean z3) {
        this.f4606h = 1;
        this.f5387t = z;
        this.f5381n.setSelected(z);
        this.f5382o.setSelected(!z);
        this.f5388u.m16958a(z);
        m17392a(z2, z3);
    }
}
