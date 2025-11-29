package com.slzhibo.library.utils.permission.request;

import com.slzhibo.library.utils.permission.PermissionX;
import com.slzhibo.library.utils.permission.callback.RequestCallback;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public abstract class BaseTask implements ChainTask {
    ExplainScope explainReasonScope;
    ForwardScope forwardToSettingsScope;
    protected ChainTask next;

    /* renamed from: pb */
    protected PermissionBuilder f3220pb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public BaseTask(PermissionBuilder permissionBuilder) {
        this.f3220pb = permissionBuilder;
        this.explainReasonScope = new ExplainScope(this.f3220pb, this);
        this.forwardToSettingsScope = new ForwardScope(this.f3220pb, this);
    }

    @Override // com.slzhibo.library.utils.permission.request.ChainTask
    public ExplainScope getExplainScope() {
        return this.explainReasonScope;
    }

    @Override // com.slzhibo.library.utils.permission.request.ChainTask
    public ForwardScope getForwardScope() {
        return this.forwardToSettingsScope;
    }

    @Override // com.slzhibo.library.utils.permission.request.ChainTask
    public void finish() {
        ChainTask chainTask = this.next;
        if (chainTask != null) {
            chainTask.request();
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f3220pb.deniedPermissions);
        arrayList.addAll(this.f3220pb.permanentDeniedPermissions);
        arrayList.addAll(this.f3220pb.permissionsWontRequest);
        PermissionBuilder permissionBuilder = this.f3220pb;
        if (permissionBuilder.requireBackgroundLocationPermission) {
            if (PermissionX.isGranted(permissionBuilder.activity, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
                this.f3220pb.grantedPermissions.add("android.permission.ACCESS_BACKGROUND_LOCATION");
            } else {
                arrayList.add("android.permission.ACCESS_BACKGROUND_LOCATION");
            }
        }
        RequestCallback requestCallback = this.f3220pb.requestCallback;
        if (requestCallback != null) {
            requestCallback.onResult(arrayList.isEmpty(), new ArrayList(this.f3220pb.grantedPermissions), arrayList);
        }
    }
}
