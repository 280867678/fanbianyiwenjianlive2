package com.niming.weipa.p298ui.focus_on.widget;

import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.binder.QuickItemBinder;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.niming.weipa.model.CityModel;
import com.wechat.gogogo_0423.R;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CityChooseBindView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J(\u0010\u0011\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0010H\u0016J)\u0010\u0015\u001a\u00020\n2!\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005R+\u0010\u0004\u001a\u001f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/widget/CityChooseBindView;", "Lcom/chad/library/adapter/base/binder/QuickItemBinder;", "Lcom/niming/weipa/model/CityModel;", "()V", "methond", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "city", "", "convert", "holder", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "data", "getLayoutId", "", "onClick", "view", "Landroid/view/View;", "position", "onItemClick", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.f  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class CityChooseBindView extends QuickItemBinder<CityModel> {

    /* renamed from: a */
    private Function1<? super String, Unit> f30452a;

    @Override // com.chad.library.adapter.base.binder.QuickItemBinder
    /* renamed from: h */
    public int mo6120h() {
        return R.layout.item_view_city2;
    }

    /* renamed from: a */
    public void mo6125a(@NotNull BaseViewHolder holder, @NotNull CityModel data) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(data, "data");
        TextView textView = (TextView) holder.getView(R.id.tvCityName);
        textView.setText(data.getName());
        textView.setSelected(data.isSelected());
    }

    /* renamed from: a */
    public void mo7866a(@NotNull BaseViewHolder holder, @NotNull View view, @NotNull CityModel data, int i) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(view, "view");
        Intrinsics.checkParameterIsNotNull(data, "data");
        super.mo7866a((CityChooseBindView) holder, view, (View) data, i);
        for (Object obj : m27145c().m27247b()) {
            if (obj != null) {
                ((CityModel) obj).setSelected(false);
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.CityModel");
            }
        }
        data.setSelected(true);
        m27145c().notifyDataSetChanged();
        Function1<? super String, Unit> function1 = this.f30452a;
        if (function1 != null) {
            String name = data.getName();
            Intrinsics.checkExpressionValueIsNotNull(name, "data.name");
            function1.invoke(name);
        }
    }

    /* renamed from: a */
    public final void m9455a(@NotNull Function1<? super String, Unit> methond) {
        Intrinsics.checkParameterIsNotNull(methond, "methond");
        this.f30452a = methond;
    }
}
