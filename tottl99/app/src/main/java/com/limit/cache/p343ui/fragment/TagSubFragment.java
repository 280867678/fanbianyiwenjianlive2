package com.limit.cache.p343ui.fragment;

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
import com.limit.cache.p336c.C5329b;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p343ui.fragment.TagSubFragment;
import com.limit.cache.p343ui.page.main.MoviesDetailActivity;
import com.p486fq.p000x2d5a7ca1.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p352a.AbstractC6163f;
import com.scwang.smart.refresh.layout.p355d.AbstractC6176g;
import com.scwang.smart.refresh.layout.p355d.AbstractC6177h;
import com.umeng.commonsdk.statistics.SdkVersion;
import p063c.p089d.p090a.p093l.C1459v;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.fragment.TagSubFragment */
/* loaded from: classes.dex */
public final class TagSubFragment extends BaseFragment implements AbstractC6176g, AbstractC6177h, Callback.OnReloadListener {

    /* renamed from: c */
    public static final C5578a f21233c = new C5578a(null);

    /* renamed from: d */
    private LoadService<Object> f21234d;

    /* renamed from: e */
    private String f21235e = SdkVersion.MINI_VERSION;

    /* renamed from: f */
    private String f21236f = "";

    /* renamed from: g */
    private int f21237g = 1;

    /* renamed from: h */
    private MovieAdapter f21238h;

    /* renamed from: com.limit.cache.ui.fragment.TagSubFragment$a */
    /* loaded from: classes.dex */
    public static final class C5578a {
        private C5578a() {
        }

