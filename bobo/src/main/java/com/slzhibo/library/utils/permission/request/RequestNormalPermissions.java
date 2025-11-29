package com.slzhibo.library.utils.permission.request;

import com.slzhibo.library.utils.permission.PermissionX;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class RequestNormalPermissions extends BaseTask {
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

    RequestNormalPermissions(PermissionBuilder permissionBuilder) {
        super(permissionBuilder);
    }

    @Override // com.slzhibo.library.utils.permission.request.ChainTask
    public void request() {
        ArrayList arrayList = new ArrayList();
        for (String str : this.pb.normalPermissions) {
            if (PermissionX.isGranted(this.pb.activity, str)) {
                this.pb.grantedPermissions.add(str);
            } else {
                arrayList.add(str);
            }
        }
        if (arrayList.isEmpty()) {
            finish();
        } else if (!this.pb.explainReasonBeforeRequest || (this.pb.explainReasonCallback == null && this.pb.explainReasonCallbackWithBeforeParam == null)) {
            this.pb.requestNow(this.pb.normalPermissions, this);
        } else {
            this.pb.explainReasonBeforeRequest = false;
            this.pb.deniedPermissions.addAll(arrayList);
            if (this.pb.explainReasonCallbackWithBeforeParam != null) {
                this.pb.explainReasonCallbackWithBeforeParam.onExplainReason(this.explainReasonScope, arrayList, true);
            } else {
                this.pb.explainReasonCallback.onExplainReason(this.explainReasonScope, arrayList);
            }
        }
    }

    @Override // com.slzhibo.library.utils.permission.request.ChainTask
    public void requestAgain(List<String> list) {
        HashSet hashSet = new HashSet(this.pb.grantedPermissions);
        hashSet.addAll(list);
        this.pb.requestNow(hashSet, this);
    }
}
