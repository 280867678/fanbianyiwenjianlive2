package com.alibaba.android.alpha;

import android.app.ActivityManager;
import android.app.ActivityManager.RunningAppProcessInfo;
import android.content.Context;
import android.database.Cursor;
import android.os.Process;
import android.text.TextUtils;
import java.io.Closeable;
import java.io.FileInputStream;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class AlphaUtils {
    private static String sProcessName;
    private static Comparator<Task> sTaskComparator = new Comparator<Task>() {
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
        boolean z = false;
        if (closeable == null) {
            return false;
        }
        try {
            closeable.close();
            z = true;
        } catch (Closeable closeable2) {
            AlphaLog.w(closeable2);
        }
        return z;
    }

    public static boolean closeSafely(Cursor cursor) {
        boolean z = false;
        if (cursor == null) {
            return false;
        }
        try {
            cursor.close();
            z = true;
        } catch (Cursor cursor2) {
            AlphaLog.w(cursor2);
        }
        return z;
    }

    public static String getCurrProcessName(Context context) {
        String currentProcessNameViaLinuxFile = getCurrentProcessNameViaLinuxFile();
        return (!TextUtils.isEmpty(currentProcessNameViaLinuxFile) || context == null) ? currentProcessNameViaLinuxFile : getCurrentProcessNameViaActivityManager(context);
    }

    public static boolean isInMainProcess(Context context) {
        String packageName = context.getPackageName();
        return (packageName == null || packageName.equalsIgnoreCase(getCurrProcessName(context)) == null) ? null : true;
    }

    private static String getCurrentProcessNameViaLinuxFile() {
        Exception e;
        Throwable th;
        int myPid = Process.myPid();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("/proc/");
        stringBuilder.append(myPid);
        stringBuilder.append("/cmdline");
        String stringBuilder2 = stringBuilder.toString();
        byte[] bArr = new byte[1024];
        Closeable closeable = null;
        Closeable fileInputStream;
        try {
            fileInputStream = new FileInputStream(stringBuilder2);
            try {
                myPid = fileInputStream.read(bArr);
                closeSafely(fileInputStream);
            } catch (Exception e2) {
                e = e2;
                try {
                    AlphaLog.w(e);
                    closeSafely(fileInputStream);
                    myPid = 0;
                    if (myPid > 0) {
                        return null;
                    }
                    return new String(bArr, 0, myPid).trim();
                } catch (Throwable th2) {
                    th = th2;
                    closeable = fileInputStream;
                    closeSafely(closeable);
                    throw th;
                }
            }
        } catch (Exception e3) {
            e = e3;
            fileInputStream = null;
            AlphaLog.w(e);
            closeSafely(fileInputStream);
            myPid = 0;
            if (myPid > 0) {
                return new String(bArr, 0, myPid).trim();
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
            closeSafely(closeable);
            throw th;
        }
        if (myPid > 0) {
            return new String(bArr, 0, myPid).trim();
        }
        return null;
    }

    private static String getCurrentProcessNameViaActivityManager(Context context) {
        if (context == null) {
            return null;
        }
        String str = sProcessName;
        if (str != null) {
            return str;
        }
        int myPid = Process.myPid();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null) {
            return null;
        }
        Context<RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return null;
        }
        for (RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo != null && runningAppProcessInfo.pid == myPid) {
                sProcessName = runningAppProcessInfo.processName;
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
        if (isInMainProcess(context) && i == 1) {
            return true;
        }
        if (isInMainProcess(context) == null && i == 2) {
            return true;
        }
        return null;
    }
}
