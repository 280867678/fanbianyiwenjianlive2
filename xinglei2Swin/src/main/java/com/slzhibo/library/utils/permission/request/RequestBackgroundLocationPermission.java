package com.slzhibo.library.utils.permission.request;

import com.slzhibo.library.utils.permission.PermissionX;
import com.slzhibo.library.utils.permission.callback.ExplainReasonCallbackWithBeforeParam;
import com.yanzhenjie.permission.Permission;
import java.util.ArrayList;
import java.util.List;

public class RequestBackgroundLocationPermission extends BaseTask {
    public static final String ACCESS_BACKGROUND_LOCATION = "android.permission.ACCESS_BACKGROUND_LOCATION";

    public /* bridge */ /* synthetic */ void finish() {
        super.finish();
    }

    public /* bridge */ /* synthetic */ ExplainScope getExplainScope() {
        return super.getExplainScope();
    }

    public /* bridge */ /* synthetic */ ForwardScope getForwardScope() {
        return super.getForwardScope();
    }

    RequestBackgroundLocationPermission(PermissionBuilder permissionBuilder) {
        super(permissionBuilder);
    }

    public void request() {
        PermissionBuilder permissionBuilder = this.pb;
        if (permissionBuilder.requireBackgroundLocationPermission) {
            boolean isGranted = PermissionX.isGranted(permissionBuilder.activity, Permission.ACCESS_FINE_LOCATION);
            boolean isGranted2 = PermissionX.isGranted(this.pb.activity, Permission.ACCESS_COARSE_LOCATION);
            if (isGranted || isGranted2) {
                permissionBuilder = this.pb;
                if (permissionBuilder.explainReasonCallback == null) {
                    if (permissionBuilder.explainReasonCallbackWithBeforeParam == null) {
                        requestAgain(null);
                        return;
                    }
                }
                List arrayList = new ArrayList();
                arrayList.add(ACCESS_BACKGROUND_LOCATION);
                PermissionBuilder permissionBuilder2 = this.pb;
                ExplainReasonCallbackWithBeforeParam explainReasonCallbackWithBeforeParam = permissionBuilder2.explainReasonCallbackWithBeforeParam;
                if (explainReasonCallbackWithBeforeParam != null) {
                    explainReasonCallbackWithBeforeParam.onExplainReason(this.explainReasonScope, arrayList, true);
                } else {
                    permissionBuilder2.explainReasonCallback.onExplainReason(this.explainReasonScope, arrayList);
                }
                return;
            }
        }
        finish();
    }

    public void requestAgain(List<String> list) {
        this.pb.requestAccessBackgroundLocationNow(this);
    }
}
