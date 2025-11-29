package com.seven.movie.update.app.service;

import android.app.Activity;
import android.os.Environment;
import com.common.use.util.FileUtils;
import com.common.use.util.StringUtils;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.PermissionUtil;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.utils.WebViewUtils;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.commonservice.systemsetting.bean.ApkUpgrade;
import com.seven.movie.commonservice.update.service.UpgradeListener;
import com.seven.movie.commonservice.update.service.UpgradeViewCallback;
import com.seven.movie.hotfix.p081so.InstallLibrary;
import com.seven.movie.update.app.service.DownloadRes;
import com.vector.update_app.HttpManager;
import java.io.File;
import java.util.List;
import timber.log.Timber;

/* loaded from: classes5.dex */
public class ApkLibrary implements UpgradeListener {
    public static final int CHECK_CODE_DOWNLOAD_APK = 11;
    public static final int CHECK_CODE_DOWNLOAD_BOTH = 12;
    public static final int CHECK_CODE_DOWNLOAD_ZIP = 10;
    public static final int CHECK_CODE_MERGE_ERROR = 20;
    public static final int CHECK_CODE_SUCCESS = 1;
    public static final int CHECK_CODE_SUCCESS_INSTALL = 2;
    public static final String FILE_NAME_LIBRARY = "dependent-library.zip";
    private ApkUpgrade apkUpgrade;
    private int downloadType = 10;
    private String installPath;
    private BizCallback<String> mainBizCallback;
    private UpgradeViewCallback upgradeViewCallback;

    public ApkLibrary() {
    }

    public ApkLibrary(ApkUpgrade apkUpgrade) {
        this.apkUpgrade = apkUpgrade;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.seven.movie.update.app.service.ApkLibrary$1 */
    /* loaded from: classes5.dex */
    public class C57011 implements BizCallback {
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

        C57011() {
        }

        @Override // com.seven.movie.commonservice.common.BizCallback
        public void onSuccess() {
            ApkLibrary.this.checkDownloadLibrary(new BizCallback<String>() { // from class: com.seven.movie.update.app.service.ApkLibrary.1.1
                @Override // com.seven.movie.commonservice.common.BizCallback
                public /* synthetic */ void onError() {
                    BizCallback.CC.$default$onError(this);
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
                public /* synthetic */ void onSuccess() {
                    BizCallback.CC.$default$onSuccess(this);
                }

                public void onSuccess(String str) {
                    Timber.Tree tag = Timber.tag("ApkLib");
                    tag.mo18i("checkLibrary onSuccess:" + str, new Object[0]);
                    if (!StringUtils.isEmpty(str)) {
                        ApkLibrary.this.installPath = str;
                        ApkLibrary.this.onInstallApk();
                    } else if (ApkLibrary.this.mainBizCallback != null) {
                        ApkLibrary.this.mainBizCallback.onSuccess(str);
                    }
                }

                @Override // com.seven.movie.commonservice.common.BizCallback
                public void onError(int i) {
                    Timber.Tree tag = Timber.tag("ApkLib");
                    tag.mo18i("checkLibrary onError:" + i, new Object[0]);
                    if (i == 10) {
                        ApkLibrary.this.downloadType = 10;
                        if (ApkLibrary.this.upgradeViewCallback != null) {
                            AppManager.getAppManager().getTopActivity().runOnUiThread(new Runnable() { // from class: com.seven.movie.update.app.service.ApkLibrary.1.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    ApkLibrary.this.upgradeViewCallback.showView();
                                    ApkLibrary.this.upgradeViewCallback.showUpgradeViewStatus(1);
                                }
                            });
                        }
                    } else if (i == 11) {
                        ApkLibrary.this.downloadType = 11;
                        if (ApkLibrary.this.upgradeViewCallback != null) {
                            AppManager.getAppManager().getTopActivity().runOnUiThread(new Runnable() { // from class: com.seven.movie.update.app.service.ApkLibrary.1.1.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    ApkLibrary.this.mainBizCallback.onError(11);
                                }
                            });
                        }
                    }
                }
            });
        }
    }

    public void checkLibrary() {
        checkPermission(new C57011());
    }

