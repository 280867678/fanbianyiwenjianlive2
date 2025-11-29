package com.niming.weipa.ui.focus_on.widget;

import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.v.c;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.niming.weipa.model.LabelModel;
import com.wechat.zeroone_twenty_five_0125.R;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CategoriesLabelItem.kt */
/* loaded from: classes2.dex */
public final class e extends c<LabelModel> {
    @Nullable
    private Function1<? super String, Unit> e;

    public final void b(@Nullable Function1<? super String, Unit> function1) {
        this.e = function1;
    }

    @Override // com.chad.library.adapter.base.v.c
    public int h() {
        return R.layout.item_view_categories_label;
    }

    @Nullable
    public final Function1<String, Unit> i() {
        return this.e;
    }

    public void a(@NotNull BaseViewHolder holder, @NotNull LabelModel data) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(data, "data");
        TextView textView = (TextView) holder.getView(R.id.tvLabel);
        textView.setText(data.getTitle());
        textView.setSelected(data.isSelected());
    }

    /* renamed from: a */
    public void c(@NotNull BaseViewHolder holder, @NotNull View view, @NotNull LabelModel data, int i) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(view, "view");
        Intrinsics.checkParameterIsNotNull(data, "data");
        super.c(holder, view, data, i);
        for (Object obj : a().getData()) {
            if (obj != null) {
                ((LabelModel) obj).setSelected(false);
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.LabelModel");
            }
        }
        data.setSelected(true);
        Function1<? super String, Unit> function1 = this.e;
        if (function1 != null) {
            String title = data.getTitle();
            Intrinsics.checkExpressionValueIsNotNull(title, "data.title");
            function1.invoke(title);
        }
        a().notifyDataSetChanged();
    }

    public final void a(@NotNull Function1<? super String, Unit> method) {
        Intrinsics.checkParameterIsNotNull(method, "method");
        this.e = method;
    }
}
