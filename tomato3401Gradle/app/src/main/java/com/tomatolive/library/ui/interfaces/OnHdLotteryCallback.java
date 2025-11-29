package com.tomatolive.library.ui.interfaces;

import com.tomatolive.library.model.GiftDownloadItemEntity;

/* loaded from: classes4.dex */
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
