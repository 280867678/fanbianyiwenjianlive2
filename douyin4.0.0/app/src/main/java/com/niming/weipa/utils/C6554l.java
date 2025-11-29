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
import com.blankj.utilcode.util.C1973bg;
import com.blankj.utilcode.util.ThrowableUtils;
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
/* renamed from: com.niming.weipa.utils.l */
/* loaded from: classes2.dex */
public final class C6554l {

    /* renamed from: a */
    private static String f32662a;

    /* renamed from: b */
    private static String f32663b;

    /* renamed from: c */
    private static String f32664c;

    /* renamed from: d */
    private static int f32665d;

    /* renamed from: e */
    private static final String f32666e = System.getProperty("file.separator");
    @SuppressLint({"SimpleDateFormat"})

    /* renamed from: f */
    private static final Format f32667f = new SimpleDateFormat("yyyy-MM-dd HH-mm-ss");

    /* renamed from: g */
    private static final Thread.UncaughtExceptionHandler f32668g;

    /* renamed from: h */
    private static final Thread.UncaughtExceptionHandler f32669h;

    /* renamed from: i */
    private static AbstractC6557a f32670i;

    /* compiled from: CrashUtils.java */
    /* renamed from: com.niming.weipa.utils.l$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6557a {
        /* renamed from: a */
        void m6509a(String str, Throwable th);
    }

    static {
        try {
            PackageInfo packageInfo = C1973bg.m29992a().getPackageManager().getPackageInfo(C1973bg.m29992a().getPackageName(), 0);
            if (packageInfo != null) {
                f32664c = packageInfo.versionName;
                f32665d = packageInfo.versionCode;
            }
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        f32668g = Thread.getDefaultUncaughtExceptionHandler();
        f32669h = new Thread.UncaughtExceptionHandler() { // from class: com.niming.weipa.utils.l.1
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                if (th != null) {
                    String format = C6554l.f32667f.format(new Date(System.currentTimeMillis()));
                    StringBuilder sb = new StringBuilder();
                    sb.append("************* Log Head ****************\nTime Of Crash      : " + format + "\nDevice Manufacturer: " + Build.MANUFACTURER + "\nDevice Model       : " + Build.MODEL + "\nAndroid Version    : " + Build.VERSION.RELEASE + "\nAndroid SDK        : " + Build.VERSION.SDK_INT + "\nApp VersionName    : " + C6554l.f32664c + "\nApp VersionCode    : " + C6554l.f32665d + "\n************* Log Head ****************\n\n");
                    sb.append(ThrowableUtils.m30173a(th));
                    String sb2 = sb.toString();
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(C6554l.f32663b == null ? C6554l.f32662a : C6554l.f32663b);
                    sb3.append(format);
                    sb3.append(".txt");
                    String sb4 = sb3.toString();
                    if (C6554l.m6517c(sb4)) {
                        C6554l.m6519b(sb2, sb4);
                    } else {
                        Log.e("CrashUtils", "create " + sb4 + " failed!");
                    }
                    Constraints a = new Constraints.C1298a().m34924a(NetworkType.CONNECTED).m34927a();
                    WorkManager.m34391a().m34386a((WorkRequest) new OneTimeWorkRequest.C1412a(UploadLogWork.class).m34344a(a).m34343a(new Data.C1300a().m34877a("file_name", sb4).m34885a()).m34334e());
                    if (C6554l.f32670i != null) {
                        C6554l.f32670i.m6509a(sb2, th);
                    }
                    if (C6554l.f32668g != null) {
                        C6554l.f32668g.uncaughtException(thread, th);
                    }
                } else if (C6554l.f32668g != null) {
                    C6554l.f32668g.uncaughtException(thread, null);
                } else {
                    Process.killProcess(Process.myPid());
                    System.exit(1);
                }
            }
        };
    }

    private C6554l() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static void m6529a() {
        m6525a("");
    }

    /* renamed from: a */
    public static void m6527a(@NonNull File file) {
        m6524a(file.getAbsolutePath(), (AbstractC6557a) null);
    }

    /* renamed from: a */
    public static void m6525a(String str) {
        m6524a(str, (AbstractC6557a) null);
    }

    /* renamed from: a */
    public static void m6528a(AbstractC6557a aVar) {
        m6524a("", aVar);
    }

    /* renamed from: a */
    public static void m6526a(@NonNull File file, AbstractC6557a aVar) {
        m6524a(file.getAbsolutePath(), aVar);
    }

    /* renamed from: a */
    public static void m6524a(String str, AbstractC6557a aVar) {
        if (m6515d(str)) {
            f32663b = null;
        } else {
            if (!str.endsWith(f32666e)) {
                str = str + f32666e;
            }
            f32663b = str;
        }
        if (!"mounted".equals(Environment.getExternalStorageState()) || C1973bg.m29992a().getExternalCacheDir() == null) {
            f32662a = C1973bg.m29992a().getCacheDir() + f32666e + "crash" + f32666e;
        } else {
            f32662a = C1973bg.m29992a().getExternalCacheDir() + f32666e + "crash" + f32666e;
        }
        f32670i = aVar;
        Thread.setDefaultUncaughtExceptionHandler(f32669h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m6519b(final String str, final String str2) {
        try {
            if (((Boolean) Executors.newSingleThreadExecutor().submit(new Callable<Boolean>() { // from class: com.niming.weipa.utils.l.2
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
    public static boolean m6517c(String str) {
        File file = new File(str);
        if (file.exists()) {
            return file.isFile();
        }
        if (!m6521b(file.getParentFile())) {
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
    private static boolean m6521b(File file) {
        return file != null && (!file.exists() ? file.mkdirs() : file.isDirectory());
    }

    /* renamed from: d */
    private static boolean m6515d(String str) {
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
