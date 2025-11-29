package com.niming.weipa.ui.focus_on;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.k0;
import com.blankj.utilcode.util.t;
import com.niming.baseadapter.a;
import com.niming.framework.net.Result;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.R;
import com.niming.weipa.model.RelationListBean;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.focus_on.widget.FocusOnHeaderView;
import com.niming.weipa.ui.hot_video.activity.VideoListActivity;
import com.niming.weipa.ui.profile.adapter.p;
import com.scwang.smartrefresh.layout.b.j;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MyFocusOnShortFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 $2\u00020\u0001:\u0001$B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0002J\u0006\u0010\u0017\u001a\u00020\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0016H\u0016J\b\u0010\u001b\u001a\u00020\u0016H\u0002J\b\u0010\u001c\u001a\u00020\u0016H\u0002J\u0012\u0010\u001d\u001a\u00020\u00162\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u0012\u0010 \u001a\u00020\u00162\b\u0010!\u001a\u0004\u0018\u00010\u001fH\u0016J\b\u0010\"\u001a\u00020\u0016H\u0002J\u0010\u0010#\u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u001fH\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006%"}, d2 = {"Lcom/niming/weipa/ui/focus_on/MyFocusOnShortFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "adapterShort", "Lcom/niming/weipa/ui/profile/adapter/ShortVideoAdapter;", "getAdapterShort", "()Lcom/niming/weipa/ui/profile/adapter/ShortVideoAdapter;", "setAdapterShort", "(Lcom/niming/weipa/ui/profile/adapter/ShortVideoAdapter;)V", "focusOnHeaderView", "Lcom/niming/weipa/ui/focus_on/widget/FocusOnHeaderView;", "getFocusOnHeaderView", "()Lcom/niming/weipa/ui/focus_on/widget/FocusOnHeaderView;", "setFocusOnHeaderView", "(Lcom/niming/weipa/ui/focus_on/widget/FocusOnHeaderView;)V", "httpCallback", "Lcom/niming/weipa/net/AbsHttpCallback;", "getHttpCallback", "()Lcom/niming/weipa/net/AbsHttpCallback;", "setHttpCallback", "(Lcom/niming/weipa/net/AbsHttpCallback;)V", "addHeaderView", "", "getVideoInfo", "getViewRes", "", "init", "initRecyclerView", "initRefreshLayout", "initView", "view", "Landroid/view/View;", "onClick", "v", "relationAnchor", "viewListener", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class x extends com.niming.weipa.base.a {
    public static final a F0 = new a(null);
    @NotNull
    public p B0;
    @NotNull
    public FocusOnHeaderView C0;
    @NotNull
    private com.niming.weipa.e.a D0 = new c();
    private HashMap E0;

    /* compiled from: MyFocusOnShortFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @NotNull
        public final x a() {
            Bundle bundle = new Bundle();
            x xVar = new x();
            xVar.setArguments(bundle);
            return xVar;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: MyFocusOnShortFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b implements FocusOnHeaderView.a {
        b() {
        }

        @Override // com.niming.weipa.ui.focus_on.widget.FocusOnHeaderView.a
        public void a() {
            ((com.niming.weipa.base.a) x.this).w0 = 1;
            x.this.x();
        }
    }

    /* compiled from: MyFocusOnShortFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c extends com.niming.weipa.e.a {
        c() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            x.this.setStatusComplete();
            XRefreshLayout xRefreshLayout = (XRefreshLayout) x.this.a(R.id.refresh_layout);
            if (xRefreshLayout != null) {
                xRefreshLayout.g();
            }
            XRefreshLayout xRefreshLayout2 = (XRefreshLayout) x.this.a(R.id.refresh_layout);
            if (xRefreshLayout2 != null) {
                xRefreshLayout2.b();
            }
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            List a2;
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk() && (a2 = com.niming.framework.b.g.a(result.getData(), VideoInfo2.class)) != null) {
                if (((com.niming.weipa.base.a) x.this).w0 == 1) {
                    x.this.u().replaceAll(a2);
                    return;
                }
                x.this.u().addAll(a2);
                if (k0.a((Collection) a2)) {
                    x xVar = x.this;
                    ((com.niming.weipa.base.a) xVar).w0--;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MyFocusOnShortFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d implements a.b {
        d() {
        }

        @Override // com.niming.baseadapter.a.b
        public final void a(int i, int i2, int i3) {
            VideoListActivity.b(x.this.getContext(), (ArrayList) x.this.u().getData(), i, ((com.niming.weipa.base.a) x.this).w0 + 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MyFocusOnShortFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e implements com.scwang.smartrefresh.layout.c.d {
        e() {
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public final void a(@NotNull j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((com.niming.weipa.base.a) x.this).w0 = 1;
            x.this.x();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MyFocusOnShortFragment.kt */
    /* loaded from: classes2.dex */
    public static final class f implements com.scwang.smartrefresh.layout.c.b {
        f() {
        }

        @Override // com.scwang.smartrefresh.layout.c.b
        public final void b(@NotNull j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((com.niming.weipa.base.a) x.this).w0++;
            x.this.x();
        }
    }

    /* compiled from: MyFocusOnShortFragment.kt */
    /* loaded from: classes2.dex */
    public static final class g extends com.niming.weipa.e.a {
        g() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List a2 = com.niming.framework.b.g.a(result.getData(), RelationListBean.class);
                if (a2 == null) {
                    return;
                }
                if (a2 != null) {
                    x.this.v().setData((ArrayList) a2);
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.niming.weipa.model.RelationListBean> /* = java.util.ArrayList<com.niming.weipa.model.RelationListBean> */");
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: MyFocusOnShortFragment.kt */
    /* loaded from: classes2.dex */
    public static final class h implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ View p0;

        h(View view) {
            this.p0 = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT >= 16) {
                this.p0.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            } else {
                this.p0.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            }
            x.this.B();
        }
    }

    private final void A() {
        ((XRefreshLayout) a(R.id.refresh_layout)).a((com.scwang.smartrefresh.layout.c.d) new e());
        ((XRefreshLayout) a(R.id.refresh_layout)).a((com.scwang.smartrefresh.layout.c.b) new f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B() {
        com.niming.weipa.e.c.b().l(new g());
    }

    private final void y() {
        Activity activity = this.q0;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        this.C0 = new FocusOnHeaderView(activity);
        FocusOnHeaderView focusOnHeaderView = this.C0;
        if (focusOnHeaderView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("focusOnHeaderView");
        }
        focusOnHeaderView.setOnClickItemListener(new b());
        p pVar = this.B0;
        if (pVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterShort");
        }
        FocusOnHeaderView focusOnHeaderView2 = this.C0;
        if (focusOnHeaderView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("focusOnHeaderView");
        }
        pVar.addHeaderView(focusOnHeaderView2);
    }

    private final void z() {
        this.B0 = new p(this.q0);
        RecyclerView recycler_view = (RecyclerView) a(R.id.recycler_view);
        Intrinsics.checkExpressionValueIsNotNull(recycler_view, "recycler_view");
        p pVar = this.B0;
        if (pVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterShort");
        }
        recycler_view.setAdapter(pVar);
        com.niming.weipa.widget.f fVar = new com.niming.weipa.widget.f(t.a(9.0f));
        fVar.b(true);
        fVar.d(true);
        ((RecyclerView) a(R.id.recycler_view)).setBackgroundColor(getResources().getColor(com.wechat.zeroone_twenty_five_0125.R.color.main_color));
        ((RecyclerView) a(R.id.recycler_view)).addItemDecoration(fVar);
        ((RecyclerView) a(R.id.recycler_view)).setLayoutManager(new GridLayoutManager(this.q0, 2));
        RecyclerView recyclerView = (RecyclerView) a(R.id.recycler_view);
        p pVar2 = this.B0;
        if (pVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterShort");
        }
        recyclerView.setAdapter(pVar2);
        p pVar3 = this.B0;
        if (pVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterShort");
        }
        pVar3.setOnItemClickListener(new d());
        y();
        FocusOnHeaderView focusOnHeaderView = this.C0;
        if (focusOnHeaderView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("focusOnHeaderView");
        }
        b(focusOnHeaderView);
    }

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

    @Override // com.niming.framework.base.f
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.fragment_only_recycleview;
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void init() {
        super.init();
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
        HashMap hashMap = this.E0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @NotNull
    public final p u() {
        p pVar = this.B0;
        if (pVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterShort");
        }
        return pVar;
    }

    @NotNull
    public final FocusOnHeaderView v() {
        FocusOnHeaderView focusOnHeaderView = this.C0;
        if (focusOnHeaderView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("focusOnHeaderView");
        }
        return focusOnHeaderView;
    }

    @NotNull
    public final com.niming.weipa.e.a w() {
        return this.D0;
    }

    public final void x() {
        com.niming.weipa.e.c.b().M(this.w0, this.D0);
    }

    private final void b(View view) {
        view.getViewTreeObserver().addOnGlobalLayoutListener(new h(view));
    }

    public final void a(@NotNull p pVar) {
        Intrinsics.checkParameterIsNotNull(pVar, "<set-?>");
        this.B0 = pVar;
    }

    public final void a(@NotNull FocusOnHeaderView focusOnHeaderView) {
        Intrinsics.checkParameterIsNotNull(focusOnHeaderView, "<set-?>");
        this.C0 = focusOnHeaderView;
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(@Nullable View view) {
        super.a(view);
        setStatusLoading((XRefreshLayout) a(R.id.refresh_layout));
        A();
        z();
        x();
    }

    public final void a(@NotNull com.niming.weipa.e.a aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.D0 = aVar;
    }
}
