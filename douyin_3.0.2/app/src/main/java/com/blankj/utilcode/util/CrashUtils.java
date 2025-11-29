package com.blankj.utilcode.util;

import android.annotation.SuppressLint;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Environment;
import android.os.Process;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresPermission;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.Thread;
import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;

/* renamed from: com.blankj.utilcode.util.r */
/* loaded from: classes.dex */
public final class CrashUtils {

    /* renamed from: a */
    private static String f11127a;

    /* renamed from: b */
    private static String f11128b;

    /* renamed from: c */
    private static String f11129c;

    /* renamed from: d */
    private static int f11130d;

    /* renamed from: e */
    private static final String f11131e = System.getProperty("file.separator");
    @SuppressLint({"SimpleDateFormat"})

    /* renamed from: f */
    private static final Format f11132f = new SimpleDateFormat("MM-dd HH-mm-ss");

    /* renamed from: g */
    private static final Thread.UncaughtExceptionHandler f11133g;

    /* renamed from: h */
    private static final Thread.UncaughtExceptionHandler f11134h;

    /* renamed from: i */
    private static AbstractC1721a f11135i;

    /* compiled from: CrashUtils.java */
    /* renamed from: com.blankj.utilcode.util.r$a */
    /* loaded from: classes.dex */
    public interface AbstractC1721a {
        /* renamed from: a */
        void m26000a(String str, Throwable th);
    }

    static {
        try {
            PackageInfo packageInfo = Utils.m27424a().getPackageManager().getPackageInfo(Utils.m27424a().getPackageName(), 0);
            if (packageInfo != null) {
                f11129c = packageInfo.versionName;
                f11130d = packageInfo.versionCode;
            }
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        f11133g = Thread.getDefaultUncaughtExceptionHandler();
        f11134h = new Thread.UncaughtExceptionHandler() { // from class: com.blankj.utilcode.util.r.1
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                if (th != null) {
                    String format = CrashUtils.f11132f.format(new Date(System.currentTimeMillis()));
                    StringBuilder sb = new StringBuilder();
                    sb.append("************* Log Head ****************\nTime Of Crash      : " + format + "\nDevice Manufacturer: " + Build.MANUFACTURER + "\nDevice Model       : " + Build.MODEL + "\nAndroid Version    : " + Build.VERSION.RELEASE + "\nAndroid SDK        : " + Build.VERSION.SDK_INT + "\nApp VersionName    : " + CrashUtils.f11129c + "\nApp VersionCode    : " + CrashUtils.f11130d + "\n************* Log Head ****************\n\n");
                    sb.append(ThrowableUtils.m26697a(th));
                    String sb2 = sb.toString();
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(CrashUtils.f11128b == null ? CrashUtils.f11127a : CrashUtils.f11128b);
                    sb3.append(format);
                    sb3.append(".txt");
                    String sb4 = sb3.toString();
                    if (CrashUtils.m26008c(sb4)) {
                        CrashUtils.m26010b(sb2, sb4);
                    } else {
                        Log.e("CrashUtils", "create " + sb4 + " failed!");
                    }
                    if (CrashUtils.f11135i != null) {
                        CrashUtils.f11135i.m26000a(sb2, th);
                    }
                    if (CrashUtils.f11133g != null) {
                        CrashUtils.f11133g.uncaughtException(thread, th);
                    }
                } else if (CrashUtils.f11133g != null) {
                    CrashUtils.f11133g.uncaughtException(thread, null);
                } else {
                    Process.killProcess(Process.myPid());
                    System.exit(1);
                }
            }
        };
    }

    private CrashUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    @RequiresPermission("android.permission.WRITE_EXTERNAL_STORAGE")
    /* renamed from: a */
    public static void m26020a() {
        m26016a("");
    }

    @RequiresPermission("android.permission.WRITE_EXTERNAL_STORAGE")
    /* renamed from: a */
    public static void m26018a(@NonNull File file) {
        if (file != null) {
            m26015a(file.getAbsolutePath(), (AbstractC1721a) null);
            return;
        }
        throw new NullPointerException("Argument 'crashDir' of type File (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    @RequiresPermission("android.permission.WRITE_EXTERNAL_STORAGE")
    /* renamed from: a */
    public static void m26016a(String str) {
        m26015a(str, (AbstractC1721a) null);
    }

    @RequiresPermission("android.permission.WRITE_EXTERNAL_STORAGE")
    /* renamed from: a */
    public static void m26019a(AbstractC1721a aVar) {
        m26015a("", aVar);
    }

    @RequiresPermission("android.permission.WRITE_EXTERNAL_STORAGE")
    /* renamed from: a */
    public static void m26017a(@NonNull File file, AbstractC1721a aVar) {
        if (file != null) {
            m26015a(file.getAbsolutePath(), aVar);
            return;
        }
        throw new NullPointerException("Argument 'crashDir' of type File (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    @RequiresPermission("android.permission.WRITE_EXTERNAL_STORAGE")
    /* renamed from: a */
    public static void m26015a(String str, AbstractC1721a aVar) {
        if (m26006d(str)) {
            f11128b = null;
        } else {
            if (!str.endsWith(f11131e)) {
                str = str + f11131e;
            }
            f11128b = str;
        }
        if (!"mounted".equals(Environment.getExternalStorageState()) || Utils.m27424a().getExternalCacheDir() == null) {
            f11127a = Utils.m27424a().getCacheDir() + f11131e + "crash" + f11131e;
        } else {
            f11127a = Utils.m27424a().getExternalCacheDir() + f11131e + "crash" + f11131e;
        }
        f11135i = aVar;
        Thread.setDefaultUncaughtExceptionHandler(f11134h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m26010b(final String str, final String str2) {
        try {
            if (((Boolean) Executors.newSingleThreadExecutor().submit(new Callable<Boolean>() { // from class: com.blankj.utilcode.util.r.2
                /* renamed from: a */
                public Boolean call() {
                    Throwable th;
                    IOException e;
                    BufferedWriter bufferedWriter;
                    BufferedWriter bufferedWriter2 = null;
                    try {
                        try {
                            bufferedWriter = new BufferedWriter(new FileWriter(str2, true));
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (IOException e2) {
                        e = e2;
                    }
                    try {
                        bufferedWriter.write(str);
                        try {
                            bufferedWriter.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                        return true;
                    } catch (IOException e4) {
                        e = e4;
                        bufferedWriter2 = bufferedWriter;
                        e.printStackTrace();
                        if (bufferedWriter2 != null) {
                            try {
                                bufferedWriter2.close();
                            } catch (IOException e5) {
                                e5.printStackTrace();
                            }
                        }
                        return false;
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedWriter2 = bufferedWriter;
                        if (bufferedWriter2 != null) {
                            try {
                                bufferedWriter2.close();
                            } catch (IOException e6) {
                                e6.printStackTrace();
                            }
                        }
                        throw th;
                    }
                }
            }).get()).booleanValue()) {
                return;
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        } catch (ExecutionException e2) {
            e2.printStackTrace();
        }
        Log.e("CrashUtils", "write crash info to " + str2 + " failed!");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static boolean m26008c(String str) {
        File file = new File(str);
        if (file.exists()) {
            return file.isFile();
        }
        if (!m26012b(file.getParentFile())) {
            return false;
        }
        try {
            return file.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: b */
    private static boolean m26012b(File file) {
        return file != null && (!file.exists() ? file.mkdirs() : file.isDirectory());
    }

    /* renamed from: d */
    private static boolean m26006d(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!Character.isWhitespace(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}
