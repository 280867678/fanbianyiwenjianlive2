package com.limit.cache.p342ui.fragment;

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
import com.basics.frame.widget.C3341f;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kingja.loadsir.callback.Callback;
import com.kingja.loadsir.core.LoadService;
import com.kingja.loadsir.core.LoadSir;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.StarListAdapter;
import com.limit.cache.bean.Star;
import com.limit.cache.bean.StarListData;
import com.limit.cache.p335c.C5354b;
import com.limit.cache.p336d.C5369a0;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p336d.C5405y;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p342ui.page.main.StarDetailActivity;
import com.limit.cache.p342ui.page.main.StarsActivity;
import com.p481cw.p482x173d658.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p351a.AbstractC6190f;
import com.scwang.smart.refresh.layout.p354d.AbstractC6201e;
import com.scwang.smart.refresh.layout.p354d.AbstractC6203g;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.greenrobot.eventbus.AbstractC7802m;
import org.greenrobot.eventbus.C7786c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p089d.p090a.p093l.C1483z;
import p421f.AbstractC7130e;
import p421f.C7132g;
import p421f.C7141n;
import p421f.C7145r;
import p421f.p435x.p436b.AbstractC7225a;
import p421f.p435x.p437c.AbstractC7263m;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.fragment.StarListFragment */
/* loaded from: classes.dex */
public final class StarListFragment extends LazyFragment implements Callback.OnReloadListener {

    /* renamed from: f */
    public static final C5591a f23349f = new C5591a(null);

    /* renamed from: g */
    private LoadService<Object> f23350g;

    /* renamed from: h */
    private final AbstractC7130e f23351h;

    /* renamed from: i */
    private final ArrayList<Star> f23352i = new ArrayList<>();

    /* renamed from: j */
    private int f23353j = 1;

    /* renamed from: k */
    private boolean f23354k;

    /* renamed from: com.limit.cache.ui.fragment.StarListFragment$a */
    /* loaded from: classes.dex */
    public static final class C5591a {
        private C5591a() {
        }

