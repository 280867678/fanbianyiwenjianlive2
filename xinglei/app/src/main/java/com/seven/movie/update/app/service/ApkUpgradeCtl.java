package com.seven.movie.update.app.service;

import android.app.Activity;
import android.os.Environment;
import com.common.use.util.StringUtils;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.PermissionUtil;
import com.seven.movie.commonres.R;
import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.commonservice.dialog.service.OnUpgradeListener;
import com.seven.movie.commonservice.systemsetting.bean.ApkUpgrade;
import com.seven.movie.commonservice.update.service.UpgradeViewCallback;
import com.seven.movie.update.app.service.DownloadRes;
import java.io.File;
import java.util.List;

/* loaded from: classes5.dex */
public class ApkUpgradeCtl implements OnUpgradeListener {
    public static final String FILE_NAME_APK = "nice-watch.apk";
    public static final String FILE_NAME_LIBRARY = "dependent-library.zip";
    public static final int UPGRADE_TYPE_ALL = 1;
    public static final int UPGRADE_TYPE_LIBRARY = 2;
    private ApkUpgrade apkUpgrade;
    private int upgradeType;
    private UpgradeViewCallback upgradeViewCallback;
    private int downloadTaskCount = 2;
    private int downloadFinishTask = 0;

    private void init() {
    }

    @Override // com.seven.movie.commonservice.dialog.service.OnUpgradeListener
    public void onCloseDialogClick() {
    }

    @Override // com.seven.movie.commonservice.dialog.service.OnUpgradeListener
    public void onRegisterClick() {
    }

    @Override // com.seven.movie.commonservice.dialog.service.OnUpgradeListener
    public void onUpdateCompleteClick() {
    }

    @Override // com.seven.movie.commonservice.dialog.service.OnUpgradeListener
    public void onUpdateDownloadClick() {
    }

    static /* synthetic */ int access$208(ApkUpgradeCtl apkUpgradeCtl) {
        int i = apkUpgradeCtl.downloadFinishTask;
        apkUpgradeCtl.downloadFinishTask = i + 1;
        return i;
    }

    public ApkUpgradeCtl(ApkUpgrade apkUpgrade, int i) {
        this.upgradeType = 1;
        this.apkUpgrade = apkUpgrade;
        this.upgradeType = i;
        init();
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

    private void downloadNewLibrary() {
        new DownloadRes("https://package-dev-1306888245.cos.ap-hongkong.myqcloud.com/package/zip/yqjjelgqaaww.zip", getDownloadPath(), "1.1.0", "4b4272b3945f43e424e57ad91bf7b852", "dependent-library.zip").download(new DownloadRes.DownloadCallback() { // from class: com.seven.movie.update.app.service.ApkUpgradeCtl.2
            @Override // com.seven.movie.update.app.service.DownloadRes.DownloadCallback
            public void onError(String str) {
            }

            @Override // com.seven.movie.update.app.service.DownloadRes.DownloadCallback
            public void onStart() {
            }

            @Override // com.seven.movie.update.app.service.DownloadRes.DownloadCallback
            public void onFinish(File file) {
                ApkUpgradeCtl.access$208(ApkUpgradeCtl.this);
                ApkUpgradeCtl.this.downloadApk();
            }

            @Override // com.seven.movie.update.app.service.DownloadRes.DownloadCallback
            public void onProgress(int i) {
                ApkUpgradeCtl.this.upgradeViewCallback.onProgress((i / ApkUpgradeCtl.this.downloadTaskCount) + 50);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void downloadApk() {
        new DownloadRes("https://apk.cqlora.com/package/android/63_yjgwwa_3.1.13.apk", getDownloadPath(), this.apkUpgrade.getApkVersion(), "047e652e4e37660951501fb1cb271ba4", FILE_NAME_APK).download(new DownloadRes.DownloadCallback() { // from class: com.seven.movie.update.app.service.ApkUpgradeCtl.3
            @Override // com.seven.movie.update.app.service.DownloadRes.DownloadCallback
            public void onError(String str) {
            }

            @Override // com.seven.movie.update.app.service.DownloadRes.DownloadCallback
            public void onStart() {
            }

            @Override // com.seven.movie.update.app.service.DownloadRes.DownloadCallback
            public void onFinish(File file) {
                ApkUpgradeCtl.this.upgradeViewCallback.showUpgradeViewStatus(3);
            }

            @Override // com.seven.movie.update.app.service.DownloadRes.DownloadCallback
            public void onProgress(int i) {
                ApkUpgradeCtl.this.upgradeViewCallback.onProgress((i / ApkUpgradeCtl.this.downloadTaskCount) + 50);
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

    public String getNewLibraryPath() {
        String soVersionNew = this.apkUpgrade.getSoVersionNew();
        if (StringUtils.isEmpty(soVersionNew)) {
            return "";
        }
        String downloadPath = getDownloadPath();
        return downloadPath + File.separator + soVersionNew + File.separator + "dependent-library.zip";
    }

    private String getDownloadPath() {
        String string = AppManager.getAppManager().getTopActivity().getResources().getString(R.string.apk_dir_name);
        return Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + string;
    }

    public void setUpgradeViewCallback(UpgradeViewCallback upgradeViewCallback) {
        this.upgradeViewCallback = upgradeViewCallback;
    }

    @Override // com.seven.movie.commonservice.dialog.service.OnUpgradeListener
    public void callView(UpgradeViewCallback upgradeViewCallback) {
        this.upgradeViewCallback = upgradeViewCallback;
    }
}
