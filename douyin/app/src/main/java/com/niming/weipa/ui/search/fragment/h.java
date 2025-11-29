package com.niming.weipa.ui.search.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.k0;
import com.blankj.utilcode.util.t;
import com.lzy.okgo.cache.CacheEntity;
import com.niming.framework.net.Result;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.model.LabelModel;
import com.niming.weipa.ui.search.view.FinallySearchEmptyViewV2;
import com.niming.weipa.utils.q;
import com.scwang.smartrefresh.layout.b.j;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: SearchLabelFragment2.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 92\u00020\u0001:\u00029:B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010&\u001a\u00020'H\u0002J\b\u0010(\u001a\u00020)H\u0016J\u0006\u0010*\u001a\u00020'J\b\u0010+\u001a\u00020'H\u0002J\u0010\u0010,\u001a\u00020'2\u0006\u0010-\u001a\u00020.H\u0016J\u0012\u0010/\u001a\u00020'2\b\u00100\u001a\u0004\u0018\u00010.H\u0016J\b\u00101\u001a\u00020'H\u0014J\u0006\u00102\u001a\u00020'J\u0010\u00103\u001a\u00020'2\u0006\u00104\u001a\u00020\u000fH\u0002J\u000e\u00105\u001a\u00020'2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u00106\u001a\u00020'2\u0006\u00104\u001a\u00020\u000fH\u0002J\u000e\u00107\u001a\u00020'2\u0006\u00108\u001a\u00020\u0015R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\u0004\u0018\u00010!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006;"}, d2 = {"Lcom/niming/weipa/ui/search/fragment/SearchLabelFragment2;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "adapter", "Lcom/niming/weipa/ui/search/adapter/SearchLableAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/search/adapter/SearchLableAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/search/adapter/SearchLableAdapter;)V", "isShowHeader", "", "()Z", "setShowHeader", "(Z)V", CacheEntity.KEY, "", "getKey", "()Ljava/lang/String;", "setKey", "(Ljava/lang/String;)V", "onSearchResultListenner", "Lcom/niming/weipa/ui/search/fragment/SearchLabelFragment2$OnSearchResultListener;", "getOnSearchResultListenner", "()Lcom/niming/weipa/ui/search/fragment/SearchLabelFragment2$OnSearchResultListener;", "setOnSearchResultListenner", "(Lcom/niming/weipa/ui/search/fragment/SearchLabelFragment2$OnSearchResultListener;)V", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "setRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "refreshLayout", "Lcom/niming/framework/widget/XRefreshLayout;", "getRefreshLayout", "()Lcom/niming/framework/widget/XRefreshLayout;", "setRefreshLayout", "(Lcom/niming/framework/widget/XRefreshLayout;)V", "getSearchRecommendTopic", "", "getViewRes", "", "hiddenNodataHeader", "initRecyclerView", "initView", "view", "Landroid/view/View;", "onClick", "v", "onFirstToVisible", "recycledViewPool", "searchMoreTopic", "title", "searchTheKey", "searchTopic", "setOnSearchResultListener", "searchResultListener", "Companion", "OnSearchResultListener", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class h extends com.niming.weipa.base.a {
    public static final a I0 = new a(null);
    @Nullable
    private RecyclerView B0;
    @Nullable
    private XRefreshLayout C0;
    @Nullable
    private com.niming.weipa.f.b.b.h E0;
    @Nullable
    private b G0;
    private HashMap H0;
    @NotNull
    private String D0 = "";
    private boolean F0 = true;

    /* compiled from: SearchLabelFragment2.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @NotNull
        public final h a() {
            h hVar = new h();
            hVar.setArguments(new Bundle());
            return hVar;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: SearchLabelFragment2.kt */
    /* loaded from: classes2.dex */
    public interface b {
        void a(boolean z);
    }

    /* compiled from: SearchLabelFragment2.kt */
    /* loaded from: classes2.dex */
    public static final class c extends com.niming.weipa.e.a {
        c() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List a2 = com.niming.framework.b.g.a(result.getData(), LabelModel.class);
                if (k0.b((Collection) a2)) {
                    com.niming.weipa.f.b.b.h u = h.this.u();
                    if (u != null) {
                        u.removeHeaderView();
                    }
                    if (h.this.A() && h.this.getContext() != null) {
                        FinallySearchEmptyViewV2 finallySearchEmptyViewV2 = new FinallySearchEmptyViewV2(h.this.getContext());
                        com.niming.weipa.f.b.b.h u2 = h.this.u();
                        if (u2 != null) {
                            u2.addHeaderView(finallySearchEmptyViewV2);
                        }
                    }
                    com.niming.weipa.f.b.b.h u3 = h.this.u();
                    if (u3 != null) {
                        u3.replaceAll(a2);
                    }
                }
            } else {
                ToastUtils.b(result.getMessage(), new Object[0]);
            }
            XRefreshLayout y = h.this.y();
            if (y != null) {
                y.g();
            }
            XRefreshLayout y2 = h.this.y();
            if (y2 != null) {
                y2.b();
            }
            h.this.setStatusComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SearchLabelFragment2.kt */
    /* loaded from: classes2.dex */
    public static final class d implements com.scwang.smartrefresh.layout.c.d {
        d() {
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public final void a(@NotNull j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((com.niming.weipa.base.a) h.this).w0 = 1;
            if (TextUtils.isEmpty(h.this.v())) {
                h.this.C();
                return;
            }
            h hVar = h.this;
            hVar.e(hVar.v());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SearchLabelFragment2.kt */
    /* loaded from: classes2.dex */
    public static final class e implements com.scwang.smartrefresh.layout.c.b {
        e() {
        }

        @Override // com.scwang.smartrefresh.layout.c.b
        public final void b(@NotNull j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            if (TextUtils.isEmpty(h.this.v())) {
                XRefreshLayout y = h.this.y();
                if (y != null) {
                    y.b();
                    return;
                }
                return;
            }
            ((com.niming.weipa.base.a) h.this).w0++;
            h hVar = h.this;
            hVar.d(hVar.v());
        }
    }

    /* compiled from: SearchLabelFragment2.kt */
    /* loaded from: classes2.dex */
    public static final class f extends com.niming.weipa.e.a {
        f() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            com.niming.weipa.f.b.b.h u;
            Intrinsics.checkParameterIsNotNull(result, "result");
            boolean z = false;
            if (result.isOk()) {
                List a2 = com.niming.framework.b.g.a(result.getData(), LabelModel.class);
                XRefreshLayout y = h.this.y();
                if (y != null) {
                    if (a2.size() > 9) {
                        z = true;
                    }
                    y.s(z);
                }
                if (((com.niming.weipa.base.a) h.this).w0 == 1 && (u = h.this.u()) != null) {
                    u.clear();
                }
                com.niming.weipa.f.b.b.h u2 = h.this.u();
                if (u2 != null) {
                    u2.addAll(a2);
                }
                if (k0.a((Collection) a2)) {
                    h hVar = h.this;
                    ((com.niming.weipa.base.a) hVar).w0--;
                }
            } else {
                h hVar2 = h.this;
                ((com.niming.weipa.base.a) hVar2).w0--;
                com.niming.weipa.f.b.b.h u3 = h.this.u();
                if (u3 != null) {
                    u3.replaceAll(null);
                }
                ToastUtils.b(result.getMessage(), new Object[0]);
            }
            XRefreshLayout y2 = h.this.y();
            if (y2 != null) {
                y2.b();
            }
            h.this.setStatusComplete();
        }
    }

    /* compiled from: SearchLabelFragment2.kt */
    /* loaded from: classes2.dex */
    public static final class g extends com.niming.weipa.e.a {
        g() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            boolean z = false;
            if (result.isOk()) {
                List a2 = com.niming.framework.b.g.a(result.getData(), LabelModel.class);
                XRefreshLayout y = h.this.y();
                if (y != null) {
                    if (a2.size() > 9) {
                        z = true;
                    }
                    y.s(z);
                }
                com.niming.weipa.f.b.b.h u = h.this.u();
                if (u != null) {
                    u.clear();
                }
                b w = h.this.w();
                if (w != null) {
                    w.a(true);
                }
                if (k0.b((Collection) a2)) {
                    com.niming.weipa.f.b.b.h u2 = h.this.u();
                    if (u2 != null) {
                        u2.removeHeaderView();
                    }
                    com.niming.weipa.f.b.b.h u3 = h.this.u();
                    if (u3 != null) {
                        u3.replaceAll(a2);
                    }
                } else {
                    h.this.C();
                }
            } else {
                com.niming.weipa.f.b.b.h u4 = h.this.u();
                if (u4 != null) {
                    u4.replaceAll(null);
                }
                ToastUtils.c(result.getMessage(), new Object[0]);
            }
            XRefreshLayout y2 = h.this.y();
            if (y2 != null) {
                y2.g();
            }
            XRefreshLayout y3 = h.this.y();
            if (y3 != null) {
                y3.b();
            }
            h.this.setStatusComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C() {
        XRefreshLayout xRefreshLayout = this.C0;
        if (xRefreshLayout != null) {
            xRefreshLayout.s(false);
        }
        com.niming.weipa.e.c.b().s(new c());
    }

    private final void D() {
        com.niming.weipa.widget.f fVar = new com.niming.weipa.widget.f(t.a(4.0f));
        fVar.b(true);
        fVar.d(true);
        RecyclerView recyclerView = this.B0;
        if (recyclerView != null) {
            recyclerView.addItemDecoration(fVar);
        }
        LogUtils.b("initRecyclerView ");
        this.E0 = new com.niming.weipa.f.b.b.h(getContext());
        RecyclerView recyclerView2 = this.B0;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.E0);
        }
        RecyclerView recyclerView3 = this.B0;
        if (recyclerView3 != null) {
            recyclerView3.setLayoutManager(new GridLayoutManager(this.q0, 2));
        }
        XRefreshLayout xRefreshLayout = this.C0;
        if (xRefreshLayout != null) {
            xRefreshLayout.a((com.scwang.smartrefresh.layout.c.d) new d());
        }
        XRefreshLayout xRefreshLayout2 = this.C0;
        if (xRefreshLayout2 != null) {
            xRefreshLayout2.a((com.scwang.smartrefresh.layout.c.b) new e());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(String str) {
        com.niming.weipa.e.c.b().d(str, this.w0, new f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(String str) {
        XRefreshLayout xRefreshLayout = this.C0;
        if (xRefreshLayout != null) {
            if (xRefreshLayout != null) {
                xRefreshLayout.s(true);
            }
            setStatusLoading(this.C0);
            com.niming.weipa.e.c.b().d(str, this.w0, new g());
        }
    }

    public final boolean A() {
        return this.F0;
    }

    public final void B() {
    }

    public View a(int i) {
        if (this.H0 == null) {
            this.H0 = new HashMap();
        }
        View view = (View) this.H0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.H0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public final void c(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.D0 = str;
    }

    @Override // com.niming.framework.base.f
    public int getViewRes() {
        return R.layout.fragment_only_recycleview;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.a
    public void j() {
        super.j();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.base.a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        t();
    }

    public void t() {
        HashMap hashMap = this.H0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Nullable
    public final com.niming.weipa.f.b.b.h u() {
        return this.E0;
    }

    @NotNull
    public final String v() {
        return this.D0;
    }

    @Nullable
    public final b w() {
        return this.G0;
    }

    @Nullable
    public final RecyclerView x() {
        return this.B0;
    }

    @Nullable
    public final XRefreshLayout y() {
        return this.C0;
    }

    public final void z() {
        com.niming.weipa.f.b.b.h hVar = this.E0;
        if (hVar != null && hVar != null) {
            hVar.removeHeaderView();
        }
    }

    public final void c(boolean z) {
        this.F0 = z;
    }

    public final void b(@NotNull String key) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        this.D0 = key;
        if (TextUtils.isEmpty(key)) {
            this.F0 = false;
            C();
            return;
        }
        this.F0 = true;
        q.b().c("搜索-点击搜索标签");
        e(key);
    }

    public final void a(@Nullable RecyclerView recyclerView) {
        this.B0 = recyclerView;
    }

    public final void a(@Nullable XRefreshLayout xRefreshLayout) {
        this.C0 = xRefreshLayout;
    }

    public final void a(@Nullable com.niming.weipa.f.b.b.h hVar) {
        this.E0 = hVar;
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.a(view);
        this.B0 = (RecyclerView) view.findViewById(R.id.recycler_view);
        this.C0 = (XRefreshLayout) view.findViewById(R.id.refresh_layout);
        setStatusLoading(this.C0);
        D();
    }

    public final void b(@Nullable b bVar) {
        this.G0 = bVar;
    }

    public final void a(@NotNull b searchResultListener) {
        Intrinsics.checkParameterIsNotNull(searchResultListener, "searchResultListener");
        this.G0 = searchResultListener;
    }
}
