package com.niming.weipa.ui.search.fragment;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.z0;
import com.lzy.okgo.cache.CacheEntity;
import com.niming.baseadapter.a;
import com.niming.framework.b.g;
import com.niming.framework.net.Result;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.R;
import com.niming.weipa.f.b.b.e;
import com.niming.weipa.model.RelationListBean;
import com.niming.weipa.ui.profile.profile_home.PersonalHomePageActivity;
import com.niming.weipa.widget.f;
import com.scwang.smartrefresh.layout.b.j;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: FindAnchorResultFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\b\u0010\u0013\u001a\u00020\u0012H\u0002J\u0012\u0010\u0014\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u0012\u0010\u0017\u001a\u00020\u00122\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0016J\u0018\u0010\u0019\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\nH\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001f"}, d2 = {"Lcom/niming/weipa/ui/search/fragment/FindAnchorResultFragment;", "Lcom/niming/weipa/ui/search/fragment/BaseSearchFragment;", "()V", "adapter", "Lcom/niming/weipa/ui/search/adapter/FindAnchorResultAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/search/adapter/FindAnchorResultAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/search/adapter/FindAnchorResultAdapter;)V", CacheEntity.KEY, "", "getKey", "()Ljava/lang/String;", "setKey", "(Ljava/lang/String;)V", "getViewRes", "", "initRecyclerView", "", "initRefreshLayout", "initView", "view", "Landroid/view/View;", "onClick", "v", "searchTheKey", "isByInput", "", "searchUserAnchorList", "keyword", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class c extends com.niming.weipa.ui.search.fragment.a {
    public static final a F0 = new a(null);
    @Nullable
    private e C0;
    @NotNull
    private String D0 = "";
    private HashMap E0;

    /* compiled from: FindAnchorResultFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @NotNull
        public final c a() {
            Bundle bundle = new Bundle();
            c cVar = new c();
            cVar.setArguments(bundle);
            return cVar;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FindAnchorResultFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b implements a.b {
        b() {
        }

        @Override // com.niming.baseadapter.a.b
        public final void a(int i, int i2, int i3) {
            List<RelationListBean> data;
            RelationListBean relationListBean;
            com.niming.framework.b.b b2 = com.niming.framework.b.b.b();
            Intrinsics.checkExpressionValueIsNotNull(b2, "ClickUtils.getInstance()");
            if (!b2.a()) {
                PersonalHomePageActivity.a aVar = PersonalHomePageActivity.s0;
                Activity activity = ((com.niming.framework.base.a) c.this).q0;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                e u = c.this.u();
                aVar.a(activity, (u == null || (data = u.getData()) == null || (relationListBean = data.get(i)) == null) ? null : relationListBean.getCode());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FindAnchorResultFragment.kt */
    /* renamed from: com.niming.weipa.ui.search.fragment.c$c  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0337c implements com.scwang.smartrefresh.layout.c.d {
        C0337c() {
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public final void a(@NotNull j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            c cVar = c.this;
            cVar.c(cVar.v());
        }
    }

    /* compiled from: FindAnchorResultFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d extends com.niming.weipa.e.a {
        d() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            c.this.o();
            ((XRefreshLayout) c.this.a(R.id.refreshLayout)).g();
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List a2 = g.a(result.getData(), RelationListBean.class);
                if (a2.size() == 0) {
                    e u = c.this.u();
                    if (u != null) {
                        u.clear();
                        return;
                    }
                    return;
                }
                e u2 = c.this.u();
                if (u2 != null) {
                    u2.replaceAll(a2);
                    return;
                }
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(String str) {
        s();
        com.niming.weipa.e.c.b().l(str, new d());
    }

    private final void w() {
        Activity activity = this.q0;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        this.C0 = new e(activity);
        RecyclerView recyclerView = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setAdapter(this.C0);
        RecyclerView recyclerView2 = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(new LinearLayoutManager(this.q0));
        f fVar = new f(z0.a(17.0f));
        fVar.d(false);
        fVar.b(false);
        ((RecyclerView) a(R.id.recyclerView)).addItemDecoration(fVar);
        e eVar = this.C0;
        if (eVar != null) {
            eVar.setOnItemClickListener(new b());
        }
    }

    private final void x() {
        ((XRefreshLayout) a(R.id.refreshLayout)).s(false);
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.d) new C0337c());
    }

    @Override // com.niming.weipa.ui.search.fragment.a
    public View a(int i) {
        if (this.E0 == null) {
            this.E0 = new HashMap();
        }
        View view = (View) this.E0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.E0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public final void b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.D0 = str;
    }

    @Override // com.niming.framework.base.f
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.fragment_find_anchor_result;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.ui.search.fragment.a, com.niming.weipa.base.a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        t();
    }

    @Override // com.niming.weipa.ui.search.fragment.a
    public void t() {
        HashMap hashMap = this.E0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Nullable
    public final e u() {
        return this.C0;
    }

    @NotNull
    public final String v() {
        return this.D0;
    }

    public final void a(@Nullable e eVar) {
        this.C0 = eVar;
    }

    @Override // com.niming.weipa.ui.search.fragment.a
    public void a(@NotNull String key, boolean z) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        this.D0 = key;
        c(key);
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(@Nullable View view) {
        super.a(view);
        x();
        w();
    }
}
