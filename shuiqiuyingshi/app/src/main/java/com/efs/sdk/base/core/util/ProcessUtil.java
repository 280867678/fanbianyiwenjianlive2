package com.efs.sdk.base.core.util;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.List;

/* loaded from: classes7.dex */
public class ProcessUtil {

    /* renamed from: a  reason: collision with root package name */
    private static String f1232a = null;

    /* renamed from: b  reason: collision with root package name */
    private static List<Integer> f1233b = null;
    private static long c = -1;

    public static int myPid() {
        return Process.myPid();
    }

    public static String getCurrentProcessName() {
        String str = f1232a;
        if (TextUtils.isEmpty(str)) {
            String processName = getProcessName(Process.myPid());
            f1232a = processName;
            return processName;
        }
        return str;
    }

    public static String getProcessName(int i) {
        BufferedReader bufferedReader = null;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(new FileInputStream("/proc/" + i + "/cmdline")));
            try {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    int read = bufferedReader2.read();
                    if (read > 0) {
                        sb.append((char) read);
                    } else {
                        sb.trimToSize();
                        String sb2 = sb.toString();
                        try {
                            bufferedReader2.close();
                            return sb2;
                        } catch (Throwable th) {
                            th.printStackTrace();
                            return sb2;
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = bufferedReader2;
                try {
                    Log.e("efs.base", "get process name error", th);
                    return "";
                } finally {
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable th3) {
                            th3.printStackTrace();
                        }
                    }
                }
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002b, code lost:
        r0 = com.efs.sdk.base.core.util.ProcessUtil.f1233b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002d, code lost:
        if (r0 == null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002f, code lost:
        r0.clear();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0046, code lost:
        if (android.text.TextUtils.isEmpty(getProcessName(android.os.Process.myPid())) != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0048, code lost:
        com.efs.sdk.base.core.util.ProcessUtil.f1233b.add(java.lang.Integer.valueOf(android.os.Process.myPid()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005d, code lost:
        if (android.text.TextUtils.isEmpty(getProcessName(r7)) != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005f, code lost:
        com.efs.sdk.base.core.util.ProcessUtil.f1233b.add(java.lang.Integer.valueOf(r7));
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0068, code lost:
        com.efs.sdk.base.core.util.ProcessUtil.c = java.lang.System.currentTimeMillis();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0033, code lost:
        com.efs.sdk.base.core.util.ProcessUtil.f1233b = new java.util.ArrayList();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean isProcessExist(Context context, String str) {
        try {
            int parseInt = Integer.parseInt(str);
            List<Integer> list = f1233b;
            boolean z = false;
            if (list != null && !list.isEmpty() && c > 0 && System.currentTimeMillis() - c <= TTAdConstant.AD_MAX_EVENT_TIME) {
                z = true;
            }
            return f1233b.contains(Integer.valueOf(parseInt));
        } catch (Throwable th) {
            Log.e("efs.base", "Process exist judge error", th);
            return true;
        }
    }
}
