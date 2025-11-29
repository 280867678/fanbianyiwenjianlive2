package com.niming.weipa.ui.focus_on.widget;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.z0;
import com.niming.weipa.R;
import com.niming.weipa.model.RecommendBinderModel;
import com.niming.weipa.model.RecommendModel;
import com.niming.weipa.ui.focus_on.adapter.d0;
import com.niming.weipa.widget.f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Ad2VipTypeScrollItemView2.kt */
/* loaded from: classes2.dex */
public final class b extends d<RecommendBinderModel> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public RecommendModel f8699a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public d0 f8700b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private Context f8701c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private View f8702d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull Context context, @NotNull View view) {
        super(view);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(view, "view");
        this.f8701c = context;
        this.f8702d = view;
        e();
    }

    private final void e() {
        this.f8700b = new d0(this.f8701c);
        View itemView = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
        RecyclerView recyclerView = (RecyclerView) itemView.findViewById(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "itemView.recyclerView");
        d0 d0Var = this.f8700b;
        if (d0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView.setAdapter(d0Var);
        View itemView2 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView2, "itemView");
        RecyclerView recyclerView2 = (RecyclerView) itemView2.findViewById(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "itemView.recyclerView");
        recyclerView2.setLayoutManager(new LinearLayoutManager(this.f8701c, 0, false));
        f fVar = new f(z0.a(8.0f));
        fVar.b(false);
        fVar.d(false);
        View itemView3 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView3, "itemView");
        ((RecyclerView) itemView3.findViewById(R.id.recyclerView)).addItemDecoration(fVar);
    }

    public final void a(@NotNull Context context) {
        Intrinsics.checkParameterIsNotNull(context, "<set-?>");
        this.f8701c = context;
    }

    @NotNull
    public final Context b() {
        return this.f8701c;
    }

    @NotNull
    public final RecommendModel c() {
        RecommendModel recommendModel = this.f8699a;
        if (recommendModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        return recommendModel;
    }

    @NotNull
    public final View d() {
        return this.f8702d;
    }

    public final void a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "<set-?>");
        this.f8702d = view;
    }

    public final void a(@NotNull RecommendModel recommendModel) {
        Intrinsics.checkParameterIsNotNull(recommendModel, "<set-?>");
        this.f8699a = recommendModel;
    }

    @NotNull
    public final d0 a() {
        d0 d0Var = this.f8700b;
        if (d0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return d0Var;
    }

    public final void a(@NotNull d0 d0Var) {
        Intrinsics.checkParameterIsNotNull(d0Var, "<set-?>");
        this.f8700b = d0Var;
    }

    public void a(@NotNull RecommendBinderModel t) {
        Intrinsics.checkParameterIsNotNull(t, "t");
        RecommendModel recommendModel = t.getRecommendModel();
        Intrinsics.checkExpressionValueIsNotNull(recommendModel, "t.recommendModel");
        this.f8699a = recommendModel;
        RecommendModel recommendModel2 = this.f8699a;
        if (recommendModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        if (recommendModel2.getAd_2_data() != null) {
            RecommendModel recommendModel3 = this.f8699a;
            if (recommendModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("data");
            }
            if (recommendModel3.getAd_2_data().size() != 0) {
                d0 d0Var = this.f8700b;
                if (d0Var == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                }
                RecommendModel recommendModel4 = this.f8699a;
                if (recommendModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("data");
                }
                d0Var.replaceAll(recommendModel4.getAd_2_data());
                return;
            }
        }
        View itemView = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
        RecyclerView recyclerView = (RecyclerView) itemView.findViewById(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "itemView.recyclerView");
        recyclerView.setVisibility(8);
    }
}
