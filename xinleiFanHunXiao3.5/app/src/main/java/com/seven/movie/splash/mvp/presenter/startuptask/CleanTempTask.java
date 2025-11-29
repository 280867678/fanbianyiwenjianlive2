package com.seven.movie.splash.mvp.presenter.startuptask;

import com.seven.movie.commonres.utils.FileUtil;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.lvideo.service.UploadService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.splash.mvp.presenter.base.HTask;
import com.seven.movie.splash.mvp.presenter.base.StartupTaskManager;

/* loaded from: classes4.dex */
public class CleanTempTask extends HTask {
    private UploadService mUploadService;

    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    protected boolean isNetTask() {
        return false;
    }

    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    protected int runTaskType() {
        return 2;
    }

    public CleanTempTask(StartupTaskManager startupTaskManager) {
        super(StartupTaskManager.StartupTask.CLEAN_TEMP_TASK, startupTaskManager);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public void init() {
        super.init();
        this.mUploadService = (UploadService) ARouterUtils.convertServiceForUri(RouterHub.UploadComponent.UPLOAD_SERVICE);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public void runTask() {
        super.runTask();
        cleanCache();
        finishSuccessTask();
    }

    private void cleanCache() {
        FileUtil.deleteTempFile();
        this.mUploadService.deleteAllTask();
    }
}
