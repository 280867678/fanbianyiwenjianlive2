package com.niming.weipa.ui.focus_on.widget;

import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.v.c;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.niming.weipa.model.CityModel;
import com.wechat.zeroone_twenty_five_0125.R;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CityChooseBindView.kt */
/* loaded from: classes2.dex */
public final class f extends c<CityModel> {
    private Function1<? super String, Unit> e;

    @Override // com.chad.library.adapter.base.v.c
    public int h() {
        return R.layout.item_view_city2;
    }

    public void a(@NotNull BaseViewHolder holder, @NotNull CityModel data) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(data, "data");
        TextView textView = (TextView) holder.getView(R.id.tvCityName);
        textView.setText(data.getName());
        textView.setSelected(data.isSelected());
    }

    /* renamed from: a */
    public void c(@NotNull BaseViewHolder holder, @NotNull View view, @NotNull CityModel data, int i) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(view, "view");
        Intrinsics.checkParameterIsNotNull(data, "data");
        super.c(holder, view, data, i);
        for (Object obj : a().getData()) {
            if (obj != null) {
                ((CityModel) obj).setSelected(false);
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.CityModel");
            }
        }
        data.setSelected(true);
        a().notifyDataSetChanged();
        Function1<? super String, Unit> function1 = this.e;
        if (function1 != null) {
            String name = data.getName();
            Intrinsics.checkExpressionValueIsNotNull(name, "data.name");
            function1.invoke(name);
        }
    }

    public final void a(@NotNull Function1<? super String, Unit> methond) {
        Intrinsics.checkParameterIsNotNull(methond, "methond");
        this.e = methond;
    }
}
