package com.slzhibo.library.utils.permission.request;

import android.support.annotation.NonNull;
import java.util.List;

public class ForwardScope {
    private ChainTask chainTask;
    private PermissionBuilder pb;

    ForwardScope(PermissionBuilder permissionBuilder, ChainTask chainTask2) {
        this.pb = permissionBuilder;
        this.chainTask = chainTask2;
    }

    public void showForwardToSettingsDialog(List<String> list, String str, String str2, String str3) {
        this.pb.showHandlePermissionDialog(this.chainTask, false, list, str, str2, str3);
    }

    public void showForwardToSettingsDialog(List<String> list, String str, String str2) {
        showForwardToSettingsDialog(list, str, str2, null);
    }

    public void showForwardToSettingsDialog(@NonNull RationaleDialog rationaleDialog) {
        this.pb.showHandlePermissionDialog(this.chainTask, false, rationaleDialog);
    }
}
