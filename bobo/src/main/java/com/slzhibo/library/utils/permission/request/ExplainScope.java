package com.slzhibo.library.utils.permission.request;

import android.support.annotation.NonNull;
import java.util.List;

public class ExplainScope {
    private ChainTask chainTask;
    private PermissionBuilder pb;

    ExplainScope(PermissionBuilder permissionBuilder, ChainTask chainTask2) {
        this.pb = permissionBuilder;
        this.chainTask = chainTask2;
    }

    public void showRequestReasonDialog(List<String> list, String str, String str2, String str3) {
        this.pb.showHandlePermissionDialog(this.chainTask, true, list, str, str2, str3);
    }

    public void showRequestReasonDialog(List<String> list, String str, String str2) {
        showRequestReasonDialog(list, str, str2, null);
    }

    public void showRequestReasonDialog(@NonNull RationaleDialog rationaleDialog) {
        this.pb.showHandlePermissionDialog(this.chainTask, true, rationaleDialog);
    }
}
