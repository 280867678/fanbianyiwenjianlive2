package com.tencent.smtt.sdk;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/* renamed from: com.tencent.smtt.sdk.a */
public class C4643a {

    /* renamed from: a */
    public static int f2413a = 600;

    /* renamed from: b */
    private static int f2414b;

    /* JADX WARNING: Code restructure failed: missing block: B:20:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0058, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0059, code lost:
        r0.printStackTrace();
     */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0068  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0073  */
    /* renamed from: a */
    public static int m2481a() {
        BufferedReader bufferedReader;
        IOException e;
        Throwable th;
        int i = f2414b;
        if (i > 0) {
            return i;
        }
        int i2 = 0;
        try {
            bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"), 8192);
            while (true) {
                try {
                    String readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        int indexOf = readLine.indexOf("MemTotal:");
                        if (-1 != indexOf) {
                            String trim = readLine.substring(indexOf + 9).trim();
                            if (!(trim == null || trim.length() == 0 || !trim.contains("k"))) {
                                i2 = Integer.parseInt(trim.substring(0, trim.indexOf("k")).trim()) / 1024;
                            }
                        }
                    }
                } catch (IOException e2) {
                    e = e2;
                    e.printStackTrace();
                    if (bufferedReader != null) {
                    }
                    f2414b = i2;
                    return f2414b;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        th.printStackTrace();
                        if (bufferedReader != null) {
                        }
                        f2414b = i2;
                        return f2414b;
                    } catch (Throwable th3) {
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e3) {
                                e3.printStackTrace();
                            }
                        }
                        throw th3;
                    }
                }
            }
        } catch (IOException e4) {
            e = e4;
            bufferedReader = null;
            e.printStackTrace();
            if (bufferedReader != null) {
                bufferedReader.close();
            }
            f2414b = i2;
            return f2414b;
        } catch (Throwable th4) {
            th = th4;
            bufferedReader = null;
            th.printStackTrace();
            if (bufferedReader != null) {
                bufferedReader.close();
            }
            f2414b = i2;
            return f2414b;
        }
        f2414b = i2;
        return f2414b;
    }
}
