package d.l.b.c;

import android.text.TextUtils;
import d.l.b.a.c;
import d.l.b.a.d;
import d.l.c.m9;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.HashMap;

/* loaded from: classes.dex */
public class g {
    private static c a(c cVar, String str) {
        long[] c2;
        if (cVar == null || (c2 = c(str)) == null) {
            return null;
        }
        cVar.f10008i = c2[0];
        cVar.f10009j = c2[1];
        return cVar;
    }

    private static c a(String str) {
        c cVar = null;
        try {
            String[] c2 = m5607c(str);
            if (c2 == null || c2.length < 4 || TextUtils.isEmpty(c2[0]) || TextUtils.isEmpty(c2[1]) || TextUtils.isEmpty(c2[2]) || TextUtils.isEmpty(c2[3])) {
                return null;
            }
            cVar = c.d();
            cVar.f10010a = Integer.parseInt(c2[0]);
            cVar.f10011b = c2[1];
            cVar.f10012c = Integer.parseInt(c2[2]);
            cVar.f10007h = Integer.parseInt(c2[3]);
            return cVar;
        } catch (Exception unused) {
            d.l.a.a.a.c.c("parse per key error");
            return cVar;
        }
    }

    public static String a(c cVar) {
        return cVar.f10010a + "#" + cVar.f10011b + "#" + cVar.f10012c + "#" + cVar.f10007h;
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List<java.lang.String> a(android.content.Context r7, java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d.l.b.c.g.a(android.content.Context, java.lang.String):java.util.List");
    }

    private static void a(String str, HashMap<String, String> hashMap) {
        Throwable th;
        BufferedWriter bufferedWriter;
        Exception e2;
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
                    } catch (Exception e3) {
                        e2 = e3;
                        d.l.a.a.a.c.a(e2);
                        m9.a(bufferedWriter);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    m9.a(bufferedWriter);
                    throw th;
                }
            } catch (Exception e4) {
                e2 = e4;
                bufferedWriter = null;
            } catch (Throwable th3) {
                th = th3;
                bufferedWriter = null;
                m9.a(bufferedWriter);
                throw th;
            }
            m9.a(bufferedWriter);
        }
    }

    public static void a(String str, d[] dVarArr) {
        RandomAccessFile randomAccessFile;
        if (!(dVarArr == null || dVarArr.length <= 0 || TextUtils.isEmpty(str))) {
            FileLock fileLock = null;
            try {
                File file = new File(str + ".lock");
                m9.m5857a(file);
                randomAccessFile = new RandomAccessFile(file, "rw");
            } catch (Throwable unused) {
                randomAccessFile = null;
            }
            try {
                fileLock = randomAccessFile.getChannel().lock();
                HashMap<String, String> b2 = b(str);
                for (d dVar : dVarArr) {
                    if (dVar != null) {
                        String a2 = a((c) dVar);
                        long j2 = ((c) dVar).f10008i;
                        long j3 = ((c) dVar).f10009j;
                        if (!TextUtils.isEmpty(a2) && j2 > 0 && j3 >= 0) {
                            a(b2, a2, j2, j3);
                        }
                    }
                }
                a(str, b2);
            } catch (Throwable unused2) {
                try {
                    d.l.a.a.a.c.c("failed to write perf to file ");
                    if (fileLock != null && fileLock.isValid()) {
                        try {
                            fileLock.release();
                        } catch (IOException e2) {
                            e = e2;
                        }
                    }
                } finally {
                    if (fileLock != null && fileLock.isValid()) {
                        try {
                            fileLock.release();
                        } catch (IOException e3) {
                            d.l.a.a.a.c.a(e3);
                        }
                    }
                    m9.a(randomAccessFile);
                }
            }
        }
    }

    private static void a(HashMap<String, String> hashMap, String str, long j2, long j3) {
        StringBuilder sb;
        String str2 = hashMap.get(str);
        if (TextUtils.isEmpty(str2)) {
            sb = new StringBuilder();
        } else {
            long[] c2 = c(str2);
            if (c2 == null || c2[0] <= 0 || c2[1] < 0) {
                sb = new StringBuilder();
            } else {
                j2 += c2[0];
                j3 += c2[1];
                sb = new StringBuilder();
            }
        }
        sb.append(j2);
        sb.append("#");
        sb.append(j3);
        hashMap.put(str, sb.toString());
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
    private static HashMap<String, String> b(String str) {
        Throwable th;
        Exception e2;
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
                    } catch (Exception e3) {
                        e2 = e3;
                        bufferedReader = bufferedReader;
                        d.l.a.a.a.c.a(e2);
                        m9.a(bufferedReader);
                        return hashMap;
                    } catch (Throwable th2) {
                        th = th2;
                        m9.a(bufferedReader);
                        throw th;
                    }
                }
                m9.a(bufferedReader);
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e4) {
            e2 = e4;
        }
        return hashMap;
    }

    protected static long[] c(String str) {
        long[] jArr = new long[2];
        try {
            String[] split = str.split("#");
            if (split.length >= 2) {
                jArr[0] = Long.parseLong(split[0].trim());
                jArr[1] = Long.parseLong(split[1].trim());
            }
            return jArr;
        } catch (Exception e2) {
            d.l.a.a.a.c.a(e2);
            return null;
        }
    }

    /* renamed from: c  reason: collision with other method in class */
    private static String[] m5607c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str.split("#");
    }
}
