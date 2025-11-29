package com.one.tomato.mvp.p080ui.cinema.view;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Functions;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.cinema.view.CinemaHomeHeadView$initView$1 */
/* compiled from: CinemaHomeHeadView.kt */
public final class CinemaHomeHeadView$initView$1 implements View.OnClickListener {
    final /* synthetic */ CinemaHomeHeadView this$0;

    CinemaHomeHeadView$initView$1(CinemaHomeHeadView cinemaHomeHeadView) {
        this.this$0 = cinemaHomeHeadView;
    }

    public final void onClick(View view) {
        Functions<Unit> callNoData = this.this$0.getCallNoData();
        if (callNoData != null) {
            callNoData.invoke();
        }
    }
}
