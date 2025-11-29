package com.slzhibo.library.p115ui.interfaces;

import com.slzhibo.library.model.GiftDownloadItemEntity;

/* renamed from: com.slzhibo.library.ui.interfaces.OnHdLotteryCallback */
/* loaded from: classes10.dex */
public interface OnHdLotteryCallback {
    void onBackLotteryVerifyListener();

    void onFloatingWindowClickListener();

    void onFloatingWindowCloseListener();

    void onJoinLotteryListener(GiftDownloadItemEntity giftDownloadItemEntity, String str);

    void onLotteryEndListener();

    void onOpenLotteryListener();

    void onOpenLotterySuccess(String str, String str2, String str3);

    void onStartLotteryVerifySuccess(String str);
}
