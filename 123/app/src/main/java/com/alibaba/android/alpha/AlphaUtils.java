package com.alibaba.android.alpha;

import android.app.ActivityManager;
import android.content.Context;
import android.database.Cursor;
import android.os.Process;
import android.text.TextUtils;
import java.io.Closeable;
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
            AlphaLog.w(e);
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
            AlphaLog.w(e);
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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String getCurrentProcessNameViaLinuxFile() {
        /*
            int r0 = android.os.Process.myPid()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "/proc/"
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = "/cmdline"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r1 = 1024(0x400, float:1.435E-42)
            byte[] r1 = new byte[r1]
            r2 = 0
            r3 = 0
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch: all -> 0x002f, Exception -> 0x0031
            r4.<init>(r0)     // Catch: all -> 0x002f, Exception -> 0x0031
            int r0 = r4.read(r1)     // Catch: Exception -> 0x002d, all -> 0x0046
            closeSafely(r4)
            goto L_0x003a
        L_0x002d:
            r0 = move-exception
            goto L_0x0033
        L_0x002f:
            r0 = move-exception
            goto L_0x0048
        L_0x0031:
            r0 = move-exception
            r4 = r3
        L_0x0033:
            com.alibaba.android.alpha.AlphaLog.w(r0)     // Catch: all -> 0x0046
            closeSafely(r4)
            r0 = 0
        L_0x003a:
            if (r0 <= 0) goto L_0x0045
            java.lang.String r3 = new java.lang.String
            r3.<init>(r1, r2, r0)
            java.lang.String r3 = r3.trim()
        L_0x0045:
            return r3
        L_0x0046:
            r0 = move-exception
            r3 = r4
        L_0x0048:
            closeSafely(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.android.alpha.AlphaUtils.getCurrentProcessNameViaLinuxFile():java.lang.String");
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
