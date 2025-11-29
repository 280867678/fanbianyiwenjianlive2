package com.niming.weipa.ui.focus_on;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.model.LouFengDetailModel;
import com.wechat.zeroone_twenty_five_0125.R;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LouFengDetailServiceFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u0018H\u0002J\u0010\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0012\u0010\u001d\u001a\u00020\u00182\b\u0010\u001e\u001a\u0004\u0018\u00010\u001cH\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/niming/weipa/ui/focus_on/LouFengDetailServiceFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "louFengDetailModel", "Lcom/niming/weipa/model/LouFengDetailModel;", "getLouFengDetailModel", "()Lcom/niming/weipa/model/LouFengDetailModel;", "setLouFengDetailModel", "(Lcom/niming/weipa/model/LouFengDetailModel;)V", "recycler_view", "Landroidx/recyclerview/widget/RecyclerView;", "getRecycler_view", "()Landroidx/recyclerview/widget/RecyclerView;", "setRecycler_view", "(Landroidx/recyclerview/widget/RecyclerView;)V", "refresh_layout", "Lcom/niming/framework/widget/XRefreshLayout;", "getRefresh_layout", "()Lcom/niming/framework/widget/XRefreshLayout;", "setRefresh_layout", "(Lcom/niming/framework/widget/XRefreshLayout;)V", "getViewRes", "", "initRecylerView", "", "initRefreash", "initView", "view", "Landroid/view/View;", "onClick", "v", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class s extends com.niming.weipa.base.a {
    public static final a F0 = new a(null);
    @NotNull
    public XRefreshLayout B0;
    @NotNull
    public RecyclerView C0;
    @Nullable
    private LouFengDetailModel D0;
    private HashMap E0;

    /* compiled from: LouFengDetailServiceFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @NotNull
        public final s a(@NotNull LouFengDetailModel louFengDetailModel) {
            Intrinsics.checkParameterIsNotNull(louFengDetailModel, "louFengDetailModel");
            s sVar = new s();
            Bundle bundle = new Bundle();
            bundle.putSerializable("louFengDetailModel", louFengDetailModel);
            sVar.setArguments(bundle);
            return sVar;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final void x() {
        RecyclerView recyclerView = this.C0;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recycler_view");
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(this.q0));
        Activity activity = this.q0;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        com.niming.weipa.ui.focus_on.adapter.s sVar = new com.niming.weipa.ui.focus_on.adapter.s(activity);
        RecyclerView recyclerView2 = this.C0;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recycler_view");
        }
        recyclerView2.setAdapter(sVar);
        sVar.add(this.D0);
    }

    private final void y() {
        XRefreshLayout xRefreshLayout = this.B0;
        if (xRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refresh_layout");
        }
        xRefreshLayout.s(false);
        XRefreshLayout xRefreshLayout2 = this.B0;
        if (xRefreshLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refresh_layout");
        }
        xRefreshLayout2.h(false);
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

    public final void a(@NotNull XRefreshLayout xRefreshLayout) {
        Intrinsics.checkParameterIsNotNull(xRefreshLayout, "<set-?>");
        this.B0 = xRefreshLayout;
    }

    @Override // com.niming.framework.base.f
    public int getViewRes() {
        return R.layout.fragment_only_recycleview;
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

    @Nullable
    public final LouFengDetailModel u() {
        return this.D0;
    }

    @NotNull
    public final RecyclerView v() {
        RecyclerView recyclerView = this.C0;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recycler_view");
        }
        return recyclerView;
    }

    @NotNull
    public final XRefreshLayout w() {
        XRefreshLayout xRefreshLayout = this.B0;
        if (xRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refresh_layout");
        }
        return xRefreshLayout;
    }

    public final void a(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkParameterIsNotNull(recyclerView, "<set-?>");
        this.C0 = recyclerView;
    }

    public final void a(@Nullable LouFengDetailModel louFengDetailModel) {
        this.D0 = louFengDetailModel;
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.a(view);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("louFengDetailModel") : null;
        if (serializable != null) {
            this.D0 = (LouFengDetailModel) serializable;
            View findViewById = view.findViewById(R.id.refresh_layout);
            Intrinsics.checkExpressionValueIsNotNull(findViewById, "view.findViewById(R.id.refresh_layout)");
            this.B0 = (XRefreshLayout) findViewById;
            View findViewById2 = view.findViewById(R.id.recycler_view);
            Intrinsics.checkExpressionValueIsNotNull(findViewById2, "view.findViewById(R.id.recycler_view)");
            this.C0 = (RecyclerView) findViewById2;
            y();
            x();
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.LouFengDetailModel");
    }
}
