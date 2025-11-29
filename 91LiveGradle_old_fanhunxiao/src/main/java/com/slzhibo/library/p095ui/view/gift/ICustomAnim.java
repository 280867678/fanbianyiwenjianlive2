package com.slzhibo.library.p095ui.view.gift;

import android.animation.AnimatorSet;
import android.view.View;

/* renamed from: com.slzhibo.library.ui.view.gift.ICustomAnim */
public interface ICustomAnim {
    AnimatorSet comboAnim(GiftFrameLayout giftFrameLayout, View view, boolean z);

    AnimatorSet endAnim(GiftFrameLayout giftFrameLayout, View view);

    AnimatorSet startAnim(GiftFrameLayout giftFrameLayout, View view);
}
