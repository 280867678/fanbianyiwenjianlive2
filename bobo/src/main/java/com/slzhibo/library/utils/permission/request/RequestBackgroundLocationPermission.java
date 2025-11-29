package com.slzhibo.library.utils.permission.request;

import com.slzhibo.library.utils.permission.PermissionX;
import java.util.ArrayList;
import java.util.List;

public class RequestBackgroundLocationPermission extends BaseTask {
    public static final String ACCESS_BACKGROUND_LOCATION = "android.permission.ACCESS_BACKGROUND_LOCATION";

    @Override // com.slzhibo.library.utils.permission.request.ChainTask, com.slzhibo.library.utils.permission.request.BaseTask
    public /* bridge */ /* synthetic */ void finish() {
        super.finish();
    }

    @Override // com.slzhibo.library.utils.permission.request.ChainTask, com.slzhibo.library.utils.permission.request.BaseTask
    public /* bridge */ /* synthetic */ ExplainScope getExplainScope() {
        return super.getExplainScope();
    }

    @Override // com.slzhibo.library.utils.permission.request.ChainTask, com.slzhibo.library.utils.permission.request.BaseTask
    public /* bridge */ /* synthetic */ ForwardScope getForwardScope() {
        return super.getForwardScope();
    }

    RequestBackgroundLocationPermission(PermissionBuilder permissionBuilder) {
        super(permissionBuilder);
    }

    @Override // com.slzhibo.library.utils.permission.request.ChainTask
    public void request() {
        if (this.pb.requireBackgroundLocationPermission) {
            boolean isGranted = PermissionX.isGranted(this.pb.activity, "android.permission.ACCESS_FINE_LOCATION");
            boolean isGranted2 = PermissionX.isGranted(this.pb.activity, "android.permission.ACCESS_COARSE_LOCATION");
            if (isGranted || isGranted2) {
                if (this.pb.explainReasonCallback == null && this.pb.explainReasonCallbackWithBeforeParam == null) {
                    requestAgain(null);
                    return;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(ACCESS_BACKGROUND_LOCATION);
                if (this.pb.explainReasonCallbackWithBeforeParam != null) {
                    this.pb.explainReasonCallbackWithBeforeParam.onExplainReason(this.explainReasonScope, arrayList, true);
                    return;
                } else {
                    this.pb.explainReasonCallback.onExplainReason(this.explainReasonScope, arrayList);
                    return;
                }
            }
        }
        finish();
    }

    @Override // com.slzhibo.library.utils.permission.request.ChainTask
    public void requestAgain(List<String> list) {
        this.pb.requestAccessBackgroundLocationNow(this);
    }
}
