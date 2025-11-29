package com.tencent.smtt.utils;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import com.tencent.smtt.sdk.QbSdk;
import com.tencent.smtt.sdk.TbsConfig;
import java.io.File;

/* renamed from: com.tencent.smtt.utils.p */
public class C4762p {

    /* renamed from: a */
    private static File f2886a;

    /* renamed from: a */
    public static long m3129a() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return ((long) statFs.getBlockSize()) * ((long) statFs.getAvailableBlocks());
    }

    @TargetApi(9)
    /* renamed from: a */
    public static boolean m3130a(Context context) {
        File tbsFolderDir;
        if (context == null) {
            return false;
        }
        if (f2886a != null) {
            return true;
        }
        try {
            if (context.getApplicationInfo().processName.contains(TbsConfig.APP_WX) && (tbsFolderDir = QbSdk.getTbsFolderDir(context)) != null) {
                if (tbsFolderDir.isDirectory()) {
                    File file = new File(tbsFolderDir, "share");
                    if (!file.isDirectory() && !file.mkdir()) {
                        return false;
                    }
                    f2886a = file;
                    file.setExecutable(true, false);
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
