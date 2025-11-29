package com.one.tomato.mvp.p080ui.game.view;

import android.view.View;

/* renamed from: com.one.tomato.mvp.ui.game.view.GameWebActivity$addListener$4 */
/* compiled from: GameWebActivity.kt */
final class GameWebActivity$addListener$4 implements View.OnClickListener {
    final /* synthetic */ GameWebActivity this$0;

    GameWebActivity$addListener$4(GameWebActivity gameWebActivity) {
        this.this$0 = gameWebActivity;
    }

    public final void onClick(View view) {
        GameWebActivity.access$switchBtn(this.this$0);
        if (GameWebActivity.access$getRechargeAccount$p(this.this$0) != null) {
            GameWebActivity.access$showRechargeExGameDialog(this.this$0);
        }
    }
}
