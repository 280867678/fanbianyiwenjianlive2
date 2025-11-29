package com.slzhibo.library.p018ui.activity.mylive;

import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.p001v4.content.ContextCompat;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.AwardHistoryEntity;
import com.slzhibo.library.model.event.AwardDetailEvent;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.p018ui.activity.mylive.AwardHistoryActivity;
import com.slzhibo.library.p018ui.adapter.AwardsHistoryAdapter;
import com.slzhibo.library.p018ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.p018ui.view.widget.StateView;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import p067e.p099b.p100a.p102b.BarUtils;
import p067e.p304t.p305a.p316h.p327e.AwardHistoryPresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.IAwardListView;
import p067e.p304t.p305a.p316h.p328f.p352k.p414x.p416b.OptionsPickerBuilder;
import p067e.p304t.p305a.p316h.p328f.p352k.p414x.p416b.TimePickerBuilder;
import p067e.p304t.p305a.p316h.p328f.p352k.p414x.p418d.OnOptionsSelectListener;
import p067e.p304t.p305a.p316h.p328f.p352k.p414x.p418d.OnTimeSelectListener;
import p067e.p304t.p305a.p316h.p328f.p352k.p414x.p422h.OptionsPickerView;
import p067e.p304t.p305a.p316h.p328f.p352k.p414x.p422h.TimePickerView;

/* renamed from: com.slzhibo.library.ui.activity.mylive.AwardHistoryActivity */
/* loaded from: classes2.dex */
public class AwardHistoryActivity extends BaseActivity<AwardHistoryPresenter> implements IAwardListView {

    /* renamed from: n */
    public LinearLayout f5224n;

    /* renamed from: o */
    public TextView f5225o;

    /* renamed from: p */
    public TextView f5226p;

    /* renamed from: q */
    public RelativeLayout f5227q;

    /* renamed from: r */
    public SmartRefreshLayout f5228r;

    /* renamed from: s */
    public RecyclerView f5229s;

    /* renamed from: t */
    public AwardsHistoryAdapter f5230t;

    /* renamed from: u */
    public TimePickerView f5231u;

    /* renamed from: v */
    public OptionsPickerView<String> f5232v;

    /* renamed from: w */
    public Date f5233w;

    /* renamed from: x */
    public String f5234x;

    /* renamed from: y */
    public String f5235y = "";

    /* renamed from: z */
    public boolean f5236z = true;

