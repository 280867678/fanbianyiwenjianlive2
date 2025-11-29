package com.bytedance.pangle.c;

import android.app.Application;
import android.os.Environment;
import android.text.TextUtils;
import com.alibaba.android.arouter.utils.Consts;
import com.bytedance.pangle.GlobalParam;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.ZeusConstants;
import java.io.File;

/* loaded from: classes7.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private static File f882a;

    /* renamed from: b  reason: collision with root package name */
    private static File f883b;
    private static File c;

    private static void d() {
        if (f882a == null) {
            File filesDir = Zeus.getAppApplication().getFilesDir();
            File file = new File(filesDir, ZeusConstants.BASE_LIB_NAME + ZeusConstants.c);
            f882a = file;
            a(file);
        }
    }

    private static String a(File file) {
        if (file != null) {
            if (!file.exists()) {
                file.mkdirs();
            }
            return file.getPath();
        }
        return null;
    }

    private static String a(String... strArr) {
        d();
        File file = f882a;
        if (strArr.length > 0) {
            for (String str : strArr) {
                if (!TextUtils.isEmpty(str)) {
                    file = new File(file, str);
                }
            }
        }
        return a(file);
    }

    public static String a() {
        Application appApplication = Zeus.getAppApplication();
        if (f883b == null) {
            File downloadDir = GlobalParam.getInstance().getDownloadDir();
            if (downloadDir == null) {
                File filesDir = appApplication.getFilesDir();
                downloadDir = new File(filesDir, Consts.DOT + ZeusConstants.BASE_LIB_NAME + ZeusConstants.f862b);
            }
            f883b = downloadDir;
        }
        return a(f883b);
    }

    public static String b() {
        Application appApplication = Zeus.getAppApplication();
        if (c == null) {
            File filesDir = appApplication.getFilesDir();
            c = new File(filesDir, Consts.DOT + ZeusConstants.BASE_LIB_NAME + ZeusConstants.f861a);
        }
        return a(c);
    }

    public static String c() {
        Application appApplication = Zeus.getAppApplication();
        try {
            if (!"mounted".equals(Environment.getExternalStorageState())) {
                return null;
            }
            File externalFilesDir = appApplication.getExternalFilesDir(Consts.DOT + ZeusConstants.BASE_LIB_NAME + ZeusConstants.f862b);
            if (externalFilesDir == null) {
                return null;
            }
            return a(externalFilesDir);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String a(String str, int i) {
        d();
        File file = f882a;
        String[] strArr = {str, "version-".concat(String.valueOf(i))};
        for (int i2 = 0; i2 < 2; i2++) {
            String str2 = strArr[i2];
            if (!TextUtils.isEmpty(str2)) {
                file = new File(file, str2);
            }
        }
        if (file != null) {
            return file.getPath();
        }
        return null;
    }

    public static String a(String str) {
        return a(str);
    }

    public static String b(String str, int i) {
        return new File(a(str, "version-".concat(String.valueOf(i)), "apk"), "base-1.apk").getPath();
    }

    public static String c(String str, int i) {
        return a(str, "version-".concat(String.valueOf(i)), "dalvik-cache");
    }

    public static String d(String str, int i) {
        return a(str, "version-".concat(String.valueOf(i)), "lib");
    }
}
