package com.seven.movie.splash.mvp.presenter.startuptask;

import android.content.Intent;
import com.common.use.util.NetworkUtils;
import com.common.use.util.StringUtils;
import com.seven.movie.common.component.service.LogService;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.splash.mvp.presenter.base.HTask;
import com.seven.movie.splash.mvp.presenter.base.StartupTaskListener;
import com.seven.movie.splash.mvp.presenter.base.StartupTaskManager;

/* loaded from: classes4.dex */
public class CheckNetworkTask extends HTask {
    public static final String ENTER_APP_FIRST = "enter_app_first";

    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    protected boolean isNetTask() {
        return false;
    }

    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public int runTaskType() {
        return 2;
    }

    public CheckNetworkTask(StartupTaskManager startupTaskManager) {
        super(StartupTaskManager.StartupTask.CHECK_NETWORK_TASK, startupTaskManager);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public void runTask() {
        super.runTask();
        hasNetwork();
    }

    private void hasNetwork() {
        if (!isEnterFirst()) {
            finishSuccessTask();
        } else if (NetworkUtils.isConnected()) {
            finishSuccessTask();
        } else {
            StartupTaskListener startupTaskListener = this.startupTaskListener;
            if (startupTaskListener != null) {
                startupTaskListener.showNetworkErrorView();
            }
        }
    }

    public boolean isEnterFirst() {
        return StringUtils.isEmpty(SessionManager.getDefault().getApiCache(ENTER_APP_FIRST));
    }

    public void useFirst() {
        SessionManager.getDefault().putApiCache(ENTER_APP_FIRST, "1");
    }

    @Override // com.seven.movie.splash.mvp.presenter.base.HTask, com.alibaba.android.alpha.Task
    public void finishTask() {
        super.finishTask();
        startupTaskSuccess();
        useFirst();
    }

    private void startLogService() {
        this.mView.getHActivity().startService(new Intent(this.mView.getHActivity(), LogService.class));
    }
}
