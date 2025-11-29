package com.seven.movie.net.app;

import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import androidx.annotation.NonNull;
import com.common.use.util.StringUtils;
import com.jess.arms.base.delegate.AppLifecycles;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.utils.AppStateTracker;
import com.seven.movie.commonres.utils.AppStateTracker.AppStateChangeListener;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.net.mvp.ui.dialog.PatternLockDialog;
import com.seven.movie.net.mvp.ui.dialog.PatternLockDialog.PatternLockCloseListener;
import com.squareup.leakcanary.LeakCanary;

public class AppLifecyclesImpl implements AppLifecycles {
    boolean isShowLocing;
    long nowTime = 0;

    public void attachBaseContext(@NonNull Context context) {
    }

    public void onTerminate(@NonNull Application application) {
    }

    public void onCreate(@NonNull Application application) {
        if (!LeakCanary.isInAnalyzerProcess(application)) {
            AppStateTracker.track(application, new AppStateChangeListener() {
                public void appTurnIntoForeground() {
                    if (AppLifecyclesImpl.this.checkShowLock()) {
                        AppLifecyclesImpl.this.setNowTime(0);
                        Dialog patternLockDialog = new PatternLockDialog(AppManager.getAppManager().getTopActivity(), PatternLockDialog.LOCK_TYPE_LOCKING);
                        patternLockDialog.setCloseListener(new PatternLockCloseListener() {
                            public void onCLose() {
                                AppLifecyclesImpl.this.isShowLocing = false;
                            }
                        });
                        patternLockDialog.show();
                        AppLifecyclesImpl.this.isShowLocing = true;
                    }
                }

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
        CharSequence cellphone = SessionManager.getDefault().getSessionUser().getCellphone();
        if (StringUtils.isNotEmpty(SessionManager.getDefault().getCommonCache("patternLock")) && StringUtils.isNotEmpty(cellphone)) {
            return true;
        }
        return false;
    }
}
