package com.slzhibo.library.utils.permission.request;

import androidx.annotation.NonNull;
import java.util.List;

/* loaded from: classes6.dex */
public class ForwardScope {
    private ChainTask chainTask;

    /* renamed from: pb */
    private PermissionBuilder f3222pb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ForwardScope(PermissionBuilder permissionBuilder, ChainTask chainTask) {
        this.f3222pb = permissionBuilder;
        this.chainTask = chainTask;
    }

    public void showForwardToSettingsDialog(List<String> list, String str, String str2, String str3) {
        this.f3222pb.showHandlePermissionDialog(this.chainTask, false, list, str, str2, str3);
    }

    public void showForwardToSettingsDialog(List<String> list, String str, String str2) {
        showForwardToSettingsDialog(list, str, str2, null);
    }

    public void showForwardToSettingsDialog(@NonNull RationaleDialog rationaleDialog) {
        this.f3222pb.showHandlePermissionDialog(this.chainTask, false, rationaleDialog);
    }
}