    /* renamed from: com.slzhibo.library.ui.activity.mylive.AwardHistoryActivity$a */
    /* loaded from: classes2.dex */
    public class C2128a implements BaseQuickAdapter.OnItemClickListener {
        public C2128a() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            AwardHistoryEntity awardHistoryEntity = (AwardHistoryEntity) baseQuickAdapter.getItem(i);
            if (awardHistoryEntity != null) {
                Intent intent = new Intent(AwardHistoryActivity.this.f4601c, AwardDetailActivity.class);
                intent.putExtra(ConstantUtils.RESULT_ITEM, AwardHistoryActivity.this.f5236z ? awardHistoryEntity.getAnchorName() : awardHistoryEntity.getUserName());
                intent.putExtra(ConstantUtils.RESULT_ID, awardHistoryEntity.getWinningRecordId());
                intent.putExtra(ConstantUtils.RESULT_FLAG, AwardHistoryActivity.this.f5236z);
                AwardHistoryActivity.this.startActivity(intent);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.mylive.AwardHistoryActivity$b */
    /* loaded from: classes2.dex */
    public class C2129b implements OnRefreshLoadMoreListener {
        public C2129b() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            AwardHistoryActivity awardHistoryActivity = AwardHistoryActivity.this;
            awardHistoryActivity.f4606h++;
            awardHistoryActivity.m17586a(false, false);
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            refreshLayout.resetNoMoreData();
            AwardHistoryActivity awardHistoryActivity = AwardHistoryActivity.this;
            awardHistoryActivity.f4606h = 1;
            awardHistoryActivity.m17586a(false, true);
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
        this.f5230t.setOnItemClickListener(new C2128a());
        this.f4604f.setOnRetryClickListener(new StateView.AbstractC2856e() { // from class: e.t.a.h.a.c.m
            @Override // com.slzhibo.library.p018ui.view.widget.StateView.AbstractC2856e
            /* renamed from: a */
            public final void mo3390a() {
                AwardHistoryActivity.this.m17578k0();
            }
        });
        this.f5228r.setOnRefreshLoadMoreListener(new C2129b());
        this.f5225o.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.c.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AwardHistoryActivity.this.m17591a(view);
            }
        });
        this.f5226p.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.c.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AwardHistoryActivity.this.m17585b(view);
            }
        });
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: Q */
    public View mo17146Q() {
        return findViewById(R$id.fl_content_view);
    }

    /* renamed from: c */
    public /* synthetic */ void m17583c(View view) {
        m18410a(AppealHistoryActivity.class);
    }

    /* renamed from: h0 */
    public final void m17582h0() {
        this.f5229s.setLayoutManager(new LinearLayoutManager(this.f4601c));
        this.f5230t = new AwardsHistoryAdapter(this.f5236z, R$layout.fq_item_list_awards_history);
        this.f5229s.setAdapter(this.f5230t);
        this.f5230t.bindToRecyclerView(this.f5229s);
        this.f5230t.setEmptyView(new RecyclerIncomeEmptyView(this.f4601c, this.f5236z ? 54 : 53));
    }

    /* renamed from: i0 */
    public final void m17581i0() {
        final ArrayList arrayList = new ArrayList();
        arrayList.add(getString(R$string.fq_hd_text_all));
        arrayList.addAll(Arrays.asList(getResources().getStringArray(R$array.fq_given_award_status)));
        OptionsPickerBuilder aVar = new OptionsPickerBuilder(this.f4601c, new OnOptionsSelectListener() { // from class: e.t.a.h.a.c.n
            @Override // p067e.p304t.p305a.p316h.p328f.p352k.p414x.p418d.OnOptionsSelectListener
            /* renamed from: a */
            public final void mo1939a(int i, int i2, int i3, View view) {
                AwardHistoryActivity.this.m17588a(arrayList, i, i2, i3, view);
            }
        });
        aVar.m1968a(this.f4601c.getString(R$string.fq_btn_cancel));
        aVar.m1965b(this.f4601c.getString(R$string.fq_done));
        aVar.m1967a(true);
        aVar.m1961f(ContextCompat.getColor(this.f4601c, R$color.fq_text_black));
        aVar.m1963d(ContextCompat.getColor(this.f4601c, R$color.fq_colorRed));
        aVar.m1966b(ContextCompat.getColor(this.f4601c, R$color.fq_text_black));
        aVar.m1962e(ContextCompat.getColor(this.f4601c, R$color.fq_colorWhite));
        aVar.m1969a(ContextCompat.getColor(this.f4601c, R$color.fq_colorWhite));
        aVar.m1964c(20);
        this.f5232v = aVar.m1970a();
        this.f5232v.m1900a(arrayList);
        if (BarUtils.m10409b()) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f5232v.m1911e().getLayoutParams();
            layoutParams.bottomMargin = BarUtils.m10412a();
            this.f5232v.m1911e().setLayoutParams(layoutParams);
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.f5236z = getIntent().getBooleanExtra(ConstantUtils.RESULT_FLAG, true);
        if (this.f5236z) {
            m18416a(R$string.fq_hd_awards_history, R$string.fq_hd_appeal_history, new View.OnClickListener() { // from class: e.t.a.h.a.c.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AwardHistoryActivity.this.m17583c(view);
                }
            });
        } else {
            m18395i(R$string.fq_my_live_give_awards);
        }
        this.f5224n = (LinearLayout) findViewById(R$id.ll_selector);
        this.f5225o = (TextView) findViewById(R$id.fq_tv_date_pick);
        this.f5226p = (TextView) findViewById(R$id.fq_tv_status_pick);
        this.f5227q = (RelativeLayout) findViewById(R$id.rl_tips_shadow_bg);
        this.f5229s = (RecyclerView) findViewById(R$id.recycler_view);
        this.f5228r = (SmartRefreshLayout) findViewById(R$id.refreshLayout);
        int i = 8;
        findViewById(R$id.v_divider).setVisibility(this.f5236z ? 8 : 0);
        findViewById(R$id.v_divider_2).setVisibility(this.f5236z ? 8 : 0);
        findViewById(R$id.v_top).setVisibility(!this.f5236z ? 8 : 0);
        this.f5224n.setVisibility(this.f5236z ? 8 : 0);
        RelativeLayout relativeLayout = this.f5227q;
        if (this.f5236z) {
            i = 0;
        }
        relativeLayout.setVisibility(i);
        this.f5225o.setText(new SimpleDateFormat("yyyy年MM月", Locale.getDefault()).format(new Date()));
        m17582h0();
        m17580j0();
        m17581i0();
        m17586a(true, true);
    }

    /* renamed from: j0 */
    public final void m17580j0() {
        Calendar instance = Calendar.getInstance();
        Calendar instance2 = Calendar.getInstance();
        instance2.set(2017, 0, 1);
        Calendar instance3 = Calendar.getInstance();
        instance3.set(2030, 11, 1);
        TimePickerBuilder bVar = new TimePickerBuilder(this.f4601c, new OnTimeSelectListener() { // from class: e.t.a.h.a.c.k
            @Override // p067e.p304t.p305a.p316h.p328f.p352k.p414x.p418d.OnTimeSelectListener
            /* renamed from: a */
            public final void mo1937a(Date date, View view) {
                AwardHistoryActivity.this.m17587a(date, view);
            }
        });
        bVar.m1953a(new boolean[]{true, true, false, false, false, false});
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
        bVar.m1957a(m17577l(0), m17577l(1), m17577l(2), m17577l(3), m17577l(4), m17577l(5));
        this.f5231u = bVar.m1960a();
        if (BarUtils.m10409b()) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f5231u.m1911e().getLayoutParams();
            layoutParams.bottomMargin = BarUtils.m10412a();
            this.f5231u.m1911e().setLayoutParams(layoutParams);
        }
    }

    /* renamed from: k */
    public final String m17579k(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "" : "3" : "2" : "1" : "0";
    }

    /* renamed from: k0 */
    public /* synthetic */ void m17578k0() {
        m17586a(true, true);
    }

    /* renamed from: l */
    public final String m17577l(int i) {
        return AppUtils.getTimePickerTimeLabel(this.f4601c, i);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void onEventMainThread(BaseEvent baseEvent) {
        super.onEventMainThread(baseEvent);
        if (baseEvent instanceof AwardDetailEvent) {
            this.f4606h = 1;
            m17586a(false, true);
        }
    }

    /* renamed from: b */
    public /* synthetic */ void m17585b(View view) {
        OptionsPickerView<String> bVar = this.f5232v;
        if (bVar != null) {
            bVar.m1903n();
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z  reason: avoid collision after fix types in other method */
    public AwardHistoryPresenter mo17085z() {
        return new AwardHistoryPresenter(this.f4601c, this);
    }

    /* renamed from: a */
    public final void m17586a(boolean z, boolean z2) {
        ((AwardHistoryPresenter) this.f4602d).m3740a(this.f5236z, this.f5234x, this.f5235y, this.f4604f, this.f4606h, z, z2);
    }

    /* renamed from: a */
    public /* synthetic */ void m17591a(View view) {
        TimePickerView cVar = this.f5231u;
        if (cVar != null) {
            cVar.m1903n();
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IAwardListView
    /* renamed from: a */
    public void mo3121a(List<AwardHistoryEntity> list, boolean z, boolean z2) {
        if (z2) {
            this.f5230t.setNewData(list);
            if (this.f5236z) {
                this.f5227q.setVisibility(list.isEmpty() ? 8 : 0);
            }
        } else {
            this.f5230t.addData((Collection) list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.f5228r, z, z2);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IAwardListView
    /* renamed from: a */
    public void mo3120a(boolean z) {
        if (!z) {
            this.f5228r.finishLoadMore();
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m17587a(Date date, View view) {
        this.f5233w = date;
        this.f5225o.setText(new SimpleDateFormat("yyyy年MM月", Locale.getDefault()).format(this.f5233w));
        this.f5234x = String.valueOf(this.f5233w.getTime());
        this.f4606h = 1;
        m17586a(false, true);
    }

    /* renamed from: a */
    public /* synthetic */ void m17588a(ArrayList arrayList, int i, int i2, int i3, View view) {
        this.f5226p.setText((CharSequence) arrayList.get(i));
        this.f5235y = m17579k(i);
        this.f4606h = 1;
        m17586a(false, true);
    }
}
