package com.blankj.utilcode.util;

import com.blankj.utilcode.constant.RegexConstants;
import com.lzy.okgo.model.HttpHeaders;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HttpsURLConnection;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.blankj.utilcode.util.w */
/* loaded from: classes.dex */
public final class FileUtils {

    /* renamed from: a */
    private static final String f11140a = System.getProperty("line.separator");

    /* renamed from: b */
    private static final char[] f11141b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* compiled from: FileUtils.java */
    /* renamed from: com.blankj.utilcode.util.w$a */
    /* loaded from: classes.dex */
    public interface AbstractC1727a {
        /* renamed from: a */
        boolean mo25754a();
    }

    private FileUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static File m25827a(String str) {
        if (m25839A(str)) {
            return null;
        }
        return new File(str);
    }

    /* renamed from: b */
    public static boolean m25814b(String str) {
        return m25837a(m25827a(str));
    }

    /* renamed from: a */
    public static boolean m25837a(File file) {
        return file != null && file.exists();
    }

    /* renamed from: a */
    public static boolean m25824a(String str, String str2) {
        return m25829a(m25827a(str), str2);
    }

    /* renamed from: a */
    public static boolean m25829a(File file, String str) {
        if (file == null || !file.exists() || m25839A(str)) {
            return false;
        }
        if (str.equals(file.getName())) {
            return true;
        }
        File file2 = new File(file.getParent() + File.separator + str);
        return !file2.exists() && file.renameTo(file2);
    }

    /* renamed from: c */
    public static boolean m25807c(String str) {
        return m25820b(m25827a(str));
    }

    /* renamed from: b */
    public static boolean m25820b(File file) {
        return file != null && file.exists() && file.isDirectory();
    }

    /* renamed from: d */
    public static boolean m25801d(String str) {
        return m25810c(m25827a(str));
    }

    /* renamed from: c */
    public static boolean m25810c(File file) {
        return file != null && file.exists() && file.isFile();
    }

    /* renamed from: e */
    public static boolean m25797e(String str) {
        return m25804d(m25827a(str));
    }

    /* renamed from: d */
    public static boolean m25804d(File file) {
        return file != null && (!file.exists() ? file.mkdirs() : file.isDirectory());
    }

    /* renamed from: f */
    public static boolean m25794f(String str) {
        return m25798e(m25827a(str));
    }

