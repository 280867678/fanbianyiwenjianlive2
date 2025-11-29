package com.niming.weipa.p298ui.focus_on.widget;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.SizeUtils;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.RecommendBinderModel;
import com.niming.weipa.model.RecommendModel;
import com.niming.weipa.p298ui.focus_on.adapter.VipTypeTopAdAdapter;
import com.niming.weipa.widget.SpaceViewItemLine;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Ad2VipTypeScrollItemView2.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0002H\u0016R\u001a\u0010\b\u001a\u00020\tX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006 "}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/widget/Ad2VipTypeScrollItemView2;", "Lcom/niming/weipa/ui/focus_on/widget/BaseViewHolderViewHolder;", "Lcom/niming/weipa/model/RecommendBinderModel;", "context", "Landroid/content/Context;", "view", "Landroid/view/View;", "(Landroid/content/Context;Landroid/view/View;)V", "adapter", "Lcom/niming/weipa/ui/focus_on/adapter/VipTypeTopAdAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/VipTypeTopAdAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/VipTypeTopAdAdapter;)V", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "data", "Lcom/niming/weipa/model/RecommendModel;", "getData", "()Lcom/niming/weipa/model/RecommendModel;", "setData", "(Lcom/niming/weipa/model/RecommendModel;)V", "getView", "()Landroid/view/View;", "setView", "(Landroid/view/View;)V", "initRecyclerView", "", "update", "t", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.b  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class Ad2VipTypeScrollItemView2 extends BaseViewHolderViewHolder<RecommendBinderModel> {
    @NotNull

    /* renamed from: a */
    public RecommendModel f30444a;
    @NotNull

    /* renamed from: b */
    public VipTypeTopAdAdapter f30445b;
    @NotNull

    /* renamed from: c */
    private Context f30446c;
    @NotNull

    /* renamed from: d */
    private View f30447d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ad2VipTypeScrollItemView2(@NotNull Context context, @NotNull View view) {
        super(view);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(view, "view");
        this.f30446c = context;
        this.f30447d = view;
        m9471e();
    }

    /* renamed from: a */
    public final void m9479a(@NotNull Context context) {
        Intrinsics.checkParameterIsNotNull(context, "<set-?>");
        this.f30446c = context;
    }

    /* renamed from: a */
    public final void m9478a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "<set-?>");
        this.f30447d = view;
    }

    @NotNull
    /* renamed from: c */
    public final Context m9473c() {
        return this.f30446c;
    }

    @NotNull
    /* renamed from: d */
    public final View m9472d() {
        return this.f30447d;
    }

    @NotNull
    /* renamed from: a */
    public final RecommendModel m9480a() {
        RecommendModel recommendModel = this.f30444a;
        if (recommendModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        return recommendModel;
    }

    /* renamed from: a */
    public final void m9476a(@NotNull RecommendModel recommendModel) {
        Intrinsics.checkParameterIsNotNull(recommendModel, "<set-?>");
        this.f30444a = recommendModel;
    }

    /* renamed from: a */
    public final void m9475a(@NotNull VipTypeTopAdAdapter adVar) {
        Intrinsics.checkParameterIsNotNull(adVar, "<set-?>");
        this.f30445b = adVar;
    }

    @NotNull
    /* renamed from: b */
    public final VipTypeTopAdAdapter m9474b() {
        VipTypeTopAdAdapter adVar = this.f30445b;
        if (adVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return adVar;
    }

    /* renamed from: e */
    private final void m9471e() {
        this.f30445b = new VipTypeTopAdAdapter(this.f30446c);
        View itemView = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
        RecyclerView recyclerView = (RecyclerView) itemView.findViewById(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "itemView.recyclerView");
        VipTypeTopAdAdapter adVar = this.f30445b;
        if (adVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView.setAdapter(adVar);
        View itemView2 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView2, "itemView");
        RecyclerView recyclerView2 = (RecyclerView) itemView2.findViewById(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "itemView.recyclerView");
        recyclerView2.setLayoutManager(new LinearLayoutManager(this.f30446c, 0, false));
        SpaceViewItemLine fVar = new SpaceViewItemLine(SizeUtils.m30309a(8.0f));
        fVar.m6066a(false);
        fVar.m6065b(false);
        View itemView3 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView3, "itemView");
        ((RecyclerView) itemView3.findViewById(C5205R.C5207id.recyclerView)).addItemDecoration(fVar);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo7858a(@NotNull RecommendBinderModel t) {
        Intrinsics.checkParameterIsNotNull(t, "t");
        RecommendModel recommendModel = t.getRecommendModel();
        Intrinsics.checkExpressionValueIsNotNull(recommendModel, "t.recommendModel");
        this.f30444a = recommendModel;
        RecommendModel recommendModel2 = this.f30444a;
        if (recommendModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        if (recommendModel2.getAd_2_data() != null) {
            RecommendModel recommendModel3 = this.f30444a;
            if (recommendModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("data");
            }
            if (recommendModel3.getAd_2_data().size() != 0) {
                VipTypeTopAdAdapter adVar = this.f30445b;
                if (adVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                }
                RecommendModel recommendModel4 = this.f30444a;
                if (recommendModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("data");
                }
                adVar.replaceAll(recommendModel4.getAd_2_data());
                return;
            }
        }
        View itemView = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
        RecyclerView recyclerView = (RecyclerView) itemView.findViewById(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "itemView.recyclerView");
        recyclerView.setVisibility(8);
    }
}
