package com.one.cucumber.p292ui.airborne.fragment;

import android.graphics.Rect;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseLazyFragment;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.AirborneDrawingBean;
import com.one.cucumber.entity.AirborneDrawingInfoBean;
import com.one.cucumber.loading.PageStatus;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p292ui.square.detail.SquareDetailActivity;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.recycler.QuickListRecyclerAdapter;
import com.one.cucumber.recycler.RecyclerViewHolder;
import com.one.cucumber.utils.C10708m;
import com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11539b;
import com.scwang.smartrefresh.layout.p317b.AbstractC11541d;
import java.util.Collection;
import java.util.List;

/* renamed from: com.one.cucumber.ui.airborne.fragment.PastRecordFragment */
/* loaded from: classes4.dex */
public class PastRecordFragment extends BaseLazyFragment {

    /* renamed from: a */
    private String f31135a;

    /* renamed from: b */
    private int f31136b = 1;

    /* renamed from: c */
    private QuickListRecyclerAdapter<AirborneDrawingBean> f31137c;

    /* renamed from: d */
    private AbstractC11536j f31138d;

    /* renamed from: e */
    private PageStatus f31139e;

    /* renamed from: e */
    static /* synthetic */ int m40235e(PastRecordFragment pastRecordFragment) {
        int i = pastRecordFragment.f31136b;
        pastRecordFragment.f31136b = i + 1;
        return i;
    }

