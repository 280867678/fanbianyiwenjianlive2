package com.seven.movie.common.utils;

import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.PermissionUtil.RequestPermission;
import com.seven.movie.commonsdk.core.RouterHub.CacheComponent;
import com.seven.movie.commonsdk.utils.Utils;
import java.util.List;

class StartActivityUtils$1 implements RequestPermission {
    StartActivityUtils$1() {
    }

    public void onRequestPermissionSuccess() {
        Utils.navigation(AppManager.getAppManager().getTopActivity(), CacheComponent.CACHE_MY_CACHE);
    }

    public void onRequestPermissionFailure(List<String> list) {
        ToastUtils.showShort("请开启存储权限");
    }
}
