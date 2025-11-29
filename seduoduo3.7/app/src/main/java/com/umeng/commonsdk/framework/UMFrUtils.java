package com.umeng.commonsdk.framework;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.lody.virtual.client.ipc.ServiceManagerNative;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.statistics.internal.HeaderHelper;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* loaded from: classes2.dex */
public class UMFrUtils {

    /* renamed from: a */
    public static Object f34413a = new Object();

    /* renamed from: b */
    public static String f34414b = "envelope";

    /* renamed from: c */
    public static String f34415c = null;

    /* renamed from: d */
    public static Object f34416d = new Object();

    /* renamed from: b */
    public static String m7088b(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        try {
            int myPid = Process.myPid();
            ActivityManager activityManager = (ActivityManager) context.getSystemService(ServiceManagerNative.ACTIVITY);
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
            UMCrashManager.m7016a(context.getApplicationContext(), th);
            return "";
        }
    }

    /* renamed from: c */
    public static String m7086c(Context context) {
        String str;
        synchronized (f34416d) {
            if (f34415c == null) {
                f34415c = context.getFilesDir().getAbsolutePath() + "/." + f34414b;
            }
            File file = new File(f34415c);
            if (!file.exists() && !file.mkdir()) {
                ULog.m6607a("--->>> Create Envelope Directory failed!!!");
            }
            str = f34415c;
        }
        return str;
    }

