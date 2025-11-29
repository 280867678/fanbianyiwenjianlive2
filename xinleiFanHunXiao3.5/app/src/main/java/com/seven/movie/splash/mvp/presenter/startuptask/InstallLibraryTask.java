package com.seven.movie.splash.mvp.presenter.startuptask;

import android.content.Intent;
import com.seven.movie.common.component.service.LogService;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.SystemConfigMrg;
import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.systemsetting.bean.ApkUpgrade;
import com.seven.movie.commonservice.systemsetting.service.SystemSettingModelService;
import com.seven.movie.commonservice.update.service.UpgradeService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.splash.mvp.presenter.base.HTask;
import com.seven.movie.splash.mvp.presenter.base.StartupTaskManager;
import timber.log.Timber;

/* loaded from: classes4.dex */
public class InstallLibraryTask extends HTask {
    private SystemSettingModelService mSystemSettingModelService;

    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public int runTaskType() {
        return 2;
    }

    public InstallLibraryTask(StartupTaskManager startupTaskManager) {
        super(StartupTaskManager.StartupTask.INSTALL_LIBRARY_TASK, startupTaskManager);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public void init() {
        super.init();
        this.mSystemSettingModelService = (SystemSettingModelService) ARouterUtils.convertServiceForUri(RouterHub.SystemSettingComponent.SYSTEM_SETTING_MODEL_SERVICE);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public void runTask() {
        super.runTask();
        requestApkRes();
    }

    private void requestApkRes() {
        this.mSystemSettingModelService.queryApkRes(this.mCompose, new NetModelCallback<ApkUpgrade>() { // from class: com.seven.movie.splash.mvp.presenter.startuptask.InstallLibraryTask.1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(ApkUpgrade apkUpgrade) {
                InstallLibraryTask.this.install();
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                InstallLibraryTask.this.checkInternalLib();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void install() {
        ApkUpgrade apkUpgrade = SystemConfigMrg.INSTANCE.getApkUpgrade();
        if (apkUpgrade == null) {
            finishSuccessTask();
        } else if (apkUpgrade.isUseExternalLib()) {
            installSo();
        } else {
            finishSuccessTask();
        }
    }

    private void startLogService() {
        this.mView.getHActivity().startService(new Intent(this.mView.getHActivity(), LogService.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkInternalLib() {
        ((UpgradeService) ARouterUtils.convertServiceForUri(RouterHub.UpdateComponent.UPGRADE_SERVICE)).checkInternalLibrary(new BizCallback<Boolean>() { // from class: com.seven.movie.splash.mvp.presenter.startuptask.InstallLibraryTask.2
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

            public void onSuccess(Boolean bool) {
                InstallLibraryTask.this.finishSuccessTask();
            }

            @Override // com.seven.movie.commonservice.common.BizCallback
            public void onError(int i) {
                if (((HTask) InstallLibraryTask.this).startupTaskListener != null) {
                    ((HTask) InstallLibraryTask.this).startupTaskListener.showNetworkErrorView();
                }
            }
        });
    }

    public void installSo() {
        this.mView.showLoadingView();
        ((UpgradeService) ARouterUtils.convertServiceForUri(RouterHub.UpdateComponent.UPGRADE_SERVICE)).upgradeRes(new BizCallback<String>() { // from class: com.seven.movie.splash.mvp.presenter.startuptask.InstallLibraryTask.3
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
                Timber.tag("InstallLib").mo18i("install so onSuccess. ", new Object[0]);
                ((HTask) InstallLibraryTask.this).mView.getHActivity().runOnUiThread(new Runnable() { // from class: com.seven.movie.splash.mvp.presenter.startuptask.InstallLibraryTask.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ((HTask) InstallLibraryTask.this).mView.hiddenLoading();
                    }
                });
                InstallLibraryTask.this.finishSuccessTask();
            }

            @Override // com.seven.movie.commonservice.common.BizCallback
            public void onError(int i) {
                Timber.Tree tag = Timber.tag("InstallLib");
                tag.mo18i("install so: " + i, new Object[0]);
                ((HTask) InstallLibraryTask.this).mView.getHActivity().runOnUiThread(new Runnable() { // from class: com.seven.movie.splash.mvp.presenter.startuptask.InstallLibraryTask.3.2
                    @Override // java.lang.Runnable
                    public void run() {
                        ((HTask) InstallLibraryTask.this).mView.hiddenLoading();
                    }
                });
                InstallLibraryTask.this.finishSuccessTask();
            }
        });
    }
}
