package com.jess.arms.utils;

import androidx.annotation.NonNull;
import com.jess.arms.utils.PermissionUtil.RequestPermission;
import com.yanzhenjie.permission.Action;
import java.util.List;

class PermissionUtil$1 implements Action<List<String>> {
    final /* synthetic */ RequestPermission val$requestPermission;

    PermissionUtil$1(RequestPermission requestPermission) {
        this.val$requestPermission = requestPermission;
    }

    public void onAction(@NonNull List<String> list) {
        this.val$requestPermission.onRequestPermissionFailure(list);
    }
}