    /* renamed from: e */
    public static boolean m25798e(File file) {
        if (file == null) {
            return false;
        }
        if (file.exists()) {
            return file.isFile();
        }
        if (!m25804d(file.getParentFile())) {
            return false;
        }
        try {
            return file.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: g */
    public static boolean m25792g(String str) {
        return m25795f(m25827a(str));
    }

    /* renamed from: f */
    public static boolean m25795f(File file) {
        if (file == null) {
            return false;
        }
        if ((file.exists() && !file.delete()) || !m25804d(file.getParentFile())) {
            return false;
        }
        try {
            return file.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m25812b(String str, String str2) {
        return m25836a(m25827a(str), m25827a(str2));
    }

    /* renamed from: a */
    public static boolean m25823a(String str, String str2, AbstractC1727a aVar) {
        return m25835a(m25827a(str), m25827a(str2), aVar);
    }

    /* renamed from: a */
    public static boolean m25836a(File file, File file2) {
        return m25833a(file, file2, false);
    }

    /* renamed from: a */
    public static boolean m25835a(File file, File file2, AbstractC1727a aVar) {
        return m25834a(file, file2, aVar, false);
    }

    /* renamed from: c */
    public static boolean m25806c(String str, String str2) {
        return m25819b(m25827a(str), m25827a(str2));
    }

    /* renamed from: b */
    public static boolean m25811b(String str, String str2, AbstractC1727a aVar) {
        return m25818b(m25827a(str), m25827a(str2), aVar);
    }

    /* renamed from: b */
    public static boolean m25819b(File file, File file2) {
        return m25816b(file, file2, false);
    }

    /* renamed from: b */
    public static boolean m25818b(File file, File file2, AbstractC1727a aVar) {
        return m25817b(file, file2, aVar, false);
    }

    /* renamed from: d */
    public static boolean m25800d(String str, String str2) {
        return m25809c(m25827a(str), m25827a(str2));
    }

    /* renamed from: c */
    public static boolean m25805c(String str, String str2, AbstractC1727a aVar) {
        return m25808c(m25827a(str), m25827a(str2), aVar);
    }

    /* renamed from: c */
    public static boolean m25809c(File file, File file2) {
        return m25833a(file, file2, true);
    }

    /* renamed from: c */
    public static boolean m25808c(File file, File file2, AbstractC1727a aVar) {
        return m25834a(file, file2, aVar, true);
    }

    /* renamed from: e */
    public static boolean m25796e(String str, String str2) {
        return m25803d(m25827a(str), m25827a(str2));
    }

    /* renamed from: d */
    public static boolean m25799d(String str, String str2, AbstractC1727a aVar) {
        return m25802d(m25827a(str), m25827a(str2), aVar);
    }

    /* renamed from: d */
    public static boolean m25803d(File file, File file2) {
        return m25816b(file, file2, true);
    }

    /* renamed from: d */
    public static boolean m25802d(File file, File file2, AbstractC1727a aVar) {
        return m25817b(file, file2, aVar, true);
    }

    /* renamed from: a */
    private static boolean m25833a(File file, File file2, boolean z) {
        return m25834a(file, file2, new AbstractC1727a() { // from class: com.blankj.utilcode.util.w.1
            @Override // com.blankj.utilcode.util.FileUtils.AbstractC1727a
            /* renamed from: a */
            public boolean mo25754a() {
                return true;
            }
        }, z);
    }

    /* renamed from: a */
    private static boolean m25834a(File file, File file2, AbstractC1727a aVar, boolean z) {
        File[] listFiles;
        if (file == null || file2 == null) {
            return false;
        }
        String str = file2.getPath() + File.separator;
        if (!(!str.contains(file.getPath() + File.separator) && file.exists() && file.isDirectory())) {
            return false;
        }
        if (file2.exists()) {
            if (!(aVar == null || aVar.mo25754a())) {
                return true;
            }
            if (!m25787j(file2)) {
                return false;
            }
        }
        if (!m25804d(file2)) {
            return false;
        }
        for (File file3 : file.listFiles()) {
            File file4 = new File(str + file3.getName());
            if (file3.isFile()) {
                if (!m25817b(file3, file4, aVar, z)) {
                    return false;
                }
            } else if (file3.isDirectory() && !m25834a(file3, file4, aVar, z)) {
                return false;
            }
        }
        return !z || m25791h(file);
    }

    /* renamed from: b */
    private static boolean m25816b(File file, File file2, boolean z) {
        return m25817b(file, file2, new AbstractC1727a() { // from class: com.blankj.utilcode.util.w.2
            @Override // com.blankj.utilcode.util.FileUtils.AbstractC1727a
            /* renamed from: a */
            public boolean mo25754a() {
                return true;
            }
        }, z);
    }

    /* renamed from: b */
    private static boolean m25817b(File file, File file2, AbstractC1727a aVar, boolean z) {
        if (file == null || file2 == null || file.equals(file2) || !file.exists() || !file.isFile()) {
            return false;
        }
        if (file2.exists()) {
            if (aVar != null && !aVar.mo25754a()) {
                return true;
            }
            if (!file2.delete()) {
                return false;
            }
        }
        if (!m25804d(file2.getParentFile())) {
            return false;
        }
        try {
            if (!m25830a(file2, new FileInputStream(file))) {
                return false;
            }
            if (z) {
                if (!m25789i(file)) {
                    return false;
                }
            }
            return true;
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: h */
    public static boolean m25790h(String str) {
        return m25793g(m25827a(str));
    }

    /* renamed from: g */
    public static boolean m25793g(File file) {
        if (file == null) {
            return false;
        }
        if (file.isDirectory()) {
            return m25791h(file);
        }
        return m25789i(file);
    }

    /* renamed from: i */
    public static boolean m25788i(String str) {
        return m25791h(m25827a(str));
    }

    /* renamed from: h */
    public static boolean m25791h(File file) {
        if (file == null) {
            return false;
        }
        if (!file.exists()) {
            return true;
        }
        if (!file.isDirectory()) {
            return false;
        }
        File[] listFiles = file.listFiles();
        if (!(listFiles == null || listFiles.length == 0)) {
            for (File file2 : listFiles) {
                if (file2.isFile()) {
                    if (!file2.delete()) {
                        return false;
                    }
                } else if (file2.isDirectory() && !m25791h(file2)) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    /* renamed from: j */
    public static boolean m25786j(String str) {
        return m25789i(m25827a(str));
    }

    /* renamed from: i */
    public static boolean m25789i(File file) {
        return file != null && (!file.exists() || (file.isFile() && file.delete()));
    }

    /* renamed from: k */
    public static boolean m25784k(String str) {
        return m25787j(m25827a(str));
    }

    /* renamed from: j */
    public static boolean m25787j(File file) {
        return m25832a(file, new FileFilter() { // from class: com.blankj.utilcode.util.w.3
            @Override // java.io.FileFilter
            public boolean accept(File file2) {
                return true;
            }
        });
    }

    /* renamed from: l */
    public static boolean m25782l(String str) {
        return m25785k(m25827a(str));
    }

    /* renamed from: k */
    public static boolean m25785k(File file) {
        return m25832a(file, new FileFilter() { // from class: com.blankj.utilcode.util.w.4
            @Override // java.io.FileFilter
            public boolean accept(File file2) {
                return file2.isFile();
            }
        });
    }

    /* renamed from: a */
    public static boolean m25826a(String str, FileFilter fileFilter) {
        return m25832a(m25827a(str), fileFilter);
    }

    /* renamed from: a */
    public static boolean m25832a(File file, FileFilter fileFilter) {
        if (file == null) {
            return false;
        }
        if (!file.exists()) {
            return true;
        }
        if (!file.isDirectory()) {
            return false;
        }
        File[] listFiles = file.listFiles();
        if (!(listFiles == null || listFiles.length == 0)) {
            for (File file2 : listFiles) {
                if (fileFilter.accept(file2)) {
                    if (file2.isFile()) {
                        if (!file2.delete()) {
                            return false;
                        }
                    } else if (file2.isDirectory() && !m25791h(file2)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /* renamed from: m */
    public static List<File> m25780m(String str) {
        return m25822a(str, false);
    }

    /* renamed from: l */
    public static List<File> m25783l(File file) {
        return m25828a(file, false);
    }

    /* renamed from: a */
    public static List<File> m25822a(String str, boolean z) {
        return m25828a(m25827a(str), z);
    }

    /* renamed from: a */
    public static List<File> m25828a(File file, boolean z) {
        return m25831a(file, new FileFilter() { // from class: com.blankj.utilcode.util.w.5
            @Override // java.io.FileFilter
            public boolean accept(File file2) {
                return true;
            }
        }, z);
    }

    /* renamed from: b */
    public static List<File> m25813b(String str, FileFilter fileFilter) {
        return m25831a(m25827a(str), fileFilter, false);
    }

    /* renamed from: b */
    public static List<File> m25815b(File file, FileFilter fileFilter) {
        return m25831a(file, fileFilter, false);
    }

    /* renamed from: a */
    public static List<File> m25825a(String str, FileFilter fileFilter, boolean z) {
        return m25831a(m25827a(str), fileFilter, z);
    }

    /* renamed from: a */
    public static List<File> m25831a(File file, FileFilter fileFilter, boolean z) {
        if (!m25820b(file)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        File[] listFiles = file.listFiles();
        if (!(listFiles == null || listFiles.length == 0)) {
            for (File file2 : listFiles) {
                if (fileFilter.accept(file2)) {
                    arrayList.add(file2);
                }
                if (z && file2.isDirectory()) {
                    arrayList.addAll(m25831a(file2, fileFilter, true));
                }
            }
        }
        return arrayList;
    }

    /* renamed from: n */
    public static long m25778n(String str) {
        return m25781m(m25827a(str));
    }

    /* renamed from: m */
    public static long m25781m(File file) {
        if (file == null) {
            return -1L;
        }
        return file.lastModified();
    }

    /* renamed from: o */
    public static String m25776o(String str) {
        return m25779n(m25827a(str));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x004e A[RETURN] */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m25779n(java.io.File r3) {
        /*
            r0 = 0
            java.io.BufferedInputStream r1 = new java.io.BufferedInputStream     // Catch: all -> 0x0025, IOException -> 0x0027
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: all -> 0x0025, IOException -> 0x0027
            r2.<init>(r3)     // Catch: all -> 0x0025, IOException -> 0x0027
            r1.<init>(r2)     // Catch: all -> 0x0025, IOException -> 0x0027
            int r3 = r1.read()     // Catch: all -> 0x001f, IOException -> 0x0022
            int r3 = r3 << 8
            int r0 = r1.read()     // Catch: all -> 0x001f, IOException -> 0x0022
            int r3 = r3 + r0
            r1.close()     // Catch: IOException -> 0x001a
            goto L_0x0036
        L_0x001a:
            r0 = move-exception
            r0.printStackTrace()
            goto L_0x0036
        L_0x001f:
            r3 = move-exception
            r0 = r1
            goto L_0x0051
        L_0x0022:
            r3 = move-exception
            r0 = r1
            goto L_0x0028
        L_0x0025:
            r3 = move-exception
            goto L_0x0051
        L_0x0027:
            r3 = move-exception
        L_0x0028:
            r3.printStackTrace()     // Catch: all -> 0x0025
            if (r0 == 0) goto L_0x0035
            r0.close()     // Catch: IOException -> 0x0031
            goto L_0x0035
        L_0x0031:
            r3 = move-exception
            r3.printStackTrace()
        L_0x0035:
            r3 = 0
        L_0x0036:
            r0 = 61371(0xefbb, float:8.5999E-41)
            if (r3 == r0) goto L_0x004e
            r0 = 65279(0xfeff, float:9.1475E-41)
            if (r3 == r0) goto L_0x004b
            r0 = 65534(0xfffe, float:9.1833E-41)
            if (r3 == r0) goto L_0x0048
            java.lang.String r3 = "GBK"
            return r3
        L_0x0048:
            java.lang.String r3 = "Unicode"
            return r3
        L_0x004b:
            java.lang.String r3 = "UTF-16BE"
            return r3
        L_0x004e:
            java.lang.String r3 = "UTF-8"
            return r3
        L_0x0051:
            if (r0 == 0) goto L_0x005b
            r0.close()     // Catch: IOException -> 0x0057
            goto L_0x005b
        L_0x0057:
            r0 = move-exception
            r0.printStackTrace()
        L_0x005b:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.blankj.utilcode.util.FileUtils.m25779n(java.io.File):java.lang.String");
    }

    /* renamed from: p */
    public static int m25774p(String str) {
        return m25777o(m25827a(str));
    }

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0033: MOVE  (r0 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r6 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:17:0x0032 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0053 -> B:49:0x0068). Please submit an issue!!! */
    /* renamed from: o */
    public static int m25777o(File file) {
        Throwable th;
        IOException e;
        byte[] bArr;
        int i = 1;
        BufferedInputStream bufferedInputStream = null;
        try {
            try {
                try {
                    bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                    try {
                        try {
                            bArr = new byte[1024];
                        } catch (IOException e2) {
                            e = e2;
                            bufferedInputStream = bufferedInputStream;
                        }
                        try {
                            if (!f11140a.endsWith("\n")) {
                                while (true) {
                                    int read = bufferedInputStream.read(bArr, 0, 1024);
                                    if (read == -1) {
                                        break;
                                    }
                                    int i2 = i;
                                    for (int i3 = 0; i3 < read; i3++) {
                                        if (bArr[i3] == 13) {
                                            i2++;
                                        }
                                    }
                                    i = i2;
                                }
                            } else {
                                while (true) {
                                    int read2 = bufferedInputStream.read(bArr, 0, 1024);
                                    if (read2 == -1) {
                                        break;
                                    }
                                    int i4 = i;
                                    for (int i5 = 0; i5 < read2; i5++) {
                                        if (bArr[i5] == 10) {
                                            i4++;
                                        }
                                    }
                                    i = i4;
                                }
                            }
                            bufferedInputStream.close();
                        } catch (IOException e3) {
                            e = e3;
                            bufferedInputStream = bufferedInputStream;
                            e.printStackTrace();
                            if (bufferedInputStream != null) {
                                bufferedInputStream.close();
                            }
                            return i;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException e4) {
                                e4.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (IOException e5) {
                    e5.printStackTrace();
                }
            } catch (IOException e6) {
                e = e6;
            }
            return i;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: q */
    public static String m25772q(String str) {
        return m25775p(m25827a(str));
    }

    /* renamed from: p */
    public static String m25775p(File file) {
        long r = m25771r(file);
        return r == -1 ? "" : m25838a(r);
    }

    /* renamed from: r */
    public static String m25770r(String str) {
        long t = m25766t(str);
        return t == -1 ? "" : m25838a(t);
    }

    /* renamed from: q */
    public static String m25773q(File file) {
        long s = m25769s(file);
        return s == -1 ? "" : m25838a(s);
    }

    /* renamed from: s */
    public static long m25768s(String str) {
        return m25771r(m25827a(str));
    }

    /* renamed from: r */
    public static long m25771r(File file) {
        long j;
        if (!m25820b(file)) {
            return -1L;
        }
        long j2 = 0;
        File[] listFiles = file.listFiles();
        if (!(listFiles == null || listFiles.length == 0)) {
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    j = m25771r(file2);
                } else {
                    j = file2.length();
                }
                j2 += j;
            }
        }
        return j2;
    }

    /* renamed from: t */
    public static long m25766t(String str) {
        if (str.matches(RegexConstants.f10742g)) {
            try {
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) new URL(str).openConnection();
                httpsURLConnection.setRequestProperty(HttpHeaders.HEAD_KEY_ACCEPT_ENCODING, "identity");
                httpsURLConnection.connect();
                if (httpsURLConnection.getResponseCode() == 200) {
                    return httpsURLConnection.getContentLength();
                }
                return -1L;
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return m25769s(m25827a(str));
    }

    /* renamed from: s */
    public static long m25769s(File file) {
        if (!m25810c(file)) {
            return -1L;
        }
        return file.length();
    }

    /* renamed from: u */
    public static String m25764u(String str) {
        return m25767t(m25839A(str) ? null : new File(str));
    }

    /* renamed from: t */
    public static String m25767t(File file) {
        return m25821a(m25765u(file));
    }

    /* renamed from: v */
    public static byte[] m25762v(String str) {
        return m25765u(m25827a(str));
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0048: MOVE  (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:28:0x0048 */
    /* JADX WARN: Removed duplicated region for block: B:37:0x003e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] m25765u(java.io.File r3) {
        /*
            r0 = 0
            if (r3 != 0) goto L_0x0004
            return r0
        L_0x0004:
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: all -> 0x0033, IOException -> 0x0035, NoSuchAlgorithmException -> 0x0037
            r1.<init>(r3)     // Catch: all -> 0x0033, IOException -> 0x0035, NoSuchAlgorithmException -> 0x0037
            java.lang.String r3 = "MD5"
            java.security.MessageDigest r3 = java.security.MessageDigest.getInstance(r3)     // Catch: all -> 0x0033, IOException -> 0x0035, NoSuchAlgorithmException -> 0x0037
            java.security.DigestInputStream r2 = new java.security.DigestInputStream     // Catch: all -> 0x0033, IOException -> 0x0035, NoSuchAlgorithmException -> 0x0037
            r2.<init>(r1, r3)     // Catch: all -> 0x0033, IOException -> 0x0035, NoSuchAlgorithmException -> 0x0037
            r3 = 262144(0x40000, float:3.67342E-40)
            byte[] r3 = new byte[r3]     // Catch: IOException -> 0x002f, NoSuchAlgorithmException -> 0x0031, all -> 0x0047
        L_0x0018:
            int r1 = r2.read(r3)     // Catch: IOException -> 0x002f, NoSuchAlgorithmException -> 0x0031, all -> 0x0047
            if (r1 > 0) goto L_0x0018
            java.security.MessageDigest r3 = r2.getMessageDigest()     // Catch: IOException -> 0x002f, NoSuchAlgorithmException -> 0x0031, all -> 0x0047
            byte[] r3 = r3.digest()     // Catch: IOException -> 0x002f, NoSuchAlgorithmException -> 0x0031, all -> 0x0047
            r2.close()     // Catch: IOException -> 0x002a
            goto L_0x002e
        L_0x002a:
            r0 = move-exception
            r0.printStackTrace()
        L_0x002e:
            return r3
        L_0x002f:
            r3 = move-exception
            goto L_0x0039
        L_0x0031:
            r3 = move-exception
            goto L_0x0039
        L_0x0033:
            r3 = move-exception
            goto L_0x0049
        L_0x0035:
            r3 = move-exception
            goto L_0x0038
        L_0x0037:
            r3 = move-exception
        L_0x0038:
            r2 = r0
        L_0x0039:
            r3.printStackTrace()     // Catch: all -> 0x0047
            if (r2 == 0) goto L_0x0046
            r2.close()     // Catch: IOException -> 0x0042
            goto L_0x0046
        L_0x0042:
            r3 = move-exception
            r3.printStackTrace()
        L_0x0046:
            return r0
        L_0x0047:
            r3 = move-exception
            r0 = r2
        L_0x0049:
            if (r0 == 0) goto L_0x0053
            r0.close()     // Catch: IOException -> 0x004f
            goto L_0x0053
        L_0x004f:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0053:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.blankj.utilcode.util.FileUtils.m25765u(java.io.File):byte[]");
    }

    /* renamed from: v */
    public static String m25763v(File file) {
        return file == null ? "" : m25760w(file.getAbsolutePath());
    }

    /* renamed from: w */
    public static String m25760w(String str) {
        int lastIndexOf;
        return (!m25839A(str) && (lastIndexOf = str.lastIndexOf(File.separator)) != -1) ? str.substring(0, lastIndexOf + 1) : "";
    }

    /* renamed from: w */
    public static String m25761w(File file) {
        return file == null ? "" : m25758x(file.getAbsolutePath());
    }

    /* renamed from: x */
    public static String m25758x(String str) {
        if (m25839A(str)) {
            return "";
        }
        int lastIndexOf = str.lastIndexOf(File.separator);
        return lastIndexOf == -1 ? str : str.substring(lastIndexOf + 1);
    }

    /* renamed from: x */
    public static String m25759x(File file) {
        return file == null ? "" : m25756y(file.getPath());
    }

    /* renamed from: y */
    public static String m25756y(String str) {
        if (m25839A(str)) {
            return "";
        }
        int lastIndexOf = str.lastIndexOf(46);
        int lastIndexOf2 = str.lastIndexOf(File.separator);
        if (lastIndexOf2 == -1) {
            return lastIndexOf == -1 ? str : str.substring(0, lastIndexOf);
        }
        if (lastIndexOf == -1 || lastIndexOf2 > lastIndexOf) {
            return str.substring(lastIndexOf2 + 1);
        }
        return str.substring(lastIndexOf2 + 1, lastIndexOf);
    }

    /* renamed from: y */
    public static String m25757y(File file) {
        return file == null ? "" : m25755z(file.getPath());
    }

    /* renamed from: z */
    public static String m25755z(String str) {
        if (m25839A(str)) {
            return "";
        }
        int lastIndexOf = str.lastIndexOf(46);
        return (lastIndexOf == -1 || str.lastIndexOf(File.separator) >= lastIndexOf) ? "" : str.substring(lastIndexOf + 1);
    }

    /* renamed from: a */
    private static String m25821a(byte[] bArr) {
        int length;
        if (bArr == null || (length = bArr.length) <= 0) {
            return "";
        }
        char[] cArr = new char[length << 1];
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i + 1;
            char[] cArr2 = f11141b;
            cArr[i] = cArr2[(bArr[i2] >> 4) & 15];
            i = i3 + 1;
            cArr[i3] = cArr2[bArr[i2] & 15];
        }
        return new String(cArr);
    }

    /* renamed from: a */
    private static String m25838a(long j) {
        return j < 0 ? "shouldn't be less than zero!" : j < 1024 ? String.format(Locale.getDefault(), "%.3fB", Double.valueOf(j)) : j < 1048576 ? String.format(Locale.getDefault(), "%.3fKB", Double.valueOf(j / 1024.0d)) : j < IjkMediaMeta.f34419X ? String.format(Locale.getDefault(), "%.3fMB", Double.valueOf(j / 1048576.0d)) : String.format(Locale.getDefault(), "%.3fGB", Double.valueOf(j / 1.073741824E9d));
    }

    /* renamed from: A */
    private static boolean m25839A(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!Character.isWhitespace(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    private static boolean m25830a(File file, InputStream inputStream) {
        Throwable th;
        IOException e;
        BufferedOutputStream bufferedOutputStream;
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            try {
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e2) {
            e = e2;
        }
        try {
            byte[] bArr = new byte[8192];
            while (true) {
                int read = inputStream.read(bArr, 0, 8192);
                if (read == -1) {
                    break;
                }
                bufferedOutputStream.write(bArr, 0, read);
            }
            try {
                inputStream.close();
            } catch (IOException e3) {
                e3.printStackTrace();
            }
            try {
                bufferedOutputStream.close();
            } catch (IOException e4) {
                e4.printStackTrace();
            }
            return true;
        } catch (IOException e5) {
            e = e5;
            bufferedOutputStream2 = bufferedOutputStream;
            e.printStackTrace();
            try {
                inputStream.close();
            } catch (IOException e6) {
                e6.printStackTrace();
            }
            if (bufferedOutputStream2 != null) {
                try {
                    bufferedOutputStream2.close();
                } catch (IOException e7) {
                    e7.printStackTrace();
                }
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            bufferedOutputStream2 = bufferedOutputStream;
            try {
                inputStream.close();
            } catch (IOException e8) {
                e8.printStackTrace();
            }
            if (bufferedOutputStream2 != null) {
                try {
                    bufferedOutputStream2.close();
                } catch (IOException e9) {
                    e9.printStackTrace();
                }
            }
            throw th;
        }
    }
}
