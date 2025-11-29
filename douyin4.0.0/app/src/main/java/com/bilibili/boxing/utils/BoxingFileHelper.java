package com.bilibili.boxing.utils;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import java.util.concurrent.ExecutionException;

/* renamed from: com.bilibili.boxing.utils.c */
/* loaded from: classes.dex */
public class BoxingFileHelper {

    /* renamed from: a */
    public static final String f12077a = "/bili/boxing";

    /* renamed from: a */
    public static boolean m31724a(String str) throws ExecutionException, InterruptedException {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        File file = new File(str);
        return file.exists() || file.mkdirs();
    }

    @Nullable
    /* renamed from: a */
    public static String m31726a(@NonNull Context context) {
        File cacheDir;
        if (context == null) {
            return null;
        }
        if (context.getApplicationContext().getCacheDir() == null) {
            BoxingLog.m31721a("cache dir do not exist.");
            return null;
        }
        String str = cacheDir.getAbsolutePath() + "/boxing";
        try {
            m31724a(str);
            BoxingLog.m31721a("cache dir is: " + str);
            return str;
        } catch (InterruptedException | ExecutionException unused) {
            BoxingLog.m31721a("cache dir " + str + " not exist");
            return null;
        }
    }

    @Nullable
    /* renamed from: a */
    public static String m31727a() {
        return m31723b(null);
    }

    @Nullable
    /* renamed from: b */
    public static String m31723b(String str) {
        File externalStoragePublicDirectory;
        if ("mounted".equals(Environment.getExternalStorageState())) {
            if (Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM) == null) {
                return null;
            }
            str = f12077a;
            if (TextUtils.isEmpty(str)) {
            }
            String str2 = externalStoragePublicDirectory.getAbsolutePath() + str;
            BoxingLog.m31721a("external DCIM is: " + str2);
            return str2;
        }
        BoxingLog.m31721a("external DCIM do not exist.");
        return null;
    }

    /* renamed from: c */
    public static boolean m31722c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return m31725a(new File(str));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m31725a(File file) {
        return file != null && file.exists() && file.isFile() && file.length() > 0 && file.canRead();
    }
}