    public void checkDownloadLibrary(final BizCallback<String> bizCallback) {
        if (this.apkUpgrade.isUseExternalLib()) {
            new InstallLibrary(getCurrentLibraryPath(), this.apkUpgrade.getSoZipMd5(), ApkUpgrade.getLibraryVersion()).checkLibrary(new BizCallback<Boolean>() { // from class: com.seven.movie.update.app.service.ApkLibrary.2
                @Override // com.seven.movie.commonservice.common.BizCallback
                public /* synthetic */ void onError() {
                    BizCallback.CC.$default$onError(this);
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
                    BizCallback bizCallback2 = bizCallback;
                    if (bizCallback2 != null) {
                        bizCallback2.onSuccess("");
                    }
                }

                @Override // com.seven.movie.commonservice.common.BizCallback
                public void onError(int i) {
                    BizCallback bizCallback2;
                    if (i == 10) {
                        BizCallback bizCallback3 = bizCallback;
                        if (bizCallback3 != null) {
                            bizCallback3.onError(10);
                        }
                    } else if (i == 11 && (bizCallback2 = bizCallback) != null) {
                        bizCallback2.onError(11);
                    }
                }
            });
        } else if (bizCallback != null) {
            bizCallback.onSuccess("");
        }
    }

    private void mergeApk(String str, BizCallback<String> bizCallback) {
        String currentApkPath = getCurrentApkPath();
        if (StringUtils.isEmpty(currentApkPath)) {
            if (bizCallback != null) {
                bizCallback.onError(11);
            }
        } else if (FileUtils.isFileExists(currentApkPath)) {
            if (this.apkUpgrade.getApkMd5().equalsIgnoreCase(FileUtils.getFileMD5ToString(currentApkPath))) {
                String str2 = getDownloadLibPath() + File.separator + "temp";
            } else if (bizCallback != null) {
                bizCallback.onError(11);
            }
        } else if (bizCallback != null) {
            bizCallback.onError(11);
        }
    }

    public String getCurrentLibraryPath() {
        String soVersion = this.apkUpgrade.getSoVersion();
        if (StringUtils.isEmpty(soVersion)) {
            return "";
        }
        String downloadLibPath = getDownloadLibPath();
        return downloadLibPath + File.separator + soVersion + File.separator + "dependent-library.zip";
    }

    public String getCurrentApkPath() {
        String apkVersion = this.apkUpgrade.getApkVersion();
        if (StringUtils.isEmpty(apkVersion)) {
            return "";
        }
        String downloadLibPath = getDownloadLibPath();
        return downloadLibPath + File.separator + apkVersion + File.separator + ApkUpgradeCtl.FILE_NAME_APK;
    }

    public static String getDownloadLibPath() {
        String string = AppManager.getAppManager().getTopActivity().getResources().getString(C4053R.string.apk_dir_name);
        return Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + string + File.separator + ApkUpgradeCtl.FILE_LIB_DIR;
    }

    private void downloadCurrentLibrary() {
        new DownloadRes(this.apkUpgrade.getSoZip(), getDownloadLibPath(), this.apkUpgrade.getSoVersion(), this.apkUpgrade.getSoZipMd5(), "dependent-library.zip").download(new DownloadRes.DownloadCallback() { // from class: com.seven.movie.update.app.service.ApkLibrary.3
            @Override // com.seven.movie.update.app.service.DownloadRes.DownloadCallback
            public void onStart() {
                if (ApkLibrary.this.upgradeViewCallback != null) {
                    ApkLibrary.this.upgradeViewCallback.showUpgradeViewStatus(1);
                }
            }

            @Override // com.seven.movie.update.app.service.DownloadRes.DownloadCallback
            public void onFinish(File file) {
                ApkLibrary.this.checkLibrary();
                if (ApkLibrary.this.upgradeViewCallback != null) {
                    ApkLibrary.this.upgradeViewCallback.dismissView();
                }
            }

            @Override // com.seven.movie.update.app.service.DownloadRes.DownloadCallback
            public void onProgress(int i) {
                if (ApkLibrary.this.upgradeViewCallback != null) {
                    ApkLibrary.this.upgradeViewCallback.onProgress(i);
                }
            }

            @Override // com.seven.movie.update.app.service.DownloadRes.DownloadCallback
            public void onError(String str) {
                if (StringUtils.equalsIgnoreCase(ApkUpgrade.getLibraryVersion(), ApkLibrary.this.apkUpgrade.getSoVersionNew())) {
                    if (ApkLibrary.this.upgradeViewCallback != null) {
                        ApkLibrary.this.upgradeViewCallback.showUpgradeViewStatus(4);
                        ApkLibrary.this.upgradeViewCallback.showErrorMsg(str);
                    }
                } else if (StringUtils.isNotEmpty(str) && StringUtils.equalsIgnoreCase(str, HttpManager.FileCallback.ERROR_FILE_NOT_FOUND)) {
                    if (ApkLibrary.this.upgradeViewCallback != null) {
                        ApkLibrary.this.upgradeViewCallback.dismissView();
                        ApkLibrary.this.upgradeViewCallback.showUpgradeViewStatus(4);
                    }
                    if (ApkLibrary.this.mainBizCallback != null) {
                        ApkLibrary.this.mainBizCallback.onError(11);
                    }
                } else if (ApkLibrary.this.upgradeViewCallback != null) {
                    ApkLibrary.this.upgradeViewCallback.showUpgradeViewStatus(4);
                    ApkLibrary.this.upgradeViewCallback.showErrorMsg(str);
                }
            }
        });
    }

