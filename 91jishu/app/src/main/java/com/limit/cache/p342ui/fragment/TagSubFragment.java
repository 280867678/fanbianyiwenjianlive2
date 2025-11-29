package com.limit.cache.p342ui.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.BaseFragment;
import com.basics.frame.bean.Movies;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kingja.loadsir.callback.Callback;
import com.kingja.loadsir.core.LoadService;
import com.kingja.loadsir.core.LoadSir;
import com.limit.cache.R$id;
import com.limit.cache.adapter.MovieAdapter;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.p335c.C5354b;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p342ui.fragment.TagSubFragment;
import com.limit.cache.p342ui.page.main.MoviesDetailActivity;
import com.p481cw.p482x173d658.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p351a.AbstractC6190f;
import com.scwang.smart.refresh.layout.p354d.AbstractC6203g;
import com.scwang.smart.refresh.layout.p354d.AbstractC6204h;
import com.umeng.commonsdk.statistics.SdkVersion;
import p063c.p089d.p090a.p093l.C1477v;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.fragment.TagSubFragment */
/* loaded from: classes.dex */
public final class TagSubFragment extends BaseFragment implements AbstractC6203g, AbstractC6204h, Callback.OnReloadListener {

    /* renamed from: c */
    public static final C5604a f23385c = new C5604a(null);

    /* renamed from: d */
    private LoadService<Object> f23386d;

    /* renamed from: e */
    private String f23387e = SdkVersion.MINI_VERSION;

    /* renamed from: f */
    private String f23388f = "";

    /* renamed from: g */
    private int f23389g = 1;

    /* renamed from: h */
    private MovieAdapter f23390h;

    /* renamed from: com.limit.cache.ui.fragment.TagSubFragment$a */
    /* loaded from: classes.dex */
    public static final class C5604a {
        private C5604a() {
        }

