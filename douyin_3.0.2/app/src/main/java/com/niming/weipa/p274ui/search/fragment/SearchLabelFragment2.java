package com.niming.weipa.p274ui.search.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1496j;
import com.alipay.sdk.widget.C1509d;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lili.dwalulu.R;
import com.lzy.okgo.cache.CacheEntity;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.JSONUtil;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.base.AbstractC4808a;
import com.niming.weipa.model.LabelModel;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.p274ui.search.adapter.SearchLableAdapter;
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

/* compiled from: SearchLabelFragment2.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 92\u00020\u0001:\u00029:B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010&\u001a\u00020'H\u0002J\b\u0010(\u001a\u00020)H\u0016J\u0006\u0010*\u001a\u00020'J\b\u0010+\u001a\u00020'H\u0002J\u0010\u0010,\u001a\u00020'2\u0006\u0010-\u001a\u00020.H\u0016J\u0012\u0010/\u001a\u00020'2\b\u00100\u001a\u0004\u0018\u00010.H\u0016J\b\u00101\u001a\u00020'H\u0014J\u0006\u00102\u001a\u00020'J\u0010\u00103\u001a\u00020'2\u0006\u00104\u001a\u00020\u000fH\u0002J\u000e\u00105\u001a\u00020'2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u00106\u001a\u00020'2\u0006\u00104\u001a\u00020\u000fH\u0002J\u000e\u00107\u001a\u00020'2\u0006\u00108\u001a\u00020\u0015R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\u0004\u0018\u00010!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006;"}, m3936d2 = {"Lcom/niming/weipa/ui/search/fragment/SearchLabelFragment2;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "adapter", "Lcom/niming/weipa/ui/search/adapter/SearchLableAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/search/adapter/SearchLableAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/search/adapter/SearchLableAdapter;)V", "isShowHeader", "", "()Z", "setShowHeader", "(Z)V", CacheEntity.KEY, "", "getKey", "()Ljava/lang/String;", "setKey", "(Ljava/lang/String;)V", "onSearchResultListenner", "Lcom/niming/weipa/ui/search/fragment/SearchLabelFragment2$OnSearchResultListener;", "getOnSearchResultListenner", "()Lcom/niming/weipa/ui/search/fragment/SearchLabelFragment2$OnSearchResultListener;", "setOnSearchResultListenner", "(Lcom/niming/weipa/ui/search/fragment/SearchLabelFragment2$OnSearchResultListener;)V", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "setRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "refreshLayout", "Lcom/niming/framework/widget/XRefreshLayout;", "getRefreshLayout", "()Lcom/niming/framework/widget/XRefreshLayout;", "setRefreshLayout", "(Lcom/niming/framework/widget/XRefreshLayout;)V", "getSearchRecommendTopic", "", "getViewRes", "", "hiddenNodataHeader", "initRecyclerView", "initView", "view", "Landroid/view/View;", "onClick", "v", "onFirstToVisible", "recycledViewPool", "searchMoreTopic", "title", "searchTheKey", "searchTopic", "setOnSearchResultListener", "searchResultListener", "Companion", "OnSearchResultListener", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.search.fragment.e  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class SearchLabelFragment2 extends AbstractC4808a {

    /* renamed from: j */
    public static final C5327a f28574j = new C5327a(null);
    @Nullable

    /* renamed from: k */
    private RecyclerView f28575k;
    @Nullable

    /* renamed from: l */
    private XRefreshLayout f28576l;
    @Nullable

    /* renamed from: n */
    private SearchLableAdapter f28578n;
    @Nullable

    /* renamed from: p */
    private AbstractC5328b f28580p;

    /* renamed from: q */
    private HashMap f28581q;
    @NotNull

    /* renamed from: m */
    private String f28577m = "";

    /* renamed from: o */
    private boolean f28579o = true;

    /* compiled from: SearchLabelFragment2.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m3936d2 = {"Lcom/niming/weipa/ui/search/fragment/SearchLabelFragment2$OnSearchResultListener;", "", "onSearchResult", "", "resultIsEmpty", "", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.e$b */
    /* loaded from: classes2.dex */
    public interface AbstractC5328b {
        /* renamed from: a */
        void mo6947a(boolean z);
    }

    /* renamed from: A */
    public void m6975A() {
        HashMap hashMap = this.f28581q;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: a */
    public View m6972a(int i) {
        if (this.f28581q == null) {
            this.f28581q = new HashMap();
        }
        View view = (View) this.f28581q.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f28581q.put(Integer.valueOf(i), findViewById);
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
        m6975A();
    }

    /* renamed from: x */
    public final void m6951x() {
    }

    /* renamed from: a */
    public final void m6971a(@Nullable RecyclerView recyclerView) {
        this.f28575k = recyclerView;
    }

    @Nullable
    /* renamed from: s */
    public final RecyclerView m6956s() {
        return this.f28575k;
    }

    /* renamed from: a */
    public final void m6970a(@Nullable XRefreshLayout xRefreshLayout) {
        this.f28576l = xRefreshLayout;
    }

    @Nullable
    /* renamed from: t */
    public final XRefreshLayout m6955t() {
        return this.f28576l;
    }

    /* renamed from: b */
    public final void m6961b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f28577m = str;
    }

    @NotNull
    /* renamed from: u */
    public final String m6954u() {
        return this.f28577m;
    }

    /* renamed from: a */
    public final void m6969a(@Nullable SearchLableAdapter fVar) {
        this.f28578n = fVar;
    }

    @Nullable
    /* renamed from: v */
    public final SearchLableAdapter m6953v() {
        return this.f28578n;
    }

    /* renamed from: c */
    public final void m6959c(boolean z) {
        this.f28579o = z;
    }

    /* renamed from: w */
    public final boolean m6952w() {
        return this.f28579o;
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6868a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.mo6868a(view);
        this.f28575k = (RecyclerView) view.findViewById(R.id.recycler_view);
        this.f28576l = (XRefreshLayout) view.findViewById(R.id.refresh_layout);
        setStatusLoading(this.f28576l);
        m6974B();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseFragment
    /* renamed from: f */
    public void mo6861f() {
        super.mo6861f();
    }

    /* renamed from: B */
    private final void m6974B() {
        SpaceViewItemLine cVar = new SpaceViewItemLine(ConvertUtils.m26054a(4.0f));
        cVar.m6141a(true);
        cVar.m6140b(true);
        RecyclerView recyclerView = this.f28575k;
        if (recyclerView != null) {
            recyclerView.m32970a(cVar);
        }
        LogUtils.m27671b("initRecyclerView ");
        this.f28578n = new SearchLableAdapter(getContext());
        RecyclerView recyclerView2 = this.f28575k;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.f28578n);
        }
        RecyclerView recyclerView3 = this.f28575k;
        if (recyclerView3 != null) {
            recyclerView3.setLayoutManager(new GridLayoutManager(this.f26512c, 2));
        }
        XRefreshLayout xRefreshLayout = this.f28576l;
        if (xRefreshLayout != null) {
            xRefreshLayout.mo5928b(new C5330d());
        }
        XRefreshLayout xRefreshLayout2 = this.f28576l;
        if (xRefreshLayout2 != null) {
            xRefreshLayout2.mo5930b(new C5331e());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SearchLabelFragment2.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3936d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1509d.f10053g}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.e$d */
    /* loaded from: classes2.dex */
    public static final class C5330d implements OnRefreshListener {
        C5330d() {
        }

        @Override // com.scwang.smartrefresh.layout.p289b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5888a_(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            SearchLabelFragment2.this.f26886h = 1;
            if (TextUtils.isEmpty(SearchLabelFragment2.this.m6954u())) {
                SearchLabelFragment2.this.m6973C();
                return;
            }
            SearchLabelFragment2 eVar = SearchLabelFragment2.this;
            eVar.m6958d(eVar.m6954u());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SearchLabelFragment2.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3936d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.e$e */
    /* loaded from: classes2.dex */
    public static final class C5331e implements OnLoadMoreListener {
        C5331e() {
        }

        @Override // com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener
        /* renamed from: a */
        public final void mo5889a(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            if (TextUtils.isEmpty(SearchLabelFragment2.this.m6954u())) {
                XRefreshLayout t = SearchLabelFragment2.this.m6955t();
                if (t != null) {
                    t.mo5907p();
                    return;
                }
                return;
            }
            SearchLabelFragment2.this.f26886h++;
            SearchLabelFragment2 eVar = SearchLabelFragment2.this;
            eVar.m6957e(eVar.m6954u());
        }
    }

    /* renamed from: c */
    public final void m6960c(@NotNull String key) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        this.f28577m = key;
        if (TextUtils.isEmpty(key)) {
            this.f28579o = false;
            m6973C();
            return;
        }
        this.f28579o = true;
        FireBaseUtil.m6407a().m6404a("搜索-点击搜索标签");
        m6958d(key);
    }

    /* renamed from: y */
    public final void m6950y() {
        SearchLableAdapter fVar = this.f28578n;
        if (fVar != null && fVar != null) {
            fVar.removeHeaderView();
        }
    }

    /* compiled from: SearchLabelFragment2.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3936d2 = {"Lcom/niming/weipa/ui/search/fragment/SearchLabelFragment2$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/search/fragment/SearchLabelFragment2;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.e$a */
    /* loaded from: classes2.dex */
    public static final class C5327a {
        private C5327a() {
        }

        public /* synthetic */ C5327a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final SearchLabelFragment2 m6948a() {
            SearchLabelFragment2 eVar = new SearchLabelFragment2();
            eVar.setArguments(new Bundle());
            return eVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public final void m6958d(String str) {
        XRefreshLayout xRefreshLayout = this.f28576l;
        if (xRefreshLayout != null) {
            if (xRefreshLayout != null) {
                xRefreshLayout.mo5944N(true);
            }
            setStatusLoading(this.f28576l);
            HttpHelper2.m8877a().m8855b(str, this.f26886h, new C5333g());
        }
    }

    /* compiled from: SearchLabelFragment2.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/search/fragment/SearchLabelFragment2$searchTopic$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.e$g */
    /* loaded from: classes2.dex */
    public static final class C5333g extends AbsHttpCallback {
        C5333g() {
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            boolean z = false;
            if (result.isOk()) {
                List b = JSONUtil.m9778b(result.getData(), LabelModel.class);
                XRefreshLayout t = SearchLabelFragment2.this.m6955t();
                if (t != null) {
                    if (b.size() > 9) {
                        z = true;
                    }
                    t.mo5944N(z);
                }
                SearchLableAdapter v = SearchLabelFragment2.this.m6953v();
                if (v != null) {
                    v.clear();
                }
                AbstractC5328b z2 = SearchLabelFragment2.this.m6949z();
                if (z2 != null) {
                    z2.mo6947a(true);
                }
                if (ObjectUtils.m27070b((Collection) b)) {
                    SearchLableAdapter v2 = SearchLabelFragment2.this.m6953v();
                    if (v2 != null) {
                        v2.removeHeaderView();
                    }
                    SearchLableAdapter v3 = SearchLabelFragment2.this.m6953v();
                    if (v3 != null) {
                        v3.replaceAll(b);
                    }
                } else {
                    SearchLabelFragment2.this.m6973C();
                }
            } else {
                SearchLableAdapter v4 = SearchLabelFragment2.this.m6953v();
                if (v4 != null) {
                    v4.replaceAll(null);
                }
                ToastUtils.m26594a(result.getMessage(), new Object[0]);
            }
            XRefreshLayout t2 = SearchLabelFragment2.this.m6955t();
            if (t2 != null) {
                t2.mo5905q();
            }
            XRefreshLayout t3 = SearchLabelFragment2.this.m6955t();
            if (t3 != null) {
                t3.mo5907p();
            }
            SearchLabelFragment2.this.setStatusComplete();
        }
    }

    /* compiled from: SearchLabelFragment2.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/search/fragment/SearchLabelFragment2$searchMoreTopic$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.e$f */
    /* loaded from: classes2.dex */
    public static final class C5332f extends AbsHttpCallback {
        C5332f() {
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            SearchLableAdapter v;
            Intrinsics.checkParameterIsNotNull(result, "result");
            boolean z = false;
            if (result.isOk()) {
                List b = JSONUtil.m9778b(result.getData(), LabelModel.class);
                XRefreshLayout t = SearchLabelFragment2.this.m6955t();
                if (t != null) {
                    if (b.size() > 9) {
                        z = true;
                    }
                    t.mo5944N(z);
                }
                if (SearchLabelFragment2.this.f26886h == 1 && (v = SearchLabelFragment2.this.m6953v()) != null) {
                    v.clear();
                }
                SearchLableAdapter v2 = SearchLabelFragment2.this.m6953v();
                if (v2 != null) {
                    v2.addAll(b);
                }
                if (ObjectUtils.m27083a((Collection) b)) {
                    SearchLabelFragment2 eVar = SearchLabelFragment2.this;
                    eVar.f26886h--;
                }
            } else {
                SearchLabelFragment2 eVar2 = SearchLabelFragment2.this;
                eVar2.f26886h--;
                SearchLableAdapter v3 = SearchLabelFragment2.this.m6953v();
                if (v3 != null) {
                    v3.replaceAll(null);
                }
                ToastUtils.m26588b(result.getMessage(), new Object[0]);
            }
            XRefreshLayout t2 = SearchLabelFragment2.this.m6955t();
            if (t2 != null) {
                t2.mo5907p();
            }
            SearchLabelFragment2.this.setStatusComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public final void m6957e(String str) {
        HttpHelper2.m8877a().m8855b(str, this.f26886h, new C5332f());
    }

    /* compiled from: SearchLabelFragment2.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/search/fragment/SearchLabelFragment2$getSearchRecommendTopic$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.e$c */
    /* loaded from: classes2.dex */
    public static final class C5329c extends AbsHttpCallback {
        C5329c() {
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m9778b(result.getData(), LabelModel.class);
                if (ObjectUtils.m27070b((Collection) b)) {
                    SearchLableAdapter v = SearchLabelFragment2.this.m6953v();
                    if (v != null) {
                        v.removeHeaderView();
                    }
                    if (SearchLabelFragment2.this.m6952w() && SearchLabelFragment2.this.getContext() != null) {
                        FinallySearchEmptyViewV2 finallySearchEmptyViewV2 = new FinallySearchEmptyViewV2(SearchLabelFragment2.this.getContext());
                        SearchLableAdapter v2 = SearchLabelFragment2.this.m6953v();
                        if (v2 != null) {
                            v2.addHeaderView(finallySearchEmptyViewV2);
                        }
                    }
                    SearchLableAdapter v3 = SearchLabelFragment2.this.m6953v();
                    if (v3 != null) {
                        v3.replaceAll(b);
                    }
                }
            } else {
                ToastUtils.m26588b(result.getMessage(), new Object[0]);
            }
            XRefreshLayout t = SearchLabelFragment2.this.m6955t();
            if (t != null) {
                t.mo5905q();
            }
            XRefreshLayout t2 = SearchLabelFragment2.this.m6955t();
            if (t2 != null) {
                t2.mo5907p();
            }
            SearchLabelFragment2.this.setStatusComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C */
    public final void m6973C() {
        XRefreshLayout xRefreshLayout = this.f28576l;
        if (xRefreshLayout != null) {
            xRefreshLayout.mo5944N(false);
        }
        HttpHelper2.m8877a().m8816k(new C5329c());
    }

    /* renamed from: a */
    public final void m6968a(@Nullable AbstractC5328b bVar) {
        this.f28580p = bVar;
    }

    @Nullable
    /* renamed from: z */
    public final AbstractC5328b m6949z() {
        return this.f28580p;
    }

    /* renamed from: b */
    public final void m6964b(@NotNull AbstractC5328b searchResultListener) {
        Intrinsics.checkParameterIsNotNull(searchResultListener, "searchResultListener");
        this.f28580p = searchResultListener;
    }
}
