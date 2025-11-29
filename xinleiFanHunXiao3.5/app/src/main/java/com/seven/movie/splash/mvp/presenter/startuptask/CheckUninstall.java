package com.seven.movie.splash.mvp.presenter.startuptask;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import com.common.use.util.ArrayUtils;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.SystemConfigMrg;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.systemsetting.bean.ApkUpgrade;
import com.seven.movie.commonservice.systemsetting.service.SystemSettingModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.splash.mvp.presenter.base.HTask;
import com.seven.movie.splash.mvp.presenter.base.StartupTaskManager;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import timber.log.Timber;

/* loaded from: classes4.dex */
public class CheckUninstall extends HTask {
    public static final int DEFUALT_REQUEST_CODE = 100;
    public int currentRequestCode = 100;
    public int lastRequestCode = 100;
    private List<Integer> mIntegerList = new ArrayList();
    private SystemSettingModelService mSystemSettingModelService;

    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public int runTaskType() {
        return 2;
    }

    public CheckUninstall(StartupTaskManager startupTaskManager) {
        super(StartupTaskManager.StartupTask.CHECK_UNINSTALL_TASK, startupTaskManager);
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
        this.mSystemSettingModelService.queryUninstallPackageName(this.mCompose, new NetModelCallback<List<String>>() { // from class: com.seven.movie.splash.mvp.presenter.startuptask.CheckUninstall.1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(List<String> list) {
                CheckUninstall.this.uninstall(list);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                CheckUninstall.this.finishTask();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uninstall(List<String> list) {
        HashSet<String> hashSet = new HashSet();
        Set<String> installAppPackageNames = DeviceUtils.getInstallAppPackageNames(AppManager.getAppManager().getTopActivity());
        if (ArrayUtils.isNotEmpty(list)) {
            for (String str : list) {
                if (installAppPackageNames.contains(str)) {
                    hashSet.add(str);
                    Timber.tag("Uninstall").mo18i("uninstall apk package name for queryUninstallPackageName:" + str, new Object[0]);
                }
            }
            hashSet.addAll(hashSet);
        }
        ApkUpgrade apkUpgrade = SystemConfigMrg.INSTANCE.getApkUpgrade();
        List<String> packageNameFullArr = apkUpgrade.getPackageNameFullArr();
        List<String> packageNameFixArr = apkUpgrade.getPackageNameFixArr();
        if (!ArrayUtils.isEmpty(packageNameFullArr) || !ArrayUtils.isEmpty(packageNameFixArr) || !hashSet.isEmpty()) {
            if (ArrayUtils.isNotEmpty(packageNameFullArr)) {
                for (String str2 : packageNameFullArr) {
                    if (installAppPackageNames.contains(str2)) {
                        hashSet.add(str2);
                        Timber.tag("Uninstall").mo18i("uninstall apk package name:" + str2, new Object[0]);
                    }
                }
            }
            if (ArrayUtils.isNotEmpty(packageNameFixArr)) {
                for (String str3 : packageNameFixArr) {
                    for (String str4 : installAppPackageNames) {
                        if (str4.startsWith(str3)) {
                            hashSet.add(str4);
                            Timber.tag("Uninstall").mo18i("uninstall apk package name:" + str4 + ", packageNameFixArr:" + str3, new Object[0]);
                        }
                    }
                }
            }
            String appPackageName = DeviceUtils.getAppPackageName(AppManager.getAppManager().getApp());
            if (hashSet.contains(appPackageName)) {
                hashSet.remove(appPackageName);
            }
            if (hashSet.isEmpty()) {
                Timber.tag("Uninstall").mo18i("don't uninstall apk.", new Object[0]);
                finishTask();
                return;
            }
            this.lastRequestCode += hashSet.size();
            for (String str5 : hashSet) {
                Timber.tag("Uninstall").mo18i("uninstall package name now:" + str5, new Object[0]);
                showDialog(str5);
            }
            return;
        }
        finishTask();
    }

    public void showDialog(final List<String> list, final int i) {
        JumpDialog jumpDialog = new JumpDialog(AppManager.getAppManager().getTopActivity());
        jumpDialog.setTtitle("提示");
        jumpDialog.setContent("检查到旧包存在，请删除老包避免影响新包使用");
        jumpDialog.setLeftText("取消");
        jumpDialog.setRightText("确定");
        jumpDialog.setCanTouchOutSide();
        jumpDialog.onConfirmClickListener(new View.OnClickListener() { // from class: com.seven.movie.splash.mvp.presenter.startuptask.-$$Lambda$CheckUninstall$yWKzD16jZcF2MCiVAiu1xN-KIiE
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CheckUninstall.this.lambda$showDialog$0$CheckUninstall(list, i, view);
            }
        });
        jumpDialog.onCancelClickListener(new View.OnClickListener() { // from class: com.seven.movie.splash.mvp.presenter.startuptask.-$$Lambda$CheckUninstall$xiZLpZ84Imoz0iUF-0-w9o-k7UA
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CheckUninstall.this.lambda$showDialog$1$CheckUninstall(view);
            }
        });
        jumpDialog.show();
    }

    public /* synthetic */ void lambda$showDialog$0$CheckUninstall(List list, int i, View view) {
        uninstallApk((String) list.get(this.mIntegerList.get(i).intValue()));
    }

    public /* synthetic */ void lambda$showDialog$1$CheckUninstall(View view) {
        finishTask();
    }

    public void showDialog(final String str) {
        JumpDialog jumpDialog = new JumpDialog(AppManager.getAppManager().getTopActivity());
        jumpDialog.setTtitle("提示");
        jumpDialog.setContent("检查到旧包存在，请删除老包避免影响新包使用");
        jumpDialog.setLeftText("取消");
        jumpDialog.setRightText("确定");
        jumpDialog.setCanTouchOutSide();
        jumpDialog.onConfirmClickListener(new View.OnClickListener() { // from class: com.seven.movie.splash.mvp.presenter.startuptask.-$$Lambda$CheckUninstall$60yKDjThqTmibT_fq1ZnNCZDtGQ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CheckUninstall.this.lambda$showDialog$2$CheckUninstall(str, view);
            }
        });
        jumpDialog.onCancelClickListener(new View.OnClickListener() { // from class: com.seven.movie.splash.mvp.presenter.startuptask.-$$Lambda$CheckUninstall$b6p5f7Uzn6HV_5ZL3yoLzFb75jo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CheckUninstall.this.lambda$showDialog$3$CheckUninstall(view);
            }
        });
        jumpDialog.show();
    }

    public /* synthetic */ void lambda$showDialog$2$CheckUninstall(String str, View view) {
        uninstallApk(str);
    }

    public /* synthetic */ void lambda$showDialog$3$CheckUninstall(View view) {
        finishTask();
    }

    public void uninstallApk(String str) {
        Intent intent = new Intent("android.intent.action.DELETE", Uri.fromParts("package", str, null));
        Activity topActivity = AppManager.getAppManager().getTopActivity();
        int i = this.currentRequestCode + 1;
        this.currentRequestCode = i;
        topActivity.startActivityForResult(intent, i);
    }

    @Override // com.seven.movie.splash.mvp.presenter.base.HTask, com.alibaba.android.alpha.Task
    public void finishTask() {
        startupTaskSuccess();
        super.finishTask();
    }
}
