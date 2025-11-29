package com.one.cucumber.p292ui.square.tab;

import android.support.annotation.AbstractC0208af;
import android.support.p019v4.content.ContextCompat;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import com.one.cucumber.C8607R;
import com.one.cucumber.adapter.square.SquareAdapter;
import com.one.cucumber.base.BaseLazyFragment;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.ShortVideoBean;
import com.one.cucumber.entity.SquareBean;
import com.one.cucumber.entity.TopicBean;
import com.one.cucumber.entity.event.AttentionChangedEvent;
import com.one.cucumber.loading.PageStatus;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.recycler.DividerItemDecoration;
import com.one.cucumber.utils.C10708m;
import com.one.cucumber.utils.C10721u;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11542e;
import com.tomatolive.library.http.RequestParams;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.one.cucumber.ui.square.tab.SquareRecommendFragment */
/* loaded from: classes4.dex */
public class SquareRecommendFragment extends BaseLazyFragment implements AbstractC10162a {

    /* renamed from: b */
    private AbstractC11536j f34179b;

    /* renamed from: c */
    private RecyclerView f34180c;

    /* renamed from: l */
    private PageStatus f34189l;

    /* renamed from: m */
    private AbstractC10163b f34190m;

    /* renamed from: a */
    private SquareAdapter f34178a = new SquareAdapter();

    /* renamed from: d */
    private int f34181d = 1;

    /* renamed from: e */
    private List<ShortVideoBean> f34182e = null;

    /* renamed from: f */
    private final List<SquareBean> f34183f = new ArrayList();

    /* renamed from: g */
    private List<TopicBean> f34184g = null;

    /* renamed from: h */
    private SquareBean f34185h = null;

    /* renamed from: i */
    private AtomicInteger f34186i = new AtomicInteger(0);

    /* renamed from: j */
    private boolean f34187j = false;

    /* renamed from: k */
    private boolean f34188k = false;

    /* renamed from: f */
    static /* synthetic */ int m37976f(SquareRecommendFragment squareRecommendFragment) {
        int i = squareRecommendFragment.f34181d;
        squareRecommendFragment.f34181d = i + 1;
        return i;
    }

