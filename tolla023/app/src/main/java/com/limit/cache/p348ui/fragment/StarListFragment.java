package com.limit.cache.p348ui.fragment;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.LazyFragment;
import com.basics.frame.widget.C3412i;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kingja.loadsir.callback.Callback;
import com.kingja.loadsir.core.LoadService;
import com.kingja.loadsir.core.LoadSir;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.StarListAdapter;
import com.limit.cache.bean.Star;
import com.limit.cache.bean.StarListData;
import com.limit.cache.p340c.C5447b;
import com.limit.cache.p341d.C5468d0;
import com.limit.cache.p341d.C5472f0;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p348ui.page.main.StarDetailActivity;
import com.limit.cache.p348ui.page.main.StarsActivity;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6543e;
import com.scwang.smart.refresh.layout.p359d.AbstractC6545g;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.greenrobot.eventbus.AbstractC8178m;
import org.greenrobot.eventbus.C8162c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1493w;
import p426f.AbstractC7472e;
import p426f.C7474g;
import p426f.C7483n;
import p426f.C7487r;
import p426f.p440x.p441b.AbstractC7567a;
import p426f.p440x.p442c.AbstractC7605m;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.fragment.StarListFragment */
/* loaded from: classes.dex */
public final class StarListFragment extends LazyFragment implements Callback.OnReloadListener {

    /* renamed from: f */
    public static final C5753a f23760f = new C5753a(null);

    /* renamed from: g */
    private LoadService<Object> f23761g;

    /* renamed from: h */
    private final AbstractC7472e f23762h;

    /* renamed from: i */
    private final ArrayList<Star> f23763i = new ArrayList<>();

    /* renamed from: j */
    private int f23764j = 1;

    /* renamed from: k */
    private boolean f23765k;

    /* renamed from: com.limit.cache.ui.fragment.StarListFragment$a */
    /* loaded from: classes.dex */
    public static final class C5753a {
        private C5753a() {
        }

