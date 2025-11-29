package com.limit.cache.p348ui.fragment;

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
import com.limit.cache.p340c.C5447b;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p348ui.fragment.TagSubFragment;
import com.limit.cache.p348ui.page.main.MoviesDetailActivity;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6545g;
import com.scwang.smart.refresh.layout.p359d.AbstractC6546h;
import com.umeng.commonsdk.statistics.SdkVersion;
import p063c.p089d.p090a.p093l.C1493w;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.fragment.TagSubFragment */
/* loaded from: classes.dex */
public final class TagSubFragment extends BaseFragment implements AbstractC6545g, AbstractC6546h, Callback.OnReloadListener {

    /* renamed from: c */
    public static final C5766a f23796c = new C5766a(null);

    /* renamed from: d */
    private LoadService<Object> f23797d;

    /* renamed from: e */
    private String f23798e = SdkVersion.MINI_VERSION;

    /* renamed from: f */
    private String f23799f = "";

    /* renamed from: g */
    private int f23800g = 1;

    /* renamed from: h */
    private MovieAdapter f23801h;

    /* renamed from: com.limit.cache.ui.fragment.TagSubFragment$a */
    /* loaded from: classes.dex */
    public static final class C5766a {
        private C5766a() {
        }

        public /* synthetic */ C5766a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final TagSubFragment m7210a(String str, String str2) {
            C7603l.m1980e(str, "type");
            C7603l.m1980e(str2, "ids");
            TagSubFragment tagSubFragment = new TagSubFragment();
            tagSubFragment.m7211U(str);
            tagSubFragment.m7212T(str2);
            return tagSubFragment;
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.TagSubFragment$b */
    /* loaded from: classes.dex */
    public static final class C5767b extends AbstractC5583c<ListEntity<Movies>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5767b(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            TagSubFragment.this = r1;
        }

        /* renamed from: m */
        public static final void m7207m(TagSubFragment tagSubFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
            C7603l.m1980e(tagSubFragment, "this$0");
            MoviesDetailActivity.C6067a c6067a = MoviesDetailActivity.f24428A;
            Context context = tagSubFragment.getContext();
            MovieAdapter m7215P = tagSubFragment.m7215P();
            C7603l.m1982c(m7215P);
            Movies item = m7215P.getItem(i);
            C7603l.m1982c(item);
            c6067a.m6491a(context, C7603l.m1974k(item.getId(), ""));
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            LoadService loadService;
            super.mo5536f(str);
            View view = TagSubFragment.this.getView();
            View view2 = null;
            ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).m5242w();
            View view3 = TagSubFragment.this.getView();
            if (view3 != null) {
                view2 = view3.findViewById(R$id.mRefresh);
            }
            ((SmartRefreshLayout) view2).m5247r();
            if (TagSubFragment.this.m7214Q() == 1) {
                MovieAdapter m7215P = TagSubFragment.this.m7215P();
                C7603l.m1982c(m7215P);
                if (!m7215P.getData().isEmpty() || (loadService = TagSubFragment.this.f23797d) == null) {
                    return;
                }
                loadService.showCallback(C5447b.class);
            }
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: l */
        public void mo5480i(ListEntity<Movies> listEntity) {
            MovieAdapter m7215P;
            C7603l.m1980e(listEntity, "moviesListEntity");
            View view = TagSubFragment.this.getView();
            View view2 = null;
            ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).m5242w();
            View view3 = TagSubFragment.this.getView();
            ((SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.mRefresh))).m5247r();
            LoadService loadService = TagSubFragment.this.f23797d;
            C7603l.m1982c(loadService);
            loadService.showSuccess();
            if (listEntity.getList().size() > 0) {
                MovieAdapter m7215P2 = TagSubFragment.this.m7215P();
                C7603l.m1982c(m7215P2);
                m7215P2.setNewData(listEntity.getList());
                MovieAdapter m7215P3 = TagSubFragment.this.m7215P();
                C7603l.m1982c(m7215P3);
                final TagSubFragment tagSubFragment = TagSubFragment.this;
                m7215P3.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.d1
                    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view4, int i) {
                        TagSubFragment.C5767b.m7207m(tagSubFragment, baseQuickAdapter, view4, i);
                    }
                });
                return;
            }
            View view4 = TagSubFragment.this.getView();
            ((SmartRefreshLayout) (view4 == null ? null : view4.findViewById(R$id.mRefresh))).m5243v();
            MovieAdapter m7215P4 = TagSubFragment.this.m7215P();
            C7603l.m1982c(m7215P4);
            if (!m7215P4.getData().isEmpty() || (m7215P = TagSubFragment.this.m7215P()) == null) {
                return;
            }
            LayoutInflater from = LayoutInflater.from(TagSubFragment.this.getContext());
            View view5 = TagSubFragment.this.getView();
            if (view5 != null) {
                view2 = view5.findViewById(R$id.recyclerView);
            }
            m7215P.setEmptyView(from.inflate(R.layout.empty_activity_two, (ViewGroup) view2, false));
        }
    }

    /* renamed from: S */
    private final void m7213S() {
        C5594i.m7839b().m7963F0(this.f23799f, "", this.f23798e, "", this.f23800g, 16).m2583k(C1493w.m21633g(this)).mo2505d(new C5767b(getActivity()));
    }

    /* renamed from: P */
    public final MovieAdapter m7215P() {
        return this.f23801h;
    }

    /* renamed from: Q */
    public final int m7214Q() {
        return this.f23800g;
    }

    /* renamed from: T */
    public final void m7212T(String str) {
        C7603l.m1980e(str, "<set-?>");
        this.f23799f = str;
    }

    /* renamed from: U */
    public final void m7211U(String str) {
        C7603l.m1980e(str, "<set-?>");
        this.f23798e = str;
    }

    @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6543e
    /* renamed from: l */
    public void mo5225l(AbstractC6532f abstractC6532f) {
        C7603l.m1980e(abstractC6532f, "refreshLayout");
        this.f23800g++;
        m7213S();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7603l.m1980e(layoutInflater, "inflater");
        LoadService<Object> register = LoadSir.getDefault().register(layoutInflater.inflate(R.layout.layout_refresh_list, viewGroup, false), this);
        this.f23797d = register;
        if (register == null) {
            return null;
        }
        return register.getLoadLayout();
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        m7213S();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7603l.m1980e(view, "view");
        super.onViewCreated(view, bundle);
        this.f23801h = new MovieAdapter();
        View view2 = getView();
        View view3 = null;
        ((RecyclerView) (view2 == null ? null : view2.findViewById(R$id.recyclerView))).setLayoutManager(new GridLayoutManager(getContext(), 2));
        View view4 = getView();
        ((RecyclerView) (view4 == null ? null : view4.findViewById(R$id.recyclerView))).setAdapter(this.f23801h);
        View view5 = getView();
        ((SmartRefreshLayout) (view5 == null ? null : view5.findViewById(R$id.mRefresh))).m5268J(false);
        View view6 = getView();
        if (view6 != null) {
            view3 = view6.findViewById(R$id.mRefresh);
        }
        ((SmartRefreshLayout) view3).m5263O(this);
        m7213S();
    }

    @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6545g
    /* renamed from: p */
    public void mo5216p(AbstractC6532f abstractC6532f) {
        C7603l.m1980e(abstractC6532f, "refreshLayout");
        this.f23800g = 1;
        m7213S();
    }
}