    private void downloadApk() {
        new DownloadRes(this.apkUpgrade.getApk(), ApkUpgradeCtl.getDownloadApkPath(), this.apkUpgrade.getApkVersion(), this.apkUpgrade.getApkMd5(), ApkUpgradeCtl.FILE_NAME_APK).download(new DownloadRes.DownloadCallback() { // from class: com.seven.movie.update.app.service.ApkLibrary.4
            @Override // com.seven.movie.update.app.service.DownloadRes.DownloadCallback
            public void onStart() {
                if (ApkLibrary.this.upgradeViewCallback != null) {
                    ApkLibrary.this.upgradeViewCallback.showUpgradeViewStatus(1);
                }
            }

            @Override // com.seven.movie.update.app.service.DownloadRes.DownloadCallback
            public void onFinish(File file) {
                if (ApkLibrary.this.upgradeViewCallback != null) {
                    ApkLibrary.this.upgradeViewCallback.showUpgradeViewStatus(5);
                }
                ApkLibrary.this.installPath = file.getAbsolutePath();
            }

            @Override // com.seven.movie.update.app.service.DownloadRes.DownloadCallback
            public void onProgress(int i) {
                if (ApkLibrary.this.upgradeViewCallback != null) {
                    ApkLibrary.this.upgradeViewCallback.onProgress(i);
                }
            }

            @Override // com.seven.movie.update.app.service.DownloadRes.DownloadCallback
            public void onError(String str) {
                if (ApkLibrary.this.upgradeViewCallback != null) {
                    ApkLibrary.this.upgradeViewCallback.showUpgradeViewStatus(4);
                    ApkLibrary.this.upgradeViewCallback.showErrorMsg(str);
                }
            }
        });
    }

    private void checkPermission(final BizCallback bizCallback) {
        final Activity topActivity = AppManager.getAppManager().getTopActivity();
        PermissionUtil.externalStorage(topActivity, new PermissionUtil.RequestPermission() { // from class: com.seven.movie.update.app.service.ApkLibrary.5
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

    @Override // com.seven.movie.commonservice.update.service.UpgradeListener
    public void onStartDownload() {
        UpgradeViewCallback upgradeViewCallback = this.upgradeViewCallback;
        if (upgradeViewCallback != null) {
            upgradeViewCallback.showView();
        }
        int i = this.downloadType;
        if (i == 10) {
            downloadCurrentLibrary();
        } else if (i == 11) {
            downloadApk();
        }
    }

    @Override // com.seven.movie.commonservice.update.service.UpgradeListener
    public void onInstallApk() {
        if (StringUtils.isNotEmpty(this.installPath)) {
            InstallApk installApk = new InstallApk();
            installApk.setInstallPath(this.installPath);
            installApk.install();
            return;
        }
        UpgradeViewCallback upgradeViewCallback = this.upgradeViewCallback;
        if (upgradeViewCallback != null) {
            upgradeViewCallback.showUpgradeViewStatus(4);
        }
    }

    @Override // com.seven.movie.commonservice.update.service.UpgradeListener
    public void onGoWebsite() {
        WebViewUtils.startNoInvitationCodeWebViewActivity(AppManager.getAppManager().getTopActivity(), StringUtils.emptyString(SessionManager.getDefault().getSessionBrand().getH5Url()), "官网地址错误");
    }

    @Override // com.seven.movie.commonservice.update.service.UpgradeListener
    public void callView(UpgradeViewCallback upgradeViewCallback) {
        this.upgradeViewCallback = upgradeViewCallback;
    }

    public void setMainBizCallback(BizCallback<String> bizCallback) {
        this.mainBizCallback = bizCallback;
    }
}
