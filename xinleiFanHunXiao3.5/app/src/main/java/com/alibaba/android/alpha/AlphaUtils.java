package com.alibaba.android.alpha;

import android.app.ActivityManager;
import android.content.Context;
import android.database.Cursor;
import android.os.Process;
import android.text.TextUtils;
import java.io.Closeable;
import java.io.FileInputStream;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class AlphaUtils {
    private static String sProcessName;
    private static Comparator<Task> sTaskComparator = new Comparator<Task>() { // from class: com.alibaba.android.alpha.AlphaUtils.1
        public int compare(Task task, Task task2) {
            return task.getExecutePriority() - task2.getExecutePriority();
        }
    };

    public static void sort(List<Task> list) {
        if (list.size() > 1) {
            Collections.sort(list, sTaskComparator);
        }
    }

    public static boolean closeSafely(Closeable closeable) {
        if (closeable == null) {
            return false;
        }
        try {
            closeable.close();
            return true;
        } catch (Exception e) {
            AlphaLog.m2506w(e);
            return false;
        }
    }

    public static boolean closeSafely(Cursor cursor) {
        if (cursor == null) {
            return false;
        }
        try {
            cursor.close();
            return true;
        } catch (Exception e) {
            AlphaLog.m2506w(e);
            return false;
        }
    }

    public static String getCurrProcessName(Context context) {
        String currentProcessNameViaLinuxFile = getCurrentProcessNameViaLinuxFile();
        return (!TextUtils.isEmpty(currentProcessNameViaLinuxFile) || context == null) ? currentProcessNameViaLinuxFile : getCurrentProcessNameViaActivityManager(context);
    }

    public static boolean isInMainProcess(Context context) {
        String packageName = context.getPackageName();
        return packageName != null && packageName.equalsIgnoreCase(getCurrProcessName(context));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String getCurrentProcessNameViaLinuxFile() {
        Throwable th;
        int i;
        Exception e;
        byte[] bArr = new byte[1024];
        FileInputStream fileInputStream = null;
        try {
            fileInputStream = new FileInputStream("/proc/" + Process.myPid() + "/cmdline");
            try {
                try {
                    i = fileInputStream.read(bArr);
                    closeSafely(fileInputStream);
                } catch (Exception e2) {
                    e = e2;
                    AlphaLog.m2506w(e);
                    closeSafely(fileInputStream);
                    i = 0;
                    if (i <= 0) {
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                closeSafely(fileInputStream);
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            fileInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            closeSafely(fileInputStream);
            throw th;
        }
        if (i <= 0) {
            return new String(bArr, 0, i).trim();
        }
        return null;
    }

    private static String getCurrentProcessNameViaActivityManager(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        if (context == null) {
            return null;
        }
        String str = sProcessName;
        if (str != null) {
            return str;
        }
        int myPid = Process.myPid();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
            return null;
        }
        Iterator<ActivityManager.RunningAppProcessInfo> it2 = runningAppProcesses.iterator();
        while (true) {
            if (it2.hasNext()) {
                ActivityManager.RunningAppProcessInfo next = it2.next();
                if (next != null && next.pid == myPid) {
                    sProcessName = next.processName;
                    break;
                }
            } else {
                break;
            }
        }
        return sProcessName;
    }

    public static boolean isMatchProcess(Context context, String str) {
        return TextUtils.equals(str, getCurrProcessName(context));
    }

    public static boolean isMatchMode(Context context, int i) {
        if (i == 3) {
            return true;
        }
        if (!isInMainProcess(context) || i != 1) {
            return !isInMainProcess(context) && i == 2;
        }
        return true;
    }
}