    /* renamed from: b */
    public static SquareRecommendFragment m37981b(AbstractC10163b bVar) {
        SquareRecommendFragment squareRecommendFragment = new SquareRecommendFragment();
        squareRecommendFragment.mo37943a(bVar);
        return squareRecommendFragment;
    }

    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: f */
    protected int mo37950f() {
        return C8607R.C8611layout.fragment_refresh_list;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: g */
    public void mo37949g() {
        this.f34179b = (AbstractC11536j) m41497c(C8607R.C8610id.refresh_layout);
        this.f34180c = (RecyclerView) m41497c(C8607R.C8610id.recycler_list);
        this.f34189l = PageStatus.with(this).backgroundColor(getResources().getColor(C8607R.color.dd_page_bg)).retry(new Runnable() { // from class: com.one.cucumber.ui.square.tab.-$$Lambda$9IrA9IH9pO4oTLfEYaVyOmOhyQI
            @Override // java.lang.Runnable
            public final void run() {
                SquareRecommendFragment.this.mo37956i();
            }
        });
        RecyclerView recyclerView = (RecyclerView) m41497c(C8607R.C8610id.recycler_list);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        new DividerItemDecoration(getResources().getDimensionPixelOffset(C8607R.dimen.dp_10), ContextCompat.getColor(getContext(), C8607R.color.background), 1);
        recyclerView.setAdapter(this.f34178a);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: h */
    public void mo37948h() {
        this.f34179b.mo33373a(new AbstractC11542e() { // from class: com.one.cucumber.ui.square.tab.SquareRecommendFragment.1
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11539b
            public void onLoadMore(@AbstractC0208af AbstractC11536j jVar) {
                SquareRecommendFragment.this.m37971p();
            }

            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11541d
            public void onRefresh(@AbstractC0208af AbstractC11536j jVar) {
                SquareRecommendFragment.this.m37973n();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: i */
    public void mo37956i() {
        this.f34189l.showLoading();
        m37973n();
    }

    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: k */
    public void mo37947k() {
        super.mo37947k();
        m37980b(true);
        C10721u.m36065b(this);
    }

    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: l */
    public void mo37946l() {
        super.mo37946l();
        m37980b(false);
        C10721u.m36064c(this);
    }

    public void onEventMainThread(AttentionChangedEvent attentionChangedEvent) {
        this.f34178a.m41614a(attentionChangedEvent);
    }

    @Override // com.one.cucumber.p292ui.square.tab.AbstractC10162a
    /* renamed from: B_ */
    public void mo37944B_() {
        if (this.f34180c != null && !this.f34178a.m40611d() && this.f34179b.getState() == RefreshState.None) {
            this.f34180c.scrollToPosition(0);
        }
    }

    @Override // com.one.cucumber.p292ui.square.tab.AbstractC10162a
    /* renamed from: a */
    public void mo37943a(AbstractC10163b bVar) {
        this.f34190m = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public void m37973n() {
        this.f34187j = true;
        this.f34188k = false;
        this.f34186i.set(4);
        this.f34181d = 1;
        this.f34183f.clear();
        m37971p();
        m37970q();
        m37969r();
        m37968s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public void m37972o() {
        if (!this.f34187j) {
            this.f34179b.mo33363d();
        } else if (this.f34186i.decrementAndGet() == 0) {
            int i = 0;
            this.f34187j = false;
            this.f34189l.hide();
            m37980b(true);
            this.f34179b.mo33366c();
            if (C10708m.m36153a(this.f34183f) || this.f34185h != null || C10708m.m36153a(this.f34182e) || C10708m.m36153a(this.f34184g)) {
                if (this.f34185h != null) {
                    SquareBean squareBean = new SquareBean();
                    squareBean.setType(-3);
                    squareBean.setData(this.f34185h);
                    this.f34183f.add(0, squareBean);
                    i = 1;
                }
                if (C10708m.m36153a(this.f34182e)) {
                    SquareBean squareBean2 = new SquareBean();
                    squareBean2.setTitle(getString(C8607R.string.featured_video));
                    squareBean2.setType(-1);
                    squareBean2.setData(this.f34182e);
                    if (this.f34183f.size() >= i + 5) {
                        this.f34183f.add(i + 4, squareBean2);
                    } else {
                        this.f34183f.add(squareBean2);
                    }
                }
                if (C10708m.m36153a(this.f34184g)) {
                    SquareBean squareBean3 = new SquareBean();
                    squareBean3.setType(-2);
                    squareBean3.setData(this.f34184g);
                    if (this.f34183f.size() >= i + 10) {
                        this.f34183f.add(i + 9, squareBean3);
                    } else {
                        this.f34183f.add(squareBean3);
                    }
                }
                this.f34178a.mo40618a((Collection) this.f34183f);
            } else if (!this.f34178a.m40611d()) {
            } else {
                if (this.f34188k) {
                    this.f34189l.showEmpty();
                } else {
                    this.f34189l.showLoadFailed();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public void m37971p() {
        C8940b.m41302c(C8915i.f29339dw, SquareBean.class).m41250a(ShortVideoSecondLevelActivity.f35061e, Integer.valueOf(this.f34181d)).m41250a(RequestParams.PAGE_SIZE, (Object) 10).m41250a("squareType", (Object) 1).m41253a(new RequestCallback<SquareBean>() { // from class: com.one.cucumber.ui.square.tab.SquareRecommendFragment.2
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<SquareBean> baseModel2, boolean z) {
                if (!C10708m.m36158a(baseModel2)) {
                    SquareRecommendFragment.this.f34188k = true;
                } else if (SquareRecommendFragment.this.f34181d == 1) {
                    SquareRecommendFragment.this.f34183f.addAll(baseModel2.dataList);
                } else {
                    SquareRecommendFragment.this.f34178a.m40613b((Collection) baseModel2.dataList);
                }
                if (C10708m.m36148b(baseModel2) >= 10) {
                    SquareRecommendFragment.m37976f(SquareRecommendFragment.this);
                    SquareRecommendFragment.this.f34179b.mo33368b(true);
                    return;
                }
                SquareRecommendFragment.this.f34179b.mo33368b(false);
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<SquareBean> baseModel2, Throwable th) {
                if (SquareRecommendFragment.this.f34181d > 1) {
                    SquareRecommendFragment.this.m41509a(baseModel2.msg);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                SquareRecommendFragment.this.m37972o();
            }
        });
    }

    /* renamed from: q */
    private void m37970q() {
        C8940b.m41304b(C8915i.f29341dy, ShortVideoBean.class).m41250a(ShortVideoSecondLevelActivity.f35061e, (Object) 1).m41250a(RequestParams.PAGE_SIZE, (Object) 10).m41253a(new RequestCallback<ShortVideoBean>() { // from class: com.one.cucumber.ui.square.tab.SquareRecommendFragment.3
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<ShortVideoBean> baseModel2, boolean z) {
                SquareRecommendFragment.this.f34182e = baseModel2.dataList;
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                SquareRecommendFragment.this.m37972o();
            }
        });
    }

    /* renamed from: r */
    private void m37969r() {
        C8940b.m41304b(C8915i.f29303dM, TopicBean.class).m41250a(ShortVideoSecondLevelActivity.f35061e, (Object) 1).m41250a(RequestParams.PAGE_SIZE, (Object) 10).m41253a(new RequestCallback<TopicBean>() { // from class: com.one.cucumber.ui.square.tab.SquareRecommendFragment.4
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<TopicBean> baseModel2, boolean z) {
                SquareRecommendFragment.this.f34184g = baseModel2.dataList;
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                SquareRecommendFragment.this.m37972o();
            }
        });
    }

    /* renamed from: s */
    private void m37968s() {
        C8940b.m41304b(C8915i.f29340dx, SquareBean.class).m41253a(new RequestCallback<SquareBean>() { // from class: com.one.cucumber.ui.square.tab.SquareRecommendFragment.5
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<SquareBean> baseModel2, boolean z) {
                if (C10708m.m36158a(baseModel2)) {
                    SquareRecommendFragment.this.f34185h = baseModel2.dataList.get(0);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                SquareRecommendFragment.this.m37972o();
            }
        });
    }

    /* renamed from: b */
    private void m37980b(boolean z) {
        AbstractC10163b bVar = this.f34190m;
        if (bVar != null) {
            bVar.mo37942a_(z);
        }
    }
}
