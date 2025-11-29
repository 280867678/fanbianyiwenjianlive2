package com.seven.movie.net.app;

import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import com.common.use.util.StringUtils;
import com.jess.arms.base.delegate.AppLifecycles;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.utils.AppStateTracker;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.net.mvp.p095ui.dialog.PatternLockDialog;
import com.squareup.leakcanary.LeakCanary;

/* loaded from: classes14.dex */
public class AppLifecyclesImpl implements AppLifecycles {
    boolean isShowLocing;
    long nowTime = 0;

    @Override // com.jess.arms.base.delegate.AppLifecycles
    public void attachBaseContext(@NonNull Context context) {
    }

    @Override // com.jess.arms.base.delegate.AppLifecycles
    public void onTerminate(@NonNull Application application) {
    }

    @Override // com.jess.arms.base.delegate.AppLifecycles
    public void onCreate(@NonNull Application application) {
        if (!LeakCanary.isInAnalyzerProcess(application)) {
            AppStateTracker.track(application, new AppStateTracker.AppStateChangeListener() { // from class: com.seven.movie.net.app.AppLifecyclesImpl.1
                @Override // com.seven.movie.commonres.utils.AppStateTracker.AppStateChangeListener
                public void appTurnIntoForeground() {
                    if (AppLifecyclesImpl.this.checkShowLock()) {
                        AppLifecyclesImpl.this.setNowTime(0L);
                        PatternLockDialog patternLockDialog = new PatternLockDialog(AppManager.getAppManager().getTopActivity(), PatternLockDialog.LOCK_TYPE_LOCKING);
                        patternLockDialog.setCloseListener(new PatternLockDialog.PatternLockCloseListener() { // from class: com.seven.movie.net.app.AppLifecyclesImpl.1.1
                            @Override // com.seven.movie.net.mvp.p095ui.dialog.PatternLockDialog.PatternLockCloseListener
                            public void onCLose() {
                                AppLifecyclesImpl.this.isShowLocing = false;
                            }
                        });
                        patternLockDialog.show();
                        AppLifecyclesImpl.this.isShowLocing = true;
                    }
                }

                @Override // com.seven.movie.commonres.utils.AppStateTracker.AppStateChangeListener
                public void appTurnIntoBackGround() {
                    AppLifecyclesImpl.this.setNowTime(System.currentTimeMillis());
                }
            });
        }
    }

    public void setNowTime(long j) {
        this.nowTime = j;
    }

    public boolean checkShowLock() {
        if (this.nowTime <= 0 || System.currentTimeMillis() - this.nowTime <= 300000 || this.isShowLocing) {
            return false;
        }
        return StringUtils.isNotEmpty(SessionManager.getDefault().getCommonCache("patternLock")) && StringUtils.isNotEmpty(SessionManager.getDefault().getSessionUser().getCellphone());
    }
}
