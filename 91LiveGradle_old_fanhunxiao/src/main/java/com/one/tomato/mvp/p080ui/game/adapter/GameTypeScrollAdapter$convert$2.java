package com.one.tomato.mvp.p080ui.game.adapter;

import android.view.View;
import com.one.tomato.entity.GameTypeData;
import kotlin.Unit;
import kotlin.jvm.functions.Functions;

/* renamed from: com.one.tomato.mvp.ui.game.adapter.GameTypeScrollAdapter$convert$2 */
/* compiled from: GameTypeScrollAdapter.kt */
final class GameTypeScrollAdapter$convert$2 implements View.OnClickListener {
    final /* synthetic */ GameTypeData $item;
    final /* synthetic */ GameTypeScrollAdapter this$0;

    GameTypeScrollAdapter$convert$2(GameTypeScrollAdapter gameTypeScrollAdapter, GameTypeData gameTypeData) {
        this.this$0 = gameTypeScrollAdapter;
        this.$item = gameTypeData;
    }

    public final void onClick(View view) {
        GameTypeScrollAdapter gameTypeScrollAdapter = this.this$0;
        gameTypeScrollAdapter.notifyItemRemoved(gameTypeScrollAdapter.getData().indexOf(this.$item));
        Functions access$getCallDeleteItem$p = GameTypeScrollAdapter.access$getCallDeleteItem$p(this.this$0);
        if (access$getCallDeleteItem$p != null) {
            Unit unit = (Unit) access$getCallDeleteItem$p.invoke();
        }
    }
}