    /* renamed from: d */
    public static PastRecordFragment m40236d(String str) {
        PastRecordFragment pastRecordFragment = new PastRecordFragment();
        Bundle bundle = new Bundle();
        bundle.putString("id", str);
        pastRecordFragment.setArguments(bundle);
        return pastRecordFragment;
    }

    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: f */
    protected int mo37950f() {
        return C8607R.C8611layout.fragment_refresh_list;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: a */
    public boolean mo38079a(@AbstractC0209ag Bundle bundle) {
        if (bundle != null) {
            this.f31135a = bundle.getString("id", "");
        }
        return super.mo38079a(bundle);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: g */
    public void mo37949g() {
        super.mo37949g();
        this.f31138d = (AbstractC11536j) m41497c(C8607R.C8610id.refresh_layout);
        RecyclerView recyclerView = (RecyclerView) m41497c(C8607R.C8610id.recycler_list);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.one.cucumber.ui.airborne.fragment.PastRecordFragment.1

            /* renamed from: b */
            private final int f31141b;

            {
                this.f31141b = PastRecordFragment.this.getResources().getDimensionPixelOffset(C8607R.dimen.dp_10);
            }

            @Override // android.support.p022v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                if (recyclerView2.getChildAdapterPosition(view) == 0) {
                    rect.top = this.f31141b;
                }
                int i = this.f31141b;
                rect.bottom = i;
                rect.left = i;
                rect.right = i;
            }
        });
        this.f31137c = new QuickListRecyclerAdapter<AirborneDrawingBean>(C8607R.C8611layout.item_airborne_past_record) { // from class: com.one.cucumber.ui.airborne.fragment.PastRecordFragment.2
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void mo38040a(@AbstractC0208af RecyclerViewHolder recyclerViewHolder, int i, final AirborneDrawingBean airborneDrawingBean) {
                View d = recyclerViewHolder.m40604d(C8607R.C8610id.divider);
                TextView textView = (TextView) recyclerViewHolder.m40604d(C8607R.C8610id.btn_experience_report);
                TextView textView2 = (TextView) recyclerViewHolder.m40604d(C8607R.C8610id.tv_winner);
                TextView textView3 = (TextView) recyclerViewHolder.m40604d(C8607R.C8610id.tv_session_num);
                TextView textView4 = (TextView) recyclerViewHolder.m40604d(C8607R.C8610id.tv_my_investment);
                TextView textView5 = (TextView) recyclerViewHolder.m40604d(C8607R.C8610id.tv_opening_time);
                if (airborneDrawingBean.getWonderfulAreaId() == 0) {
                    d.setVisibility(8);
                    textView.setVisibility(8);
                } else {
                    d.setVisibility(0);
                    textView.setVisibility(0);
                    textView.setOnClickListener(new AbstractView$OnClickListenerC10675b() { // from class: com.one.cucumber.ui.airborne.fragment.PastRecordFragment.2.1
                        @Override // com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b
                        public void onSafeClick(View view) {
                            SquareDetailActivity.m38010a(PastRecordFragment.this.getContext(), airborneDrawingBean.getWonderfulAreaId());
                        }
                    });
                }
                textView2.setText(airborneDrawingBean.getUser_name() == null ? "" : airborneDrawingBean.getUser_name());
                textView3.setText(PastRecordFragment.this.getString(C8607R.string.f_period, airborneDrawingBean.getPeriod()));
                textView4.setText(PastRecordFragment.this.getString(C8607R.string.f_yuan, airborneDrawingBean.getMy_bet()));
                textView5.setText(airborneDrawingBean.getCreate_time());
            }
        };
        recyclerView.setAdapter(this.f31137c);
        this.f31139e = PageStatus.with(this).retry(new Runnable() { // from class: com.one.cucumber.ui.airborne.fragment.-$$Lambda$PastRecordFragment$P2VTs5iga8q4jzAX4flwWNWukWQ
            @Override // java.lang.Runnable
            public final void run() {
                PastRecordFragment.this.m40234n();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: h */
    public void mo37948h() {
        super.mo37948h();
        this.f31138d.mo33374a(new AbstractC11541d() { // from class: com.one.cucumber.ui.airborne.fragment.-$$Lambda$PastRecordFragment$JOv4GqxId2OrwY__Jdxexua85-Q
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11541d
            public final void onRefresh(AbstractC11536j jVar) {
                PastRecordFragment.this.m40239b(jVar);
            }
        });
        this.f31138d.mo33376a(new AbstractC11539b() { // from class: com.one.cucumber.ui.airborne.fragment.-$$Lambda$PastRecordFragment$G1z4TtqY5O1jMXDc--kNFXc6l6E
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11539b
            public final void onLoadMore(AbstractC11536j jVar) {
                PastRecordFragment.this.m40241a(jVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m40239b(AbstractC11536j jVar) {
        this.f31136b = 1;
        m40233o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m40241a(AbstractC11536j jVar) {
        m40233o();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: i */
    public void mo37956i() {
        super.mo37956i();
        m40234n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public void m40234n() {
        this.f31136b = 1;
        this.f31139e.showLoading();
        m40233o();
    }

    /* renamed from: o */
    private void m40233o() {
        C8940b.m41304b(C8915i.f29351eh, AirborneDrawingInfoBean.class).m41250a("id", this.f31135a).m41250a(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(this.f31136b)).m41253a(new RequestCallback<AirborneDrawingInfoBean>() { // from class: com.one.cucumber.ui.airborne.fragment.PastRecordFragment.3
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<AirborneDrawingInfoBean> baseModel2, boolean z) {
                boolean z2 = false;
                if (C10708m.m36158a(baseModel2) && C10708m.m36153a(baseModel2.dataList.get(0).getList())) {
                    List<AirborneDrawingBean> list = baseModel2.dataList.get(0).getList();
                    if (PastRecordFragment.this.f31136b == 1) {
                        PastRecordFragment.this.f31139e.hide();
                        PastRecordFragment.this.f31137c.mo40618a((Collection) list);
                    } else {
                        PastRecordFragment.this.f31137c.m40613b((Collection) list);
                    }
                    AbstractC11536j jVar = PastRecordFragment.this.f31138d;
                    if (list.size() >= 20) {
                        z2 = true;
                    }
                    jVar.mo33368b(z2);
                    PastRecordFragment.this.f31139e.hide();
                    PastRecordFragment.m40235e(PastRecordFragment.this);
                } else if (PastRecordFragment.this.f31137c.m40611d()) {
                    PastRecordFragment.this.f31139e.showEmpty();
                } else {
                    PastRecordFragment.this.f31139e.hide();
                    PastRecordFragment.this.f31138d.mo33368b(false);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<AirborneDrawingInfoBean> baseModel2, Throwable th) {
                PastRecordFragment.this.f31139e.showLoadFailed();
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                PastRecordFragment.this.f31138d.mo33363d();
                PastRecordFragment.this.f31138d.mo33366c();
            }
        });
    }
}
