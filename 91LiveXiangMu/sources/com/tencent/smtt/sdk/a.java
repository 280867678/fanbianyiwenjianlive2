package com.tencent.smtt.sdk;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/* loaded from: classes3.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static int f819a = 600;

    /* renamed from: b  reason: collision with root package name */
    private static int f820b;

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
        r2 = r2.substring(r4 + 9).trim();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0033, code lost:
        if (r2 == null) goto L_0x0054;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0039, code lost:
        if (r2.length() == 0) goto L_0x0054;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003f, code lost:
        if (r2.contains("k") == false) goto L_0x0054;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0041, code lost:
        r3 = java.lang.Integer.parseInt(r2.substring(0, r2.indexOf("k")).trim()) / 1024;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.io.BufferedReader] */
    /* JADX WARN: Unknown variable types count: 1 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0059 -> B:42:0x0076). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a() {
        IOException e;
        Throwable th;
        int i = f820b;
        if (i > 0) {
            return i;
        }
        ?? r1 = "/proc/meminfo";
        int i2 = 0;
        try {
            try {
                try {
                    r1 = new BufferedReader(new FileReader((String) r1), 8192);
                    while (true) {
                        try {
                            String readLine = r1.readLine();
                            if (readLine != null) {
                                int indexOf = readLine.indexOf("MemTotal:");
                                if (-1 != indexOf) {
                                    break;
                                }
                            } else {
                                break;
                            }
                        } catch (IOException e2) {
                            e = e2;
                            e.printStackTrace();
                            if (r1 != 0) {
                                r1.close();
                                r1 = r1;
                            }
                            f820b = i2;
                            return f820b;
                        } catch (Throwable th2) {
                            th = th2;
                            th.printStackTrace();
                            if (r1 != 0) {
                                r1.close();
                                r1 = r1;
                            }
                            f820b = i2;
                            return f820b;
                        }
                    }
                    r1.close();
                    r1 = r1;
                } catch (IOException e3) {
                    e3.printStackTrace();
                    r1 = r1;
                }
            } catch (IOException e4) {
                e = e4;
                r1 = 0;
            } catch (Throwable th3) {
                th = th3;
                r1 = 0;
            }
            f820b = i2;
            return f820b;
        } catch (Throwable th4) {
            if (r1 != 0) {
                try {
                    r1.close();
                } catch (IOException e5) {
                    e5.printStackTrace();
                }
            }
            throw th4;
        }
    }
}
