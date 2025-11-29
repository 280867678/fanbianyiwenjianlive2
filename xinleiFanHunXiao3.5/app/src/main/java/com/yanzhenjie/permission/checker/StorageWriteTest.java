package com.yanzhenjie.permission.checker;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import kbuild.autoconf;

/* loaded from: classes10.dex */
class StorageWriteTest implements PermissionTest {
    private Context mContext;

    /* JADX INFO: Access modifiers changed from: package-private */
    public StorageWriteTest(Context context) {
        this.mContext = context;
    }

    @Override // com.yanzhenjie.permission.checker.PermissionTest
    public boolean test() throws Throwable {
        if ((Build.VERSION.SDK_INT >= 29 && !Environment.isExternalStorageLegacy()) || !TextUtils.equals("mounted", Environment.getExternalStorageState())) {
            return true;
        }
        File externalFilesDir = this.mContext.getExternalFilesDir(null);
        if (!externalFilesDir.exists()) {
            return true;
        }
        File file = new File(externalFilesDir, autoconf.CONFIG_USERLAND_NAME);
        if (file.exists() && file.isFile() && !file.delete()) {
            return false;
        }
        if (!file.exists() && !file.mkdirs()) {
            return false;
        }
        File file2 = new File(file, "ANDROID.PERMISSION.TEST");
        if (file2.exists()) {
            return file2.delete();
        }
        return file2.createNewFile();
    }
}
