package com.one.tomato.mvp.p080ui.game.view;

import android.support.p005v7.widget.RecyclerView;
import android.view.View;
import android.widget.RelativeLayout;
import com.one.tomato.R$id;
import com.one.tomato.utils.GameUtils;

/* renamed from: com.one.tomato.mvp.ui.game.view.GameTabHeadView$initGame$1 */
/* compiled from: GameTabHeadView.kt */
final class GameTabHeadView$initGame$1 implements View.OnClickListener {
    final /* synthetic */ GameTabHeadView this$0;

    GameTabHeadView$initGame$1(GameTabHeadView gameTabHeadView) {
        this.this$0 = gameTabHeadView;
    }

    public final void onClick(View view) {
        RelativeLayout relativeLayout = (RelativeLayout) this.this$0._$_findCachedViewById(R$id.relate_recent);
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        RecyclerView recyclerView = (RecyclerView) this.this$0._$_findCachedViewById(R$id.recycler_view_recent);
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        GameUtils.INSTANCE.deleteGameBean();
    }
}
