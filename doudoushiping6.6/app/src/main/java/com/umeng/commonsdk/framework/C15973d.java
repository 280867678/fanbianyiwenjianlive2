package com.umeng.commonsdk.framework;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import com.umeng.commonsdk.proguard.C16030ag;
import com.umeng.commonsdk.statistics.p407a.C16138j;
import com.umeng.commonsdk.statistics.p409c.C16165a;
import com.umeng.commonsdk.statistics.p409c.C16170d;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* renamed from: com.umeng.commonsdk.framework.d */
/* loaded from: classes3.dex */
public class C15973d {

    /* renamed from: a */
    private static final String f49572a = "last_successful_build_time";

    /* renamed from: b */
    private static Object f49573b = new Object();

    /* renamed from: c */
    private static String f49574c = "envelope";

    /* renamed from: d */
    private static String f49575d = null;

    /* renamed from: e */
    private static Object f49576e = new Object();

    /* renamed from: a */
    public static String m24674a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        try {
            int myPid = Process.myPid();
            ActivityManager activityManager = (ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
            if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null || runningAppProcesses.size() <= 0) {
                return "";
            }
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == myPid) {
                    return runningAppProcessInfo.processName;
                }
            }
            return "";
        } catch (Throwable th) {
            C16030ag.m24421a(context.getApplicationContext(), th);
            return "";
        }
    }

    /* renamed from: a */
    private static boolean m24672a(Context context, String str) {
        if (context == null) {
            return false;
        }
        Context applicationContext = context.getApplicationContext();
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                if (((Integer) Class.forName("android.content.Context").getMethod("checkSelfPermission", String.class).invoke(context, str)).intValue() != 0) {
                    return false;
                }
            } catch (Throwable th) {
                C16030ag.m24421a(applicationContext, th);
                return false;
            }
        } else {
            try {
                if (applicationContext.getPackageManager().checkPermission(str, applicationContext.getPackageName()) != 0) {
                    return false;
                }
            } catch (Throwable th2) {
                C16030ag.m24421a(applicationContext, th2);
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public static boolean m24668b(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        try {
            if (!m24672a(context, "android.permission.ACCESS_NETWORK_STATE") || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
                return false;
            }
            return activeNetworkInfo.isConnectedOrConnecting();
        } catch (Throwable th) {
            C16030ag.m24421a(context.getApplicationContext(), th);
            return false;
        }
    }

    /* renamed from: c */
    public static int m24666c(Context context) {
        String[] list;
        if (context != null) {
            try {
                File file = new File(m24660h(context));
                synchronized (f49576e) {
                    if (file.isDirectory() && (list = file.list()) != null) {
                        return list.length;
                    }
                }
            } catch (Throwable th) {
                C16030ag.m24421a(context, th);
            }
        }
        return 0;
    }

    /* renamed from: a */
    private static long m24675a(long j, long j2) {
        return (j < j2 ? j2 - j : j - j2) / 86400000;
    }

    /* renamed from: d */
    public static void m24664d(final Context context) {
        File file = new File(m24660h(context));
        synchronized (f49576e) {
            File[] listFiles = file.listFiles();
            if (listFiles != null && listFiles.length > 100) {
                Arrays.sort(listFiles, new Comparator<File>() { // from class: com.umeng.commonsdk.framework.d.1
                    /* renamed from: a */
                    public int compare(File file2, File file3) {
                        String name = file2.getName();
                        String name2 = file3.getName();
                        String c = C15973d.m24665c(name);
                        String c2 = C15973d.m24665c(name2);
                        if (!TextUtils.isEmpty(c) && !TextUtils.isEmpty(c2)) {
                            try {
                                long longValue = Long.valueOf(c).longValue() - Long.valueOf(c2).longValue();
                                if (longValue > 0) {
                                    return 1;
                                }
                                return longValue == 0 ? 0 : -1;
                            } catch (NumberFormatException e) {
                                C16030ag.m24421a(context, e);
                            }
                        }
                        return 1;
                    }
                });
                if (listFiles.length > 100) {
                    C16138j.m23897b("--->>> biger than 10");
                    for (int i = 0; i < listFiles.length - 100; i++) {
                        if (!listFiles[i].delete()) {
                            C16138j.m23897b("--->>> remove [" + i + "] file fail.");
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static String m24665c(String str) {
        Context a = C15976e.m24655a();
        if (!TextUtils.isEmpty(str)) {
            int indexOf = str.indexOf(95) + 1;
            try {
                return str.substring(indexOf, str.indexOf(95, indexOf));
            } catch (IndexOutOfBoundsException e) {
                C16030ag.m24421a(a, e);
            }
        }
        return "";
    }

    /* renamed from: e */
    public static File m24663e(final Context context) {
        if (context == null) {
            return null;
        }
        File file = new File(m24660h(context));
        synchronized (f49576e) {
            File[] listFiles = file.listFiles();
            if (!(listFiles == null || listFiles.length == 0)) {
                Arrays.sort(listFiles, new Comparator<File>() { // from class: com.umeng.commonsdk.framework.d.2
                    /* renamed from: a */
                    public int compare(File file2, File file3) {
                        String name = file2.getName();
                        String name2 = file3.getName();
                        String c = C15973d.m24665c(name);
                        String c2 = C15973d.m24665c(name2);
                        if (!TextUtils.isEmpty(c) && !TextUtils.isEmpty(c2)) {
                            try {
                                long longValue = Long.valueOf(c).longValue() - Long.valueOf(c2).longValue();
                                if (longValue > 0) {
                                    return 1;
                                }
                                return longValue == 0 ? 0 : -1;
                            } catch (NumberFormatException e) {
                                C16030ag.m24421a(context, e);
                            }
                        }
                        return 1;
                    }
                });
                return listFiles[0];
            }
            return null;
        }
    }

    /* renamed from: f */
    public static void m24662f(Context context) {
        if (context != null) {
            try {
                String g = m24661g(context);
                if (!TextUtils.isEmpty(g) && !g.equals(f49574c)) {
                    File file = new File(context.getFilesDir().getAbsolutePath() + "/." + g);
                    if (file.exists()) {
                        File[] listFiles = file.listFiles();
                        if (listFiles != null && listFiles.length != 0) {
                            String h = m24660h(context);
                            for (int i = 0; i < listFiles.length; i++) {
                                File file2 = listFiles[i];
                                file2.renameTo(new File(h + "/" + listFiles[i].getName()));
                            }
                            if (file.isDirectory()) {
                                file.delete();
                            }
                        } else if (file.isDirectory()) {
                            file.delete();
                        }
                    }
                }
            } catch (Throwable th) {
                C16030ag.m24421a(context, th);
            }
        }
    }

    /* renamed from: g */
    public static String m24661g(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        if (activityManager != null) {
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
            if (runningAppProcesses == null) {
                C16138j.m23897b("--->>> getEnvelopeDir: can't get process name, use default envelope directory.");
                return f49574c;
            } else if (runningAppProcesses.size() == 0) {
                return f49574c;
            } else {
                try {
                    for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                        if (runningAppProcessInfo.pid == Process.myPid()) {
                            String replace = runningAppProcessInfo.processName.replace(':', '_');
                            C16138j.m23897b("--->>> getEnvelopeDir: use current process name as envelope directory.");
                            return replace;
                        }
                    }
                } catch (Throwable th) {
                    C16030ag.m24421a(context, th);
                }
            }
        }
        return f49574c;
    }

    /* renamed from: h */
    public static String m24660h(Context context) {
        String str;
        synchronized (f49576e) {
            if (f49575d == null) {
                f49575d = context.getFilesDir().getAbsolutePath() + "/." + f49574c;
            }
            File file = new File(f49575d);
            if (!file.exists() && !file.mkdir()) {
                C16138j.m23897b("--->>> Create Envelope Directory failed!!!");
            }
            str = f49575d;
        }
        return str;
    }

    /* renamed from: i */
    public static long m24659i(Context context) {
        long j;
        synchronized (f49573b) {
            j = C16165a.m23797a(context).getLong(f49572a, 0L);
        }
        return j;
    }

    /* renamed from: j */
    private static void m24658j(Context context) {
        synchronized (f49573b) {
            SharedPreferences a = C16165a.m23797a(context);
            a.edit().putLong(f49572a, System.currentTimeMillis()).commit();
        }
    }

    /* renamed from: a */
    public static int m24671a(Context context, String str, byte[] bArr) {
        Throwable th;
        IOException e;
        FileOutputStream fileOutputStream;
        if (bArr == null) {
            return 101;
        }
        File file = new File(m24660h(context) + "/" + str);
        synchronized (f49576e) {
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    fileOutputStream = new FileOutputStream(file);
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                    fileOutputStream.write(bArr);
                    fileOutputStream.close();
                    if (C16170d.m23782a(context).m23781a(str)) {
                        m24658j(context);
                    }
                    return 0;
                } catch (IOException e2) {
                    e = e2;
                    fileOutputStream2 = fileOutputStream;
                    C16030ag.m24421a(context, e);
                    if (fileOutputStream2 != null) {
                        fileOutputStream2.close();
                    }
                    return 101;
                } catch (Throwable th3) {
                    th = th3;
                    fileOutputStream2 = fileOutputStream;
                    if (fileOutputStream2 != null) {
                        fileOutputStream2.close();
                    }
                    throw th;
                }
            } catch (IOException e3) {
                e = e3;
            }
        }
    }

    /* renamed from: a */
    public static boolean m24670a(File file) {
        C15976e.m24655a();
        synchronized (f49576e) {
            if (file != null) {
                try {
                    if (file.exists()) {
                        return file.delete();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        }
    }

    /* renamed from: a */
    public static byte[] m24669a(String str) throws IOException {
        FileChannel fileChannel;
        Throwable th;
        IOException e;
        byte[] bArr;
        Context a = C15976e.m24655a();
        synchronized (f49576e) {
            try {
                try {
                    fileChannel = new RandomAccessFile(str, "r").getChannel();
                } catch (IOException e2) {
                    e = e2;
                    fileChannel = null;
                } catch (Throwable th2) {
                    th = th2;
                    fileChannel = null;
                    fileChannel.close();
                    throw th;
                }
                try {
                    try {
                        MappedByteBuffer load = fileChannel.map(FileChannel.MapMode.READ_ONLY, 0L, fileChannel.size()).load();
                        System.out.println(load.isLoaded());
                        bArr = new byte[(int) fileChannel.size()];
                        if (load.remaining() > 0) {
                            load.get(bArr, 0, load.remaining());
                        }
                        fileChannel.close();
                    } catch (IOException e3) {
                        e = e3;
                        C16030ag.m24421a(a, e);
                        throw e;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    fileChannel.close();
                    throw th;
                }
            }
        }
        return bArr;
    }

    /* renamed from: a */
    public static boolean m24673a(Context context, UMLogDataProtocol.UMBusinessType uMBusinessType) {
        String str;
        if (uMBusinessType == UMLogDataProtocol.UMBusinessType.U_DPLUS) {
            str = "d";
        } else {
            str = uMBusinessType == UMLogDataProtocol.UMBusinessType.U_INTERNAL ? "i" : "a";
        }
        File file = new File(m24660h(context));
        synchronized (f49576e) {
            try {
                File[] listFiles = file.listFiles();
                if (!(listFiles == null || listFiles.length == 0)) {
                    for (File file2 : listFiles) {
                        if (file2.getName().startsWith(str)) {
                            return true;
                        }
                    }
                    return false;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
