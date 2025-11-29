package com.seven.movie.commonservice.update.service;

/* loaded from: classes10.dex */
public interface UpgradeListener {
    void callView(UpgradeViewCallback upgradeViewCallback);

    void onGoWebsite();

    void onInstallApk();

    void onStartDownload();
}
