package com.blankj.utilcode.util;

import android.annotation.SuppressLint;
import android.os.Build;
import androidx.annotation.NonNull;
import java.io.File;
import java.lang.Thread;
import java.text.SimpleDateFormat;
import java.util.Date;

/* renamed from: com.blankj.utilcode.util.t */
/* loaded from: classes.dex */
public final class CrashUtils {

    /* renamed from: a */
    private static final String f12897a = System.getProperty("file.separator");

    /* renamed from: b */
    private static final Thread.UncaughtExceptionHandler f12898b = Thread.getDefaultUncaughtExceptionHandler();

    /* compiled from: CrashUtils.java */
    /* renamed from: com.blankj.utilcode.util.t$a */
    /* loaded from: classes.dex */
    public interface AbstractC2009a {
        /* renamed from: a */
        void m29029a(String str, Throwable th);
    }

    private CrashUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: a */
    public static void m29037a() {
        m29033a("");
    }

    /* renamed from: a */
    public static void m29035a(@NonNull File file) {
        if (file != null) {
            m29032a(file.getAbsolutePath(), (AbstractC2009a) null);
            return;
        }
        throw new NullPointerException("Argument 'crashDir' of type File (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m29033a(String str) {
        m29032a(str, (AbstractC2009a) null);
    }

    /* renamed from: a */
    public static void m29036a(AbstractC2009a aVar) {
        m29032a("", aVar);
    }

    /* renamed from: a */
    public static void m29034a(@NonNull File file, AbstractC2009a aVar) {
        if (file != null) {
            m29032a(file.getAbsolutePath(), aVar);
            return;
        }
        throw new NullPointerException("Argument 'crashDir' of type File (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m29032a(String str, AbstractC2009a aVar) {
        if (UtilsBridge.m29853o(str)) {
            if (!UtilsBridge.m29848t() || C1973bg.m29992a().getExternalFilesDir(null) == null) {
                str = C1973bg.m29992a().getFilesDir() + f12897a + "crash" + f12897a;
            } else {
                str = C1973bg.m29992a().getExternalFilesDir(null) + f12897a + "crash" + f12897a;
            }
        } else if (!str.endsWith(f12897a)) {
            str = str + f12897a;
        }
        Thread.setDefaultUncaughtExceptionHandler(m29030b(str, aVar));
    }

    /* renamed from: b */
    private static Thread.UncaughtExceptionHandler m29030b(final String str, final AbstractC2009a aVar) {
        return new Thread.UncaughtExceptionHandler() { // from class: com.blankj.utilcode.util.t.1
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(@NonNull Thread thread, @NonNull Throwable th) {
                if (thread == null) {
                    throw new NullPointerException("Argument 't' of type Thread (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
                } else if (th != null) {
                    String format = new SimpleDateFormat("yyyy_MM_dd-HH_mm_ss").format(new Date());
                    StringBuilder sb = new StringBuilder();
                    sb.append("************* Log Head ****************\nTime Of Crash      : " + format + "\nDevice Manufacturer: " + Build.MANUFACTURER + "\nDevice Model       : " + Build.MODEL + "\nAndroid Version    : " + Build.VERSION.RELEASE + "\nAndroid SDK        : " + Build.VERSION.SDK_INT + "\nApp VersionName    : " + UtilsBridge.m29868i() + "\nApp VersionCode    : " + UtilsBridge.m29864j() + "\n************* Log Head ****************\n\n");
                    sb.append(UtilsBridge.m29918a(th));
                    String sb2 = sb.toString();
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(str);
                    sb3.append(format);
                    sb3.append(".txt");
                    UtilsBridge.m29921a(sb3.toString(), sb2, true);
                    AbstractC2009a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.m29029a(sb2, th);
                    }
                    if (CrashUtils.f12898b != null) {
                        CrashUtils.f12898b.uncaughtException(thread, th);
                    }
                } else {
                    throw new NullPointerException("Argument 'e' of type Throwable (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
                }
            }
        };
    }
}
