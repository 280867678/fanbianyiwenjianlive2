package com.niming.weipa.p298ui.search.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1708j;
import com.alipay.sdk.widget.C1721d;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lzy.okgo.cache.CacheEntity;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.model.LabelModel;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.search.adapter.SearchLableAdapter;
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

/* compiled from: SearchLabelFragment2.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 92\u00020\u0001:\u00029:B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010&\u001a\u00020'H\u0002J\b\u0010(\u001a\u00020)H\u0016J\u0006\u0010*\u001a\u00020'J\b\u0010+\u001a\u00020'H\u0002J\u0010\u0010,\u001a\u00020'2\u0006\u0010-\u001a\u00020.H\u0016J\u0012\u0010/\u001a\u00020'2\b\u00100\u001a\u0004\u0018\u00010.H\u0016J\b\u00101\u001a\u00020'H\u0014J\u0006\u00102\u001a\u00020'J\u0010\u00103\u001a\u00020'2\u0006\u00104\u001a\u00020\u000fH\u0002J\u000e\u00105\u001a\u00020'2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u00106\u001a\u00020'2\u0006\u00104\u001a\u00020\u000fH\u0002J\u000e\u00107\u001a\u00020'2\u0006\u00108\u001a\u00020\u0015R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\u0004\u0018\u00010!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006;"}, m3940d2 = {"Lcom/niming/weipa/ui/search/fragment/SearchLabelFragment2;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "adapter", "Lcom/niming/weipa/ui/search/adapter/SearchLableAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/search/adapter/SearchLableAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/search/adapter/SearchLableAdapter;)V", "isShowHeader", "", "()Z", "setShowHeader", "(Z)V", CacheEntity.KEY, "", "getKey", "()Ljava/lang/String;", "setKey", "(Ljava/lang/String;)V", "onSearchResultListenner", "Lcom/niming/weipa/ui/search/fragment/SearchLabelFragment2$OnSearchResultListener;", "getOnSearchResultListenner", "()Lcom/niming/weipa/ui/search/fragment/SearchLabelFragment2$OnSearchResultListener;", "setOnSearchResultListenner", "(Lcom/niming/weipa/ui/search/fragment/SearchLabelFragment2$OnSearchResultListener;)V", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "setRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "refreshLayout", "Lcom/niming/framework/widget/XRefreshLayout;", "getRefreshLayout", "()Lcom/niming/framework/widget/XRefreshLayout;", "setRefreshLayout", "(Lcom/niming/framework/widget/XRefreshLayout;)V", "getSearchRecommendTopic", "", "getViewRes", "", "hiddenNodataHeader", "initRecyclerView", "initView", "view", "Landroid/view/View;", "onClick", "v", "onFirstToVisible", "recycledViewPool", "searchMoreTopic", "title", "searchTheKey", "searchTopic", "setOnSearchResultListener", "searchResultListener", "Companion", "OnSearchResultListener", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.search.fragment.h  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class SearchLabelFragment2 extends AbstractC5212a {

    /* renamed from: j */
    public static final C6333a f32011j = new C6333a(null);
    @Nullable

    /* renamed from: k */
    private RecyclerView f32012k;
    @Nullable

    /* renamed from: l */
    private XRefreshLayout f32013l;
    @Nullable

    /* renamed from: n */
    private SearchLableAdapter f32015n;
    @Nullable

    /* renamed from: p */
    private AbstractC6334b f32017p;

    /* renamed from: q */
    private HashMap f32018q;
    @NotNull

    /* renamed from: m */
    private String f32014m = "";

    /* renamed from: o */
    private boolean f32016o = true;

    /* compiled from: SearchLabelFragment2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m3940d2 = {"Lcom/niming/weipa/ui/search/fragment/SearchLabelFragment2$OnSearchResultListener;", "", "onSearchResult", "", "resultIsEmpty", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.h$b */
    /* loaded from: classes2.dex */
    public interface AbstractC6334b {
        /* renamed from: a */
        void m7235a(boolean z);
    }

    /* renamed from: a */
    public View m7262a(int i) {
        if (this.f32018q == null) {
            this.f32018q = new HashMap();
        }
        View view = (View) this.f32018q.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f32018q.put(Integer.valueOf(i), findViewById);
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
        m7237z();
    }

    /* renamed from: w */
    public final void m7240w() {
    }

    /* renamed from: z */
    public void m7237z() {
        HashMap hashMap = this.f32018q;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: a */
    public final void m7261a(@Nullable RecyclerView recyclerView) {
        this.f32012k = recyclerView;
    }

    @Nullable
    /* renamed from: r */
    public final RecyclerView m7245r() {
        return this.f32012k;
    }

    /* renamed from: a */
    public final void m7260a(@Nullable XRefreshLayout xRefreshLayout) {
        this.f32013l = xRefreshLayout;
    }

    @Nullable
    /* renamed from: s */
    public final XRefreshLayout m7244s() {
        return this.f32013l;
    }

    /* renamed from: b */
    public final void m7251b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f32014m = str;
    }

    @NotNull
    /* renamed from: t */
    public final String m7243t() {
        return this.f32014m;
    }

    /* renamed from: a */
    public final void m7259a(@Nullable SearchLableAdapter hVar) {
        this.f32015n = hVar;
    }

    @Nullable
    /* renamed from: u */
    public final SearchLableAdapter m7242u() {
        return this.f32015n;
    }

    /* renamed from: c */
    public final void m7249c(boolean z) {
        this.f32016o = z;
    }

    /* renamed from: v */
    public final boolean m7241v() {
        return this.f32016o;
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.mo6934a(view);
        this.f32012k = (RecyclerView) view.findViewById(R.id.recycler_view);
        this.f32013l = (XRefreshLayout) view.findViewById(R.id.refresh_layout);
        setStatusLoading(this.f32013l);
        m7264A();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseFragment
    /* renamed from: f */
    public void mo7246f() {
        super.mo7246f();
    }

    /* renamed from: A */
    private final void m7264A() {
        SpaceViewItemLine fVar = new SpaceViewItemLine(ConvertUtils.m29091a(4.0f));
        fVar.m6066a(true);
        fVar.m6065b(true);
        RecyclerView recyclerView = this.f32012k;
        if (recyclerView != null) {
            recyclerView.addItemDecoration(fVar);
        }
        LogUtils.m31413b("initRecyclerView ");
        this.f32015n = new SearchLableAdapter(getContext());
        RecyclerView recyclerView2 = this.f32012k;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.f32015n);
        }
        RecyclerView recyclerView3 = this.f32012k;
        if (recyclerView3 != null) {
            recyclerView3.setLayoutManager(new GridLayoutManager(this.f28719c, 2));
        }
        XRefreshLayout xRefreshLayout = this.f32013l;
        if (xRefreshLayout != null) {
            xRefreshLayout.mo5849b(new C6336d());
        }
        XRefreshLayout xRefreshLayout2 = this.f32013l;
        if (xRefreshLayout2 != null) {
            xRefreshLayout2.mo5851b(new C6337e());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SearchLabelFragment2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1721d.f11583g}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.h$d */
    /* loaded from: classes2.dex */
    public static final class C6336d implements OnRefreshListener {
        C6336d() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5809a_(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            SearchLabelFragment2.this.f29122h = 1;
            if (TextUtils.isEmpty(SearchLabelFragment2.this.m7243t())) {
                SearchLabelFragment2.this.m7263B();
                return;
            }
            SearchLabelFragment2 hVar = SearchLabelFragment2.this;
            hVar.m7248d(hVar.m7243t());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SearchLabelFragment2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.h$e */
    /* loaded from: classes2.dex */
    public static final class C6337e implements AbstractC6691b {
        C6337e() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
        /* renamed from: a */
        public final void mo5810a(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            if (TextUtils.isEmpty(SearchLabelFragment2.this.m7243t())) {
                XRefreshLayout s = SearchLabelFragment2.this.m7244s();
                if (s != null) {
                    s.mo5828p();
                    return;
                }
                return;
            }
            SearchLabelFragment2.this.f29122h++;
            SearchLabelFragment2 hVar = SearchLabelFragment2.this;
            hVar.m7247e(hVar.m7243t());
        }
    }

    /* renamed from: c */
    public final void m7250c(@NotNull String key) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        this.f32014m = key;
        if (TextUtils.isEmpty(key)) {
            this.f32016o = false;
            m7263B();
            return;
        }
        this.f32016o = true;
        FireBaseUtil.m6459a().m6456a("搜索-点击搜索标签");
        m7248d(key);
    }

    /* renamed from: x */
    public final void m7239x() {
        SearchLableAdapter hVar = this.f32015n;
        if (hVar != null && hVar != null) {
            hVar.removeHeaderView();
        }
    }

    /* compiled from: SearchLabelFragment2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3940d2 = {"Lcom/niming/weipa/ui/search/fragment/SearchLabelFragment2$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/search/fragment/SearchLabelFragment2;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.h$a */
    /* loaded from: classes2.dex */
    public static final class C6333a {
        private C6333a() {
        }

        public /* synthetic */ C6333a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final SearchLabelFragment2 m7236a() {
            SearchLabelFragment2 hVar = new SearchLabelFragment2();
            hVar.setArguments(new Bundle());
            return hVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public final void m7248d(String str) {
        XRefreshLayout xRefreshLayout = this.f32013l;
        if (xRefreshLayout != null) {
            if (xRefreshLayout != null) {
                xRefreshLayout.mo5865N(true);
            }
            setStatusLoading(this.f32013l);
            HttpHelper2.m11293a().m11237c(str, this.f29122h, new C6339g());
        }
    }

    /* compiled from: SearchLabelFragment2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/search/fragment/SearchLabelFragment2$searchTopic$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.h$g */
    /* loaded from: classes2.dex */
    public static final class C6339g extends AbsHttpCallback {
        C6339g() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            boolean z = false;
            if (result.isOk()) {
                List b = JSONUtil.m12168b(result.getData(), LabelModel.class);
                XRefreshLayout s = SearchLabelFragment2.this.m7244s();
                if (s != null) {
                    if (b.size() > 9) {
                        z = true;
                    }
                    s.mo5865N(z);
                }
                SearchLableAdapter u = SearchLabelFragment2.this.m7242u();
                if (u != null) {
                    u.clear();
                }
                AbstractC6334b y = SearchLabelFragment2.this.m7238y();
                if (y != null) {
                    y.m7235a(true);
                }
                if (ObjectUtils.m30695b((Collection) b)) {
                    SearchLableAdapter u2 = SearchLabelFragment2.this.m7242u();
                    if (u2 != null) {
                        u2.removeHeaderView();
                    }
                    SearchLableAdapter u3 = SearchLabelFragment2.this.m7242u();
                    if (u3 != null) {
                        u3.replaceAll(b);
                    }
                } else {
                    SearchLabelFragment2.this.m7263B();
                }
            } else {
                SearchLableAdapter u4 = SearchLabelFragment2.this.m7242u();
                if (u4 != null) {
                    u4.replaceAll(null);
                }
                ToastUtils.m30052a(result.getMessage(), new Object[0]);
            }
            XRefreshLayout s2 = SearchLabelFragment2.this.m7244s();
            if (s2 != null) {
                s2.mo5826q();
            }
            XRefreshLayout s3 = SearchLabelFragment2.this.m7244s();
            if (s3 != null) {
                s3.mo5828p();
            }
            SearchLabelFragment2.this.setStatusComplete();
        }
    }

    /* compiled from: SearchLabelFragment2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/search/fragment/SearchLabelFragment2$searchMoreTopic$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.h$f */
    /* loaded from: classes2.dex */
    public static final class C6338f extends AbsHttpCallback {
        C6338f() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            SearchLableAdapter u;
            Intrinsics.checkParameterIsNotNull(result, "result");
            boolean z = false;
            if (result.isOk()) {
                List b = JSONUtil.m12168b(result.getData(), LabelModel.class);
                XRefreshLayout s = SearchLabelFragment2.this.m7244s();
                if (s != null) {
                    if (b.size() > 9) {
                        z = true;
                    }
                    s.mo5865N(z);
                }
                if (SearchLabelFragment2.this.f29122h == 1 && (u = SearchLabelFragment2.this.m7242u()) != null) {
                    u.clear();
                }
                SearchLableAdapter u2 = SearchLabelFragment2.this.m7242u();
                if (u2 != null) {
                    u2.addAll(b);
                }
                if (ObjectUtils.m30709a((Collection) b)) {
                    SearchLabelFragment2 hVar = SearchLabelFragment2.this;
                    hVar.f29122h--;
                }
            } else {
                SearchLabelFragment2 hVar2 = SearchLabelFragment2.this;
                hVar2.f29122h--;
                SearchLableAdapter u3 = SearchLabelFragment2.this.m7242u();
                if (u3 != null) {
                    u3.replaceAll(null);
                }
                ToastUtils.m30045b(result.getMessage(), new Object[0]);
            }
            XRefreshLayout s2 = SearchLabelFragment2.this.m7244s();
            if (s2 != null) {
                s2.mo5828p();
            }
            SearchLabelFragment2.this.setStatusComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public final void m7247e(String str) {
        HttpHelper2.m11293a().m11237c(str, this.f29122h, new C6338f());
    }

    /* compiled from: SearchLabelFragment2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/search/fragment/SearchLabelFragment2$getSearchRecommendTopic$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.h$c */
    /* loaded from: classes2.dex */
    public static final class C6335c extends AbsHttpCallback {
        C6335c() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m12168b(result.getData(), LabelModel.class);
                if (ObjectUtils.m30695b((Collection) b)) {
                    SearchLableAdapter u = SearchLabelFragment2.this.m7242u();
                    if (u != null) {
                        u.removeHeaderView();
                    }
                    if (SearchLabelFragment2.this.m7241v() && SearchLabelFragment2.this.getContext() != null) {
                        FinallySearchEmptyViewV2 finallySearchEmptyViewV2 = new FinallySearchEmptyViewV2(SearchLabelFragment2.this.getContext());
                        SearchLableAdapter u2 = SearchLabelFragment2.this.m7242u();
                        if (u2 != null) {
                            u2.addHeaderView(finallySearchEmptyViewV2);
                        }
                    }
                    SearchLableAdapter u3 = SearchLabelFragment2.this.m7242u();
                    if (u3 != null) {
                        u3.replaceAll(b);
                    }
                }
            } else {
                ToastUtils.m30045b(result.getMessage(), new Object[0]);
            }
            XRefreshLayout s = SearchLabelFragment2.this.m7244s();
            if (s != null) {
                s.mo5826q();
            }
            XRefreshLayout s2 = SearchLabelFragment2.this.m7244s();
            if (s2 != null) {
                s2.mo5828p();
            }
            SearchLabelFragment2.this.setStatusComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B */
    public final void m7263B() {
        XRefreshLayout xRefreshLayout = this.f32013l;
        if (xRefreshLayout != null) {
            xRefreshLayout.mo5865N(false);
        }
        HttpHelper2.m11293a().m11180m(new C6335c());
    }

    /* renamed from: a */
    public final void m7258a(@Nullable AbstractC6334b bVar) {
        this.f32017p = bVar;
    }

    @Nullable
    /* renamed from: y */
    public final AbstractC6334b m7238y() {
        return this.f32017p;
    }

    /* renamed from: b */
    public final void m7254b(@NotNull AbstractC6334b searchResultListener) {
        Intrinsics.checkParameterIsNotNull(searchResultListener, "searchResultListener");
        this.f32017p = searchResultListener;
    }
}
