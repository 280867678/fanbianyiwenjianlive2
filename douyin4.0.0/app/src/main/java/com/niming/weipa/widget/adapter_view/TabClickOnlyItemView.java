package com.niming.weipa.widget.adapter_view;

import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.binder.QuickItemBinder;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.niming.weipa.model.TabClickItemModel;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TabClickOnlyItemView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0002H\u0016J\b\u0010\u001b\u001a\u00020\u0004H\u0016J(\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0004H\u0016J)\u0010\u001f\u001a\u00020\u00122!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\u000eR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR5\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00120\u000eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006 "}, m3940d2 = {"Lcom/niming/weipa/widget/adapter_view/TabClickOnlyItemView;", "Lcom/chad/library/adapter/base/binder/QuickItemBinder;", "Lcom/niming/weipa/model/TabClickItemModel;", "customTabTextLayoutId", "", "customTabTextViewId", "(II)V", "getCustomTabTextLayoutId", "()I", "setCustomTabTextLayoutId", "(I)V", "getCustomTabTextViewId", "setCustomTabTextViewId", "method", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "position", "", "getMethod", "()Lkotlin/jvm/functions/Function1;", "setMethod", "(Lkotlin/jvm/functions/Function1;)V", "convert", "holder", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "data", "getLayoutId", "onChildClick", "view", "Landroid/view/View;", "setOnItemClick", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.widget.adapter_view.a  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class TabClickOnlyItemView extends QuickItemBinder<TabClickItemModel> {
    @NotNull

    /* renamed from: a */
    public Function1<? super Integer, Unit> f33039a;

    /* renamed from: b */
    private int f33040b;

    /* renamed from: c */
    private int f33041c;

    public TabClickOnlyItemView(int i, int i2) {
        this.f33040b = i;
        this.f33041c = i2;
        m27150a(this.f33041c);
    }

    /* renamed from: a */
    public final void m6128a(int i) {
        this.f33040b = i;
    }

    /* renamed from: b */
    public final void m6123b(int i) {
        this.f33041c = i;
    }

    /* renamed from: j */
    public final int m6118j() {
        return this.f33040b;
    }

    /* renamed from: k */
    public final int m6117k() {
        return this.f33041c;
    }

    /* renamed from: a */
    public final void m6124a(@NotNull Function1<? super Integer, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(function1, "<set-?>");
        this.f33039a = function1;
    }

    @NotNull
    /* renamed from: i */
    public final Function1<Integer, Unit> m6119i() {
        Function1 function1 = this.f33039a;
        if (function1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("method");
        }
        return function1;
    }

    /* renamed from: a */
    public void mo6125a(@NotNull BaseViewHolder holder, @NotNull TabClickItemModel data) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(data, "data");
        TextView textView = (TextView) holder.getView(this.f33041c);
        textView.setText(data.getTitle());
        textView.setSelected(data.isSelected());
    }

    @Override // com.chad.library.adapter.base.binder.QuickItemBinder
    /* renamed from: h */
    public int mo6120h() {
        return this.f33040b;
    }

    /* renamed from: a */
    public void mo6121c(@NotNull BaseViewHolder holder, @NotNull View view, @NotNull TabClickItemModel data, int i) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(view, "view");
        Intrinsics.checkParameterIsNotNull(data, "data");
        super.mo6121c(holder, view, data, i);
        for (Object obj : m27145c().m27247b()) {
            if (obj != null) {
                TabClickItemModel tabClickItemModel = (TabClickItemModel) obj;
                tabClickItemModel.setSelected(Intrinsics.areEqual(tabClickItemModel, data));
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.TabClickItemModel");
            }
        }
        m27145c().notifyDataSetChanged();
        Function1<? super Integer, Unit> function1 = this.f33039a;
        if (function1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("method");
        }
        function1.invoke(Integer.valueOf(i));
    }

    /* renamed from: b */
    public final void m6122b(@NotNull Function1<? super Integer, Unit> method) {
        Intrinsics.checkParameterIsNotNull(method, "method");
        this.f33039a = method;
    }
}
