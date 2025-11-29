package com.limit.cache.p343ui.fragment;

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
import com.basics.frame.widget.C3323f;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kingja.loadsir.callback.Callback;
import com.kingja.loadsir.core.LoadService;
import com.kingja.loadsir.core.LoadSir;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.StarListAdapter;
import com.limit.cache.bean.Star;
import com.limit.cache.bean.StarListData;
import com.limit.cache.p336c.C5329b;
import com.limit.cache.p337d.C5344a0;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p337d.C5380y;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p343ui.page.main.StarDetailActivity;
import com.limit.cache.p343ui.page.main.StarsActivity;
import com.p486fq.p000x2d5a7ca1.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p352a.AbstractC6163f;
import com.scwang.smart.refresh.layout.p355d.AbstractC6174e;
import com.scwang.smart.refresh.layout.p355d.AbstractC6176g;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.greenrobot.eventbus.AbstractC7775m;
import org.greenrobot.eventbus.C7759c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p089d.p090a.p093l.C1465z;
import p423f.AbstractC7103e;
import p423f.C7105g;
import p423f.C7114n;
import p423f.C7118r;
import p423f.p437x.p438b.AbstractC7198a;
import p423f.p437x.p439c.AbstractC7236m;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.fragment.StarListFragment */
/* loaded from: classes.dex */
public final class StarListFragment extends LazyFragment implements Callback.OnReloadListener {

    /* renamed from: f */
    public static final C5565a f21197f = new C5565a(null);

    /* renamed from: g */
    private LoadService<Object> f21198g;

    /* renamed from: h */
    private final AbstractC7103e f21199h;

    /* renamed from: i */
    private final ArrayList<Star> f21200i = new ArrayList<>();

    /* renamed from: j */
    private int f21201j = 1;

    /* renamed from: k */
    private boolean f21202k;

    /* renamed from: com.limit.cache.ui.fragment.StarListFragment$a */
    /* loaded from: classes.dex */
    public static final class C5565a {
        private C5565a() {
        }

