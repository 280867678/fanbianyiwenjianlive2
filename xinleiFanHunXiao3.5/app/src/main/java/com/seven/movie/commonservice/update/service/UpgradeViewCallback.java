package com.seven.movie.commonservice.update.service;

/* loaded from: classes10.dex */
public interface UpgradeViewCallback {
    public static final int DOWNLOADING = 2;
    public static final int DOWNLOAD_APK_MODIFY = 6;
    public static final int DOWNLOAD_COMPLETE = 3;
    public static final int DOWNLOAD_ERROR = 4;
    public static final int DOWNLOAD_INSTALL_APK = 5;
    public static final int DOWNLOAD_START = 1;

    /* renamed from: com.seven.movie.commonservice.update.service.UpgradeViewCallback$-CC  reason: invalid class name */
    /* loaded from: classes10.dex */
    public final /* synthetic */ class CC {
        public static void $default$dismissView(UpgradeViewCallback upgradeViewCallback) {
        }
    }

    void dismissView();

    boolean isViewShowing();

    void onProgress(int i);

    void showErrorMsg(String str);

    void showUpgradeViewStatus(int i);

    void showView();
}
