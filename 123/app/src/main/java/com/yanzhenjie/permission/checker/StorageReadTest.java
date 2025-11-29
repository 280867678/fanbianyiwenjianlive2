package com.yanzhenjie.permission.checker;

import android.os.Environment;
import java.io.File;

/* loaded from: classes14.dex */
class StorageReadTest implements PermissionTest {
    @Override // com.yanzhenjie.permission.checker.PermissionTest
    public boolean test() throws Throwable {
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        if (!externalStorageDirectory.exists() || !externalStorageDirectory.canRead()) {
            return false;
        }
        return externalStorageDirectory.lastModified() > 0 && externalStorageDirectory.list() != null;
    }
}