        public /* synthetic */ C5565a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final StarListFragment mo21253a(int i) {
            StarListFragment starListFragment = new StarListFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("type", i);
            C7118r c7118r = C7118r.f26294a;
            starListFragment.setArguments(bundle);
            return starListFragment;
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.StarListFragment$b */
    /* loaded from: classes.dex */
    public static final class C5566b extends AbstractC5445c<Object> {

        /* renamed from: e */
        final /* synthetic */ int f21204e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5566b(int i, FragmentActivity fragmentActivity) {
            super(fragmentActivity, true);
            StarListFragment.this = r1;
            this.f21204e = i;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: h */
        protected void mo19264h(Object obj) {
            Context context;
            StarListFragment starListFragment;
            int i;
            int i2 = ((Star) StarListFragment.this.f21200i.get(this.f21204e)).is_subscrib() == 1 ? 0 : 1;
            if (i2 == 1) {
                context = StarListFragment.this.getContext();
                starListFragment = StarListFragment.this;
                i = R.string.star_subscribed;
            } else {
                context = StarListFragment.this.getContext();
                starListFragment = StarListFragment.this;
                i = R.string.cancel_star_subscribed;
            }
            C1465z.m7463e(context, starListFragment.getString(i));
            C7759c.m32683c().mo26425l(new C5344a0(((Star) StarListFragment.this.f21200i.get(this.f21204e)).getId().toString(), i2));
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.StarListFragment$c */
    /* loaded from: classes.dex */
    public static final class C5567c extends AbstractC5445c<StarListData> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5567c(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            StarListFragment.this = r1;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: f */
        public void mo19353f(String str) {
            super.mo19353f(str);
            LoadService loadService = StarListFragment.this.f21198g;
            if (loadService == null) {
                return;
            }
            loadService.showCallback(C5329b.class);
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(StarListData starListData) {
            LoadService loadService = StarListFragment.this.f21198g;
            if (loadService != null) {
                loadService.showSuccess();
            }
            boolean z = false;
            View view = null;
            if (StarListFragment.this.f21201j == 1) {
                LayoutInflater from = LayoutInflater.from(StarListFragment.this.getContext());
                View view2 = StarListFragment.this.getView();
                View inflate = from.inflate(R.layout.empty_activity_two, (ViewGroup) (view2 == null ? null : view2.findViewById(R$id.recyclerView)), false);
                View view3 = StarListFragment.this.getView();
                StarListAdapter starListAdapter = (StarListAdapter) ((RecyclerView) (view3 == null ? null : view3.findViewById(R$id.recyclerView))).getAdapter();
                if (starListAdapter != null) {
                    starListAdapter.setEmptyView(inflate);
                }
                View view4 = StarListFragment.this.getView();
                ((SmartRefreshLayout) (view4 == null ? null : view4.findViewById(R$id.refreshLayout))).mo22393w();
            } else {
                View view5 = StarListFragment.this.getView();
                ((SmartRefreshLayout) (view5 == null ? null : view5.findViewById(R$id.refreshLayout))).mo22382r();
            }
            if ((starListData == null ? null : starListData.getList()) != null) {
                StarListFragment starListFragment = StarListFragment.this;
                if (starListData.getList().size() < 15) {
                    z = true;
                }
                starListFragment.f21202k = z;
                View view6 = StarListFragment.this.getView();
                if (view6 != null) {
                    view = view6.findViewById(R$id.refreshLayout);
                }
                ((SmartRefreshLayout) view).mo22350I(!StarListFragment.this.f21202k);
                StarListFragment.this.m24807b0(starListData.getList());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.fragment.StarListFragment$d */
    /* loaded from: classes.dex */
    public static final class C5568d extends AbstractC7236m implements AbstractC7198a<Integer> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5568d() {
            super(0);
            StarListFragment.this = r1;
        }

        @Override // p423f.p437x.p438b.AbstractC7198a
        /* renamed from: b */
        public /* bridge */ /* synthetic */ Integer mo21221b() {
            return Integer.valueOf(mo21255d());
        }

        /* renamed from: d */
        public final int mo21255d() {
            Bundle arguments = StarListFragment.this.getArguments();
            if (arguments == null) {
                return 1;
            }
            return arguments.getInt("type");
        }
    }

    public StarListFragment() {
        AbstractC7103e m30382a;
        m30382a = C7105g.m30382a(new C5568d());
        this.f21199h = m30382a;
    }

    /* renamed from: S */
    private final void m24798S(int i) {
        C5456i.m24297b().mo20982C(this.f21200i.get(i).getId().toString()).mo24599k(C1459v.m7425g(this)).mo24598d(new C5566b(i, getActivity()));
    }

    /* renamed from: T */
    private final int m24799T() {
        return ((Number) this.f21199h.getValue()).intValue();
    }

    /* renamed from: U */
    private final String m24800U(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "0" : SdkVersion.MINI_VERSION : "4" : "2" : "3" : "0";
    }

    /* renamed from: V */
    public static final void m24801V(StarListAdapter starListAdapter, StarListFragment starListFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7234l.m30617e(starListAdapter, "$this_apply");
        C7234l.m30617e(starListFragment, "this$0");
        if (!C3323f.m15249a()) {
            return;
        }
        if (view.getId() == R.id.rootView) {
            Bundle bundle = new Bundle();
            bundle.putString("id", starListAdapter.mo19311b().get(i).getId().toString());
            bundle.putString("avatar", starListAdapter.mo19311b().get(i).getAvatar());
            C5352i.m23813O(starListFragment.getActivity(), StarDetailActivity.class, bundle);
        } else if (view.getId() != R.id.btnAction) {
        } else {
            if (ApplicationC5319b.f20658h.mo12209l()) {
                C5352i.m23845w(starListFragment.f13543b);
            } else {
                starListFragment.m24798S(i);
            }
        }
    }

    /* renamed from: W */
    public static final void m24802W(StarListFragment starListFragment, AbstractC6163f abstractC6163f) {
        C7234l.m30617e(starListFragment, "this$0");
        C7234l.m30617e(abstractC6163f, "it");
        starListFragment.f21201j = 1;
        starListFragment.m24808c0();
    }

    /* renamed from: X */
    public static final void m24803X(StarListFragment starListFragment, AbstractC6163f abstractC6163f) {
        C7234l.m30617e(starListFragment, "this$0");
        C7234l.m30617e(abstractC6163f, "it");
        if (!starListFragment.f21202k) {
            starListFragment.f21201j++;
            starListFragment.m24808c0();
        }
    }

    /* renamed from: b0 */
    public final void m24807b0(List<Star> list) {
        if (this.f21201j == 1) {
            this.f21200i.clear();
        }
        this.f21200i.addAll(list);
        View view = getView();
        RecyclerView.AbstractC0662h adapter = ((RecyclerView) (view == null ? null : view.findViewById(R$id.recyclerView))).getAdapter();
        if (adapter == null) {
            return;
        }
        adapter.notifyDataSetChanged();
    }

    /* renamed from: c0 */
    private final void m24808c0() {
        Activity activity = this.f13543b;
        if (activity == null) {
            return;
        }
        Objects.requireNonNull(activity, "null cannot be cast to non-null type com.limit.cache.ui.page.main.StarsActivity");
        C7114n<String, String, String> mo21507K0 = ((StarsActivity) activity).mo21507K0();
        C5456i.m24297b().mo21021X(m24800U(m24799T()), mo21507K0.mo24833a(), mo21507K0.mo24834b(), mo21507K0.mo24835c(), String.valueOf(this.f21201j)).mo24599k(C1459v.m7425g(this)).mo24598d(new C5567c(getActivity()));
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: K */
    public void mo12193K() {
        View view = getView();
        View view2 = null;
        ((RecyclerView) (view == null ? null : view.findViewById(R$id.recyclerView))).setLayoutManager(new LinearLayoutManager(getContext()));
        final StarListAdapter starListAdapter = new StarListAdapter(this.f21200i);
        starListAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.limit.cache.ui.fragment.x
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view3, int i) {
                StarListFragment.m24801V(starListAdapter, this, baseQuickAdapter, view3, i);
            }
        });
        View view3 = getView();
        starListAdapter.bindToRecyclerView((RecyclerView) (view3 == null ? null : view3.findViewById(R$id.recyclerView)));
        View view4 = getView();
        ((SmartRefreshLayout) (view4 == null ? null : view4.findViewById(R$id.refreshLayout))).mo22355N(new AbstractC6176g() { // from class: com.limit.cache.ui.fragment.y
            {
                StarListFragment.this = this;
            }

            @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6176g
            /* renamed from: g */
            public final void mo20900g(AbstractC6163f abstractC6163f) {
                StarListFragment.m24802W(StarListFragment.this, abstractC6163f);
            }
        });
        View view5 = getView();
        if (view5 != null) {
            view2 = view5.findViewById(R$id.refreshLayout);
        }
        ((SmartRefreshLayout) view2).mo22354M(new AbstractC6174e() { // from class: com.limit.cache.ui.fragment.z
            {
                StarListFragment.this = this;
            }

            @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6174e
            /* renamed from: p */
            public final void mo20881p(AbstractC6163f abstractC6163f) {
                StarListFragment.m24803X(StarListFragment.this, abstractC6163f);
            }
        });
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: L */
    public void mo12194L() {
        super.mo12194L();
        m24808c0();
    }

    @AbstractC7775m(threadMode = ThreadMode.MAIN)
    public final void eventReceiver(Object obj) {
        Star star;
        int i;
        C7234l.m30617e(obj, "event");
        View view = null;
        if (obj instanceof C5380y) {
            if (m24799T() != ((C5380y) obj).mo20873a()) {
                return;
            }
            View view2 = getView();
            if (view2 != null) {
                view = view2.findViewById(R$id.refreshLayout);
            }
            ((SmartRefreshLayout) view).mo22380p();
        } else if (!(obj instanceof C5344a0)) {
        } else {
            if (m24799T() == 1) {
                View view3 = getView();
                if (view3 != null) {
                    view = view3.findViewById(R$id.refreshLayout);
                }
                ((SmartRefreshLayout) view).mo22380p();
                return;
            }
            Iterator<Star> it = this.f21200i.iterator();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i3 = -1;
                    break;
                } else if (C7234l.m30613a(((C5344a0) obj).mo20821a(), it.next().getId().toString())) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 < 0) {
                return;
            }
            C5344a0 c5344a0 = (C5344a0) obj;
            this.f21200i.get(i3).set_subscrib(c5344a0.mo20822b());
            if (c5344a0.mo20822b() == 0) {
                star = this.f21200i.get(i3);
                Integer follow_num = this.f21200i.get(i3).getFollow_num();
                if (follow_num != null) {
                    i2 = follow_num.intValue();
                }
                i = i2 - 1;
            } else {
                star = this.f21200i.get(i3);
                Integer follow_num2 = this.f21200i.get(i3).getFollow_num();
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
            RecyclerView.AbstractC0662h adapter = ((RecyclerView) view).getAdapter();
            if (adapter == null) {
                return;
            }
            adapter.notifyItemChanged(i3);
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C7759c.m32683c().mo26426p(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7234l.m30617e(layoutInflater, "inflater");
        LoadService<Object> register = LoadSir.getDefault().register(layoutInflater.inflate(R.layout.fragment_star_list, viewGroup, false), this);
        this.f21198g = register;
        if (register == null) {
            return null;
        }
        return register.getLoadLayout();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C7759c.m32683c().mo26427r(this);
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        m24808c0();
    }
}
