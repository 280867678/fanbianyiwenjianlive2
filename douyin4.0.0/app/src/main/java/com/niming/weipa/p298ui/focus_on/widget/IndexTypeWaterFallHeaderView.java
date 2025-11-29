package com.niming.weipa.p298ui.focus_on.widget;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.RecommendBinderModel;
import com.niming.weipa.model.RecommendModel;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: IndexTypeWaterFallHeaderView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0002H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/widget/IndexTypeWaterFallHeaderView;", "Lcom/niming/weipa/ui/focus_on/widget/BaseViewHolderViewHolder;", "Lcom/niming/weipa/model/RecommendBinderModel;", "context", "Landroid/content/Context;", "view", "Landroid/view/View;", "(Landroid/content/Context;Landroid/view/View;)V", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "getView", "()Landroid/view/View;", "setView", "(Landroid/view/View;)V", "update", "", "t", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.o  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class IndexTypeWaterFallHeaderView extends BaseViewHolderViewHolder<RecommendBinderModel> {
    @NotNull

    /* renamed from: a */
    private Context f30516a;
    @NotNull

    /* renamed from: b */
    private View f30517b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IndexTypeWaterFallHeaderView(@NotNull Context context, @NotNull View view) {
        super(view);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(view, "view");
        this.f30516a = context;
        this.f30517b = view;
    }

    @NotNull
    /* renamed from: a */
    public final Context m9329a() {
        return this.f30516a;
    }

    /* renamed from: a */
    public final void m9328a(@NotNull Context context) {
        Intrinsics.checkParameterIsNotNull(context, "<set-?>");
        this.f30516a = context;
    }

    /* renamed from: a */
    public final void m9327a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "<set-?>");
        this.f30517b = view;
    }

    @NotNull
    /* renamed from: b */
    public final View m9325b() {
        return this.f30517b;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo7858a(@NotNull RecommendBinderModel t) {
        Intrinsics.checkParameterIsNotNull(t, "t");
        RecommendModel recommendModel = t.getRecommendModel();
        Intrinsics.checkExpressionValueIsNotNull(recommendModel, "t.recommendModel");
        if (TextUtils.isEmpty(recommendModel.getTitle())) {
            View itemView = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
            itemView.setVisibility(8);
            View itemView2 = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView2, "itemView");
            ViewGroup.LayoutParams layoutParams = itemView2.getLayoutParams();
            if (layoutParams != null) {
                StaggeredGridLayoutManager.LayoutParams layoutParams2 = (StaggeredGridLayoutManager.LayoutParams) layoutParams;
                layoutParams2.height = 1;
                layoutParams2.topMargin = 0;
                View itemView3 = this.itemView;
                Intrinsics.checkExpressionValueIsNotNull(itemView3, "itemView");
                itemView3.setLayoutParams(layoutParams2);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
        }
        View itemView4 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView4, "itemView");
        itemView4.setVisibility(0);
        View itemView5 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView5, "itemView");
        TextView textView = (TextView) itemView5.findViewById(C5205R.C5207id.tvModelTitle);
        Intrinsics.checkExpressionValueIsNotNull(textView, "itemView.tvModelTitle");
        RecommendModel recommendModel2 = t.getRecommendModel();
        Intrinsics.checkExpressionValueIsNotNull(recommendModel2, "t.recommendModel");
        textView.setText(recommendModel2.getTitle());
    }
}
