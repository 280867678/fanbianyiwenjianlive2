package com.niming.weipa.p298ui.focus_on;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.model.LouFengDetailModel;
import com.niming.weipa.p298ui.focus_on.adapter.LouFengDetailChildAdapter;
import com.wechat.gogogo_0423.R;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LouFengDetailServiceFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u0018H\u0002J\u0010\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0012\u0010\u001d\u001a\u00020\u00182\b\u0010\u001e\u001a\u0004\u0018\u00010\u001cH\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006 "}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/LouFengDetailServiceFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "louFengDetailModel", "Lcom/niming/weipa/model/LouFengDetailModel;", "getLouFengDetailModel", "()Lcom/niming/weipa/model/LouFengDetailModel;", "setLouFengDetailModel", "(Lcom/niming/weipa/model/LouFengDetailModel;)V", "recycler_view", "Landroidx/recyclerview/widget/RecyclerView;", "getRecycler_view", "()Landroidx/recyclerview/widget/RecyclerView;", "setRecycler_view", "(Landroidx/recyclerview/widget/RecyclerView;)V", "refresh_layout", "Lcom/niming/framework/widget/XRefreshLayout;", "getRefresh_layout", "()Lcom/niming/framework/widget/XRefreshLayout;", "setRefresh_layout", "(Lcom/niming/framework/widget/XRefreshLayout;)V", "getViewRes", "", "initRecylerView", "", "initRefreash", "initView", "view", "Landroid/view/View;", "onClick", "v", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.s  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class LouFengDetailServiceFragment extends AbstractC5212a {

    /* renamed from: l */
    public static final C5650a f30264l = new C5650a(null);
    @NotNull

    /* renamed from: j */
    public XRefreshLayout f30265j;
    @NotNull

    /* renamed from: k */
    public RecyclerView f30266k;
    @Nullable

    /* renamed from: m */
    private LouFengDetailModel f30267m;

    /* renamed from: n */
    private HashMap f30268n;

    /* renamed from: a */
    public View m9778a(int i) {
        if (this.f30268n == null) {
            this.f30268n = new HashMap();
        }
        View view = (View) this.f30268n.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f30268n.put(Integer.valueOf(i), findViewById);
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
        m9771u();
    }

    /* renamed from: u */
    public void m9771u() {
        HashMap hashMap = this.f30268n;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: a */
    public final void m9776a(@NotNull XRefreshLayout xRefreshLayout) {
        Intrinsics.checkParameterIsNotNull(xRefreshLayout, "<set-?>");
        this.f30265j = xRefreshLayout;
    }

    @NotNull
    /* renamed from: r */
    public final XRefreshLayout m9774r() {
        XRefreshLayout xRefreshLayout = this.f30265j;
        if (xRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refresh_layout");
        }
        return xRefreshLayout;
    }

    /* renamed from: a */
    public final void m9777a(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkParameterIsNotNull(recyclerView, "<set-?>");
        this.f30266k = recyclerView;
    }

    @NotNull
    /* renamed from: s */
    public final RecyclerView m9773s() {
        RecyclerView recyclerView = this.f30266k;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recycler_view");
        }
        return recyclerView;
    }

    /* renamed from: a */
    public final void m9775a(@Nullable LouFengDetailModel louFengDetailModel) {
        this.f30267m = louFengDetailModel;
    }

    @Nullable
    /* renamed from: t */
    public final LouFengDetailModel m9772t() {
        return this.f30267m;
    }

    /* compiled from: LouFengDetailServiceFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/LouFengDetailServiceFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/focus_on/LouFengDetailServiceFragment;", "louFengDetailModel", "Lcom/niming/weipa/model/LouFengDetailModel;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.s$a */
    /* loaded from: classes2.dex */
    public static final class C5650a {
        private C5650a() {
        }

        public /* synthetic */ C5650a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final LouFengDetailServiceFragment m9768a(@NotNull LouFengDetailModel louFengDetailModel) {
            Intrinsics.checkParameterIsNotNull(louFengDetailModel, "louFengDetailModel");
            LouFengDetailServiceFragment sVar = new LouFengDetailServiceFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("louFengDetailModel", louFengDetailModel);
            sVar.setArguments(bundle);
            return sVar;
        }
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.mo6934a(view);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("louFengDetailModel") : null;
        if (serializable != null) {
            this.f30267m = (LouFengDetailModel) serializable;
            View findViewById = view.findViewById(R.id.refresh_layout);
            Intrinsics.checkExpressionValueIsNotNull(findViewById, "view.findViewById(R.id.refresh_layout)");
            this.f30265j = (XRefreshLayout) findViewById;
            View findViewById2 = view.findViewById(R.id.recycler_view);
            Intrinsics.checkExpressionValueIsNotNull(findViewById2, "view.findViewById(R.id.recycler_view)");
            this.f30266k = (RecyclerView) findViewById2;
            m9770v();
            m9769w();
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.LouFengDetailModel");
    }

    /* renamed from: v */
    private final void m9770v() {
        XRefreshLayout xRefreshLayout = this.f30265j;
        if (xRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refresh_layout");
        }
        xRefreshLayout.mo5865N(false);
        XRefreshLayout xRefreshLayout2 = this.f30265j;
        if (xRefreshLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refresh_layout");
        }
        xRefreshLayout2.mo5864O(false);
    }

    /* renamed from: w */
    private final void m9769w() {
        RecyclerView recyclerView = this.f30266k;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recycler_view");
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(this.f28719c));
        Activity activity = this.f28719c;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        LouFengDetailChildAdapter sVar = new LouFengDetailChildAdapter(activity);
        RecyclerView recyclerView2 = this.f30266k;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recycler_view");
        }
        recyclerView2.setAdapter(sVar);
        sVar.add(this.f30267m);
    }
}