        public /* synthetic */ C5604a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final TagSubFragment m6656a(String str, String str2) {
            C7261l.m1863e(str, "type");
            C7261l.m1863e(str2, "ids");
            TagSubFragment tagSubFragment = new TagSubFragment();
            tagSubFragment.m6657P(str);
            tagSubFragment.m6658O(str2);
            return tagSubFragment;
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.TagSubFragment$b */
    /* loaded from: classes.dex */
    public static final class C5605b extends AbstractC5471c<ListEntity<Movies>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5605b(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            TagSubFragment.this = r1;
        }

        /* renamed from: l */
        public static final void m6653l(TagSubFragment tagSubFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
            C7261l.m1863e(tagSubFragment, "this$0");
            MoviesDetailActivity.C5789a c5789a = MoviesDetailActivity.f23811A;
            Context context = tagSubFragment.getContext();
            MovieAdapter m6661L = tagSubFragment.m6661L();
            C7261l.m1865c(m6661L);
            Movies item = m6661L.getItem(i);
            C7261l.m1865c(item);
            c5789a.m6184a(context, C7261l.m1857k(item.getId(), ""));
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: f */
        public void mo5405f(String str) {
            LoadService loadService;
            super.mo5405f(str);
            View view = TagSubFragment.this.getView();
            View view2 = null;
            ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).m5115w();
            View view3 = TagSubFragment.this.getView();
            if (view3 != null) {
                view2 = view3.findViewById(R$id.mRefresh);
            }
            ((SmartRefreshLayout) view2).m5120r();
            if (TagSubFragment.this.m6660M() == 1) {
                MovieAdapter m6661L = TagSubFragment.this.m6661L();
                C7261l.m1865c(m6661L);
                if (!m6661L.getData().isEmpty() || (loadService = TagSubFragment.this.f23386d) == null) {
                    return;
                }
                loadService.showCallback(C5354b.class);
            }
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: k */
        public void mo5349h(ListEntity<Movies> listEntity) {
            MovieAdapter m6661L;
            C7261l.m1863e(listEntity, "moviesListEntity");
            View view = TagSubFragment.this.getView();
            View view2 = null;
            ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).m5115w();
            View view3 = TagSubFragment.this.getView();
            ((SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.mRefresh))).m5120r();
            LoadService loadService = TagSubFragment.this.f23386d;
            C7261l.m1865c(loadService);
            loadService.showSuccess();
            if (listEntity.getList().size() > 0) {
                MovieAdapter m6661L2 = TagSubFragment.this.m6661L();
                C7261l.m1865c(m6661L2);
                m6661L2.setNewData(listEntity.getList());
                MovieAdapter m6661L3 = TagSubFragment.this.m6661L();
                C7261l.m1865c(m6661L3);
                final TagSubFragment tagSubFragment = TagSubFragment.this;
                m6661L3.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.j0
                    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view4, int i) {
                        TagSubFragment.C5605b.m6653l(tagSubFragment, baseQuickAdapter, view4, i);
                    }
                });
                return;
            }
            View view4 = TagSubFragment.this.getView();
            ((SmartRefreshLayout) (view4 == null ? null : view4.findViewById(R$id.mRefresh))).m5116v();
            MovieAdapter m6661L4 = TagSubFragment.this.m6661L();
            C7261l.m1865c(m6661L4);
            if (!m6661L4.getData().isEmpty() || (m6661L = TagSubFragment.this.m6661L()) == null) {
                return;
            }
            LayoutInflater from = LayoutInflater.from(TagSubFragment.this.getContext());
            View view5 = TagSubFragment.this.getView();
            if (view5 != null) {
                view2 = view5.findViewById(R$id.recyclerView);
            }
            m6661L.setEmptyView(from.inflate(R.layout.empty_activity_two, (ViewGroup) view2, false));
        }
    }

    /* renamed from: N */
    private final void m6659N() {
        C5482i.m7101b().m7138o0(this.f23388f, "", this.f23387e, "", this.f23389g, 16).m2454k(C1477v.m20620g(this)).mo2376d(new C5605b(getActivity()));
    }

    /* renamed from: L */
    public final MovieAdapter m6661L() {
        return this.f23390h;
    }

    /* renamed from: M */
    public final int m6660M() {
        return this.f23389g;
    }

    /* renamed from: O */
    public final void m6658O(String str) {
        C7261l.m1863e(str, "<set-?>");
        this.f23388f = str;
    }

    /* renamed from: P */
    public final void m6657P(String str) {
        C7261l.m1863e(str, "<set-?>");
        this.f23387e = str;
    }

    @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6203g
    /* renamed from: g */
    public void mo5089g(AbstractC6190f abstractC6190f) {
        C7261l.m1863e(abstractC6190f, "refreshLayout");
        this.f23389g = 1;
        m6659N();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7261l.m1863e(layoutInflater, "inflater");
        LoadService<Object> register = LoadSir.getDefault().register(layoutInflater.inflate(R.layout.layout_refresh_list, viewGroup, false), this);
        this.f23386d = register;
        if (register == null) {
            return null;
        }
        return register.getLoadLayout();
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        m6659N();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7261l.m1863e(view, "view");
        super.onViewCreated(view, bundle);
        this.f23390h = new MovieAdapter();
        View view2 = getView();
        View view3 = null;
        ((RecyclerView) (view2 == null ? null : view2.findViewById(R$id.recyclerView))).setLayoutManager(new GridLayoutManager(getContext(), 2));
        View view4 = getView();
        ((RecyclerView) (view4 == null ? null : view4.findViewById(R$id.recyclerView))).setAdapter(this.f23390h);
        View view5 = getView();
        ((SmartRefreshLayout) (view5 == null ? null : view5.findViewById(R$id.mRefresh))).m5141J(false);
        View view6 = getView();
        if (view6 != null) {
            view3 = view6.findViewById(R$id.mRefresh);
        }
        ((SmartRefreshLayout) view3).m5136O(this);
        m6659N();
    }

    @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6201e
    /* renamed from: p */
    public void mo5098p(AbstractC6190f abstractC6190f) {
        C7261l.m1863e(abstractC6190f, "refreshLayout");
        this.f23389g++;
        m6659N();
    }
}
