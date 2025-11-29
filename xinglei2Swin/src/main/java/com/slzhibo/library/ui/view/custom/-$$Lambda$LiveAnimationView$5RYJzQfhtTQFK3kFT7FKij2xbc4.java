package com.slzhibo.library.ui.view.custom;

import com.slzhibo.library.model.GiftItemEntity;
import io.reactivex.functions.Function;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$LiveAnimationView$5RYJzQfhtTQFK3kFT7FKij2xbc4 implements Function {
    private final /* synthetic */ LiveAnimationView f$0;
    private final /* synthetic */ GiftItemEntity f$1;

    public /* synthetic */ -$$Lambda$LiveAnimationView$5RYJzQfhtTQFK3kFT7FKij2xbc4(LiveAnimationView liveAnimationView, GiftItemEntity giftItemEntity) {
        this.f$0 = liveAnimationView;
        this.f$1 = giftItemEntity;
    }

    public final Object apply(Object obj) {
        return this.f$0.lambda$loadLocalGiftAnim$0$LiveAnimationView(this.f$1, (Boolean) obj);
    }
}
