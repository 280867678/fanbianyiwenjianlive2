package com.efs.sdk.base.core.util;

import android.os.Process;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.List;

/* renamed from: com.efs.sdk.base.core.util.d */
/* loaded from: classes.dex */
public final class C4133d {

    /* renamed from: a */
    private static String f15312a = null;

    /* renamed from: b */
    private static List<Integer> f15313b = null;

    /* renamed from: c */
    private static long f15314c = -1;

    /* renamed from: a */
    public static int m12514a() {
        return Process.myPid();
    }

    /* renamed from: a */
    public static String m12513a(int i) {
        BufferedReader bufferedReader = null;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(new FileInputStream("/proc/" + i + "/cmdline")));
            try {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    int read = bufferedReader2.read();
                    if (read <= 0) {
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
                    sb.append((char) read);
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = bufferedReader2;
                try {
                    Log.m12574e("efs.base", "get process name error", th);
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
        r1 = com.efs.sdk.base.core.util.C4133d.f15313b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002d, code lost:
        if (r1 == null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002f, code lost:
        r1.clear();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0046, code lost:
        if (android.text.TextUtils.isEmpty(m12513a(android.os.Process.myPid())) != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0048, code lost:
        com.efs.sdk.base.core.util.C4133d.f15313b.add(java.lang.Integer.valueOf(android.os.Process.myPid()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005d, code lost:
        if (android.text.TextUtils.isEmpty(m12513a(r7)) != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005f, code lost:
        com.efs.sdk.base.core.util.C4133d.f15313b.add(java.lang.Integer.valueOf(r7));
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0068, code lost:
        com.efs.sdk.base.core.util.C4133d.f15314c = java.lang.System.currentTimeMillis();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0033, code lost:
        com.efs.sdk.base.core.util.C4133d.f15313b = new java.util.ArrayList();
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m12512a(String str) {
        try {
            int parseInt = Integer.parseInt(str);
            List<Integer> list = f15313b;
            boolean z = false;
            if (list != null && !list.isEmpty() && f15314c > 0 && System.currentTimeMillis() - f15314c <= 600000) {
                z = true;
            }
            return f15313b.contains(Integer.valueOf(parseInt));
        } catch (Throwable th) {
            Log.m12574e("efs.base", "Process exist judge error", th);
            return true;
        }
    }

    /* renamed from: b */
    public static String m12511b() {
        String str = f15312a;
        if (TextUtils.isEmpty(str)) {
            String m12513a = m12513a(Process.myPid());
            f15312a = m12513a;
            return m12513a;
        }
        return str;
    }
}
