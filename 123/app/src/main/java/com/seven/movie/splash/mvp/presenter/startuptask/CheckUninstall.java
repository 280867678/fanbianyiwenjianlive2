package com.seven.movie.splash.mvp.presenter.startuptask;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.view.View;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.systemsetting.service.SystemSettingModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.splash.mvp.presenter.base.HTask;
import com.seven.movie.splash.mvp.presenter.base.StartupTaskManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes5.dex */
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

            public void onSuccess(List<String> list) {
                if (list == null || list.size() == 0) {
                    CheckUninstall.this.finishTask();
                    return;
                }
                Map<String, PackageInfo> phoneAppPackageName = DeviceUtils.getPhoneAppPackageName(AppManager.getAppManager().getTopActivity());
                for (int i = 0; i < list.size(); i++) {
                    if (phoneAppPackageName.containsKey(list.get(i)) && !list.get(i).equals(DeviceUtils.getAppPackageName(AppManager.getAppManager().getTopActivity()))) {
                        CheckUninstall.this.mIntegerList.add(Integer.valueOf(i));
                    }
                }
                CheckUninstall checkUninstall = CheckUninstall.this;
                checkUninstall.lastRequestCode += checkUninstall.mIntegerList.size();
                for (int i2 = 0; i2 < CheckUninstall.this.mIntegerList.size(); i2++) {
                    CheckUninstall.this.showDialog(list, i2);
                }
                if (CheckUninstall.this.mIntegerList.size() == 0) {
                    CheckUninstall.this.finishTask();
                }
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                CheckUninstall.this.finishTask();
            }
        });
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
