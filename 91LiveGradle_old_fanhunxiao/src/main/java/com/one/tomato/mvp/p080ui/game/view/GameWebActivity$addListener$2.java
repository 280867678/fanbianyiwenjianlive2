package com.one.tomato.mvp.p080ui.game.view;

import android.view.View;

/* renamed from: com.one.tomato.mvp.ui.game.view.GameWebActivity$addListener$2 */
/* compiled from: GameWebActivity.kt */
final class GameWebActivity$addListener$2 implements View.OnClickListener {
    final /* synthetic */ GameWebActivity this$0;

    GameWebActivity$addListener$2(GameWebActivity gameWebActivity) {
        this.this$0 = gameWebActivity;
    }

    public final void onClick(View view) {
        GameWebActivity.access$switchBtn(this.this$0);
        this.this$0.onBackPressed();
    }
}
