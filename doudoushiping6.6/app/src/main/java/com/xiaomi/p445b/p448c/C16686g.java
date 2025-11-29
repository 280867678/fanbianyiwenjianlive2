package com.xiaomi.p445b.p448c;

import android.text.TextUtils;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.p445b.p446a.C16667c;
import com.xiaomi.p445b.p446a.C16668d;
import com.xiaomi.push.C17083jk;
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
/* loaded from: classes3.dex */
public class C16686g {
    /* renamed from: a */
    private static C16667c m21925a(C16667c cVar, String str) {
        long[] a;
        if (cVar == null || (a = m21924a(str)) == null) {
            return null;
        }
        cVar.f52409b = a[0];
        cVar.f52410c = a[1];
        return cVar;
    }

    /* renamed from: a */
    public static String m21926a(C16667c cVar) {
        return cVar.f52415e + "#" + cVar.f52416f + "#" + cVar.f52417g + "#" + cVar.f52408a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00d3, code lost:
        if (r1 != null) goto L59;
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
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List<java.lang.String> m21927a(android.content.Context r7, java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.p445b.p448c.C16686g.m21927a(android.content.Context, java.lang.String):java.util.List");
    }

    /* renamed from: a */
    private static void m21923a(String str, HashMap<String, String> hashMap) {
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
                        AbstractC16662c.m22020a(e);
                        C17083jk.m19626a(bufferedWriter);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    C17083jk.m19626a(bufferedWriter);
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
                bufferedWriter = null;
            } catch (Throwable th3) {
                th = th3;
                bufferedWriter = null;
                C17083jk.m19626a(bufferedWriter);
                throw th;
            }
            C17083jk.m19626a(bufferedWriter);
        }
    }

    /* renamed from: a */
    public static void m21922a(String str, C16668d[] dVarArr) {
        RandomAccessFile randomAccessFile;
        if (!(dVarArr == null || dVarArr.length <= 0 || TextUtils.isEmpty(str))) {
            FileLock fileLock = null;
            try {
                File file = new File(str + ".lock");
                C17083jk.m19618c(file);
                randomAccessFile = new RandomAccessFile(file, "rw");
            } catch (Throwable unused) {
                randomAccessFile = null;
            }
            try {
                fileLock = randomAccessFile.getChannel().lock();
                HashMap<String, String> b = m21920b(str);
                for (C16668d dVar : dVarArr) {
                    if (dVar != null) {
                        String a = m21926a((C16667c) dVar);
                        long j = ((C16667c) dVar).f52409b;
                        long j2 = ((C16667c) dVar).f52410c;
                        if (!TextUtils.isEmpty(a) && j > 0 && j2 >= 0) {
                            m21921a(b, a, j, j2);
                        }
                    }
                }
                m21923a(str, b);
            } catch (Throwable unused2) {
                try {
                    AbstractC16662c.m22015c("failed to write perf to file ");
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
                            AbstractC16662c.m22020a(e2);
                        }
                    }
                    C17083jk.m19626a(randomAccessFile);
                }
            }
        }
    }

    /* renamed from: a */
    private static void m21921a(HashMap<String, String> hashMap, String str, long j, long j2) {
        StringBuilder sb;
        String str2 = hashMap.get(str);
        if (TextUtils.isEmpty(str2)) {
            sb = new StringBuilder();
        } else {
            long[] a = m21924a(str2);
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
    protected static long[] m21924a(String str) {
        long[] jArr = new long[2];
        try {
            String[] split = str.split("#");
            if (split.length >= 2) {
                jArr[0] = Long.parseLong(split[0].trim());
                jArr[1] = Long.parseLong(split[1].trim());
            }
            return jArr;
        } catch (Exception e) {
            AbstractC16662c.m22020a(e);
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
    private static HashMap<String, String> m21920b(String str) {
        Throwable th;
        BufferedReader bufferedReader;
        Exception e;
        HashMap hashMap = new HashMap();
        if (TextUtils.isEmpty(str) || !new File(str).exists()) {
            return hashMap;
        }
        BufferedReader bufferedReader2 = 0;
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
                        bufferedReader2 = split.length;
                        if (bufferedReader2 >= 2) {
                            bufferedReader2 = 0;
                            bufferedReader2 = 0;
                            if (!TextUtils.isEmpty(split[0]) && !TextUtils.isEmpty(split[1])) {
                                bufferedReader2 = split[0];
                                hashMap.put(bufferedReader2, split[1]);
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                        bufferedReader2 = bufferedReader;
                        AbstractC16662c.m22020a(e);
                        C17083jk.m19626a(bufferedReader2);
                        return hashMap;
                    } catch (Throwable th2) {
                        th = th2;
                        C17083jk.m19626a(bufferedReader);
                        throw th;
                    }
                }
                C17083jk.m19626a(bufferedReader);
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = bufferedReader2;
            }
        } catch (Exception e3) {
            e = e3;
        }
        return hashMap;
    }

    /* renamed from: c */
    private static String[] m21919c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str.split("#");
    }

    /* renamed from: d */
    private static C16667c m21918d(String str) {
        C16667c cVar = null;
        try {
            String[] c = m21919c(str);
            if (c == null || c.length < 4 || TextUtils.isEmpty(c[0]) || TextUtils.isEmpty(c[1]) || TextUtils.isEmpty(c[2]) || TextUtils.isEmpty(c[3])) {
                return null;
            }
            cVar = C16667c.m21985a();
            cVar.f52415e = Integer.parseInt(c[0]);
            cVar.f52416f = c[1];
            cVar.f52417g = Integer.parseInt(c[2]);
            cVar.f52408a = Integer.parseInt(c[3]);
            return cVar;
        } catch (Exception unused) {
            AbstractC16662c.m22015c("parse per key error");
            return cVar;
        }
    }
}
