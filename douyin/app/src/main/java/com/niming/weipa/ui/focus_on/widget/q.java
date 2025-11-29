package com.niming.weipa.ui.focus_on.widget;

import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.v.c;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.niming.weipa.model.CityBean;
import com.wechat.zeroone_twenty_five_0125.R;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProvinceChooseBindView.kt */
/* loaded from: classes2.dex */
public final class q extends c<CityBean> {
    private Function1<? super CityBean, Unit> e;

    @Override // com.chad.library.adapter.base.v.c
    public int h() {
        return R.layout.item_view_city2;
    }

    public void a(@NotNull BaseViewHolder holder, @NotNull CityBean data) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(data, "data");
        TextView textView = (TextView) holder.getView(R.id.tvCityName);
        textView.setText(data.getProvince());
        textView.setSelected(data.isSelected());
    }

    /* renamed from: a */
    public void c(@NotNull BaseViewHolder holder, @NotNull View view, @NotNull CityBean data, int i) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(view, "view");
        Intrinsics.checkParameterIsNotNull(data, "data");
        super.c(holder, view, data, i);
        for (Object obj : a().getData()) {
            if (obj != null) {
                ((CityBean) obj).setSelected(false);
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.CityBean");
            }
        }
        data.setSelected(true);
        a().notifyDataSetChanged();
        Function1<? super CityBean, Unit> function1 = this.e;
        if (function1 != null) {
            function1.invoke(data);
        }
    }

    public final void a(@NotNull Function1<? super CityBean, Unit> methond) {
        Intrinsics.checkParameterIsNotNull(methond, "methond");
        this.e = methond;
    }
}
