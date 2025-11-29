package com.niming.weipa.utils;

import android.annotation.SuppressLint;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Environment;
import android.os.Process;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.work.NetworkType;
import androidx.work.b;
import androidx.work.d;
import androidx.work.k;
import androidx.work.q;
import androidx.work.s;
import com.blankj.utilcode.util.c1;
import com.blankj.utilcode.util.g1;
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
/* loaded from: classes2.dex */
public final class l {

    /* renamed from: a  reason: collision with root package name */
    private static String f9311a;

    /* renamed from: b  reason: collision with root package name */
    private static String f9312b;

    /* renamed from: c  reason: collision with root package name */
    private static String f9313c;

    /* renamed from: d  reason: collision with root package name */
    private static int f9314d;
    private static final String e = System.getProperty("file.separator");
    @SuppressLint({"SimpleDateFormat"})
    private static final Format f = new SimpleDateFormat("yyyy-MM-dd HH-mm-ss");
    private static final Thread.UncaughtExceptionHandler g;
    private static final Thread.UncaughtExceptionHandler h;
    private static c i;

    /* compiled from: CrashUtils.java */
    /* loaded from: classes2.dex */
    static class a implements Thread.UncaughtExceptionHandler {
        a() {
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            if (th != null) {
                String format = l.f.format(new Date(System.currentTimeMillis()));
                StringBuilder sb = new StringBuilder();
                sb.append("************* Log Head ****************\nTime Of Crash      : " + format + "\nDevice Manufacturer: " + Build.MANUFACTURER + "\nDevice Model       : " + Build.MODEL + "\nAndroid Version    : " + Build.VERSION.RELEASE + "\nAndroid SDK        : " + Build.VERSION.SDK_INT + "\nApp VersionName    : " + l.f9313c + "\nApp VersionCode    : " + l.f9314d + "\n************* Log Head ****************\n\n");
                sb.append(c1.a(th));
                String sb2 = sb.toString();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(l.f9312b == null ? l.f9311a : l.f9312b);
                sb3.append(format);
                sb3.append(".txt");
                String sb4 = sb3.toString();
                if (l.b(sb4)) {
                    l.b(sb2, sb4);
                } else {
                    Log.e("CrashUtils", "create " + sb4 + " failed!");
                }
                androidx.work.b a2 = new b.a().a(NetworkType.CONNECTED).a();
                q.e().a((s) new k.a(UploadLogWork.class).a(a2).a(new d.a().a("file_name", sb4).a()).a());
                if (l.i != null) {
                    l.i.a(sb2, th);
                }
                if (l.g != null) {
                    l.g.uncaughtException(thread, th);
                }
            } else if (l.g != null) {
                l.g.uncaughtException(thread, null);
            } else {
                Process.killProcess(Process.myPid());
                System.exit(1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CrashUtils.java */
    /* loaded from: classes2.dex */
    public static class b implements Callable<Boolean> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f9315a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f9316b;

        b(String str, String str2) {
            this.f9315a = str;
            this.f9316b = str2;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Boolean call() {
            Throwable th;
            IOException e;
            BufferedWriter bufferedWriter;
            BufferedWriter bufferedWriter2 = null;
            try {
                try {
                    bufferedWriter = new BufferedWriter(new FileWriter(this.f9315a, true));
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (IOException e2) {
                e = e2;
            }
            try {
                bufferedWriter.write(this.f9316b);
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
    }

    /* compiled from: CrashUtils.java */
    /* loaded from: classes2.dex */
    public interface c {
        void a(String str, Throwable th);
    }

    static {
        try {
            PackageInfo packageInfo = g1.a().getPackageManager().getPackageInfo(g1.a().getPackageName(), 0);
            if (packageInfo != null) {
                f9313c = packageInfo.versionName;
                f9314d = packageInfo.versionCode;
            }
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
        }
        g = Thread.getDefaultUncaughtExceptionHandler();
        h = new a();
    }

    private l() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static void h() {
        c("");
    }

    public static void b(@NonNull File file) {
        a(file.getAbsolutePath(), (c) null);
    }

    public static void c(String str) {
        a(str, (c) null);
    }

    private static boolean d(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (!Character.isWhitespace(str.charAt(i2))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(String str, String str2) {
        try {
            if (((Boolean) Executors.newSingleThreadExecutor().submit(new b(str2, str)).get()).booleanValue()) {
                return;
            }
        } catch (InterruptedException e2) {
            e2.printStackTrace();
        } catch (ExecutionException e3) {
            e3.printStackTrace();
        }
        Log.e("CrashUtils", "write crash info to " + str2 + " failed!");
    }

    public static void a(c cVar) {
        a("", cVar);
    }

    public static void a(@NonNull File file, c cVar) {
        a(file.getAbsolutePath(), cVar);
    }

    public static void a(String str, c cVar) {
        if (d(str)) {
            f9312b = null;
        } else {
            if (!str.endsWith(e)) {
                str = str + e;
            }
            f9312b = str;
        }
        if (!"mounted".equals(Environment.getExternalStorageState()) || g1.a().getExternalCacheDir() == null) {
            f9311a = g1.a().getCacheDir() + e + "crash" + e;
        } else {
            f9311a = g1.a().getExternalCacheDir() + e + "crash" + e;
        }
        i = cVar;
        Thread.setDefaultUncaughtExceptionHandler(h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(String str) {
        File file = new File(str);
        if (file.exists()) {
            return file.isFile();
        }
        if (!a(file.getParentFile())) {
            return false;
        }
        try {
            return file.createNewFile();
        } catch (IOException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    private static boolean a(File file) {
        return file != null && (!file.exists() ? file.mkdirs() : file.isDirectory());
    }
}
