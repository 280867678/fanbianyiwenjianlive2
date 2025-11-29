package com.niming.weipa.p298ui.focus_on.widget;

import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.binder.QuickItemBinder;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.niming.weipa.model.LabelModel;
import com.wechat.gogogo_0423.R;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CategoriesLabelItem.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0002H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J(\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0014H\u0016J)\u0010\u0019\u001a\u00020\n2!\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005R7\u0010\u0004\u001a\u001f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001a"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/widget/CategoriesLabelItem;", "Lcom/chad/library/adapter/base/binder/QuickItemBinder;", "Lcom/niming/weipa/model/LabelModel;", "()V", "method", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "title", "", "getMethod", "()Lkotlin/jvm/functions/Function1;", "setMethod", "(Lkotlin/jvm/functions/Function1;)V", "convert", "holder", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "data", "getLayoutId", "", "onClick", "view", "Landroid/view/View;", "position", "onItemClick", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.e  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class CategoriesLabelItem extends QuickItemBinder<LabelModel> {
    @Nullable

    /* renamed from: a */
    private Function1<? super String, Unit> f30451a;

    @Override // com.chad.library.adapter.base.binder.QuickItemBinder
    /* renamed from: h */
    public int mo6120h() {
        return R.layout.item_view_categories_label;
    }

    /* renamed from: a */
    public final void m9460a(@Nullable Function1<? super String, Unit> function1) {
        this.f30451a = function1;
    }

    @Nullable
    /* renamed from: i */
    public final Function1<String, Unit> m9458i() {
        return this.f30451a;
    }

    /* renamed from: a */
    public void mo6125a(@NotNull BaseViewHolder holder, @NotNull LabelModel data) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(data, "data");
        TextView textView = (TextView) holder.getView(R.id.tvLabel);
        textView.setText(data.getTitle());
        textView.setSelected(data.isSelected());
    }

    /* renamed from: a */
    public void mo7866a(@NotNull BaseViewHolder holder, @NotNull View view, @NotNull LabelModel data, int i) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(view, "view");
        Intrinsics.checkParameterIsNotNull(data, "data");
        super.mo7866a((CategoriesLabelItem) holder, view, (View) data, i);
        for (Object obj : m27145c().m27247b()) {
            if (obj != null) {
                ((LabelModel) obj).setSelected(false);
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.LabelModel");
            }
        }
        data.setSelected(true);
        Function1<? super String, Unit> function1 = this.f30451a;
        if (function1 != null) {
            String title = data.getTitle();
            Intrinsics.checkExpressionValueIsNotNull(title, "data.title");
            function1.invoke(title);
        }
        m27145c().notifyDataSetChanged();
    }

    /* renamed from: b */
    public final void m9459b(@NotNull Function1<? super String, Unit> method) {
        Intrinsics.checkParameterIsNotNull(method, "method");
        this.f30451a = method;
    }
}
