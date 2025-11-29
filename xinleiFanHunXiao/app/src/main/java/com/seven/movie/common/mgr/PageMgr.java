package com.seven.movie.common.mgr;

import com.alibaba.android.arouter.launcher.ARouter;
import com.common.use.util.StringUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonsdk.core.RouterHub;
import timber.log.Timber;

/* loaded from: classes9.dex */
public class PageMgr {
    private String[] keepCurPageList() {
        return new String[]{"MainActivity", "SplashActivity", "SplashActivity2", "Splash1Activity", "Splash2Activity", "Splash3Activity", "Splash4Activity", "Splash5Activity"};
    }

    public void clearSecondPage() {
        String name = AppManager.getAppManager().getTopActivity().getClass().getName();
        if (!StringUtils.isEmpty(name)) {
            for (String str : keepCurPageList()) {
                if (name.endsWith(str)) {
                    Timber.tag("HHH").i("curClassName:" + name, new Object[0]);
                    return;
                }
            }
            ARouter.getInstance().build(RouterHub.APP_MAIN_ACTIVITY).withFlags(872415232).navigation();
        }
    }
}
