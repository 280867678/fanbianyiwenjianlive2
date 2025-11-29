package com.seven.movie.commonservice.update.service;

public interface UpgradeListener {
    void callView(UpgradeViewCallback upgradeViewCallback);

    void onGoWebsite();

    void onInstallApk();

    void onStartDownload();
}
