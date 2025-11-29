package com.niming.weipa.utils;

import android.annotation.SuppressLint;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Environment;
import android.os.Process;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.work.Constraints;
import androidx.work.Data;
import androidx.work.NetworkType;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import androidx.work.WorkRequest;
import com.blankj.utilcode.util.ThrowableUtils;
import com.blankj.utilcode.util.Utils;
import com.niming.weipa.work.UploadLogWork;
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

/* compiled from: CrashUtils.java */
/* renamed from: com.niming.weipa.utils.k */
/* loaded from: classes2.dex */
public final class C5511k {

    /* renamed from: a */
    private static String f29138a;

    /* renamed from: b */
    private static String f29139b;

    /* renamed from: c */
    private static String f29140c;

    /* renamed from: d */
    private static int f29141d;

    /* renamed from: e */
    private static final String f29142e = System.getProperty("file.separator");
    @SuppressLint({"SimpleDateFormat"})

    /* renamed from: f */
    private static final Format f29143f = new SimpleDateFormat("yyyy-MM-dd HH-mm-ss");

    /* renamed from: g */
    private static final Thread.UncaughtExceptionHandler f29144g;

    /* renamed from: h */
    private static final Thread.UncaughtExceptionHandler f29145h;

    /* renamed from: i */
    private static AbstractC5514a f29146i;

    /* compiled from: CrashUtils.java */
    /* renamed from: com.niming.weipa.utils.k$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5514a {
        /* renamed from: a */
        void m6425a(String str, Throwable th);
    }

    static {
        try {
            PackageInfo packageInfo = Utils.m27424a().getPackageManager().getPackageInfo(Utils.m27424a().getPackageName(), 0);
            if (packageInfo != null) {
                f29140c = packageInfo.versionName;
                f29141d = packageInfo.versionCode;
            }
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        f29144g = Thread.getDefaultUncaughtExceptionHandler();
        f29145h = new Thread.UncaughtExceptionHandler() { // from class: com.niming.weipa.utils.k.1
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                if (th != null) {
                    String format = C5511k.f29143f.format(new Date(System.currentTimeMillis()));
                    StringBuilder sb = new StringBuilder();
                    sb.append("************* Log Head ****************\nTime Of Crash      : " + format + "\nDevice Manufacturer: " + Build.MANUFACTURER + "\nDevice Model       : " + Build.MODEL + "\nAndroid Version    : " + Build.VERSION.RELEASE + "\nAndroid SDK        : " + Build.VERSION.SDK_INT + "\nApp VersionName    : " + C5511k.f29140c + "\nApp VersionCode    : " + C5511k.f29141d + "\n************* Log Head ****************\n\n");
                    sb.append(ThrowableUtils.m26697a(th));
                    String sb2 = sb.toString();
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(C5511k.f29139b == null ? C5511k.f29138a : C5511k.f29139b);
                    sb3.append(format);
                    sb3.append(".txt");
                    String sb4 = sb3.toString();
                    if (C5511k.m6433c(sb4)) {
                        C5511k.m6435b(sb2, sb4);
                    } else {
                        Log.e("CrashUtils", "create " + sb4 + " failed!");
                    }
                    Constraints a = new Constraints.C1114a().m30952a(NetworkType.CONNECTED).m30955a();
                    WorkManager.m30518a().m30515a((WorkRequest) new OneTimeWorkRequest.C1118a(UploadLogWork.class).m30486a(a).m30485a(new Data.C1116a().m30911a("file_name", sb4).m30918a()).m30477e());
                    if (C5511k.f29146i != null) {
                        C5511k.f29146i.m6425a(sb2, th);
                    }
                    if (C5511k.f29144g != null) {
                        C5511k.f29144g.uncaughtException(thread, th);
                    }
                } else if (C5511k.f29144g != null) {
                    C5511k.f29144g.uncaughtException(thread, null);
                } else {
                    Process.killProcess(Process.myPid());
                    System.exit(1);
                }
            }
        };
    }

    private C5511k() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static void m6445a() {
        m6441a("");
    }

    /* renamed from: a */
    public static void m6443a(@NonNull File file) {
        m6440a(file.getAbsolutePath(), (AbstractC5514a) null);
    }

    /* renamed from: a */
    public static void m6441a(String str) {
        m6440a(str, (AbstractC5514a) null);
    }

    /* renamed from: a */
    public static void m6444a(AbstractC5514a aVar) {
        m6440a("", aVar);
    }

    /* renamed from: a */
    public static void m6442a(@NonNull File file, AbstractC5514a aVar) {
        m6440a(file.getAbsolutePath(), aVar);
    }

    /* renamed from: a */
    public static void m6440a(String str, AbstractC5514a aVar) {
        if (m6431d(str)) {
            f29139b = null;
        } else {
            if (!str.endsWith(f29142e)) {
                str = str + f29142e;
            }
            f29139b = str;
        }
        if (!"mounted".equals(Environment.getExternalStorageState()) || Utils.m27424a().getExternalCacheDir() == null) {
            f29138a = Utils.m27424a().getCacheDir() + f29142e + "crash" + f29142e;
        } else {
            f29138a = Utils.m27424a().getExternalCacheDir() + f29142e + "crash" + f29142e;
        }
        f29146i = aVar;
        Thread.setDefaultUncaughtExceptionHandler(f29145h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m6435b(final String str, final String str2) {
        try {
            if (((Boolean) Executors.newSingleThreadExecutor().submit(new Callable<Boolean>() { // from class: com.niming.weipa.utils.k.2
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
    public static boolean m6433c(String str) {
        File file = new File(str);
        if (file.exists()) {
            return file.isFile();
        }
        if (!m6437b(file.getParentFile())) {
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
    private static boolean m6437b(File file) {
        return file != null && (!file.exists() ? file.mkdirs() : file.isDirectory());
    }

    /* renamed from: d */
    private static boolean m6431d(String str) {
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
