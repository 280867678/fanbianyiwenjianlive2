package com.tencent.smtt.sdk;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/* renamed from: com.tencent.smtt.sdk.a */
/* loaded from: classes2.dex */
public class C3706a {

    /* renamed from: a */
    public static int f11068a = 600;

    /* renamed from: b */
    public static int f11069b;

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0026, code lost:
        r2 = r2.substring(r4 + 9).trim();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0030, code lost:
        if (r2 == null) goto L_0x0051;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
        if (r2.length() == 0) goto L_0x0051;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
        if (r2.contains(p067e.p119e.p120a.p121a.p123d.p124c.C4294k.f13136d) == false) goto L_0x0051;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003e, code lost:
        r3 = java.lang.Integer.parseInt(r2.substring(0, r2.indexOf(p067e.p119e.p120a.p121a.p123d.p124c.C4294k.f13136d)).trim()) / 1024;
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
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0056 -> B:42:0x0073). Please submit an issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m11823a() {
        IOException e;
        Throwable th;
        int i = f11069b;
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
                            f11069b = i2;
                            return f11069b;
                        } catch (Throwable th2) {
                            th = th2;
                            th.printStackTrace();
                            if (r1 != 0) {
                                r1.close();
                                r1 = r1;
                            }
                            f11069b = i2;
                            return f11069b;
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
            f11069b = i2;
            return f11069b;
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
