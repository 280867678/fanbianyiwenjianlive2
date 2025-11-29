package com.niming.weipa.p298ui.search.fragment;

import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1708j;
import com.alipay.sdk.widget.C1721d;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lzy.okgo.cache.CacheEntity;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.model.RelationListBean;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.search.adapter.SearchAnchorAdapter;
import com.niming.weipa.p298ui.search.view.FinallySearchEmptyViewV2;
import com.niming.weipa.utils.FireBaseUtil;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p318b.AbstractC6691b;
import com.scwang.smartrefresh.layout.p318b.OnRefreshListener;
import com.wechat.gogogo_0423.R;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: SearchAnchorFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 92\u00020\u0001:\u00029:B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010&\u001a\u00020'H\u0002J\b\u0010(\u001a\u00020)H\u0016J\u0006\u0010*\u001a\u00020'J\b\u0010+\u001a\u00020'H\u0002J\u0010\u0010,\u001a\u00020'2\u0006\u0010-\u001a\u00020.H\u0016J\u0012\u0010/\u001a\u00020'2\b\u00100\u001a\u0004\u0018\u00010.H\u0016J\b\u00101\u001a\u00020'H\u0014J\u0006\u00102\u001a\u00020'J\u0010\u00103\u001a\u00020'2\u0006\u00104\u001a\u00020\u000fH\u0002J\u000e\u00105\u001a\u00020'2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u00106\u001a\u00020'2\u0006\u00104\u001a\u00020\u000fH\u0002J\u000e\u00107\u001a\u00020'2\u0006\u00108\u001a\u00020\u0015R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\u0004\u0018\u00010!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006;"}, m3940d2 = {"Lcom/niming/weipa/ui/search/fragment/SearchAnchorFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "adapter", "Lcom/niming/weipa/ui/search/adapter/SearchAnchorAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/search/adapter/SearchAnchorAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/search/adapter/SearchAnchorAdapter;)V", "isShowHeader", "", "()Z", "setShowHeader", "(Z)V", CacheEntity.KEY, "", "getKey", "()Ljava/lang/String;", "setKey", "(Ljava/lang/String;)V", "onSearchResultListenner", "Lcom/niming/weipa/ui/search/fragment/SearchAnchorFragment$OnSearchResultListener;", "getOnSearchResultListenner", "()Lcom/niming/weipa/ui/search/fragment/SearchAnchorFragment$OnSearchResultListener;", "setOnSearchResultListenner", "(Lcom/niming/weipa/ui/search/fragment/SearchAnchorFragment$OnSearchResultListener;)V", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "setRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "refreshLayout", "Lcom/niming/framework/widget/XRefreshLayout;", "getRefreshLayout", "()Lcom/niming/framework/widget/XRefreshLayout;", "setRefreshLayout", "(Lcom/niming/framework/widget/XRefreshLayout;)V", "getSearchRecommendAnchor", "", "getViewRes", "", "hiddenNodataHeader", "initRecyclerView", "initView", "view", "Landroid/view/View;", "onClick", "v", "onFirstToVisible", "recycledViewPool", "searchMoreTopic", "title", "searchTheKey", "searchTopic", "setOnSearchResultListener", "searchResultListener", "Companion", "OnSearchResultListener", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.search.fragment.g  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class SearchAnchorFragment extends AbstractC5212a {

    /* renamed from: j */
    public static final C6326a f31998j = new C6326a(null);
    @Nullable

    /* renamed from: k */
    private RecyclerView f31999k;
    @Nullable

    /* renamed from: l */
    private XRefreshLayout f32000l;
    @Nullable

    /* renamed from: n */
    private SearchAnchorAdapter f32002n;
    @Nullable

    /* renamed from: p */
    private AbstractC6327b f32004p;

    /* renamed from: q */
    private HashMap f32005q;
    @NotNull

    /* renamed from: m */
    private String f32001m = "";

    /* renamed from: o */
    private boolean f32003o = true;

    /* compiled from: SearchAnchorFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m3940d2 = {"Lcom/niming/weipa/ui/search/fragment/SearchAnchorFragment$OnSearchResultListener;", "", "onSearchResult", "", "resultIsEmpty", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.g$b */
    /* loaded from: classes2.dex */
    public interface AbstractC6327b {
        /* renamed from: a */
        void mo7265a(boolean z);
    }

    /* renamed from: a */
    public View m7291a(int i) {
        if (this.f32005q == null) {
            this.f32005q = new HashMap();
        }
        View view = (View) this.f32005q.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f32005q.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.fragment_only_recycleview;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m7267z();
    }

    /* renamed from: z */
    public void m7267z() {
        HashMap hashMap = this.f32005q;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: a */
    public final void m7290a(@Nullable RecyclerView recyclerView) {
        this.f31999k = recyclerView;
    }

    @Nullable
    /* renamed from: r */
    public final RecyclerView m7275r() {
        return this.f31999k;
    }

    /* renamed from: a */
    public final void m7289a(@Nullable XRefreshLayout xRefreshLayout) {
        this.f32000l = xRefreshLayout;
    }

    @Nullable
    /* renamed from: s */
    public final XRefreshLayout m7274s() {
        return this.f32000l;
    }

    /* renamed from: b */
    public final void m7280b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f32001m = str;
    }

    @NotNull
    /* renamed from: t */
    public final String m7273t() {
        return this.f32001m;
    }

    /* renamed from: a */
    public final void m7288a(@Nullable SearchAnchorAdapter gVar) {
        this.f32002n = gVar;
    }

    @Nullable
    /* renamed from: u */
    public final SearchAnchorAdapter m7272u() {
        return this.f32002n;
    }

    /* renamed from: c */
    public final void m7278c(boolean z) {
        this.f32003o = z;
    }

    /* renamed from: v */
    public final boolean m7271v() {
        return this.f32003o;
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.mo6934a(view);
        this.f31999k = (RecyclerView) view.findViewById(R.id.recycler_view);
        this.f32000l = (XRefreshLayout) view.findViewById(R.id.refresh_layout);
        m7293A();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseFragment
    /* renamed from: f */
    public void mo7246f() {
        super.mo7246f();
    }

    /* renamed from: A */
    private final void m7293A() {
        SpaceViewItemLine fVar = new SpaceViewItemLine(ConvertUtils.m29091a(6.0f));
        fVar.m6066a(true);
        fVar.m6065b(true);
        RecyclerView recyclerView = this.f31999k;
        if (recyclerView != null) {
            recyclerView.addItemDecoration(fVar);
        }
        this.f32002n = new SearchAnchorAdapter(getContext());
        RecyclerView recyclerView2 = this.f31999k;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.f32002n);
        }
        RecyclerView recyclerView3 = this.f31999k;
        if (recyclerView3 != null) {
            recyclerView3.setLayoutManager(new GridLayoutManager(this.f28719c, 4));
        }
        XRefreshLayout xRefreshLayout = this.f32000l;
        if (xRefreshLayout != null) {
            xRefreshLayout.mo5849b(new C6329d());
        }
        XRefreshLayout xRefreshLayout2 = this.f32000l;
        if (xRefreshLayout2 != null) {
            xRefreshLayout2.mo5851b(new C6330e());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SearchAnchorFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1721d.f11583g}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.g$d */
    /* loaded from: classes2.dex */
    public static final class C6329d implements OnRefreshListener {
        C6329d() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5809a_(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            SearchAnchorFragment.this.f29122h = 1;
            if (TextUtils.isEmpty(SearchAnchorFragment.this.m7273t())) {
                SearchAnchorFragment.this.m7292B();
                return;
            }
            SearchAnchorFragment gVar = SearchAnchorFragment.this;
            gVar.m7277d(gVar.m7273t());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SearchAnchorFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.g$e */
    /* loaded from: classes2.dex */
    public static final class C6330e implements AbstractC6691b {
        C6330e() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
        /* renamed from: a */
        public final void mo5810a(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            if (TextUtils.isEmpty(SearchAnchorFragment.this.m7273t())) {
                XRefreshLayout s = SearchAnchorFragment.this.m7274s();
                if (s != null) {
                    s.mo5828p();
                    return;
                }
                return;
            }
            SearchAnchorFragment.this.f29122h++;
            SearchAnchorFragment gVar = SearchAnchorFragment.this;
            gVar.m7276e(gVar.m7273t());
        }
    }

    /* renamed from: w */
    public final void m7270w() {
        RecyclerView.C0947k recycledViewPool;
        RecyclerView recyclerView = this.f31999k;
        if (recyclerView != null && (recycledViewPool = recyclerView.getRecycledViewPool()) != null) {
            recycledViewPool.m36711a();
        }
    }

    /* renamed from: c */
    public final void m7279c(@NotNull String key) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        this.f32001m = key;
        this.f29122h = 1;
        m7276e(key);
        m11484p();
        if (TextUtils.isEmpty(key)) {
            this.f32003o = false;
            m7292B();
            return;
        }
        this.f32003o = true;
        FireBaseUtil.m6459a().m6456a("搜索-点击搜索标签");
        m7277d(key);
    }

    /* renamed from: x */
    public final void m7269x() {
        SearchAnchorAdapter gVar = this.f32002n;
        if (gVar != null && gVar != null) {
            gVar.removeHeaderView();
        }
    }

    /* compiled from: SearchAnchorFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3940d2 = {"Lcom/niming/weipa/ui/search/fragment/SearchAnchorFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/search/fragment/SearchAnchorFragment;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.g$a */
    /* loaded from: classes2.dex */
    public static final class C6326a {
        private C6326a() {
        }

        public /* synthetic */ C6326a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final SearchAnchorFragment m7266a() {
            return new SearchAnchorFragment();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public final void m7277d(String str) {
        XRefreshLayout xRefreshLayout = this.f32000l;
        if (xRefreshLayout != null) {
            if (xRefreshLayout != null) {
                xRefreshLayout.mo5865N(true);
            }
            HttpHelper2.m11293a().m11161s(str, new C6332g());
        }
    }

    /* compiled from: SearchAnchorFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/search/fragment/SearchAnchorFragment$searchTopic$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.g$g */
    /* loaded from: classes2.dex */
    public static final class C6332g extends AbsHttpCallback {
        C6332g() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            SearchAnchorFragment.this.m11483q();
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m12168b(result.getData(), RelationListBean.class);
                SearchAnchorAdapter u = SearchAnchorFragment.this.m7272u();
                if (u != null) {
                    u.clear();
                }
                AbstractC6327b y = SearchAnchorFragment.this.m7268y();
                if (y != null) {
                    y.mo7265a(true);
                }
                if (ObjectUtils.m30695b((Collection) b)) {
                    SearchAnchorAdapter u2 = SearchAnchorFragment.this.m7272u();
                    if (u2 != null) {
                        u2.removeHeaderView();
                    }
                    SearchAnchorAdapter u3 = SearchAnchorFragment.this.m7272u();
                    if (u3 != null) {
                        u3.replaceAll(b);
                    }
                } else {
                    SearchAnchorFragment.this.m7292B();
                }
            } else {
                SearchAnchorAdapter u4 = SearchAnchorFragment.this.m7272u();
                if (u4 != null) {
                    u4.replaceAll(null);
                }
                ToastUtils.m30052a(result.getMessage(), new Object[0]);
            }
            XRefreshLayout s = SearchAnchorFragment.this.m7274s();
            if (s != null) {
                s.mo5826q();
            }
            XRefreshLayout s2 = SearchAnchorFragment.this.m7274s();
            if (s2 != null) {
                s2.mo5828p();
            }
            SearchAnchorFragment.this.setStatusComplete();
        }
    }

    /* compiled from: SearchAnchorFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/search/fragment/SearchAnchorFragment$searchMoreTopic$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.g$f */
    /* loaded from: classes2.dex */
    public static final class C6331f extends AbsHttpCallback {
        C6331f() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m12168b(result.getData(), RelationListBean.class);
                SearchAnchorAdapter u = SearchAnchorFragment.this.m7272u();
                if (u != null) {
                    u.clear();
                }
                SearchAnchorAdapter u2 = SearchAnchorFragment.this.m7272u();
                if (u2 != null) {
                    u2.addAll(b);
                }
                if (ObjectUtils.m30709a((Collection) b)) {
                    SearchAnchorFragment gVar = SearchAnchorFragment.this;
                    gVar.f29122h--;
                }
            } else {
                SearchAnchorFragment gVar2 = SearchAnchorFragment.this;
                gVar2.f29122h--;
                SearchAnchorAdapter u3 = SearchAnchorFragment.this.m7272u();
                if (u3 != null) {
                    u3.replaceAll(null);
                }
                ToastUtils.m30045b(result.getMessage(), new Object[0]);
            }
            XRefreshLayout s = SearchAnchorFragment.this.m7274s();
            if (s != null) {
                s.mo5826q();
            }
            XRefreshLayout s2 = SearchAnchorFragment.this.m7274s();
            if (s2 != null) {
                s2.mo5828p();
            }
            SearchAnchorFragment.this.setStatusComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public final void m7276e(String str) {
        HttpHelper2.m11293a().m11161s(str, new C6331f());
    }

    /* compiled from: SearchAnchorFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/search/fragment/SearchAnchorFragment$getSearchRecommendAnchor$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.g$c */
    /* loaded from: classes2.dex */
    public static final class C6328c extends AbsHttpCallback {
        C6328c() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m12168b(result.getData(), RelationListBean.class);
                if (ObjectUtils.m30695b((Collection) b)) {
                    if (SearchAnchorFragment.this.m7272u() != null) {
                        SearchAnchorAdapter u = SearchAnchorFragment.this.m7272u();
                        if (u != null) {
                            u.removeHeaderView();
                        }
                        if (SearchAnchorFragment.this.m7271v() && SearchAnchorFragment.this.getContext() != null) {
                            FinallySearchEmptyViewV2 finallySearchEmptyViewV2 = new FinallySearchEmptyViewV2(SearchAnchorFragment.this.getContext());
                            SearchAnchorAdapter u2 = SearchAnchorFragment.this.m7272u();
                            if (u2 != null) {
                                u2.addHeaderView(finallySearchEmptyViewV2);
                            }
                        }
                        SearchAnchorAdapter u3 = SearchAnchorFragment.this.m7272u();
                        if (u3 != null) {
                            u3.replaceAll(b);
                        }
                    } else {
                        return;
                    }
                }
            } else {
                ToastUtils.m30045b(result.getMessage(), new Object[0]);
            }
            SearchAnchorFragment.this.setStatusComplete();
            XRefreshLayout s = SearchAnchorFragment.this.m7274s();
            if (s != null) {
                s.mo5828p();
            }
            XRefreshLayout s2 = SearchAnchorFragment.this.m7274s();
            if (s2 != null) {
                s2.mo5826q();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B */
    public final void m7292B() {
        XRefreshLayout xRefreshLayout = this.f32000l;
        if (xRefreshLayout != null) {
            xRefreshLayout.mo5865N(false);
        }
        HttpHelper2.m11293a().m11148x(new C6328c());
    }

    /* renamed from: a */
    public final void m7287a(@Nullable AbstractC6327b bVar) {
        this.f32004p = bVar;
    }

    @Nullable
    /* renamed from: y */
    public final AbstractC6327b m7268y() {
        return this.f32004p;
    }

    /* renamed from: b */
    public final void m7283b(@NotNull AbstractC6327b searchResultListener) {
        Intrinsics.checkParameterIsNotNull(searchResultListener, "searchResultListener");
        this.f32004p = searchResultListener;
    }
}
