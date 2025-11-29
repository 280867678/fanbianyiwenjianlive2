package com.seven.movie.splash.mvp.presenter.startuptask;

import android.view.View;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.splash.mvp.presenter.base.HTask;
import com.seven.movie.splash.mvp.presenter.base.StartupTaskManager;

/* loaded from: classes5.dex */
public class AdultModeTask extends HTask {
    private static final String MINOR_WARNING = "minor_warning";
    private PopupWindowService mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);

    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    protected boolean isNetTask() {
        return false;
    }

    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public int runTaskType() {
        return 2;
    }

    public AdultModeTask(StartupTaskManager startupTaskManager) {
        super(StartupTaskManager.StartupTask.ADULT_MODE_TASK, startupTaskManager);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public void init() {
        super.init();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public void runTask() {
        super.runTask();
        boolean commonBoolCache = SessionManager.getDefault().getCommonBoolCache(MINOR_WARNING);
        boolean isYellowState = SessionManager.getDefault().getSessionUser().isYellowState();
        if (commonBoolCache || !isYellowState) {
            finishSuccessTask();
        } else {
            this.mPopupWindowService.minorWarningView(AppManager.getAppManager().getTopActivity(), new View.OnClickListener() { // from class: com.seven.movie.splash.mvp.presenter.startuptask.AdultModeTask.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    SessionManager.getDefault().putCommonCache(AdultModeTask.MINOR_WARNING, true);
                    AdultModeTask.this.finishSuccessTask();
                }
            });
        }
    }
}