        public /* synthetic */ C5591a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final StarListFragment m6724a(int i) {
            StarListFragment starListFragment = new StarListFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("type", i);
            C7145r c7145r = C7145r.f29143a;
            starListFragment.setArguments(bundle);
            return starListFragment;
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.StarListFragment$b */
    /* loaded from: classes.dex */
    public static final class C5592b extends AbstractC5471c<Object> {

        /* renamed from: e */
        final /* synthetic */ int f23356e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5592b(int i, FragmentActivity fragmentActivity) {
            super(fragmentActivity, true);
            this.f23356e = i;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: h */
        protected void mo5349h(Object obj) {
            Context context;
            StarListFragment starListFragment;
            int i;
            int i2 = ((Star) StarListFragment.this.f23352i.get(this.f23356e)).is_subscrib() == 1 ? 0 : 1;
            if (i2 == 1) {
                context = StarListFragment.this.getContext();
                starListFragment = StarListFragment.this;
                i = R.string.star_subscribed;
            } else {
                context = StarListFragment.this.getContext();
                starListFragment = StarListFragment.this;
                i = R.string.cancel_star_subscribed;
            }
            C1483z.m20581e(context, starListFragment.getString(i));
            C7786c.m177c().m168l(new C5369a0(((Star) StarListFragment.this.f23352i.get(this.f23356e)).getId().toString(), i2));
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.StarListFragment$c */
    /* loaded from: classes.dex */
    public static final class C5593c extends AbstractC5471c<StarListData> {
        C5593c(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: f */
        public void mo5405f(String str) {
            super.mo5405f(str);
            LoadService loadService = StarListFragment.this.f23350g;
            if (loadService == null) {
                return;
            }
            loadService.showCallback(C5354b.class);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(StarListData starListData) {
            LoadService loadService = StarListFragment.this.f23350g;
            if (loadService != null) {
                loadService.showSuccess();
            }
            boolean z = false;
            View view = null;
            if (StarListFragment.this.f23353j == 1) {
                LayoutInflater from = LayoutInflater.from(StarListFragment.this.getContext());
                View view2 = StarListFragment.this.getView();
                View inflate = from.inflate(R.layout.empty_activity_two, (ViewGroup) (view2 == null ? null : view2.findViewById(R$id.recyclerView)), false);
                View view3 = StarListFragment.this.getView();
                StarListAdapter starListAdapter = (StarListAdapter) ((RecyclerView) (view3 == null ? null : view3.findViewById(R$id.recyclerView))).getAdapter();
                if (starListAdapter != null) {
                    starListAdapter.setEmptyView(inflate);
                }
                View view4 = StarListFragment.this.getView();
                ((SmartRefreshLayout) (view4 == null ? null : view4.findViewById(R$id.refreshLayout))).m5115w();
            } else {
                View view5 = StarListFragment.this.getView();
                ((SmartRefreshLayout) (view5 == null ? null : view5.findViewById(R$id.refreshLayout))).m5120r();
            }
            if ((starListData == null ? null : starListData.getList()) != null) {
                StarListFragment starListFragment = StarListFragment.this;
                if (starListData.getList().size() < 15) {
                    z = true;
                }
                starListFragment.f23354k = z;
                View view6 = StarListFragment.this.getView();
                if (view6 != null) {
                    view = view6.findViewById(R$id.refreshLayout);
                }
                ((SmartRefreshLayout) view).m5142I(!StarListFragment.this.f23354k);
                StarListFragment.this.m6726b0(starListData.getList());
            }
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.StarListFragment$d */
    /* loaded from: classes.dex */
    static final class C5594d extends AbstractC7263m implements AbstractC7225a<Integer> {
        C5594d() {
            super(0);
        }

        @Override // p421f.p435x.p436b.AbstractC7225a
        /* renamed from: b */
        public /* bridge */ /* synthetic */ Integer mo803b() {
            return Integer.valueOf(m6722d());
        }

        /* renamed from: d */
        public final int m6722d() {
            Bundle arguments = StarListFragment.this.getArguments();
            if (arguments == null) {
                return 1;
            }
            return arguments.getInt("type");
        }
    }

    public StarListFragment() {
        AbstractC7130e m2081a;
        m2081a = C7132g.m2081a(new C5594d());
        this.f23351h = m2081a;
    }

    /* renamed from: S */
    private final void m6735S(int i) {
        C5482i.m7101b().m7209C(this.f23352i.get(i).getId().toString()).m2454k(C1477v.m20620g(this)).mo2376d(new C5592b(i, getActivity()));
    }

    /* renamed from: T */
    private final int m6734T() {
        return ((Number) this.f23351h.getValue()).intValue();
    }

    /* renamed from: U */
    private final String m6733U(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "0" : SdkVersion.MINI_VERSION : "4" : "2" : "3" : "0";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V */
    public static final void m6732V(StarListAdapter starListAdapter, StarListFragment starListFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7261l.m1863e(starListAdapter, "$this_apply");
        C7261l.m1863e(starListFragment, "this$0");
        if (!C3341f.m14558a()) {
            return;
        }
        if (view.getId() == R.id.rootView) {
            Bundle bundle = new Bundle();
            bundle.putString("id", starListAdapter.m7728b().get(i).getId().toString());
            bundle.putString("avatar", starListAdapter.m7728b().get(i).getAvatar());
            C5377i.m7523O(starListFragment.getActivity(), StarDetailActivity.class, bundle);
        } else if (view.getId() != R.id.btnAction) {
        } else {
            if (ApplicationC5344b.f22811h.m14597l()) {
                C5377i.m7491w(starListFragment.f13549b);
            } else {
                starListFragment.m6735S(i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W */
    public static final void m6731W(StarListFragment starListFragment, AbstractC6190f abstractC6190f) {
        C7261l.m1863e(starListFragment, "this$0");
        C7261l.m1863e(abstractC6190f, "it");
        starListFragment.f23353j = 1;
        starListFragment.m6725c0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X */
    public static final void m6730X(StarListFragment starListFragment, AbstractC6190f abstractC6190f) {
        C7261l.m1863e(starListFragment, "this$0");
        C7261l.m1863e(abstractC6190f, "it");
        if (!starListFragment.f23354k) {
            starListFragment.f23353j++;
            starListFragment.m6725c0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b0 */
    public final void m6726b0(List<Star> list) {
        if (this.f23353j == 1) {
            this.f23352i.clear();
        }
        this.f23352i.addAll(list);
        View view = getView();
        RecyclerView.AbstractC0679h adapter = ((RecyclerView) (view == null ? null : view.findViewById(R$id.recyclerView))).getAdapter();
        if (adapter == null) {
            return;
        }
        adapter.notifyDataSetChanged();
    }

    /* renamed from: c0 */
    private final void m6725c0() {
        Activity activity = this.f13549b;
        if (activity == null) {
            return;
        }
        Objects.requireNonNull(activity, "null cannot be cast to non-null type com.limit.cache.ui.page.main.StarsActivity");
        C7141n<String, String, String> m6034K0 = ((StarsActivity) activity).m6034K0();
        C5482i.m7101b().m7170X(m6733U(m6734T()), m6034K0.m2072a(), m6034K0.m2071b(), m6034K0.m2070c(), String.valueOf(this.f23353j)).m2454k(C1477v.m20620g(this)).mo2376d(new C5593c(getActivity()));
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: K */
    public void mo5551K() {
        View view = getView();
        View view2 = null;
        ((RecyclerView) (view == null ? null : view.findViewById(R$id.recyclerView))).setLayoutManager(new LinearLayoutManager(getContext()));
        final StarListAdapter starListAdapter = new StarListAdapter(this.f23352i);
        starListAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.limit.cache.ui.fragment.x
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view3, int i) {
                StarListFragment.m6732V(StarListAdapter.this, this, baseQuickAdapter, view3, i);
            }
        });
        View view3 = getView();
        starListAdapter.bindToRecyclerView((RecyclerView) (view3 == null ? null : view3.findViewById(R$id.recyclerView)));
        View view4 = getView();
        ((SmartRefreshLayout) (view4 == null ? null : view4.findViewById(R$id.refreshLayout))).m5137N(new AbstractC6203g() { // from class: com.limit.cache.ui.fragment.y
            @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6203g
            /* renamed from: g */
            public final void mo5089g(AbstractC6190f abstractC6190f) {
                StarListFragment.m6731W(StarListFragment.this, abstractC6190f);
            }
        });
        View view5 = getView();
        if (view5 != null) {
            view2 = view5.findViewById(R$id.refreshLayout);
        }
        ((SmartRefreshLayout) view2).m5138M(new AbstractC6201e() { // from class: com.limit.cache.ui.fragment.z
            @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6201e
            /* renamed from: p */
            public final void mo5098p(AbstractC6190f abstractC6190f) {
                StarListFragment.m6730X(StarListFragment.this, abstractC6190f);
            }
        });
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: L */
    public void mo5550L() {
        super.mo5550L();
        m6725c0();
    }

    @AbstractC7802m(threadMode = ThreadMode.MAIN)
    public final void eventReceiver(Object obj) {
        Star star;
        int i;
        C7261l.m1863e(obj, "event");
        View view = null;
        if (obj instanceof C5405y) {
            if (m6734T() != ((C5405y) obj).m7376a()) {
                return;
            }
            View view2 = getView();
            if (view2 != null) {
                view = view2.findViewById(R$id.refreshLayout);
            }
            ((SmartRefreshLayout) view).m5122p();
        } else if (!(obj instanceof C5369a0)) {
        } else {
            if (m6734T() == 1) {
                View view3 = getView();
                if (view3 != null) {
                    view = view3.findViewById(R$id.refreshLayout);
                }
                ((SmartRefreshLayout) view).m5122p();
                return;
            }
            Iterator<Star> it = this.f23352i.iterator();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i3 = -1;
                    break;
                } else if (C7261l.m1867a(((C5369a0) obj).m7539a(), it.next().getId().toString())) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 < 0) {
                return;
            }
            C5369a0 c5369a0 = (C5369a0) obj;
            this.f23352i.get(i3).set_subscrib(c5369a0.m7538b());
            if (c5369a0.m7538b() == 0) {
                star = this.f23352i.get(i3);
                Integer follow_num = this.f23352i.get(i3).getFollow_num();
                if (follow_num != null) {
                    i2 = follow_num.intValue();
                }
                i = i2 - 1;
            } else {
                star = this.f23352i.get(i3);
                Integer follow_num2 = this.f23352i.get(i3).getFollow_num();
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
        C7786c.m177c().m164p(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7261l.m1863e(layoutInflater, "inflater");
        LoadService<Object> register = LoadSir.getDefault().register(layoutInflater.inflate(R.layout.fragment_star_list, viewGroup, false), this);
        this.f23350g = register;
        if (register == null) {
            return null;
        }
        return register.getLoadLayout();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C7786c.m177c().m162r(this);
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        m6725c0();
    }
}
