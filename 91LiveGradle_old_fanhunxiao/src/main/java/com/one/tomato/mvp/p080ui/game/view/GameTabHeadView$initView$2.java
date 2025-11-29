package com.one.tomato.mvp.p080ui.game.view;

import android.content.Context;
import android.view.View;
import com.one.tomato.p083ui.recharge.RechargeExGameActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.game.view.GameTabHeadView$initView$2 */
/* compiled from: GameTabHeadView.kt */
final class GameTabHeadView$initView$2 implements View.OnClickListener {
    final /* synthetic */ GameTabHeadView this$0;

    GameTabHeadView$initView$2(GameTabHeadView gameTabHeadView) {
        this.this$0 = gameTabHeadView;
    }

    public final void onClick(View view) {
        RechargeExGameActivity.Companion companion = RechargeExGameActivity.Companion;
        Context context = this.this$0.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        companion.startActivity(context);
    }
}