        public /* synthetic */ C5578a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final TagSubFragment mo21273a(String str, String str2) {
            C7234l.m30617e(str, "type");
            C7234l.m30617e(str2, "ids");
            TagSubFragment tagSubFragment = new TagSubFragment();
            tagSubFragment.mo21272P(str);
            tagSubFragment.mo21271O(str2);
            return tagSubFragment;
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.TagSubFragment$b */
    /* loaded from: classes.dex */
    public static final class C5579b extends AbstractC5445c<ListEntity<Movies>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5579b(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            TagSubFragment.this = r1;
        }

        /* renamed from: l */
        public static final void m24903l(TagSubFragment tagSubFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
            C7234l.m30617e(tagSubFragment, "this$0");
            MoviesDetailActivity.C5763a c5763a = MoviesDetailActivity.f21659A;
            Context context = tagSubFragment.getContext();
            MovieAdapter mo21269L = tagSubFragment.mo21269L();
            C7234l.m30615c(mo21269L);
            Movies item = mo21269L.getItem(i);
            C7234l.m30615c(item);
            c5763a.mo21475a(context, C7234l.m30623k(item.getId(), ""));
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: f */
        public void mo19353f(String str) {
            LoadService loadService;
            super.mo19353f(str);
            View view = TagSubFragment.this.getView();
            View view2 = null;
            ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).mo22393w();
            View view3 = TagSubFragment.this.getView();
            if (view3 != null) {
                view2 = view3.findViewById(R$id.mRefresh);
            }
            ((SmartRefreshLayout) view2).mo22382r();
            if (TagSubFragment.this.mo21270M() == 1) {
                MovieAdapter mo21269L = TagSubFragment.this.mo21269L();
                C7234l.m30615c(mo21269L);
                if (!mo21269L.getData().isEmpty() || (loadService = TagSubFragment.this.f21234d) == null) {
                    return;
                }
                loadService.showCallback(C5329b.class);
            }
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: k */
        public void mo19264h(ListEntity<Movies> listEntity) {
            MovieAdapter mo21269L;
            C7234l.m30617e(listEntity, "moviesListEntity");
            View view = TagSubFragment.this.getView();
            View view2 = null;
            ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).mo22393w();
            View view3 = TagSubFragment.this.getView();
            ((SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.mRefresh))).mo22382r();
            LoadService loadService = TagSubFragment.this.f21234d;
            C7234l.m30615c(loadService);
            loadService.showSuccess();
            if (listEntity.getList().size() > 0) {
                MovieAdapter mo21269L2 = TagSubFragment.this.mo21269L();
                C7234l.m30615c(mo21269L2);
                mo21269L2.setNewData(listEntity.getList());
                MovieAdapter mo21269L3 = TagSubFragment.this.mo21269L();
                C7234l.m30615c(mo21269L3);
                final TagSubFragment tagSubFragment = TagSubFragment.this;
                mo21269L3.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.j0
                    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                    public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view4, int i) {
                        TagSubFragment.C5579b.m24903l(tagSubFragment, baseQuickAdapter, view4, i);
                    }
                });
                return;
            }
            View view4 = TagSubFragment.this.getView();
            ((SmartRefreshLayout) (view4 == null ? null : view4.findViewById(R$id.mRefresh))).mo22392v();
            MovieAdapter mo21269L4 = TagSubFragment.this.mo21269L();
            C7234l.m30615c(mo21269L4);
            if (!mo21269L4.getData().isEmpty() || (mo21269L = TagSubFragment.this.mo21269L()) == null) {
                return;
            }
            LayoutInflater from = LayoutInflater.from(TagSubFragment.this.getContext());
            View view5 = TagSubFragment.this.getView();
            if (view5 != null) {
                view2 = view5.findViewById(R$id.recyclerView);
            }
            mo21269L.setEmptyView(from.inflate(R.layout.empty_activity_two, (ViewGroup) view2, false));
        }
    }

    /* renamed from: N */
    private final void m24894N() {
        C5456i.m24297b().mo21053o0(this.f21236f, "", this.f21235e, "", this.f21237g, 16).mo24599k(C1459v.m7425g(this)).mo24598d(new C5579b(getActivity()));
    }

    /* renamed from: L */
    public final MovieAdapter mo21269L() {
        return this.f21238h;
    }

    /* renamed from: M */
    public final int mo21270M() {
        return this.f21237g;
    }

    /* renamed from: O */
    public final void mo21271O(String str) {
        C7234l.m30617e(str, "<set-?>");
        this.f21236f = str;
    }

    /* renamed from: P */
    public final void mo21272P(String str) {
        C7234l.m30617e(str, "<set-?>");
        this.f21235e = str;
    }

    @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6176g
    /* renamed from: g */
    public void mo20900g(AbstractC6163f abstractC6163f) {
        C7234l.m30617e(abstractC6163f, "refreshLayout");
        this.f21237g = 1;
        m24894N();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7234l.m30617e(layoutInflater, "inflater");
        LoadService<Object> register = LoadSir.getDefault().register(layoutInflater.inflate(R.layout.layout_refresh_list, viewGroup, false), this);
        this.f21234d = register;
        if (register == null) {
            return null;
        }
        return register.getLoadLayout();
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        m24894N();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7234l.m30617e(view, "view");
        super.onViewCreated(view, bundle);
        this.f21238h = new MovieAdapter();
        View view2 = getView();
        View view3 = null;
        ((RecyclerView) (view2 == null ? null : view2.findViewById(R$id.recyclerView))).setLayoutManager(new GridLayoutManager(getContext(), 2));
        View view4 = getView();
        ((RecyclerView) (view4 == null ? null : view4.findViewById(R$id.recyclerView))).setAdapter(this.f21238h);
        View view5 = getView();
        ((SmartRefreshLayout) (view5 == null ? null : view5.findViewById(R$id.mRefresh))).mo22351J(false);
        View view6 = getView();
        if (view6 != null) {
            view3 = view6.findViewById(R$id.mRefresh);
        }
        ((SmartRefreshLayout) view3).mo22356O(this);
        m24894N();
    }

    @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6174e
    /* renamed from: p */
    public void mo20881p(AbstractC6163f abstractC6163f) {
        C7234l.m30617e(abstractC6163f, "refreshLayout");
        this.f21237g++;
        m24894N();
    }
}
