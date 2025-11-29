package com.one.cucumber.p292ui.airborne.fragment;

import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.content.ContextCompat;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseLazyFragment;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.AirborneInvestBean;
import com.one.cucumber.entity.AirborneInvestInfoBean;
import com.one.cucumber.loading.PageStatus;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.recycler.DividerItemDecoration;
import com.one.cucumber.recycler.QuickListRecyclerAdapter;
import com.one.cucumber.recycler.RecyclerViewHolder;
import com.one.cucumber.utils.C10708m;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11539b;
import com.scwang.smartrefresh.layout.p317b.AbstractC11541d;
import java.util.Collection;
import java.util.List;

/* renamed from: com.one.cucumber.ui.airborne.fragment.InvestRecordFragment */
/* loaded from: classes4.dex */
public class InvestRecordFragment extends BaseLazyFragment {

    /* renamed from: a */
    private String f31127a;

    /* renamed from: b */
    private String f31128b;

    /* renamed from: c */
    private int f31129c = 1;

    /* renamed from: d */
    private QuickListRecyclerAdapter<AirborneInvestBean> f31130d;

    /* renamed from: e */
    private AbstractC11536j f31131e;

    /* renamed from: f */
    private PageStatus f31132f;

    /* renamed from: e */
    static /* synthetic */ int m40246e(InvestRecordFragment investRecordFragment) {
        int i = investRecordFragment.f31129c;
        investRecordFragment.f31129c = i + 1;
        return i;
    }

    /* renamed from: b */
    public static InvestRecordFragment m40249b(String str, String str2) {
        InvestRecordFragment investRecordFragment = new InvestRecordFragment();
        Bundle bundle = new Bundle();
        bundle.putString("id", str);
        bundle.putString("type", str2);
        investRecordFragment.setArguments(bundle);
        return investRecordFragment;
    }

    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: f */
    protected int mo37950f() {
        return C8607R.C8611layout.fragment_airborne_invest_record;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: a */
    public boolean mo38079a(@AbstractC0209ag Bundle bundle) {
        if (bundle != null) {
            this.f31127a = bundle.getString("id", "");
            this.f31128b = bundle.getString("type", "");
        }
        return super.mo38079a(bundle);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: g */
    public void mo37949g() {
        super.mo37949g();
        this.f31131e = (AbstractC11536j) m41497c(C8607R.C8610id.refresh_layout);
        RecyclerView recyclerView = (RecyclerView) m41497c(C8607R.C8610id.recycler_list);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        DividerItemDecoration dividerItemDecoration = new DividerItemDecoration(getResources().getDimensionPixelOffset(C8607R.dimen.dp_1), ContextCompat.getColor(getContext(), C8607R.color.color_CCCCCC), 1);
        dividerItemDecoration.m40624b(true);
        recyclerView.addItemDecoration(dividerItemDecoration);
        this.f31130d = new QuickListRecyclerAdapter<AirborneInvestBean>(C8607R.C8611layout.item_airborne_current_record) { // from class: com.one.cucumber.ui.airborne.fragment.InvestRecordFragment.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void mo38040a(@AbstractC0208af RecyclerViewHolder recyclerViewHolder, int i, AirborneInvestBean airborneInvestBean) {
                ((TextView) recyclerViewHolder.m40604d(C8607R.C8610id.tv_user_name)).setText(airborneInvestBean.getUser_name());
                ((TextView) recyclerViewHolder.m40604d(C8607R.C8610id.tv_invest_time)).setText(airborneInvestBean.getCreate_time());
                ((TextView) recyclerViewHolder.m40604d(C8607R.C8610id.tv_invest_amount)).setText(airborneInvestBean.getBet_money());
            }
        };
        recyclerView.setAdapter(this.f31130d);
        this.f31132f = PageStatus.with(this).backgroundColor(ContextCompat.getColor(getContext(), C8607R.color.dd_page_bg)).retry(new Runnable() { // from class: com.one.cucumber.ui.airborne.fragment.-$$Lambda$InvestRecordFragment$HsPrHZwYbky2yTwGbd3LQ0zkYP8
            @Override // java.lang.Runnable
            public final void run() {
                InvestRecordFragment.this.m40245n();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: h */
    public void mo37948h() {
        super.mo37948h();
        this.f31131e.mo33374a(new AbstractC11541d() { // from class: com.one.cucumber.ui.airborne.fragment.-$$Lambda$InvestRecordFragment$jFjA6Bh08MKfMvxI0AO9l2rArOA
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11541d
            public final void onRefresh(AbstractC11536j jVar) {
                InvestRecordFragment.this.m40250b(jVar);
            }
        });
        this.f31131e.mo33376a(new AbstractC11539b() { // from class: com.one.cucumber.ui.airborne.fragment.-$$Lambda$InvestRecordFragment$1wJ_d-sX81iavjLU6iQEyZJEZwQ
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11539b
            public final void onLoadMore(AbstractC11536j jVar) {
                InvestRecordFragment.this.m40252a(jVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m40250b(AbstractC11536j jVar) {
        this.f31129c = 1;
        m40244o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m40252a(AbstractC11536j jVar) {
        m40244o();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: i */
    public void mo37956i() {
        super.mo37956i();
        m40245n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public void m40245n() {
        this.f31129c = 1;
        this.f31132f.showLoading();
        m40244o();
    }

    /* renamed from: o */
    private void m40244o() {
        C8940b.m41304b(C8915i.f29350eg, AirborneInvestInfoBean.class).m41250a("id", this.f31127a).m41250a("period", this.f31128b).m41250a(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(this.f31129c)).m41253a(new RequestCallback<AirborneInvestInfoBean>() { // from class: com.one.cucumber.ui.airborne.fragment.InvestRecordFragment.2
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<AirborneInvestInfoBean> baseModel2, boolean z) {
                boolean z2 = false;
                if (C10708m.m36158a(baseModel2) && C10708m.m36153a(baseModel2.dataList.get(0).getList())) {
                    List<AirborneInvestBean> list = baseModel2.dataList.get(0).getList();
                    if (InvestRecordFragment.this.f31129c == 1) {
                        InvestRecordFragment.this.f31132f.hide();
                        InvestRecordFragment.this.f31130d.mo40618a((Collection) list);
                    } else {
                        InvestRecordFragment.this.f31130d.m40613b((Collection) list);
                    }
                    AbstractC11536j jVar = InvestRecordFragment.this.f31131e;
                    if (list.size() >= 20) {
                        z2 = true;
                    }
                    jVar.mo33368b(z2);
                    InvestRecordFragment.this.f31132f.hide();
                    InvestRecordFragment.m40246e(InvestRecordFragment.this);
                } else if (InvestRecordFragment.this.f31130d.m40611d()) {
                    InvestRecordFragment.this.f31132f.showEmpty();
                } else {
                    InvestRecordFragment.this.f31132f.hide();
                    InvestRecordFragment.this.f31131e.mo33368b(false);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<AirborneInvestInfoBean> baseModel2, Throwable th) {
                InvestRecordFragment.this.f31132f.showLoadFailed();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                InvestRecordFragment.this.f31131e.mo33363d();
                InvestRecordFragment.this.f31131e.mo33366c();
            }
        });
    }
}
