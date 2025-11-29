package com.one.tomato.mvp.p080ui.game.view;

import android.content.DialogInterface;

/* renamed from: com.one.tomato.mvp.ui.game.view.GameWebActivity$showRechargeExGameDialog$1 */
/* compiled from: GameWebActivity.kt */
final class GameWebActivity$showRechargeExGameDialog$1 implements DialogInterface.OnDismissListener {
    final /* synthetic */ GameWebActivity this$0;

    GameWebActivity$showRechargeExGameDialog$1(GameWebActivity gameWebActivity) {
        this.this$0 = gameWebActivity;
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        GameWebActivity.access$requestData(this.this$0);
    }
}
