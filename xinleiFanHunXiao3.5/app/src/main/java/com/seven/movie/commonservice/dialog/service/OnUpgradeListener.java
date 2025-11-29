package com.seven.movie.commonservice.dialog.service;

import com.seven.movie.commonservice.update.service.UpgradeViewCallback;

/* loaded from: classes10.dex */
public interface OnUpgradeListener {
    void callView(UpgradeViewCallback upgradeViewCallback);

    void onCloseDialogClick();

    void onRegisterClick();

    void onUpdateCompleteClick();

    void onUpdateDownloadClick();
}
