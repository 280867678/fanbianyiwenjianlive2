package com.seven.movie.common.mgr;

import android.app.Activity;
import com.alibaba.android.arouter.launcher.ARouter;
import com.common.use.util.StringUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonsdk.core.RouterHub;
import timber.log.Timber;

/* loaded from: classes10.dex */
public class PageMgr {
    private String[] keepCurPageList() {
        return new String[]{"MainActivity", "SplashActivity", "SplashActivity2", "Splash1Activity", "Splash2Activity", "Splash3Activity", "Splash4Activity", "Splash5Activity"};
    }

    public void clearSecondPage() {
        Activity topActivity = AppManager.getAppManager().getTopActivity();
        if (topActivity != null) {
            String name = topActivity.getClass().getName();
            if (!StringUtils.isEmpty(name)) {
                for (String str : keepCurPageList()) {
                    if (name.endsWith(str)) {
                        Timber.tag("HHH").mo18i("curClassName:" + name, new Object[0]);
                        return;
                    }
                }
                ARouter.getInstance().build(RouterHub.APP_MAIN_ACTIVITY).withFlags(872415232).navigation();
            }
        }
    }
}
