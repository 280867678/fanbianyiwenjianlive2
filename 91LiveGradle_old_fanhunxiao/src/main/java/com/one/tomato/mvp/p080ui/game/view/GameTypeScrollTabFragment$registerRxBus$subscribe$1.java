package com.one.tomato.mvp.p080ui.game.view;

import com.one.tomato.entity.event.GameTabCilckEvent;
import p114io.reactivex.functions.Consumer;

/* renamed from: com.one.tomato.mvp.ui.game.view.GameTypeScrollTabFragment$registerRxBus$subscribe$1 */
/* compiled from: GameTypeScrollTabFragment.kt */
final class GameTypeScrollTabFragment$registerRxBus$subscribe$1<T> implements Consumer<GameTabCilckEvent> {
    final /* synthetic */ GameTypeScrollTabFragment this$0;

    GameTypeScrollTabFragment$registerRxBus$subscribe$1(GameTypeScrollTabFragment gameTypeScrollTabFragment) {
        this.this$0 = gameTypeScrollTabFragment;
    }

    public final void accept(GameTabCilckEvent gameTabCilckEvent) {
        GameTabHeadView access$getHeadView$p = GameTypeScrollTabFragment.access$getHeadView$p(this.this$0);
        if (access$getHeadView$p != null) {
            access$getHeadView$p.refreshLogin();
        }
    }
}
