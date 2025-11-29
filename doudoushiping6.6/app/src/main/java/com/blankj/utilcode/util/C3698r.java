package com.blankj.utilcode.util;

import android.annotation.SuppressLint;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Environment;
import android.os.Process;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0215am;
import android.util.Log;
import com.one.cucumber.utils.C10723w;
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
/* loaded from: classes2.dex */
public final class C3698r {

    /* renamed from: a */
    private static String f11086a;

    /* renamed from: b */
    private static String f11087b;

    /* renamed from: c */
    private static String f11088c;

    /* renamed from: d */
    private static int f11089d;

    /* renamed from: e */
    private static final String f11090e = System.getProperty("file.separator");
    @SuppressLint({"SimpleDateFormat"})

    /* renamed from: f */
    private static final Format f11091f = new SimpleDateFormat("MM-dd HH-mm-ss");

    /* renamed from: g */
    private static final Thread.UncaughtExceptionHandler f11092g;

    /* renamed from: h */
    private static final Thread.UncaughtExceptionHandler f11093h;

    /* renamed from: i */
    private static AbstractC3701a f11094i;

    /* renamed from: com.blankj.utilcode.util.r$a */
    /* loaded from: classes2.dex */
    public interface AbstractC3701a {
        /* renamed from: a */
        void m58250a(String str, Throwable th);
    }

    static {
        try {
            PackageInfo packageInfo = Utils.m59791a().getPackageManager().getPackageInfo(Utils.m59791a().getPackageName(), 0);
            if (packageInfo != null) {
                f11088c = packageInfo.versionName;
                f11089d = packageInfo.versionCode;
            }
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        f11092g = Thread.getDefaultUncaughtExceptionHandler();
        f11093h = new Thread.UncaughtExceptionHandler() { // from class: com.blankj.utilcode.util.r.1
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                if (th != null) {
                    String format = C3698r.f11091f.format(new Date(System.currentTimeMillis()));
                    StringBuilder sb = new StringBuilder();
                    sb.append("************* Log Head ****************\nTime Of Crash      : " + format + "\nDevice Manufacturer: " + Build.MANUFACTURER + "\nDevice Model       : " + Build.MODEL + "\nAndroid Version    : " + Build.VERSION.RELEASE + "\nAndroid SDK        : " + Build.VERSION.SDK_INT + "\nApp VersionName    : " + C3698r.f11088c + "\nApp VersionCode    : " + C3698r.f11089d + "\n************* Log Head ****************\n\n");
                    sb.append(C3651ay.m58974a(th));
                    String sb2 = sb.toString();
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(C3698r.f11087b == null ? C3698r.f11086a : C3698r.f11087b);
                    sb3.append(format);
                    sb3.append(".txt");
                    String sb4 = sb3.toString();
                    if (C3698r.m58258c(sb4)) {
                        C3698r.m58260b(sb2, sb4);
                    } else {
                        Log.e("CrashUtils", "create " + sb4 + " failed!");
                    }
                    if (C3698r.f11094i != null) {
                        C3698r.f11094i.m58250a(sb2, th);
                    }
                    if (C3698r.f11092g != null) {
                        C3698r.f11092g.uncaughtException(thread, th);
                    }
                } else if (C3698r.f11092g != null) {
                    C3698r.f11092g.uncaughtException(thread, null);
                } else {
                    Process.killProcess(Process.myPid());
                    System.exit(1);
                }
            }
        };
    }

    private C3698r() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: a */
    public static void m58269a() {
        m58266a("");
    }

    @AbstractC0215am(m72225a = "android.permission.WRITE_EXTERNAL_STORAGE")
    /* renamed from: a */
    public static void m58268a(@AbstractC0208af File file) {
        if (file != null) {
            m58265a(file.getAbsolutePath(), (AbstractC3701a) null);
            return;
        }
        throw new NullPointerException("Argument 'crashDir' of type File (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    @AbstractC0215am(m72225a = "android.permission.WRITE_EXTERNAL_STORAGE")
    /* renamed from: a */
    public static void m58266a(String str) {
        m58265a(str, (AbstractC3701a) null);
    }

    @SuppressLint({"MissingPermission"})
    public static void init(AbstractC3701a aVar) {
        m58265a("", aVar);
    }

    @AbstractC0215am(m72225a = "android.permission.WRITE_EXTERNAL_STORAGE")
    /* renamed from: a */
    public static void m58267a(@AbstractC0208af File file, AbstractC3701a aVar) {
        if (file != null) {
            m58265a(file.getAbsolutePath(), aVar);
            return;
        }
        throw new NullPointerException("Argument 'crashDir' of type File (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    @AbstractC0215am(m72225a = "android.permission.WRITE_EXTERNAL_STORAGE")
    /* renamed from: a */
    public static void m58265a(String str, AbstractC3701a aVar) {
        if (m58256d(str)) {
            f11087b = null;
        } else {
            if (!str.endsWith(f11090e)) {
                str = str + f11090e;
            }
            f11087b = str;
        }
        if (!"mounted".equals(Environment.getExternalStorageState()) || Utils.m59791a().getExternalCacheDir() == null) {
            f11086a = Utils.m59791a().getCacheDir() + f11090e + C10723w.f36408g + f11090e;
        } else {
            f11086a = Utils.m59791a().getExternalCacheDir() + f11090e + C10723w.f36408g + f11090e;
        }
        f11094i = aVar;
        Thread.setDefaultUncaughtExceptionHandler(f11093h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m58260b(final String str, final String str2) {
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
    public static boolean m58258c(String str) {
        File file = new File(str);
        if (file.exists()) {
            return file.isFile();
        }
        if (!m58262b(file.getParentFile())) {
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
    private static boolean m58262b(File file) {
        return file != null && (!file.exists() ? file.mkdirs() : file.isDirectory());
    }

    /* renamed from: d */
    private static boolean m58256d(String str) {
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
