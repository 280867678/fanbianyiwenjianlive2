package com.one.tomato.mvp.p080ui.game.view;

import android.content.Context;
import android.view.View;
import com.one.tomato.p083ui.recharge.RechargeActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.game.view.GameTabHeadView$initView$1 */
/* compiled from: GameTabHeadView.kt */
final class GameTabHeadView$initView$1 implements View.OnClickListener {
    final /* synthetic */ GameTabHeadView this$0;

    GameTabHeadView$initView$1(GameTabHeadView gameTabHeadView) {
        this.this$0 = gameTabHeadView;
    }

    public final void onClick(View view) {
        RechargeActivity.Companion companion = RechargeActivity.Companion;
        Context context = this.this$0.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        companion.startActivity(context);
    }
}
