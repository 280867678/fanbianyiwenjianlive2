package com.blankj.utilcode.util;

import android.app.ActivityManager;
import android.os.Environment;
import androidx.annotation.RequiresApi;
import java.io.File;

/* compiled from: CleanUtils.java */
/* loaded from: classes.dex */
public final class m {
    private m() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static boolean a(String str) {
        return i1.d(i1.d(str));
    }

    public static boolean b(String str) {
        return g1.a().deleteDatabase(str);
    }

    public static boolean c() {
        return i1.d(g1.a().getCacheDir());
    }

    public static boolean d() {
        return i1.d(new File(g1.a().getFilesDir().getParent(), "databases"));
    }

    public static boolean e() {
        return i1.d(g1.a().getFilesDir());
    }

    public static boolean f() {
        return i1.d(new File(g1.a().getFilesDir().getParent(), "shared_prefs"));
    }

    @RequiresApi(api = 19)
    public static void a() {
        ((ActivityManager) g1.a().getSystemService("activity")).clearApplicationUserData();
    }

    public static boolean b() {
        return "mounted".equals(Environment.getExternalStorageState()) && i1.d(g1.a().getExternalCacheDir());
    }
}
