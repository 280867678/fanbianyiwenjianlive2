package com.seven.movie.update.app.service;

import android.app.Activity;
import android.os.Environment;
import com.common.use.util.StringUtils;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.PermissionUtil;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.commonservice.dialog.service.NormalListener;
import com.seven.movie.commonservice.dialog.service.OnUpgradeListener;
import com.seven.movie.commonservice.systemsetting.bean.ApkUpgrade;
import com.seven.movie.commonservice.update.service.UpgradeViewCallback;
import com.seven.movie.update.app.service.DownloadRes;
import java.io.File;
import java.util.List;
import timber.log.Timber;

/* loaded from: classes5.dex */
public class ApkUpgradeCtl implements OnUpgradeListener {
    public static final String FILE_APK_DIR = "apk-dir";
    public static final String FILE_LIB_DIR = "lib-dir";
    public static final String FILE_NAME_APK = "nice-watch.apk";
    public static final String FILE_NAME_LIBRARY = "dependent-library.zip";
    public static final int UPGRADE_TYPE_ALL = 1;
    public static final int UPGRADE_TYPE_APK = 3;
    public static final int UPGRADE_TYPE_LIBRARY = 2;
    private ApkUpgrade apkUpgrade;
    private NormalListener normalListener;
    private int upgradeType;
    private UpgradeViewCallback upgradeViewCallback;
    private int downloadTaskCount = 2;
    private String downloadApkPath = "";

    public ApkUpgradeCtl(ApkUpgrade apkUpgrade, int i) {
        this.upgradeType = 1;
        this.apkUpgrade = apkUpgrade;
        this.upgradeType = i;
        init();
    }

    private void init() {
        if (this.upgradeType == 3) {
            this.downloadTaskCount = 1;
            Timber.tag("ApkUpgrade").mo18i("just upgrade apk.", new Object[0]);
        } else if (this.apkUpgrade.isUpgradeNewLibrary(ApkLibrary.getDownloadLibPath(), "dependent-library.zip")) {
            Timber.tag("ApkUpgrade").mo18i("need upgrade new library.", new Object[0]);
            this.downloadTaskCount = 2;
        } else {
            this.downloadTaskCount = 1;
            Timber.tag("ApkUpgrade").mo18i("just upgrade apk.", new Object[0]);
        }
    }