        public /* synthetic */ C5753a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final StarListFragment m7278a(int i) {
            StarListFragment starListFragment = new StarListFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("type", i);
            C7487r c7487r = C7487r.f29901a;
            starListFragment.setArguments(bundle);
            return starListFragment;
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.StarListFragment$b */
    /* loaded from: classes.dex */
    public static final class C5754b extends AbstractC5583c<Object> {

        /* renamed from: e */
        final /* synthetic */ int f23767e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5754b(int i, FragmentActivity fragmentActivity) {
            super(fragmentActivity, true);
            this.f23767e = i;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
            Context context;
            StarListFragment starListFragment;
            int i;
            int i2 = ((Star) StarListFragment.this.f23763i.get(this.f23767e)).is_subscrib() == 1 ? 0 : 1;
            if (i2 == 1) {
                context = StarListFragment.this.getContext();
                starListFragment = StarListFragment.this;
                i = R.string.star_subscribed;
            } else {
                context = StarListFragment.this.getContext();
                starListFragment = StarListFragment.this;
                i = R.string.cancel_star_subscribed;
            }
            C1467b0.m21713e(context, starListFragment.getString(i));
            C8162c.m177c().m168l(new C5472f0(((Star) StarListFragment.this.f23763i.get(this.f23767e)).getId().toString(), i2));
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.StarListFragment$c */
    /* loaded from: classes.dex */
    public static final class C5755c extends AbstractC5583c<StarListData> {
        C5755c(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            super.mo5536f(str);
            LoadService loadService = StarListFragment.this.f23761g;
            if (loadService == null) {
                return;
            }
            loadService.showCallback(C5447b.class);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(StarListData starListData) {
            LoadService loadService = StarListFragment.this.f23761g;
            if (loadService != null) {
                loadService.showSuccess();
            }
            boolean z = false;
            View view = null;
            if (StarListFragment.this.f23764j == 1) {
                LayoutInflater from = LayoutInflater.from(StarListFragment.this.getContext());
                View view2 = StarListFragment.this.getView();
                View inflate = from.inflate(R.layout.empty_activity_two, (ViewGroup) (view2 == null ? null : view2.findViewById(R$id.recyclerView)), false);
                View view3 = StarListFragment.this.getView();
                StarListAdapter starListAdapter = (StarListAdapter) ((RecyclerView) (view3 == null ? null : view3.findViewById(R$id.recyclerView))).getAdapter();
                if (starListAdapter != null) {
                    starListAdapter.setEmptyView(inflate);
                }
                View view4 = StarListFragment.this.getView();
                ((SmartRefreshLayout) (view4 == null ? null : view4.findViewById(R$id.refreshLayout))).m5242w();
            } else {
                View view5 = StarListFragment.this.getView();
                ((SmartRefreshLayout) (view5 == null ? null : view5.findViewById(R$id.refreshLayout))).m5247r();
            }
            if ((starListData == null ? null : starListData.getList()) != null) {
                StarListFragment starListFragment = StarListFragment.this;
                if (starListData.getList().size() < 15) {
                    z = true;
                }
                starListFragment.f23765k = z;
                View view6 = StarListFragment.this.getView();
                if (view6 != null) {
                    view = view6.findViewById(R$id.refreshLayout);
                }
                ((SmartRefreshLayout) view).m5269I(!StarListFragment.this.f23765k);
                StarListFragment.this.m7280g0(starListData.getList());
            }
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.StarListFragment$d */
    /* loaded from: classes.dex */
    static final class C5756d extends AbstractC7605m implements AbstractC7567a<Integer> {
        C5756d() {
            super(0);
        }

        @Override // p426f.p440x.p441b.AbstractC7567a
        /* renamed from: b */
        public /* bridge */ /* synthetic */ Integer mo851b() {
            return Integer.valueOf(m7276d());
        }

        /* renamed from: d */
        public final int m7276d() {
            Bundle arguments = StarListFragment.this.getArguments();
            if (arguments == null) {
                return 1;
            }
            return arguments.getInt("type");
        }
    }

    public StarListFragment() {
        AbstractC7472e m2205a;
        m2205a = C7474g.m2205a(new C5756d());
        this.f23762h = m2205a;
    }

    /* renamed from: X */
    private final void m7289X(int i) {
        C5594i.m7839b().m7958I(this.f23763i.get(i).getId().toString()).m2583k(C1493w.m21633g(this)).mo2505d(new C5754b(i, getActivity()));
    }

    /* renamed from: Y */
    private final int m7288Y() {
        return ((Number) this.f23762h.getValue()).intValue();
    }

    /* renamed from: Z */
    private final String m7287Z(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "0" : SdkVersion.MINI_VERSION : "4" : "2" : "3" : "0";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a0 */
    public static final void m7286a0(StarListAdapter starListAdapter, StarListFragment starListFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7603l.m1980e(starListAdapter, "$this_apply");
        C7603l.m1980e(starListFragment, "this$0");
        if (!C3412i.m15482a()) {
            return;
        }
        if (view.getId() == R.id.rootView) {
            Bundle bundle = new Bundle();
            bundle.putString("id", starListAdapter.m8596b().get(i).getId().toString());
            bundle.putString("avatar", starListAdapter.m8596b().get(i).getAvatar());
            C5477j.m8321V(starListFragment.getActivity(), StarDetailActivity.class, bundle);
        } else if (view.getId() != R.id.btnAction) {
        } else {
            if (ApplicationC5437b.f23061h.m15534l()) {
                C5477j.m8341B(starListFragment.f13691b);
            } else {
                starListFragment.m7289X(i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b0 */
    public static final void m7285b0(StarListFragment starListFragment, AbstractC6532f abstractC6532f) {
        C7603l.m1980e(starListFragment, "this$0");
        C7603l.m1980e(abstractC6532f, "it");
        starListFragment.f23764j = 1;
        starListFragment.m7279h0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c0 */
    public static final void m7284c0(StarListFragment starListFragment, AbstractC6532f abstractC6532f) {
        C7603l.m1980e(starListFragment, "this$0");
        C7603l.m1980e(abstractC6532f, "it");
        if (!starListFragment.f23765k) {
            starListFragment.f23764j++;
            starListFragment.m7279h0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g0 */
    public final void m7280g0(List<Star> list) {
        if (this.f23764j == 1) {
            this.f23763i.clear();
        }
        this.f23763i.addAll(list);
        View view = getView();
        RecyclerView.AbstractC0679h adapter = ((RecyclerView) (view == null ? null : view.findViewById(R$id.recyclerView))).getAdapter();
        if (adapter == null) {
            return;
        }
        adapter.notifyDataSetChanged();
    }

    /* renamed from: h0 */
    private final void m7279h0() {
        Activity activity = this.f13691b;
        if (activity == null) {
            return;
        }
        Objects.requireNonNull(activity, "null cannot be cast to non-null type com.limit.cache.ui.page.main.StarsActivity");
        C7483n<String, String, String> m6308U0 = ((StarsActivity) activity).m6308U0();
        C5594i.m7839b().m7885m0(m7287Z(m7288Y()), m6308U0.m2196a(), m6308U0.m2195b(), m6308U0.m2194c(), String.valueOf(this.f23764j)).m2583k(C1493w.m21633g(this)).mo2505d(new C5755c(getActivity()));
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: O */
    public void mo5822O() {
        View view = getView();
        View view2 = null;
        ((RecyclerView) (view == null ? null : view.findViewById(R$id.recyclerView))).setLayoutManager(new LinearLayoutManager(getContext()));
        final StarListAdapter starListAdapter = new StarListAdapter(this.f23763i);
        starListAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.limit.cache.ui.fragment.r0
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view3, int i) {
                StarListFragment.m7286a0(StarListAdapter.this, this, baseQuickAdapter, view3, i);
            }
        });
        View view3 = getView();
        starListAdapter.bindToRecyclerView((RecyclerView) (view3 == null ? null : view3.findViewById(R$id.recyclerView)));
        View view4 = getView();
        ((SmartRefreshLayout) (view4 == null ? null : view4.findViewById(R$id.refreshLayout))).m5264N(new AbstractC6545g() { // from class: com.limit.cache.ui.fragment.s0
            @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6545g
            /* renamed from: p */
            public final void mo5216p(AbstractC6532f abstractC6532f) {
                StarListFragment.m7285b0(StarListFragment.this, abstractC6532f);
            }
        });
        View view5 = getView();
        if (view5 != null) {
            view2 = view5.findViewById(R$id.refreshLayout);
        }
        ((SmartRefreshLayout) view2).m5265M(new AbstractC6543e() { // from class: com.limit.cache.ui.fragment.t0
            @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6543e
            /* renamed from: l */
            public final void mo5225l(AbstractC6532f abstractC6532f) {
                StarListFragment.m7284c0(StarListFragment.this, abstractC6532f);
            }
        });
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: P */
    public void mo5821P() {
        super.mo5821P();
        m7279h0();
    }

    @AbstractC8178m(threadMode = ThreadMode.MAIN)
    public final void eventReceiver(Object obj) {
        Star star;
        int i;
        C7603l.m1980e(obj, "event");
        View view = null;
        if (obj instanceof C5468d0) {
            if (m7288Y() != ((C5468d0) obj).m8347a()) {
                return;
            }
            View view2 = getView();
            if (view2 != null) {
                view = view2.findViewById(R$id.refreshLayout);
            }
            ((SmartRefreshLayout) view).m5249p();
        } else if (!(obj instanceof C5472f0)) {
        } else {
            if (m7288Y() == 1) {
                View view3 = getView();
                if (view3 != null) {
                    view = view3.findViewById(R$id.refreshLayout);
                }
                ((SmartRefreshLayout) view).m5249p();
                return;
            }
            Iterator<Star> it = this.f23763i.iterator();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i3 = -1;
                    break;
                } else if (C7603l.m1984a(((C5472f0) obj).m8345a(), it.next().getId().toString())) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 < 0) {
                return;
            }
            C5472f0 c5472f0 = (C5472f0) obj;
            this.f23763i.get(i3).set_subscrib(c5472f0.m8344b());
            if (c5472f0.m8344b() == 0) {
                star = this.f23763i.get(i3);
                Integer follow_num = this.f23763i.get(i3).getFollow_num();
                if (follow_num != null) {
                    i2 = follow_num.intValue();
                }
                i = i2 - 1;
            } else {
                star = this.f23763i.get(i3);
                Integer follow_num2 = this.f23763i.get(i3).getFollow_num();
                if (follow_num2 != null) {
                    i2 = follow_num2.intValue();
                }
                i = i2 + 1;
            }
            star.setFollow_num(Integer.valueOf(i));
            View view4 = getView();
            if (view4 != null) {
                view = view4.findViewById(R$id.recyclerView);
            }
            RecyclerView.AbstractC0679h adapter = ((RecyclerView) view).getAdapter();
            if (adapter == null) {
                return;
            }
            adapter.notifyItemChanged(i3);
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C8162c.m177c().m164p(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7603l.m1980e(layoutInflater, "inflater");
        LoadService<Object> register = LoadSir.getDefault().register(layoutInflater.inflate(R.layout.fragment_star_list, viewGroup, false), this);
        this.f23761g = register;
        if (register == null) {
            return null;
        }
        return register.getLoadLayout();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C8162c.m177c().m162r(this);
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        m7279h0();
    }
}
