package com.niming.weipa.widget;

import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.view.View;
import com.niming.weipa.p298ui.discovered.model.DiscoverRecommendModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MyClickableSpan.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u000e"}, m3940d2 = {"Lcom/niming/weipa/widget/MyClickableSpan;", "Landroid/text/style/ClickableSpan;", "dateBean", "Lcom/niming/weipa/ui/discovered/model/DiscoverRecommendModel$DataBean;", "(Lcom/niming/weipa/ui/discovered/model/DiscoverRecommendModel$DataBean;)V", "getDateBean", "()Lcom/niming/weipa/ui/discovered/model/DiscoverRecommendModel$DataBean;", "setDateBean", "getUnderlying", "Landroid/text/style/CharacterStyle;", "onClick", "", "widget", "Landroid/view/View;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.widget.c  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public class MyClickableSpan extends ClickableSpan {
    @NotNull

    /* renamed from: a */
    private DiscoverRecommendModel.DataBean f33091a;

    @Override // android.text.style.ClickableSpan
    public void onClick(@NotNull View widget) {
        Intrinsics.checkParameterIsNotNull(widget, "widget");
    }

    public MyClickableSpan(@NotNull DiscoverRecommendModel.DataBean dateBean) {
        Intrinsics.checkParameterIsNotNull(dateBean, "dateBean");
        this.f33091a = dateBean;
    }

    @NotNull
    /* renamed from: a */
    public final DiscoverRecommendModel.DataBean m6071a() {
        return this.f33091a;
    }

    /* renamed from: a */
    public final void m6070a(@NotNull DiscoverRecommendModel.DataBean dataBean) {
        Intrinsics.checkParameterIsNotNull(dataBean, "<set-?>");
        this.f33091a = dataBean;
    }

    @Override // android.text.style.CharacterStyle
    @NotNull
    public CharacterStyle getUnderlying() {
        CharacterStyle underlying = super.getUnderlying();
        Intrinsics.checkExpressionValueIsNotNull(underlying, "super.getUnderlying()");
        return underlying;
    }
}
