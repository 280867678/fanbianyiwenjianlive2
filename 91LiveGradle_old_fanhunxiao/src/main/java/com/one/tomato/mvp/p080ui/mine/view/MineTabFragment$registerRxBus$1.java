package com.one.tomato.mvp.p080ui.mine.view;

import com.one.tomato.entity.event.LookTimeBeanEvent;
import p114io.reactivex.functions.Consumer;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.mine.view.MineTabFragment$registerRxBus$1 */
/* compiled from: MineTabFragment.kt */
public final class MineTabFragment$registerRxBus$1<T> implements Consumer<LookTimeBeanEvent> {
    final /* synthetic */ MineTabFragment this$0;

    MineTabFragment$registerRxBus$1(MineTabFragment mineTabFragment) {
        this.this$0 = mineTabFragment;
    }

    public final void accept(LookTimeBeanEvent lookTimeBeanEvent) {
        this.this$0.updateLookTimes();
    }
}
