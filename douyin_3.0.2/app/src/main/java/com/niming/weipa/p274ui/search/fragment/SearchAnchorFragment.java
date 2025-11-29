package com.niming.weipa.p274ui.search.fragment;

import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1496j;
import com.alipay.sdk.widget.C1509d;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lili.dwalulu.R;
import com.lzy.okgo.cache.CacheEntity;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.JSONUtil;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.base.AbstractC4808a;
import com.niming.weipa.model.RelationListBean;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.p274ui.search.adapter.SearchAnchorAdapter;
import com.niming.weipa.p274ui.search.view.FinallySearchEmptyViewV2;
import com.niming.weipa.utils.FireBaseUtil;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.scwang.smartrefresh.layout.p288a.RefreshLayout;
import com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.p289b.OnRefreshListener;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: SearchAnchorFragment.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 92\u00020\u0001:\u00029:B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010&\u001a\u00020'H\u0002J\b\u0010(\u001a\u00020)H\u0016J\u0006\u0010*\u001a\u00020'J\b\u0010+\u001a\u00020'H\u0002J\u0010\u0010,\u001a\u00020'2\u0006\u0010-\u001a\u00020.H\u0016J\u0012\u0010/\u001a\u00020'2\b\u00100\u001a\u0004\u0018\u00010.H\u0016J\b\u00101\u001a\u00020'H\u0014J\u0006\u00102\u001a\u00020'J\u0010\u00103\u001a\u00020'2\u0006\u00104\u001a\u00020\u000fH\u0002J\u000e\u00105\u001a\u00020'2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u00106\u001a\u00020'2\u0006\u00104\u001a\u00020\u000fH\u0002J\u000e\u00107\u001a\u00020'2\u0006\u00108\u001a\u00020\u0015R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\u0004\u0018\u00010!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006;"}, m3936d2 = {"Lcom/niming/weipa/ui/search/fragment/SearchAnchorFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "adapter", "Lcom/niming/weipa/ui/search/adapter/SearchAnchorAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/search/adapter/SearchAnchorAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/search/adapter/SearchAnchorAdapter;)V", "isShowHeader", "", "()Z", "setShowHeader", "(Z)V", CacheEntity.KEY, "", "getKey", "()Ljava/lang/String;", "setKey", "(Ljava/lang/String;)V", "onSearchResultListenner", "Lcom/niming/weipa/ui/search/fragment/SearchAnchorFragment$OnSearchResultListener;", "getOnSearchResultListenner", "()Lcom/niming/weipa/ui/search/fragment/SearchAnchorFragment$OnSearchResultListener;", "setOnSearchResultListenner", "(Lcom/niming/weipa/ui/search/fragment/SearchAnchorFragment$OnSearchResultListener;)V", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "setRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "refreshLayout", "Lcom/niming/framework/widget/XRefreshLayout;", "getRefreshLayout", "()Lcom/niming/framework/widget/XRefreshLayout;", "setRefreshLayout", "(Lcom/niming/framework/widget/XRefreshLayout;)V", "getSearchRecommendAnchor", "", "getViewRes", "", "hiddenNodataHeader", "initRecyclerView", "initView", "view", "Landroid/view/View;", "onClick", "v", "onFirstToVisible", "recycledViewPool", "searchMoreTopic", "title", "searchTheKey", "searchTopic", "setOnSearchResultListener", "searchResultListener", "Companion", "OnSearchResultListener", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.search.fragment.d  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class SearchAnchorFragment extends AbstractC4808a {

    /* renamed from: j */
    public static final C5320a f28561j = new C5320a(null);
    @Nullable

    /* renamed from: k */
    private RecyclerView f28562k;
    @Nullable

    /* renamed from: l */
    private XRefreshLayout f28563l;
    @Nullable

    /* renamed from: n */
    private SearchAnchorAdapter f28565n;
    @Nullable

    /* renamed from: p */
    private AbstractC5321b f28567p;

    /* renamed from: q */
    private HashMap f28568q;
    @NotNull

    /* renamed from: m */
    private String f28564m = "";

    /* renamed from: o */
    private boolean f28566o = true;

    /* compiled from: SearchAnchorFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m3936d2 = {"Lcom/niming/weipa/ui/search/fragment/SearchAnchorFragment$OnSearchResultListener;", "", "onSearchResult", "", "resultIsEmpty", "", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.d$b */
    /* loaded from: classes2.dex */
    public interface AbstractC5321b {
        /* renamed from: a */
        void mo6976a(boolean z);
    }

    /* renamed from: A */
    public void m7004A() {
        HashMap hashMap = this.f28568q;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: a */
    public View m7001a(int i) {
        if (this.f28568q == null) {
            this.f28568q = new HashMap();
        }
        View view = (View) this.f28568q.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f28568q.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6860i() {
        return R.layout.fragment_only_recycleview;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.base.AbstractC4808a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m7004A();
    }

    /* renamed from: a */
    public final void m7000a(@Nullable RecyclerView recyclerView) {
        this.f28562k = recyclerView;
    }

    @Nullable
    /* renamed from: s */
    public final RecyclerView m6985s() {
        return this.f28562k;
    }

    /* renamed from: a */
    public final void m6999a(@Nullable XRefreshLayout xRefreshLayout) {
        this.f28563l = xRefreshLayout;
    }

    @Nullable
    /* renamed from: t */
    public final XRefreshLayout m6984t() {
        return this.f28563l;
    }

    /* renamed from: b */
    public final void m6990b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f28564m = str;
    }

    @NotNull
    /* renamed from: u */
    public final String m6983u() {
        return this.f28564m;
    }

    /* renamed from: a */
    public final void m6998a(@Nullable SearchAnchorAdapter eVar) {
        this.f28565n = eVar;
    }

    @Nullable
    /* renamed from: v */
    public final SearchAnchorAdapter m6982v() {
        return this.f28565n;
    }

    /* renamed from: c */
    public final void m6988c(boolean z) {
        this.f28566o = z;
    }

    /* renamed from: w */
    public final boolean m6981w() {
        return this.f28566o;
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6868a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.mo6868a(view);
        this.f28562k = (RecyclerView) view.findViewById(R.id.recycler_view);
        this.f28563l = (XRefreshLayout) view.findViewById(R.id.refresh_layout);
        setStatusLoading(this.f28563l);
        m7003B();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseFragment
    /* renamed from: f */
    public void mo6861f() {
        super.mo6861f();
    }

    /* renamed from: B */
    private final void m7003B() {
        SpaceViewItemLine cVar = new SpaceViewItemLine(ConvertUtils.m26054a(6.0f));
        cVar.m6141a(true);
        cVar.m6140b(true);
        RecyclerView recyclerView = this.f28562k;
        if (recyclerView != null) {
            recyclerView.m32970a(cVar);
        }
        this.f28565n = new SearchAnchorAdapter(getContext());
        RecyclerView recyclerView2 = this.f28562k;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.f28565n);
        }
        RecyclerView recyclerView3 = this.f28562k;
        if (recyclerView3 != null) {
            recyclerView3.setLayoutManager(new GridLayoutManager(this.f26512c, 4));
        }
        XRefreshLayout xRefreshLayout = this.f28563l;
        if (xRefreshLayout != null) {
            xRefreshLayout.mo5928b(new C5323d());
        }
        XRefreshLayout xRefreshLayout2 = this.f28563l;
        if (xRefreshLayout2 != null) {
            xRefreshLayout2.mo5930b(new C5324e());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SearchAnchorFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3936d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1509d.f10053g}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.d$d */
    /* loaded from: classes2.dex */
    public static final class C5323d implements OnRefreshListener {
        C5323d() {
        }

        @Override // com.scwang.smartrefresh.layout.p289b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5888a_(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            SearchAnchorFragment.this.f26886h = 1;
            if (TextUtils.isEmpty(SearchAnchorFragment.this.m6983u())) {
                SearchAnchorFragment.this.m7002C();
                return;
            }
            SearchAnchorFragment dVar = SearchAnchorFragment.this;
            dVar.m6987d(dVar.m6983u());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SearchAnchorFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3936d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.d$e */
    /* loaded from: classes2.dex */
    public static final class C5324e implements OnLoadMoreListener {
        C5324e() {
        }

        @Override // com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener
        /* renamed from: a */
        public final void mo5889a(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            if (TextUtils.isEmpty(SearchAnchorFragment.this.m6983u())) {
                XRefreshLayout t = SearchAnchorFragment.this.m6984t();
                if (t != null) {
                    t.mo5907p();
                    return;
                }
                return;
            }
            SearchAnchorFragment.this.f26886h++;
            SearchAnchorFragment dVar = SearchAnchorFragment.this;
            dVar.m6986e(dVar.m6983u());
        }
    }

    /* renamed from: x */
    public final void m6980x() {
        RecyclerView.C0820l recycledViewPool;
        RecyclerView recyclerView = this.f28562k;
        if (recyclerView != null && (recycledViewPool = recyclerView.getRecycledViewPool()) != null) {
            recycledViewPool.m32715a();
        }
    }

    /* renamed from: c */
    public final void m6989c(@NotNull String key) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        this.f28564m = key;
        if (TextUtils.isEmpty(key)) {
            this.f28566o = false;
            m7002C();
            return;
        }
        this.f28566o = true;
        FireBaseUtil.m6407a().m6404a("搜索-点击搜索标签");
        m6987d(key);
    }

    /* renamed from: y */
    public final void m6979y() {
        SearchAnchorAdapter eVar = this.f28565n;
        if (eVar != null && eVar != null) {
            eVar.removeHeaderView();
        }
    }

    /* compiled from: SearchAnchorFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3936d2 = {"Lcom/niming/weipa/ui/search/fragment/SearchAnchorFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/search/fragment/SearchAnchorFragment;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.d$a */
    /* loaded from: classes2.dex */
    public static final class C5320a {
        private C5320a() {
        }

        public /* synthetic */ C5320a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final SearchAnchorFragment m6977a() {
            return new SearchAnchorFragment();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public final void m6987d(String str) {
        XRefreshLayout xRefreshLayout = this.f28563l;
        if (xRefreshLayout != null) {
            if (xRefreshLayout != null) {
                xRefreshLayout.mo5944N(true);
            }
            setStatusLoading(this.f28563l);
            HttpHelper2.m8877a().m8809m(str, new C5326g());
        }
    }

    /* compiled from: SearchAnchorFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/search/fragment/SearchAnchorFragment$searchTopic$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.d$g */
    /* loaded from: classes2.dex */
    public static final class C5326g extends AbsHttpCallback {
        C5326g() {
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m9778b(result.getData(), RelationListBean.class);
                SearchAnchorAdapter v = SearchAnchorFragment.this.m6982v();
                if (v != null) {
                    v.clear();
                }
                AbstractC5321b z = SearchAnchorFragment.this.m6978z();
                if (z != null) {
                    z.mo6976a(true);
                }
                if (ObjectUtils.m27070b((Collection) b)) {
                    SearchAnchorAdapter v2 = SearchAnchorFragment.this.m6982v();
                    if (v2 != null) {
                        v2.removeHeaderView();
                    }
                    SearchAnchorAdapter v3 = SearchAnchorFragment.this.m6982v();
                    if (v3 != null) {
                        v3.replaceAll(b);
                    }
                } else {
                    SearchAnchorFragment.this.m7002C();
                }
            } else {
                SearchAnchorAdapter v4 = SearchAnchorFragment.this.m6982v();
                if (v4 != null) {
                    v4.replaceAll(null);
                }
                ToastUtils.m26594a(result.getMessage(), new Object[0]);
            }
            XRefreshLayout t = SearchAnchorFragment.this.m6984t();
            if (t != null) {
                t.mo5905q();
            }
            XRefreshLayout t2 = SearchAnchorFragment.this.m6984t();
            if (t2 != null) {
                t2.mo5907p();
            }
            SearchAnchorFragment.this.setStatusComplete();
        }
    }

    /* compiled from: SearchAnchorFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/search/fragment/SearchAnchorFragment$searchMoreTopic$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.d$f */
    /* loaded from: classes2.dex */
    public static final class C5325f extends AbsHttpCallback {
        C5325f() {
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m9778b(result.getData(), RelationListBean.class);
                SearchAnchorAdapter v = SearchAnchorFragment.this.m6982v();
                if (v != null) {
                    v.clear();
                }
                SearchAnchorAdapter v2 = SearchAnchorFragment.this.m6982v();
                if (v2 != null) {
                    v2.addAll(b);
                }
                if (ObjectUtils.m27083a((Collection) b)) {
                    SearchAnchorFragment dVar = SearchAnchorFragment.this;
                    dVar.f26886h--;
                }
            } else {
                SearchAnchorFragment dVar2 = SearchAnchorFragment.this;
                dVar2.f26886h--;
                SearchAnchorAdapter v3 = SearchAnchorFragment.this.m6982v();
                if (v3 != null) {
                    v3.replaceAll(null);
                }
                ToastUtils.m26588b(result.getMessage(), new Object[0]);
            }
            XRefreshLayout t = SearchAnchorFragment.this.m6984t();
            if (t != null) {
                t.mo5905q();
            }
            XRefreshLayout t2 = SearchAnchorFragment.this.m6984t();
            if (t2 != null) {
                t2.mo5907p();
            }
            SearchAnchorFragment.this.setStatusComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public final void m6986e(String str) {
        HttpHelper2.m8877a().m8809m(str, new C5325f());
    }

    /* compiled from: SearchAnchorFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/search/fragment/SearchAnchorFragment$getSearchRecommendAnchor$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.d$c */
    /* loaded from: classes2.dex */
    public static final class C5322c extends AbsHttpCallback {
        C5322c() {
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m9778b(result.getData(), RelationListBean.class);
                if (ObjectUtils.m27070b((Collection) b)) {
                    if (SearchAnchorFragment.this.m6982v() != null) {
                        SearchAnchorAdapter v = SearchAnchorFragment.this.m6982v();
                        if (v != null) {
                            v.removeHeaderView();
                        }
                        if (SearchAnchorFragment.this.m6981w() && SearchAnchorFragment.this.getContext() != null) {
                            FinallySearchEmptyViewV2 finallySearchEmptyViewV2 = new FinallySearchEmptyViewV2(SearchAnchorFragment.this.getContext());
                            SearchAnchorAdapter v2 = SearchAnchorFragment.this.m6982v();
                            if (v2 != null) {
                                v2.addHeaderView(finallySearchEmptyViewV2);
                            }
                        }
                        SearchAnchorAdapter v3 = SearchAnchorFragment.this.m6982v();
                        if (v3 != null) {
                            v3.replaceAll(b);
                        }
                    } else {
                        return;
                    }
                }
            } else {
                ToastUtils.m26588b(result.getMessage(), new Object[0]);
            }
            SearchAnchorFragment.this.setStatusComplete();
            XRefreshLayout t = SearchAnchorFragment.this.m6984t();
            if (t != null) {
                t.mo5907p();
            }
            XRefreshLayout t2 = SearchAnchorFragment.this.m6984t();
            if (t2 != null) {
                t2.mo5905q();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C */
    public final void m7002C() {
        XRefreshLayout xRefreshLayout = this.f28563l;
        if (xRefreshLayout != null) {
            xRefreshLayout.mo5944N(false);
        }
        HttpHelper2.m8877a().m8793u(new C5322c());
    }

    /* renamed from: a */
    public final void m6997a(@Nullable AbstractC5321b bVar) {
        this.f28567p = bVar;
    }

    @Nullable
    /* renamed from: z */
    public final AbstractC5321b m6978z() {
        return this.f28567p;
    }

    /* renamed from: b */
    public final void m6993b(@NotNull AbstractC5321b searchResultListener) {
        Intrinsics.checkParameterIsNotNull(searchResultListener, "searchResultListener");
        this.f28567p = searchResultListener;
    }
}
