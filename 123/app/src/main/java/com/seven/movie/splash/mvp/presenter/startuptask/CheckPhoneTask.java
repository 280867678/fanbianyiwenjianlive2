package com.seven.movie.splash.mvp.presenter.startuptask;

import android.content.DialogInterface;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.PermissionUtil;
import com.seven.movie.splash.mvp.presenter.base.HTask;
import com.seven.movie.splash.mvp.presenter.base.StartupTaskManager;
import com.seven.movie.splash.mvp.presenter.startuptask.CheckPhoneTask;
import java.util.List;

/* loaded from: classes5.dex */
public class CheckPhoneTask extends HTask {
    @Override // com.alibaba.android.alpha.Task
    public boolean isFinished() {
        return false;
    }

    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public int runTaskType() {
        return 2;
    }

    public CheckPhoneTask(StartupTaskManager startupTaskManager) {
        super(StartupTaskManager.StartupTask.CHECK_PHONE_TASK, startupTaskManager);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public void runTask() {
        super.runTask();
        finishSuccessTask();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.seven.movie.splash.mvp.presenter.startuptask.CheckPhoneTask$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass1 implements PermissionUtil.RequestPermission {
        AnonymousClass1() {
        }

        @Override // com.jess.arms.utils.PermissionUtil.RequestPermission
        public void onRequestPermissionSuccess() {
            CheckPhoneTask.this.finishTask();
        }

        public /* synthetic */ void lambda$onRequestPermissionFailure$0$CheckPhoneTask$1(DialogInterface dialogInterface, int i) {
            CheckPhoneTask.this.checkPhonePermission();
        }

        @Override // com.jess.arms.utils.PermissionUtil.RequestPermission
        public void onRequestPermissionFailure(List<String> list) {
            PermissionUtil.showPmsInfo(AppManager.getAppManager().getTopActivity(), "通讯录、信息、存储权限", new DialogInterface.OnClickListener() { // from class: com.seven.movie.splash.mvp.presenter.startuptask.-$$Lambda$CheckPhoneTask$1$573O53rnaerumBfKrZ67R1GsuAc
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    CheckPhoneTask.AnonymousClass1.this.lambda$onRequestPermissionFailure$0$CheckPhoneTask$1(dialogInterface, i);
                }
            });
        }
    }

    public void checkPhonePermission() {
        PermissionUtil.checkPhonePermission(AppManager.getAppManager().getApp(), new AnonymousClass1());
    }
}
