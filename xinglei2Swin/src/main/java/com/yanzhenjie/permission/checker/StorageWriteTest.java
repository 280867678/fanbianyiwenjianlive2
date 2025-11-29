package com.yanzhenjie.permission.checker;

import android.os.Environment;
import java.io.File;
import kbuild.autoconf;

class StorageWriteTest implements PermissionTest {
    StorageWriteTest() {
    }

    public boolean test() throws Throwable {
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        if (externalStorageDirectory.exists()) {
            if (externalStorageDirectory.canWrite()) {
                File file = new File(externalStorageDirectory, autoconf.CONFIG_USERLAND_NAME);
                if (file.exists() && file.isFile() && !file.delete()) {
                    return false;
                }
                if (!file.exists() && !file.mkdirs()) {
                    return false;
                }
                externalStorageDirectory = new File(file, "ANDROID.PERMISSION.TEST");
                if (externalStorageDirectory.exists()) {
                    return externalStorageDirectory.delete();
                }
                return externalStorageDirectory.createNewFile();
            }
        }
        return false;
    }
}
