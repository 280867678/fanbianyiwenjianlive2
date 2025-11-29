package com.niming.weipa.widget;

import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.view.View;
import com.niming.weipa.ui.discovered.model.DiscoverRecommendModel;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MyClickableSpan.kt */
/* loaded from: classes2.dex */
public class c extends ClickableSpan {
    @NotNull
    private DiscoverRecommendModel.DataBean o0;

    public c(@NotNull DiscoverRecommendModel.DataBean dateBean) {
        Intrinsics.checkParameterIsNotNull(dateBean, "dateBean");
        this.o0 = dateBean;
    }

    @NotNull
    public final DiscoverRecommendModel.DataBean a() {
        return this.o0;
    }

    @Override // android.text.style.CharacterStyle
    @NotNull
    public CharacterStyle getUnderlying() {
        CharacterStyle underlying = super.getUnderlying();
        Intrinsics.checkExpressionValueIsNotNull(underlying, "super.getUnderlying()");
        return underlying;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(@NotNull View widget) {
        Intrinsics.checkParameterIsNotNull(widget, "widget");
    }

    public final void a(@NotNull DiscoverRecommendModel.DataBean dataBean) {
        Intrinsics.checkParameterIsNotNull(dataBean, "<set-?>");
        this.o0 = dataBean;
    }
}
