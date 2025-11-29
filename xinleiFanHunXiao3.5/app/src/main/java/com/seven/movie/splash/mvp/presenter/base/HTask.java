package com.seven.movie.splash.mvp.presenter.base;

import com.alibaba.android.alpha.Task;
import com.common.use.util.StringUtils;
import com.jess.arms.mvp.IView;
import com.seven.movie.common.Transformer;
import com.seven.movie.splash.mvp.presenter.base.StartupTaskManager;
import io.reactivex.ObservableTransformer;
import timber.log.Timber;

/* loaded from: classes4.dex */
public abstract class HTask extends Task {
    protected ObservableTransformer mCompose;
    protected StartupTaskManager mStartupTaskManager;
    protected IView mView;
    protected StartupTaskListener startupTaskListener;

    protected boolean isNetTask() {
        return true;
    }

    protected int runTaskType() {
        return 1;
    }

    public HTask(String str, StartupTaskManager startupTaskManager) {
        super(str);
        this.mStartupTaskManager = startupTaskManager;
        init();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void init() {
        this.mIsCurThread = true;
        this.mView = this.mStartupTaskManager.getLoadingView();
        this.startupTaskListener = this.mStartupTaskManager.getStartupTaskListener();
    }

    protected void initCompose() {
        if (isNetTask()) {
            if (this.mView == null) {
                this.mCompose = Transformer.getInstance().composeNoLoading();
            } else {
                this.mCompose = Transformer.getInstance().composeHasLoading(this.mView);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void runTask() {
        Timber.Tree tag = Timber.tag("SSS");
        tag.mo18i("taskName:" + this.mName + " run task !", new Object[0]);
    }

    protected boolean isExecTask() {
        boolean booleanValue = StartupTaskManager.getInstance().getStartupTaskRunStatusMap().get(this.mName).booleanValue();
        Timber.Tree tag = Timber.tag("SSS");
        tag.mo18i("taskName:" + this.mName + " taskRunStatus:" + booleanValue, new Object[0]);
        if (booleanValue) {
            return false;
        }
        return runTaskType() == 1 || StartupTaskManager.getInstance().getStartupType() != 3;
    }

    private boolean isNetStartup() {
        return StringUtils.equalsIgnoreCase(this.mName, StartupTaskManager.StartupTask.CHECK_STARTUP_TASK) || StringUtils.equalsIgnoreCase(this.mName, StartupTaskManager.StartupTask.CHECK_DOMAIN_TASK) || StringUtils.equalsIgnoreCase(this.mName, StartupTaskManager.StartupTask.INSTALL_LIBRARY_TASK) || StartupTaskManager.getInstance().checkStartupTaskStatus();
    }

    @Override // com.alibaba.android.alpha.Task
    public void run() {
        if (!isNetTask() || isNetStartup()) {
            initCompose();
            if (isExecTask()) {
                runTask();
            } else {
                finishTask();
            }
        } else {
            Timber.tag("SSS").mo18i("startup is not exec !!!", new Object[0]);
            finishFailTask();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void startupTaskSuccess() {
        StartupTaskManager.getInstance().getStartupTaskRunStatusMap().put(this.mName, true);
    }

    protected void startupTaskFail() {
        StartupTaskManager.getInstance().getStartupTaskRunStatusMap().put(this.mName, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void finishSuccessTask() {
        startupTaskSuccess();
        finishTask();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void finishFailTask() {
        startupTaskFail();
        finishTask();
    }

    @Override // com.alibaba.android.alpha.Task
    public void finishTask() {
        super.finishTask();
        if (runTaskType() == 2 && StartupTaskManager.getInstance().getStartupType() == 3) {
            StartupTaskManager.getInstance().getStartupTaskRunStatusMap().put(this.mName, true);
        }
    }
}
