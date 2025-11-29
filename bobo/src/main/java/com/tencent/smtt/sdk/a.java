package com.tencent.smtt.sdk;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class a {
    public static int a = 600;
    private static int b;

    /* JADX WARNING: Code restructure failed: missing block: B:20:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0055, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0056, code lost:
        r0.printStackTrace();
     */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0075  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x007f A[SYNTHETIC, Splitter:B:42:0x007f] */
    public static int a() {
        Throwable th;
        IOException e;
        Throwable th2;
        int i = b;
        if (i > 0) {
            return i;
        }
        BufferedReader bufferedReader = null;
        int i2 = 0;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new FileReader("/proc/meminfo"), 8192);
            while (true) {
                try {
                    String readLine = bufferedReader2.readLine();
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
                    bufferedReader = bufferedReader2;
                    e.printStackTrace();
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    b = i2;
                    return b;
                } catch (Throwable th3) {
                    th = th3;
                    if (bufferedReader2 != null) {
                    }
                    throw th;
                }
            }
        } catch (IOException e3) {
            e = e3;
            e.printStackTrace();
            if (bufferedReader != null) {
            }
            b = i2;
            return b;
        } catch (Throwable th4) {
            th2 = th4;
            th2.printStackTrace();
            if (bufferedReader != null) {
            }
            b = i2;
            return b;
        }
        b = i2;
        return b;
    }
}
