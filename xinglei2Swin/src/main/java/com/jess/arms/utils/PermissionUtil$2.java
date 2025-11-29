package com.jess.arms.utils;

import com.jess.arms.utils.PermissionUtil.RequestPermission;
import com.yanzhenjie.permission.Action;
import java.util.List;

class PermissionUtil$2 implements Action<List<String>> {
    final /* synthetic */ RequestPermission val$requestPermission;

    PermissionUtil$2(RequestPermission requestPermission) {
        this.val$requestPermission = requestPermission;
    }

    public void onAction(List<String> list) {
        this.val$requestPermission.onRequestPermissionSuccess();
    }
}
