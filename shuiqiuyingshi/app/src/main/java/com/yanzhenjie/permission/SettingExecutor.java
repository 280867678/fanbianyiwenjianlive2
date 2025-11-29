package com.yanzhenjie.permission;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.yanzhenjie.permission.target.Target;

/* loaded from: classes6.dex */
class SettingExecutor implements SettingService {
    private int mRequestCode;
    private Target target;

    @Override // com.yanzhenjie.permission.Cancelable
    public void cancel() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SettingExecutor(Target target, int i) {
        this.target = target;
        this.mRequestCode = i;
    }

    @Override // com.yanzhenjie.permission.SettingService
    public void execute() {
        Context context = this.target.getContext();
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", context.getPackageName(), null));
        this.target.startActivityForResult(intent, this.mRequestCode);
    }
}
