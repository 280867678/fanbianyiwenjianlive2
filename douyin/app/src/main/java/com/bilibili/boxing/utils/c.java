package com.bilibili.boxing.utils;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import java.util.concurrent.ExecutionException;

/* compiled from: BoxingFileHelper.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static final String f3394a = "/bili/boxing";

    public static boolean a(String str) throws ExecutionException, InterruptedException {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        File file = new File(str);
        return file.exists() || file.mkdirs();
    }

    @Nullable
    public static String b(String str) {
        File externalStoragePublicDirectory;
        if ("mounted".equals(Environment.getExternalStorageState())) {
            if (Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM) == null) {
                return null;
            }
            if (TextUtils.isEmpty(str)) {
                str = f3394a;
            }
            String str2 = externalStoragePublicDirectory.getAbsolutePath() + str;
            d.a("external DCIM is: " + str2);
            return str2;
        }
        d.a("external DCIM do not exist.");
        return null;
    }

    public static boolean c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return a(new File(str));
    }

    @Nullable
    public static String a(@NonNull Context context) {
        File cacheDir;
        if (context == null) {
            return null;
        }
        if (context.getApplicationContext().getCacheDir() == null) {
            d.a("cache dir do not exist.");
            return null;
        }
        String str = cacheDir.getAbsolutePath() + "/boxing";
        try {
            a(str);
            d.a("cache dir is: " + str);
            return str;
        } catch (InterruptedException | ExecutionException unused) {
            d.a("cache dir " + str + " not exist");
            return null;
        }
    }

    @Nullable
    public static String a() {
        return b(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(File file) {
        return file != null && file.exists() && file.isFile() && file.length() > 0 && file.canRead();
    }
}
