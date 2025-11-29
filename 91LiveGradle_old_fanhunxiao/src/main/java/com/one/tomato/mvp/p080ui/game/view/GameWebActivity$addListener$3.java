package com.one.tomato.mvp.p080ui.game.view;

import android.view.View;
import android.webkit.WebView;
import com.one.tomato.R$id;

/* renamed from: com.one.tomato.mvp.ui.game.view.GameWebActivity$addListener$3 */
/* compiled from: GameWebActivity.kt */
final class GameWebActivity$addListener$3 implements View.OnClickListener {
    final /* synthetic */ GameWebActivity this$0;

    GameWebActivity$addListener$3(GameWebActivity gameWebActivity) {
        this.this$0 = gameWebActivity;
    }

    public final void onClick(View view) {
        GameWebActivity.access$switchBtn(this.this$0);
        ((WebView) this.this$0._$_findCachedViewById(R$id.webView)).reload();
    }
}
