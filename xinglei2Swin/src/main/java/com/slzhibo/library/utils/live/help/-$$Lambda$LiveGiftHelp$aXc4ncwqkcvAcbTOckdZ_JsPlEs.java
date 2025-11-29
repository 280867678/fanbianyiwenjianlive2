package com.slzhibo.library.utils.live.help;

import com.slzhibo.library.model.GiftItemEntity;
import com.slzhibo.library.ui.view.gift.GiftAnimModel;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$LiveGiftHelp$aXc4ncwqkcvAcbTOckdZ_JsPlEs implements Runnable {
    private final /* synthetic */ LiveGiftHelp f$0;
    private final /* synthetic */ GiftAnimModel f$1;
    private final /* synthetic */ GiftItemEntity f$2;

    public /* synthetic */ -$$Lambda$LiveGiftHelp$aXc4ncwqkcvAcbTOckdZ_JsPlEs(LiveGiftHelp liveGiftHelp, GiftAnimModel giftAnimModel, GiftItemEntity giftItemEntity) {
        this.f$0 = liveGiftHelp;
        this.f$1 = giftAnimModel;
        this.f$2 = giftItemEntity;
    }

    public final void run() {
        this.f$0.lambda$playMySelfAnimGift$1$LiveGiftHelp(this.f$1, this.f$2);
    }
}
