package com.slzhibo.library.utils.permission.request;

import android.content.Context;
import com.slzhibo.library.utils.permission.PermissionX;
import com.slzhibo.library.utils.permission.callback.RequestCallback;
import java.util.ArrayList;
import java.util.List;

abstract class BaseTask implements ChainTask {
    ExplainScope explainReasonScope = new ExplainScope(this.pb, this);
    ForwardScope forwardToSettingsScope = new ForwardScope(this.pb, this);
    protected ChainTask next;
    protected PermissionBuilder pb;

    BaseTask(PermissionBuilder permissionBuilder) {
        this.pb = permissionBuilder;
    }

    public ExplainScope getExplainScope() {
        return this.explainReasonScope;
    }

    public ForwardScope getForwardScope() {
        return this.forwardToSettingsScope;
    }

    public void finish() {
        ChainTask chainTask = this.next;
        if (chainTask != null) {
            chainTask.request();
            return;
        }
        List arrayList = new ArrayList();
        arrayList.addAll(this.pb.deniedPermissions);
        arrayList.addAll(this.pb.permanentDeniedPermissions);
        arrayList.addAll(this.pb.permissionsWontRequest);
        PermissionBuilder permissionBuilder = this.pb;
        if (permissionBuilder.requireBackgroundLocationPermission) {
            Context context = permissionBuilder.activity;
            String str = RequestBackgroundLocationPermission.ACCESS_BACKGROUND_LOCATION;
            if (PermissionX.isGranted(context, str)) {
                this.pb.grantedPermissions.add(str);
            } else {
                arrayList.add(str);
            }
        }
        RequestCallback requestCallback = this.pb.requestCallback;
        if (requestCallback != null) {
            requestCallback.onResult(arrayList.isEmpty(), new ArrayList(this.pb.grantedPermissions), arrayList);
        }
    }
}