    /* renamed from: d */
    public static File m7084d(final Context context) {
        if (context == null) {
            return null;
        }
        File file = new File(m7086c(context));
        synchronized (f34416d) {
            File[] listFiles = file.listFiles();
            if (!(listFiles == null || listFiles.length == 0)) {
                Arrays.sort(listFiles, new Comparator<File>() { // from class: com.umeng.commonsdk.framework.UMFrUtils.2
                    /* renamed from: a */
                    public int compare(File file2, File file3) {
                        String name = file2.getName();
                        String name2 = file3.getName();
                        String b = UMFrUtils.m7087b(name);
                        String b2 = UMFrUtils.m7087b(name2);
                        if (!TextUtils.isEmpty(b) && !TextUtils.isEmpty(b2)) {
                            try {
                                int i = ((Long.valueOf(b).longValue() - Long.valueOf(b2).longValue()) > 0L ? 1 : ((Long.valueOf(b).longValue() - Long.valueOf(b2).longValue()) == 0L ? 0 : -1));
                                if (i > 0) {
                                    return 1;
                                }
                                return i == 0 ? 0 : -1;
                            } catch (NumberFormatException e) {
                                UMCrashManager.m7016a(context, e);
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

    /* renamed from: e */
    public static long m7083e(Context context) {
        long j;
        synchronized (f34413a) {
            j = PreferenceWrapper.m6519a(context).getLong("last_instant_build_time", 0L);
        }
        return j;
    }

    /* renamed from: f */
    public static long m7082f(Context context) {
        long j;
        synchronized (f34413a) {
            j = PreferenceWrapper.m6519a(context).getLong("last_successful_build_time", 0L);
        }
        return j;
    }

    /* renamed from: g */
    public static String m7081g(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService(ServiceManagerNative.ACTIVITY);
        if (activityManager != null) {
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
            if (runningAppProcesses == null) {
                ULog.m6607a("--->>> getEnvelopeDir: can't get process name, use default envelope directory.");
                return f34414b;
            } else if (runningAppProcesses.size() == 0) {
                return f34414b;
            } else {
                try {
                    for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                        if (runningAppProcessInfo.pid == Process.myPid()) {
                            String replace = runningAppProcessInfo.processName.replace(':', '_');
                            ULog.m6607a("--->>> getEnvelopeDir: use current process name as envelope directory.");
                            return replace;
                        }
                    }
                } catch (Throwable th) {
                    UMCrashManager.m7016a(context, th);
                }
            }
        }
        return f34414b;
    }

    /* renamed from: h */
    public static String m7080h(Context context) {
        String str = "";
        try {
            String b = m7088b(context);
            int indexOf = b.indexOf(":");
            if (indexOf >= 0) {
                str = b.substring(indexOf + 1);
            }
            return indexOf < 0 ? b.substring(context.getPackageName().length() + 1, b.length()) : str;
        } catch (Throwable th) {
            UMCrashManager.m7016a(context.getApplicationContext(), th);
            return str;
        }
    }

    /* renamed from: i */
    public static boolean m7079i(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        try {
            if (!m7092a(context, "android.permission.ACCESS_NETWORK_STATE") || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
                return false;
            }
            return activeNetworkInfo.isConnectedOrConnecting();
        } catch (Throwable th) {
            UMCrashManager.m7016a(context.getApplicationContext(), th);
            return false;
        }
    }

    /* renamed from: j */
    public static void m7078j(Context context) {
        if (context != null) {
            try {
                String g = m7081g(context);
                if (!TextUtils.isEmpty(g) && !g.equals(f34414b)) {
                    File file = new File(context.getFilesDir().getAbsolutePath() + "/." + g);
                    if (file.exists()) {
                        File[] listFiles = file.listFiles();
                        if (listFiles != null && listFiles.length != 0) {
                            String c = m7086c(context);
                            for (int i = 0; i < listFiles.length; i++) {
                                File file2 = listFiles[i];
                                file2.renameTo(new File(c + "/" + listFiles[i].getName()));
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
                UMCrashManager.m7016a(context, th);
            }
        }
    }

    /* renamed from: k */
    public static void m7077k(Context context) {
        synchronized (f34413a) {
            SharedPreferences a = PreferenceWrapper.m6519a(context);
            a.edit().putLong("last_instant_build_time", System.currentTimeMillis()).commit();
        }
    }

    /* renamed from: l */
    public static void m7076l(Context context) {
        synchronized (f34413a) {
            SharedPreferences a = PreferenceWrapper.m6519a(context);
            a.edit().putLong("last_successful_build_time", System.currentTimeMillis()).commit();
        }
    }

    /* renamed from: a */
    public static boolean m7092a(Context context, String str) {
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
                UMCrashManager.m7016a(applicationContext, th);
                return false;
            }
        } else {
            try {
                if (applicationContext.getPackageManager().checkPermission(str, applicationContext.getPackageName()) != 0) {
                    return false;
                }
            } catch (Throwable th2) {
                UMCrashManager.m7016a(applicationContext, th2);
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public static String m7087b(String str) {
        Context a = UMModuleRegister.m7073a();
        if (!TextUtils.isEmpty(str)) {
            int indexOf = str.indexOf(95) + 1;
            try {
                return str.substring(indexOf, str.indexOf(95, indexOf));
            } catch (IndexOutOfBoundsException e) {
                UMCrashManager.m7016a(a, e);
            }
        }
        return "";
    }

    /* renamed from: a */
    public static int m7095a(Context context) {
        String[] list;
        if (context != null) {
            try {
                File file = new File(m7086c(context));
                synchronized (f34416d) {
                    if (file.isDirectory() && (list = file.list()) != null) {
                        return list.length;
                    }
                }
            } catch (Throwable th) {
                UMCrashManager.m7016a(context, th);
            }
        }
        return 0;
    }

    /* renamed from: c */
    public static byte[] m7085c(String str) throws IOException {
        FileChannel fileChannel;
        Throwable th;
        IOException e;
        byte[] bArr;
        Context a = UMModuleRegister.m7073a();
        synchronized (f34416d) {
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
                        UMCrashManager.m7016a(a, e);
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
    public static void m7094a(final Context context, int i) {
        File file = new File(m7086c(context));
        synchronized (f34416d) {
            File[] listFiles = file.listFiles();
            if (listFiles != null && listFiles.length > i) {
                Arrays.sort(listFiles, new Comparator<File>() { // from class: com.umeng.commonsdk.framework.UMFrUtils.1
                    /* renamed from: a */
                    public int compare(File file2, File file3) {
                        String name = file2.getName();
                        String name2 = file3.getName();
                        String b = UMFrUtils.m7087b(name);
                        String b2 = UMFrUtils.m7087b(name2);
                        if (!TextUtils.isEmpty(b) && !TextUtils.isEmpty(b2)) {
                            try {
                                int i2 = ((Long.valueOf(b).longValue() - Long.valueOf(b2).longValue()) > 0L ? 1 : ((Long.valueOf(b).longValue() - Long.valueOf(b2).longValue()) == 0L ? 0 : -1));
                                if (i2 > 0) {
                                    return 1;
                                }
                                return i2 == 0 ? 0 : -1;
                            } catch (NumberFormatException e) {
                                UMCrashManager.m7016a(context, e);
                            }
                        }
                        return 1;
                    }
                });
                if (listFiles.length > i) {
                    for (int i2 = 0; i2 < listFiles.length - i; i2++) {
                        if (!listFiles[i2].delete()) {
                            ULog.m6607a("--->>> remove [" + i2 + "] file fail.");
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public static int m7091a(Context context, String str, byte[] bArr) {
        Throwable th;
        IOException e;
        FileOutputStream fileOutputStream;
        if (bArr == null) {
            return 101;
        }
        File file = new File(m7086c(context) + "/" + str);
        synchronized (f34416d) {
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    fileOutputStream = new FileOutputStream(file);
                } catch (IOException e2) {
                    e = e2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                fileOutputStream.write(bArr);
                fileOutputStream.close();
                boolean a = HeaderHelper.m6508a(context).m6507a(str);
                boolean b = HeaderHelper.m6508a(context).m6505b(str);
                if (a) {
                    m7076l(context);
                }
                if (b) {
                    m7077k(context);
                }
                return 0;
            } catch (IOException e3) {
                e = e3;
                fileOutputStream2 = fileOutputStream;
                UMCrashManager.m7016a(context, e);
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
        }
    }

    /* renamed from: a */
    public static boolean m7090a(File file) {
        UMModuleRegister.m7073a();
        synchronized (f34416d) {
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
    public static boolean m7093a(Context context, UMLogDataProtocol.UMBusinessType uMBusinessType) {
        String str = uMBusinessType == UMLogDataProtocol.UMBusinessType.U_INTERNAL ? "i" : "a";
        String c = m7086c(context);
        if (c == null) {
            return false;
        }
        File file = new File(c);
        synchronized (f34416d) {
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
