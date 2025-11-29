package com.seven.movie.splash.mvp.presenter.startuptask;

import android.content.DialogInterface;
import android.util.Log;
import com.common.use.util.FileUtils;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.PermissionUtil;
import com.seven.movie.commonsdk.RunEnv;
import com.seven.movie.splash.C5563R;
import com.seven.movie.splash.mvp.presenter.base.HTask;
import com.seven.movie.splash.mvp.presenter.base.StartupTaskManager;
import com.seven.movie.splash.mvp.presenter.startuptask.CheckPermissionTask;
import java.util.List;

/* loaded from: classes4.dex */
public class CheckPermissionTask extends HTask {
    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    protected boolean isNetTask() {
        return false;
    }

    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public int runTaskType() {
        return 2;
    }

    public CheckPermissionTask(StartupTaskManager startupTaskManager) {
        super(StartupTaskManager.StartupTask.CHECK_PERMISSION_TASK, startupTaskManager);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public void runTask() {
        super.runTask();
        checkexternalStoragePermission();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.seven.movie.splash.mvp.presenter.startuptask.CheckPermissionTask$1 */
    /* loaded from: classes4.dex */
    public class C55951 implements PermissionUtil.RequestPermission {
        C55951() {
        }

        @Override // com.jess.arms.utils.PermissionUtil.RequestPermission
        public void onRequestPermissionSuccess() {
            Log.i("AAA", "checkexternalStoragePermission onRequestPermissionSuccess");
            CheckPermissionTask.this.openLog();
            CheckPermissionTask.this.checkPhonePermission();
        }

        public /* synthetic */ void lambda$onRequestPermissionFailure$0$CheckPermissionTask$1(DialogInterface dialogInterface, int i) {
            CheckPermissionTask.this.checkexternalStoragePermission();
        }

        @Override // com.jess.arms.utils.PermissionUtil.RequestPermission
        public void onRequestPermissionFailure(List<String> list) {
            PermissionUtil.showPmsInfo(AppManager.getAppManager().getTopActivity(), AppManager.getAppManager().getApp().getResources().getString(C5563R.string.public_app_name), new DialogInterface.OnClickListener() { // from class: com.seven.movie.splash.mvp.presenter.startuptask.-$$Lambda$CheckPermissionTask$1$xZh3hGmA6BmxdLXfmvmlZLH7KSI
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    CheckPermissionTask.C55951.this.lambda$onRequestPermissionFailure$0$CheckPermissionTask$1(dialogInterface, i);
                }
            });
            Log.i("AAA", "checkexternalStoragePermission onRequestPermissionFailure");
        }
    }

    public void checkexternalStoragePermission() {
        PermissionUtil.externalStorage(AppManager.getAppManager().getTopActivity(), new C55951());
    }

    public void checkPhonePermission() {
        Log.i("AAA", "checkPhonePermission");
        PermissionUtil.readPhonestate(AppManager.getAppManager().getTopActivity(), new PermissionUtil.RequestPermission() { // from class: com.seven.movie.splash.mvp.presenter.startuptask.CheckPermissionTask.2
            @Override // com.jess.arms.utils.PermissionUtil.RequestPermission
            public void onRequestPermissionSuccess() {
                CheckPermissionTask.this.finishSuccessTask();
                Log.i("AAA", "checkPhonePermission onRequestPermissionSuccess");
            }

            @Override // com.jess.arms.utils.PermissionUtil.RequestPermission
            public void onRequestPermissionFailure(List<String> list) {
                CheckPermissionTask.this.finishSuccessTask();
                Log.i("AAA", "checkPhonePermission onRequestPermissionFailure");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openLog() {
        if (FileUtils.isFileExists("/sdcard/bug.bat")) {
            RunEnv.getInstance().openLog();
        }
    }
}
