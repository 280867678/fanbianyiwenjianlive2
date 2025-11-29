package com.xiaomi.p449b.p452c;

import android.text.TextUtils;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.p449b.p450a.C6193c;
import com.xiaomi.p449b.p450a.C6194d;
import com.xiaomi.push.C6754y;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.HashMap;

/* renamed from: com.xiaomi.b.c.g */
/* loaded from: classes2.dex */
public class C6212g {
    /* renamed from: a */
    private static C6193c m3083a(C6193c cVar, String str) {
        long[] a;
        if (cVar == null || (a = m3082a(str)) == null) {
            return null;
        }
        cVar.f23763b = a[0];
        cVar.f23764c = a[1];
        return cVar;
    }

    /* renamed from: a */
    public static String m3084a(C6193c cVar) {
        return cVar.f23769e + "#" + cVar.f23770f + "#" + cVar.f23771g + "#" + cVar.f23762a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00d3, code lost:
        if (r1 != null) goto L_0x00d5;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f4  */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.io.RandomAccessFile, java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Unknown variable types count: 1 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List<java.lang.String> m3085a(android.content.Context r7, java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.p449b.p452c.C6212g.m3085a(android.content.Context, java.lang.String):java.util.List");
    }

    /* renamed from: a */
    private static void m3081a(String str, HashMap<String, String> hashMap) {
        Throwable th;
        BufferedWriter bufferedWriter;
        Exception e;
        if (!(TextUtils.isEmpty(str) || hashMap == null || hashMap.size() == 0)) {
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
            try {
                bufferedWriter = new BufferedWriter(new FileWriter(file));
                try {
                    try {
                        for (String str2 : hashMap.keySet()) {
                            bufferedWriter.write(str2 + "%%%" + hashMap.get(str2));
                            bufferedWriter.newLine();
                        }
                    } catch (Exception e2) {
                        e = e2;
                        AbstractC6188c.m3170a(e);
                        C6754y.m407a(bufferedWriter);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    C6754y.m407a(bufferedWriter);
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
                bufferedWriter = null;
            } catch (Throwable th3) {
                th = th3;
                bufferedWriter = null;
                C6754y.m407a(bufferedWriter);
                throw th;
            }
            C6754y.m407a(bufferedWriter);
        }
    }

    /* renamed from: a */
    public static void m3080a(String str, C6194d[] dVarArr) {
        RandomAccessFile randomAccessFile;
        if (!(dVarArr == null || dVarArr.length <= 0 || TextUtils.isEmpty(str))) {
            FileLock fileLock = null;
            try {
                File file = new File(str + ".lock");
                C6754y.m404a(file);
                randomAccessFile = new RandomAccessFile(file, "rw");
            } catch (Throwable unused) {
                randomAccessFile = null;
            }
            try {
                fileLock = randomAccessFile.getChannel().lock();
                HashMap<String, String> b = m3078b(str);
                for (C6194d dVar : dVarArr) {
                    if (dVar != null) {
                        String a = m3084a((C6193c) dVar);
                        long j = ((C6193c) dVar).f23763b;
                        long j2 = ((C6193c) dVar).f23764c;
                        if (!TextUtils.isEmpty(a) && j > 0 && j2 >= 0) {
                            m3079a(b, a, j, j2);
                        }
                    }
                }
                m3081a(str, b);
            } catch (Throwable unused2) {
                try {
                    AbstractC6188c.m3165c("failed to write perf to file ");
                    if (fileLock != null && fileLock.isValid()) {
                        try {
                            fileLock.release();
                        } catch (IOException e) {
                            e = e;
                        }
                    }
                } finally {
                    if (fileLock != null && fileLock.isValid()) {
                        try {
                            fileLock.release();
                        } catch (IOException e2) {
                            AbstractC6188c.m3170a(e2);
                        }
                    }
                    C6754y.m407a(randomAccessFile);
                }
            }
        }
    }

    /* renamed from: a */
    private static void m3079a(HashMap<String, String> hashMap, String str, long j, long j2) {
        StringBuilder sb;
        String str2 = hashMap.get(str);
        if (TextUtils.isEmpty(str2)) {
            sb = new StringBuilder();
        } else {
            long[] a = m3082a(str2);
            if (a == null || a[0] <= 0 || a[1] < 0) {
                sb = new StringBuilder();
            } else {
                j += a[0];
                j2 += a[1];
                sb = new StringBuilder();
            }
        }
        sb.append(j);
        sb.append("#");
        sb.append(j2);
        hashMap.put(str, sb.toString());
    }

    /* renamed from: a */
    protected static long[] m3082a(String str) {
        long[] jArr = new long[2];
        try {
            String[] split = str.split("#");
            if (split.length >= 2) {
                jArr[0] = Long.parseLong(split[0].trim());
                jArr[1] = Long.parseLong(split[1].trim());
            }
            return jArr;
        } catch (Exception e) {
            AbstractC6188c.m3170a(e);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [int] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object] */
    /* renamed from: b */
    private static HashMap<String, String> m3078b(String str) {
        Throwable th;
        Exception e;
        HashMap hashMap = new HashMap();
        if (TextUtils.isEmpty(str) || !new File(str).exists()) {
            return hashMap;
        }
        BufferedReader bufferedReader = 0;
        try {
            try {
                bufferedReader = new BufferedReader(new FileReader(str));
                while (true) {
                    try {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                        String[] split = readLine.split("%%%");
                        bufferedReader = split.length;
                        if (bufferedReader >= 2) {
                            bufferedReader = 0;
                            bufferedReader = 0;
                            if (!TextUtils.isEmpty(split[0]) && !TextUtils.isEmpty(split[1])) {
                                bufferedReader = split[0];
                                hashMap.put(bufferedReader, split[1]);
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                        bufferedReader = bufferedReader;
                        AbstractC6188c.m3170a(e);
                        C6754y.m407a(bufferedReader);
                        return hashMap;
                    } catch (Throwable th2) {
                        th = th2;
                        C6754y.m407a(bufferedReader);
                        throw th;
                    }
                }
                C6754y.m407a(bufferedReader);
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e3) {
            e = e3;
        }
        return hashMap;
    }

    /* renamed from: c */
    private static String[] m3077c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str.split("#");
    }

    /* renamed from: d */
    private static C6193c m3076d(String str) {
        C6193c cVar = null;
        try {
            String[] c = m3077c(str);
            if (c == null || c.length < 4 || TextUtils.isEmpty(c[0]) || TextUtils.isEmpty(c[1]) || TextUtils.isEmpty(c[2]) || TextUtils.isEmpty(c[3])) {
                return null;
            }
            cVar = C6193c.m3136c();
            cVar.f23769e = Integer.parseInt(c[0]);
            cVar.f23770f = c[1];
            cVar.f23771g = Integer.parseInt(c[2]);
            cVar.f23762a = Integer.parseInt(c[3]);
            return cVar;
        } catch (Exception unused) {
            AbstractC6188c.m3165c("parse per key error");
            return cVar;
        }
    }
}