    public void download() {
        checkPermission(new BizCallback() { // from class: com.seven.movie.update.app.service.ApkUpgradeCtl.1
            @Override // com.seven.movie.commonservice.common.BizCallback
            public void onError() {
            }

            @Override // com.seven.movie.commonservice.common.BizCallback
            public /* synthetic */ void onError(int i) {
                BizCallback.CC.$default$onError(this, i);
            }

            @Override // com.seven.movie.commonservice.common.BizCallback
            public /* synthetic */ void onError(String str) {
                BizCallback.CC.$default$onError(this, str);
            }

            @Override // com.seven.movie.commonservice.common.BizCallback
            public /* synthetic */ void onProgress() {
                BizCallback.CC.$default$onProgress(this);
            }

            @Override // com.seven.movie.commonservice.common.BizCallback
            public /* synthetic */ void onSuccess(T t) {
                BizCallback.CC.$default$onSuccess(this, t);
            }

            @Override // com.seven.movie.commonservice.common.BizCallback
            public void onSuccess() {
                ApkUpgradeCtl.this.upgradeViewCallback.showUpgradeViewStatus(2);
                ApkUpgradeCtl.this.downloadApk();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void downloadNewLibrary() {
        if (this.downloadTaskCount == 1) {
            onUpdateCompleteClick();
        } else {
            new DownloadRes(this.apkUpgrade.getSoVersionNew(), ApkLibrary.getDownloadLibPath(), this.apkUpgrade.getSoVersionNew(), this.apkUpgrade.getSoZipMd5New(), "dependent-library.zip").download(new DownloadRes.DownloadCallback() { // from class: com.seven.movie.update.app.service.ApkUpgradeCtl.2
                @Override // com.seven.movie.update.app.service.DownloadRes.DownloadCallback
                public void onStart() {
                }

                @Override // com.seven.movie.update.app.service.DownloadRes.DownloadCallback
                public void onFinish(File file) {
                    ApkUpgradeCtl.this.onUpdateCompleteClick();
                }

                @Override // com.seven.movie.update.app.service.DownloadRes.DownloadCallback
                public void onProgress(int i) {
                    ApkUpgradeCtl.this.upgradeViewCallback.onProgress((i / ApkUpgradeCtl.this.downloadTaskCount) + 50);
                }

                @Override // com.seven.movie.update.app.service.DownloadRes.DownloadCallback
                public void onError(String str) {
                    ApkUpgradeCtl.this.upgradeViewCallback.showUpgradeViewStatus(4);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void downloadApk() {
        new DownloadRes(this.apkUpgrade.getApk(), getDownloadApkPath(), this.apkUpgrade.getApkVersion(), this.apkUpgrade.getApkMd5(), FILE_NAME_APK).download(new DownloadRes.DownloadCallback() { // from class: com.seven.movie.update.app.service.ApkUpgradeCtl.3
            @Override // com.seven.movie.update.app.service.DownloadRes.DownloadCallback
            public void onStart() {
            }

            @Override // com.seven.movie.update.app.service.DownloadRes.DownloadCallback
            public void onFinish(File file) {
                ApkUpgradeCtl.this.downloadApkPath = file.getAbsolutePath();
                ApkUpgradeCtl.this.downloadNewLibrary();
            }

            @Override // com.seven.movie.update.app.service.DownloadRes.DownloadCallback
            public void onProgress(int i) {
                ApkUpgradeCtl.this.upgradeViewCallback.onProgress(i / ApkUpgradeCtl.this.downloadTaskCount);
            }

            @Override // com.seven.movie.update.app.service.DownloadRes.DownloadCallback
            public void onError(String str) {
                ApkUpgradeCtl.this.upgradeViewCallback.showUpgradeViewStatus(4);
            }
        });
    }

    private void checkPermission(final BizCallback bizCallback) {
        final Activity topActivity = AppManager.getAppManager().getTopActivity();
        PermissionUtil.externalStorage(topActivity, new PermissionUtil.RequestPermission() { // from class: com.seven.movie.update.app.service.ApkUpgradeCtl.4
            @Override // com.jess.arms.utils.PermissionUtil.RequestPermission
            public void onRequestPermissionSuccess() {
                BizCallback bizCallback2 = bizCallback;
                if (bizCallback2 != null) {
                    bizCallback2.onSuccess();
                }
            }

            @Override // com.jess.arms.utils.PermissionUtil.RequestPermission
            public void onRequestPermissionFailure(List<String> list) {
                PermissionUtil.showPmsExternalStorage(topActivity);
                BizCallback bizCallback2 = bizCallback;
                if (bizCallback2 != null) {
                    bizCallback2.onError();
                }
            }
        });
    }

    public static String getDownloadApkPath() {
        String string = AppManager.getAppManager().getTopActivity().getResources().getString(C4053R.string.apk_dir_name);
        return Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + string + File.separator + FILE_APK_DIR;
    }

    @Override // com.seven.movie.commonservice.dialog.service.OnUpgradeListener
    public void onUpdateDownloadClick() {
        download();
    }

    @Override // com.seven.movie.commonservice.dialog.service.OnUpgradeListener
    public void onUpdateCompleteClick() {
        if (StringUtils.isNotEmpty(this.downloadApkPath)) {
            UpgradeViewCallback upgradeViewCallback = this.upgradeViewCallback;
            if (upgradeViewCallback != null) {
                upgradeViewCallback.showUpgradeViewStatus(5);
            }
            InstallApk installApk = new InstallApk();
            installApk.setInstallPath(this.downloadApkPath);
            installApk.install();
            return;
        }
        UpgradeViewCallback upgradeViewCallback2 = this.upgradeViewCallback;
        if (upgradeViewCallback2 != null) {
            upgradeViewCallback2.showUpgradeViewStatus(4);
        }
    }

    @Override // com.seven.movie.commonservice.dialog.service.OnUpgradeListener
    public void onCloseDialogClick() {
        UpgradeViewCallback upgradeViewCallback = this.upgradeViewCallback;
        if (upgradeViewCallback != null) {
            upgradeViewCallback.dismissView();
        }
        NormalListener normalListener = this.normalListener;
        if (normalListener != null) {
            normalListener.onClick();
        }
    }

    @Override // com.seven.movie.commonservice.dialog.service.OnUpgradeListener
    public void onRegisterClick() {
        StartActivityUtils.registerFromUpdate();
    }

    @Override // com.seven.movie.commonservice.dialog.service.OnUpgradeListener
    public void callView(UpgradeViewCallback upgradeViewCallback) {
        this.upgradeViewCallback = upgradeViewCallback;
    }

    public void setNormalListener(NormalListener normalListener) {
        this.normalListener = normalListener;
    }
}
