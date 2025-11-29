package com.cjt2325.cameralibrary.p263c;

import android.os.Environment;
import java.io.File;

/* renamed from: com.cjt2325.cameralibrary.c.e */
/* loaded from: classes.dex */
public class FileUtil {

    /* renamed from: a */
    private static final File f14548a = Environment.getExternalStorageDirectory();

    /* renamed from: b */
    private static String f14549b = "";

    /* renamed from: c */
    private static String f14550c = "JCamera";

    /* renamed from: a */
    public static boolean m10273a(String str) {
        File file = new File(str);
        if (file.exists()) {
            return file.delete();
        }
        return false;
    }
}
