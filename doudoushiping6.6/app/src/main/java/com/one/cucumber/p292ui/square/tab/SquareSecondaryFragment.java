package com.one.cucumber.p292ui.square.tab;

import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.content.ContextCompat;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import com.one.cucumber.C8607R;
import com.one.cucumber.adapter.square.SquareAdapter;
import com.one.cucumber.base.BaseLazyFragment;
import com.one.cucumber.constants.C8903d;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.SquareBean;
import com.one.cucumber.entity.event.AttentionChangedEvent;
import com.one.cucumber.loading.PageStatus;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p282e.C8949d;
import com.one.cucumber.p292ui.square.C10117a;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.recycler.DividerItemDecoration;
import com.one.cucumber.utils.C10721u;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11542e;
import com.tomatolive.library.http.RequestParams;
import java.util.Collection;

/* renamed from: com.one.cucumber.ui.square.tab.SquareSecondaryFragment */
/* loaded from: classes4.dex */
public class SquareSecondaryFragment extends BaseLazyFragment implements AbstractC10162a {

    /* renamed from: a */
    private AbstractC11536j f34196a;

    /* renamed from: b */
    private RecyclerView f34197b;

    /* renamed from: c */
    private PageStatus f34198c;

    /* renamed from: d */
    private SquareAdapter f34199d = new SquareAdapter();

    /* renamed from: e */
    private int f34200e = 1;

    /* renamed from: f */
    private int f34201f = 2;

    /* renamed from: g */
    private int f34202g = 1;

    @Override // com.one.cucumber.p292ui.square.tab.AbstractC10162a
    /* renamed from: a */
    public void mo37943a(AbstractC10163b bVar) {
    }

    /* renamed from: e */
    static /* synthetic */ int m37959e(SquareSecondaryFragment squareSecondaryFragment) {
        int i = squareSecondaryFragment.f34200e;
        squareSecondaryFragment.f34200e = i + 1;
        return i;
    }

    /* renamed from: e */
    public static Fragment m37960e(@C10117a.AbstractC10118a int i) {
        SquareSecondaryFragment squareSecondaryFragment = new SquareSecondaryFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("type", i);
        squareSecondaryFragment.setArguments(bundle);
        return squareSecondaryFragment;
    }

    /* renamed from: f */
    public static Fragment m37958f(@C10117a.AbstractC10119b int i) {
        SquareSecondaryFragment squareSecondaryFragment = new SquareSecondaryFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("type", 5);
        bundle.putInt(C8903d.f28970d, i);
        squareSecondaryFragment.setArguments(bundle);
        return squareSecondaryFragment;
    }

    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: f */
    protected int mo37950f() {
        return C8607R.C8611layout.fragment_refresh_list;
    }

    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: b */
    public void mo37964b(@AbstractC0209ag Bundle bundle) {
        super.mo37964b(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f34201f = arguments.getInt("type", 2);
            if (this.f34201f == 5) {
                this.f34202g = arguments.getInt(C8903d.f28970d, 1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: g */
    public void mo37949g() {
        this.f34196a = (AbstractC11536j) m41497c(C8607R.C8610id.refresh_layout);
        this.f34197b = (RecyclerView) m41497c(C8607R.C8610id.recycler_list);
        this.f34197b.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        new DividerItemDecoration(getResources().getDimensionPixelOffset(C8607R.dimen.dp_10), ContextCompat.getColor(getContext(), C8607R.color.background), 1).m40627a(true);
        this.f34197b.setAdapter(this.f34199d);
        this.f34198c = PageStatus.with(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: h */
    public void mo37948h() {
        this.f34196a.mo33373a(new AbstractC11542e() { // from class: com.one.cucumber.ui.square.tab.SquareSecondaryFragment.1
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11539b
            public void onLoadMore(@AbstractC0208af AbstractC11536j jVar) {
                SquareSecondaryFragment.this.m37955n();
            }

            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11541d
            public void onRefresh(@AbstractC0208af AbstractC11536j jVar) {
                SquareSecondaryFragment.this.f34200e = 1;
                SquareSecondaryFragment.this.m37955n();
            }
        });
        this.f34198c.retry(new Runnable() { // from class: com.one.cucumber.ui.square.tab.-$$Lambda$bdKOudnJyKfT7CEN2F4gIgK64j8
            @Override // java.lang.Runnable
            public final void run() {
                SquareSecondaryFragment.this.mo37956i();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: i */
    public void mo37956i() {
        this.f34198c.showLoading();
        this.f34200e = 1;
        m37955n();
    }

    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: k */
    public void mo37947k() {
        super.mo37947k();
        C10721u.m36065b(this);
    }

    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: l */
    public void mo37946l() {
        super.mo37946l();
        C10721u.m36064c(this);
    }

    @Override // com.one.cucumber.p292ui.square.tab.AbstractC10162a
    /* renamed from: B_ */
    public void mo37944B_() {
        if (this.f34197b != null && !this.f34199d.m40611d() && this.f34196a.getState() == RefreshState.None) {
            this.f34197b.scrollToPosition(0);
        }
    }

    public void onEventMainThread(AttentionChangedEvent attentionChangedEvent) {
        this.f34199d.m41614a(attentionChangedEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public void m37955n() {
        C8949d a = C8940b.m41302c(C8915i.f29339dw, SquareBean.class).m41250a(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(this.f34200e)).m41250a(RequestParams.PAGE_SIZE, (Object) 10).m41250a("squareType", Integer.valueOf(this.f34201f));
        if (this.f34201f == 5) {
            a.m41250a("snState", Integer.valueOf(this.f34202g));
        }
        a.m41253a(new RequestCallback<SquareBean>() { // from class: com.one.cucumber.ui.square.tab.SquareSecondaryFragment.2
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<SquareBean> baseModel2, boolean z) {
                if (SquareSecondaryFragment.this.f34200e == 1) {
                    SquareSecondaryFragment.this.f34199d.mo40618a((Collection) baseModel2.dataList);
                    SquareSecondaryFragment.this.f34196a.mo33366c();
                } else {
                    SquareSecondaryFragment.this.f34199d.m40613b((Collection) baseModel2.dataList);
                    SquareSecondaryFragment.this.f34196a.mo33363d();
                }
                if (baseModel2.dataList == null || baseModel2.dataList.size() < 10) {
                    SquareSecondaryFragment.this.f34196a.mo33368b(false);
                    return;
                }
                SquareSecondaryFragment.m37959e(SquareSecondaryFragment.this);
                SquareSecondaryFragment.this.f34196a.mo33368b(true);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<SquareBean> baseModel2, Throwable th) {
                SquareSecondaryFragment.this.m41509a(baseModel2.msg);
                if (SquareSecondaryFragment.this.f34200e == 1) {
                    SquareSecondaryFragment.this.f34196a.mo33366c();
                } else {
                    SquareSecondaryFragment.this.f34196a.mo33363d();
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                SquareSecondaryFragment.this.f34198c.hide();
                if (SquareSecondaryFragment.this.f34199d.m40611d()) {
                    SquareSecondaryFragment.this.f34198c.showLoadFailed();
                }
            }
        });
    }
}
