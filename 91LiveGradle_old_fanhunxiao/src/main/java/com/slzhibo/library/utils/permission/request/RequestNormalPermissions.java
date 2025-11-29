package com.slzhibo.library.utils.permission.request;

import com.slzhibo.library.utils.permission.PermissionX;
import com.slzhibo.library.utils.permission.callback.ExplainReasonCallbackWithBeforeParam;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class RequestNormalPermissions extends BaseTask {
    RequestNormalPermissions(PermissionBuilder permissionBuilder) {
        super(permissionBuilder);
    }

    @Override // com.slzhibo.library.utils.permission.request.ChainTask
    public void request() {
        ArrayList arrayList = new ArrayList();
        for (String str : this.f1990pb.normalPermissions) {
            if (PermissionX.isGranted(this.f1990pb.activity, str)) {
                this.f1990pb.grantedPermissions.add(str);
            } else {
                arrayList.add(str);
            }
        }
        if (arrayList.isEmpty()) {
            finish();
            return;
        }
        PermissionBuilder permissionBuilder = this.f1990pb;
        if (!permissionBuilder.explainReasonBeforeRequest || (permissionBuilder.explainReasonCallback == null && permissionBuilder.explainReasonCallbackWithBeforeParam == null)) {
            PermissionBuilder permissionBuilder2 = this.f1990pb;
            permissionBuilder2.requestNow(permissionBuilder2.normalPermissions, this);
            return;
        }
        PermissionBuilder permissionBuilder3 = this.f1990pb;
        permissionBuilder3.explainReasonBeforeRequest = false;
        permissionBuilder3.deniedPermissions.addAll(arrayList);
        PermissionBuilder permissionBuilder4 = this.f1990pb;
        ExplainReasonCallbackWithBeforeParam explainReasonCallbackWithBeforeParam = permissionBuilder4.explainReasonCallbackWithBeforeParam;
        if (explainReasonCallbackWithBeforeParam != null) {
            explainReasonCallbackWithBeforeParam.onExplainReason(this.explainReasonScope, arrayList, true);
        } else {
            permissionBuilder4.explainReasonCallback.onExplainReason(this.explainReasonScope, arrayList);
        }
    }

    @Override // com.slzhibo.library.utils.permission.request.ChainTask
    public void requestAgain(List<String> list) {
        HashSet hashSet = new HashSet(this.f1990pb.grantedPermissions);
        hashSet.addAll(list);
        this.f1990pb.requestNow(hashSet, this);
    }
}
