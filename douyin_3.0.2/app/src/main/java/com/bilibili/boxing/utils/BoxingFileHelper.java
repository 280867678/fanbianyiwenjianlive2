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
    public static final String f10559a = "/bili/boxing";

    /* renamed from: a */
    public static boolean m27845a(String str) throws ExecutionException, InterruptedException {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        File file = new File(str);
        return file.exists() || file.mkdirs();
    }

    @Nullable
    /* renamed from: a */
    public static String m27847a(@NonNull Context context) {
        File cacheDir;
        if (context == null) {
            return null;
        }
        if (context.getApplicationContext().getCacheDir() == null) {
            BoxingLog.m27842a("cache dir do not exist.");
            return null;
        }
        String str = cacheDir.getAbsolutePath() + "/boxing";
        try {
            m27845a(str);
            BoxingLog.m27842a("cache dir is: " + str);
            return str;
        } catch (InterruptedException | ExecutionException unused) {
            BoxingLog.m27842a("cache dir " + str + " not exist");
            return null;
        }
    }

    @Nullable
    /* renamed from: a */
    public static String m27848a() {
        return m27844b(null);
    }

    @Nullable
    /* renamed from: b */
    public static String m27844b(String str) {
        File externalStoragePublicDirectory;
        if ("mounted".equals(Environment.getExternalStorageState())) {
            if (Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM) == null) {
                return null;
            }
            str = f10559a;
            if (TextUtils.isEmpty(str)) {
            }
            String str2 = externalStoragePublicDirectory.getAbsolutePath() + str;
            BoxingLog.m27842a("external DCIM is: " + str2);
            return str2;
        }
        BoxingLog.m27842a("external DCIM do not exist.");
        return null;
    }

    /* renamed from: c */
    public static boolean m27843c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return m27846a(new File(str));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m27846a(File file) {
        return file != null && file.exists() && file.isFile() && file.length() > 0 && file.canRead();
    }
}
