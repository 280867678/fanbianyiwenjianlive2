package com.blankj.utilcode.util;

import com.blankj.utilcode.p116a.C3549d;
import com.umeng.commonsdk.proguard.C16075n;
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

/* renamed from: com.blankj.utilcode.util.w */
/* loaded from: classes2.dex */
public final class C3706w {

    /* renamed from: a */
    private static final String f11099a = System.getProperty("line.separator");

    /* renamed from: b */
    private static final char[] f11100b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: com.blankj.utilcode.util.w$a */
    /* loaded from: classes2.dex */
    public interface AbstractC3712a {
        /* renamed from: a */
        boolean mo58007a();
    }

    private C3706w() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static File m58080a(String str) {
        if (m58092A(str)) {
            return null;
        }
        return new File(str);
    }

    /* renamed from: b */
    public static boolean m58067b(String str) {
        return m58090a(m58080a(str));
    }

    /* renamed from: a */
    public static boolean m58090a(File file) {
        return file != null && file.exists();
    }

    /* renamed from: a */
    public static boolean m58077a(String str, String str2) {
        return m58082a(m58080a(str), str2);
    }

    /* renamed from: a */
    public static boolean m58082a(File file, String str) {
        if (file == null || !file.exists() || m58092A(str)) {
            return false;
        }
        if (str.equals(file.getName())) {
            return true;
        }
        File file2 = new File(file.getParent() + File.separator + str);
        return !file2.exists() && file.renameTo(file2);
    }

    /* renamed from: c */
    public static boolean m58060c(String str) {
        return m58073b(m58080a(str));
    }

    /* renamed from: b */
    public static boolean m58073b(File file) {
        return file != null && file.exists() && file.isDirectory();
    }

    /* renamed from: d */
    public static boolean m58054d(String str) {
        return m58063c(m58080a(str));
    }

    /* renamed from: c */
    public static boolean m58063c(File file) {
        return file != null && file.exists() && file.isFile();
    }

    /* renamed from: e */
    public static boolean m58050e(String str) {
        return m58057d(m58080a(str));
    }

    /* renamed from: d */
    public static boolean m58057d(File file) {
        return file != null && (!file.exists() ? file.mkdirs() : file.isDirectory());
    }

    /* renamed from: f */
    public static boolean m58047f(String str) {
        return m58051e(m58080a(str));
    }

    /* renamed from: e */
    public static boolean m58051e(File file) {
        if (file == null) {
            return false;
        }
        if (file.exists()) {
            return file.isFile();
        }
        if (!m58057d(file.getParentFile())) {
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
    public static boolean m58045g(String str) {
        return m58048f(m58080a(str));
    }

    /* renamed from: f */
    public static boolean m58048f(File file) {
        if (file == null) {
            return false;
        }
        if ((file.exists() && !file.delete()) || !m58057d(file.getParentFile())) {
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
    public static boolean m58065b(String str, String str2) {
        return m58089a(m58080a(str), m58080a(str2));
    }

    /* renamed from: a */
    public static boolean m58076a(String str, String str2, AbstractC3712a aVar) {
        return m58088a(m58080a(str), m58080a(str2), aVar);
    }

    /* renamed from: a */
    public static boolean m58089a(File file, File file2) {
        return m58086a(file, file2, false);
    }

    /* renamed from: a */
    public static boolean m58088a(File file, File file2, AbstractC3712a aVar) {
        return m58087a(file, file2, aVar, false);
    }

    /* renamed from: c */
    public static boolean m58059c(String str, String str2) {
        return m58072b(m58080a(str), m58080a(str2));
    }

    /* renamed from: b */
    public static boolean m58064b(String str, String str2, AbstractC3712a aVar) {
        return m58071b(m58080a(str), m58080a(str2), aVar);
    }

    /* renamed from: b */
    public static boolean m58072b(File file, File file2) {
        return m58069b(file, file2, false);
    }

    /* renamed from: b */
    public static boolean m58071b(File file, File file2, AbstractC3712a aVar) {
        return m58070b(file, file2, aVar, false);
    }

    /* renamed from: d */
    public static boolean m58053d(String str, String str2) {
        return m58062c(m58080a(str), m58080a(str2));
    }

    /* renamed from: c */
    public static boolean m58058c(String str, String str2, AbstractC3712a aVar) {
        return m58061c(m58080a(str), m58080a(str2), aVar);
    }

    /* renamed from: c */
    public static boolean m58062c(File file, File file2) {
        return m58086a(file, file2, true);
    }

    /* renamed from: c */
    public static boolean m58061c(File file, File file2, AbstractC3712a aVar) {
        return m58087a(file, file2, aVar, true);
    }

    /* renamed from: e */
    public static boolean m58049e(String str, String str2) {
        return m58056d(m58080a(str), m58080a(str2));
    }

    /* renamed from: d */
    public static boolean m58052d(String str, String str2, AbstractC3712a aVar) {
        return m58055d(m58080a(str), m58080a(str2), aVar);
    }

    /* renamed from: d */
    public static boolean m58056d(File file, File file2) {
        return m58069b(file, file2, true);
    }

    /* renamed from: d */
    public static boolean m58055d(File file, File file2, AbstractC3712a aVar) {
        return m58070b(file, file2, aVar, true);
    }

    /* renamed from: a */
    private static boolean m58086a(File file, File file2, boolean z) {
        return m58087a(file, file2, new AbstractC3712a() { // from class: com.blankj.utilcode.util.w.1
            @Override // com.blankj.utilcode.util.C3706w.AbstractC3712a
            /* renamed from: a */
            public boolean mo58007a() {
                return true;
            }
        }, z);
    }

    /* renamed from: a */
    private static boolean m58087a(File file, File file2, AbstractC3712a aVar, boolean z) {
        File[] listFiles;
        if (file == null || file2 == null) {
            return false;
        }
        String str = file2.getPath() + File.separator;
        if (!(!str.contains(file.getPath() + File.separator) && file.exists() && file.isDirectory())) {
            return false;
        }
        if (file2.exists()) {
            if (!(aVar == null || aVar.mo58007a())) {
                return true;
            }
            if (!m58040j(file2)) {
                return false;
            }
        }
        if (!m58057d(file2)) {
            return false;
        }
        for (File file3 : file.listFiles()) {
            File file4 = new File(str + file3.getName());
            if (file3.isFile()) {
                if (!m58070b(file3, file4, aVar, z)) {
                    return false;
                }
            } else if (file3.isDirectory() && !m58087a(file3, file4, aVar, z)) {
                return false;
            }
        }
        return !z || m58044h(file);
    }

    /* renamed from: b */
    private static boolean m58069b(File file, File file2, boolean z) {
        return m58070b(file, file2, new AbstractC3712a() { // from class: com.blankj.utilcode.util.w.2
            @Override // com.blankj.utilcode.util.C3706w.AbstractC3712a
            /* renamed from: a */
            public boolean mo58007a() {
                return true;
            }
        }, z);
    }

    /* renamed from: b */
    private static boolean m58070b(File file, File file2, AbstractC3712a aVar, boolean z) {
        if (file != null && file2 != null && !file.equals(file2) && file.exists() && file.isFile()) {
            if (file2.exists()) {
                if (aVar != null && !aVar.mo58007a()) {
                    return true;
                }
                if (!file2.delete()) {
                    return false;
                }
            }
            if (!m58057d(file2.getParentFile())) {
                return false;
            }
            try {
                if (!m58083a(file2, new FileInputStream(file))) {
                    return false;
                }
                if (z) {
                    if (!m58042i(file)) {
                        return false;
                    }
                }
                return true;
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    /* renamed from: h */
    public static boolean m58043h(String str) {
        return m58046g(m58080a(str));
    }

    /* renamed from: g */
    public static boolean m58046g(File file) {
        if (file == null) {
            return false;
        }
        if (file.isDirectory()) {
            return m58044h(file);
        }
        return m58042i(file);
    }

    /* renamed from: i */
    public static boolean m58041i(String str) {
        return m58044h(m58080a(str));
    }

    /* renamed from: h */
    public static boolean m58044h(File file) {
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
                } else if (file2.isDirectory() && !m58044h(file2)) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    /* renamed from: j */
    public static boolean m58039j(String str) {
        return m58042i(m58080a(str));
    }

    /* renamed from: i */
    public static boolean m58042i(File file) {
        return file != null && (!file.exists() || (file.isFile() && file.delete()));
    }

    /* renamed from: k */
    public static boolean m58037k(String str) {
        return m58040j(m58080a(str));
    }

    /* renamed from: j */
    public static boolean m58040j(File file) {
        return m58085a(file, new FileFilter() { // from class: com.blankj.utilcode.util.w.3
            @Override // java.io.FileFilter
            public boolean accept(File file2) {
                return true;
            }
        });
    }

    /* renamed from: l */
    public static boolean m58035l(String str) {
        return m58038k(m58080a(str));
    }

    /* renamed from: k */
    public static boolean m58038k(File file) {
        return m58085a(file, new FileFilter() { // from class: com.blankj.utilcode.util.w.4
            @Override // java.io.FileFilter
            public boolean accept(File file2) {
                return file2.isFile();
            }
        });
    }

    /* renamed from: a */
    public static boolean m58079a(String str, FileFilter fileFilter) {
        return m58085a(m58080a(str), fileFilter);
    }

    /* renamed from: a */
    public static boolean m58085a(File file, FileFilter fileFilter) {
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
                    } else if (file2.isDirectory() && !m58044h(file2)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /* renamed from: m */
    public static List<File> m58033m(String str) {
        return m58075a(str, false);
    }

    /* renamed from: l */
    public static List<File> m58036l(File file) {
        return m58081a(file, false);
    }

    /* renamed from: a */
    public static List<File> m58075a(String str, boolean z) {
        return m58081a(m58080a(str), z);
    }

    /* renamed from: a */
    public static List<File> m58081a(File file, boolean z) {
        return m58084a(file, new FileFilter() { // from class: com.blankj.utilcode.util.w.5
            @Override // java.io.FileFilter
            public boolean accept(File file2) {
                return true;
            }
        }, z);
    }

    /* renamed from: b */
    public static List<File> m58066b(String str, FileFilter fileFilter) {
        return m58084a(m58080a(str), fileFilter, false);
    }

    /* renamed from: b */
    public static List<File> m58068b(File file, FileFilter fileFilter) {
        return m58084a(file, fileFilter, false);
    }

    /* renamed from: a */
    public static List<File> m58078a(String str, FileFilter fileFilter, boolean z) {
        return m58084a(m58080a(str), fileFilter, z);
    }

    /* renamed from: a */
    public static List<File> m58084a(File file, FileFilter fileFilter, boolean z) {
        if (!m58073b(file)) {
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
                    arrayList.addAll(m58084a(file2, fileFilter, true));
                }
            }
        }
        return arrayList;
    }

    /* renamed from: n */
    public static long m58031n(String str) {
        return m58034m(m58080a(str));
    }

    /* renamed from: m */
    public static long m58034m(File file) {
        if (file == null) {
            return -1L;
        }
        return file.lastModified();
    }

    /* renamed from: o */
    public static String m58029o(String str) {
        return m58032n(m58080a(str));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x004e A[RETURN] */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m58032n(java.io.File r3) {
        /*
            r0 = 0
            java.io.BufferedInputStream r1 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> L25 java.io.IOException -> L27
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L25 java.io.IOException -> L27
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L25 java.io.IOException -> L27
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L25 java.io.IOException -> L27
            int r3 = r1.read()     // Catch: java.lang.Throwable -> L1f java.io.IOException -> L22
            int r3 = r3 << 8
            int r0 = r1.read()     // Catch: java.lang.Throwable -> L1f java.io.IOException -> L22
            int r3 = r3 + r0
            r1.close()     // Catch: java.io.IOException -> L1a
            goto L36
        L1a:
            r0 = move-exception
            r0.printStackTrace()
            goto L36
        L1f:
            r3 = move-exception
            r0 = r1
            goto L51
        L22:
            r3 = move-exception
            r0 = r1
            goto L28
        L25:
            r3 = move-exception
            goto L51
        L27:
            r3 = move-exception
        L28:
            r3.printStackTrace()     // Catch: java.lang.Throwable -> L25
            if (r0 == 0) goto L35
            r0.close()     // Catch: java.io.IOException -> L31
            goto L35
        L31:
            r3 = move-exception
            r3.printStackTrace()
        L35:
            r3 = 0
        L36:
            r0 = 61371(0xefbb, float:8.5999E-41)
            if (r3 == r0) goto L4e
            r0 = 65279(0xfeff, float:9.1475E-41)
            if (r3 == r0) goto L4b
            r0 = 65534(0xfffe, float:9.1833E-41)
            if (r3 == r0) goto L48
            java.lang.String r3 = "GBK"
            return r3
        L48:
            java.lang.String r3 = "Unicode"
            return r3
        L4b:
            java.lang.String r3 = "UTF-16BE"
            return r3
        L4e:
            java.lang.String r3 = "UTF-8"
            return r3
        L51:
            if (r0 == 0) goto L5b
            r0.close()     // Catch: java.io.IOException -> L57
            goto L5b
        L57:
            r0 = move-exception
            r0.printStackTrace()
        L5b:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.blankj.utilcode.util.C3706w.m58032n(java.io.File):java.lang.String");
    }

    /* renamed from: p */
    public static int m58027p(String str) {
        return m58030o(m58080a(str));
    }

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0033: MOVE  (r0 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r6 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:17:0x0032 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0053 -> B:49:0x0068). Please submit an issue!!! */
    /* renamed from: o */
    public static int m58030o(File file) {
        Throwable th;
        BufferedInputStream bufferedInputStream;
        IOException e;
        byte[] bArr;
        int i = 1;
        BufferedInputStream bufferedInputStream2 = null;
        try {
            try {
                try {
                    bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                    try {
                        try {
                            bArr = new byte[1024];
                        } catch (IOException e2) {
                            e = e2;
                            bufferedInputStream2 = bufferedInputStream;
                        }
                        try {
                            if (!f11099a.endsWith("\n")) {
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
                            bufferedInputStream2 = bufferedInputStream;
                            e.printStackTrace();
                            if (bufferedInputStream2 != null) {
                                bufferedInputStream2.close();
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
            bufferedInputStream = bufferedInputStream2;
        }
    }

    /* renamed from: q */
    public static String m58025q(String str) {
        return m58028p(m58080a(str));
    }

    /* renamed from: p */
    public static String m58028p(File file) {
        long r = m58024r(file);
        return r == -1 ? "" : m58091a(r);
    }

    /* renamed from: r */
    public static String m58023r(String str) {
        long t = m58019t(str);
        return t == -1 ? "" : m58091a(t);
    }

    /* renamed from: q */
    public static String m58026q(File file) {
        long s = m58022s(file);
        return s == -1 ? "" : m58091a(s);
    }

    /* renamed from: s */
    public static long m58021s(String str) {
        return m58024r(m58080a(str));
    }

    /* renamed from: r */
    public static long m58024r(File file) {
        long j;
        if (!m58073b(file)) {
            return -1L;
        }
        long j2 = 0;
        File[] listFiles = file.listFiles();
        if (!(listFiles == null || listFiles.length == 0)) {
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    j = m58024r(file2);
                } else {
                    j = file2.length();
                }
                j2 += j;
            }
        }
        return j2;
    }

    /* renamed from: t */
    public static long m58019t(String str) {
        if (str.matches(C3549d.f10625g)) {
            try {
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) new URL(str).openConnection();
                httpsURLConnection.setRequestProperty("Accept-Encoding", "identity");
                httpsURLConnection.connect();
                if (httpsURLConnection.getResponseCode() == 200) {
                    return httpsURLConnection.getContentLength();
                }
                return -1L;
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return m58022s(m58080a(str));
    }

    /* renamed from: s */
    public static long m58022s(File file) {
        if (!m58063c(file)) {
            return -1L;
        }
        return file.length();
    }

    /* renamed from: u */
    public static String m58017u(String str) {
        return m58020t(m58092A(str) ? null : new File(str));
    }

    /* renamed from: t */
    public static String m58020t(File file) {
        return m58074a(m58018u(file));
    }

    /* renamed from: v */
    public static byte[] m58015v(String str) {
        return m58018u(m58080a(str));
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0048: MOVE  (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:28:0x0048 */
    /* JADX WARN: Removed duplicated region for block: B:37:0x003e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] m58018u(java.io.File r3) {
        /*
            r0 = 0
            if (r3 != 0) goto L4
            return r0
        L4:
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L35 java.security.NoSuchAlgorithmException -> L37
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L35 java.security.NoSuchAlgorithmException -> L37
            java.lang.String r3 = "MD5"
            java.security.MessageDigest r3 = java.security.MessageDigest.getInstance(r3)     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L35 java.security.NoSuchAlgorithmException -> L37
            java.security.DigestInputStream r2 = new java.security.DigestInputStream     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L35 java.security.NoSuchAlgorithmException -> L37
            r2.<init>(r1, r3)     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L35 java.security.NoSuchAlgorithmException -> L37
            r3 = 262144(0x40000, float:3.67342E-40)
            byte[] r3 = new byte[r3]     // Catch: java.io.IOException -> L2f java.security.NoSuchAlgorithmException -> L31 java.lang.Throwable -> L47
        L18:
            int r1 = r2.read(r3)     // Catch: java.io.IOException -> L2f java.security.NoSuchAlgorithmException -> L31 java.lang.Throwable -> L47
            if (r1 > 0) goto L18
            java.security.MessageDigest r3 = r2.getMessageDigest()     // Catch: java.io.IOException -> L2f java.security.NoSuchAlgorithmException -> L31 java.lang.Throwable -> L47
            byte[] r3 = r3.digest()     // Catch: java.io.IOException -> L2f java.security.NoSuchAlgorithmException -> L31 java.lang.Throwable -> L47
            r2.close()     // Catch: java.io.IOException -> L2a
            goto L2e
        L2a:
            r0 = move-exception
            r0.printStackTrace()
        L2e:
            return r3
        L2f:
            r3 = move-exception
            goto L39
        L31:
            r3 = move-exception
            goto L39
        L33:
            r3 = move-exception
            goto L49
        L35:
            r3 = move-exception
            goto L38
        L37:
            r3 = move-exception
        L38:
            r2 = r0
        L39:
            r3.printStackTrace()     // Catch: java.lang.Throwable -> L47
            if (r2 == 0) goto L46
            r2.close()     // Catch: java.io.IOException -> L42
            goto L46
        L42:
            r3 = move-exception
            r3.printStackTrace()
        L46:
            return r0
        L47:
            r3 = move-exception
            r0 = r2
        L49:
            if (r0 == 0) goto L53
            r0.close()     // Catch: java.io.IOException -> L4f
            goto L53
        L4f:
            r0 = move-exception
            r0.printStackTrace()
        L53:
            goto L55
        L54:
            throw r3
        L55:
            goto L54
        */
        throw new UnsupportedOperationException("Method not decompiled: com.blankj.utilcode.util.C3706w.m58018u(java.io.File):byte[]");
    }

    /* renamed from: v */
    public static String m58016v(File file) {
        return file == null ? "" : m58013w(file.getAbsolutePath());
    }

    /* renamed from: w */
    public static String m58013w(String str) {
        int lastIndexOf;
        return (!m58092A(str) && (lastIndexOf = str.lastIndexOf(File.separator)) != -1) ? str.substring(0, lastIndexOf + 1) : "";
    }

    /* renamed from: w */
    public static String m58014w(File file) {
        return file == null ? "" : m58011x(file.getAbsolutePath());
    }

    /* renamed from: x */
    public static String m58011x(String str) {
        if (m58092A(str)) {
            return "";
        }
        int lastIndexOf = str.lastIndexOf(File.separator);
        return lastIndexOf == -1 ? str : str.substring(lastIndexOf + 1);
    }

    /* renamed from: x */
    public static String m58012x(File file) {
        return file == null ? "" : m58009y(file.getPath());
    }

    /* renamed from: y */
    public static String m58009y(String str) {
        if (m58092A(str)) {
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
    public static String m58010y(File file) {
        return file == null ? "" : m58008z(file.getPath());
    }

    /* renamed from: z */
    public static String m58008z(String str) {
        if (m58092A(str)) {
            return "";
        }
        int lastIndexOf = str.lastIndexOf(46);
        return (lastIndexOf == -1 || str.lastIndexOf(File.separator) >= lastIndexOf) ? "" : str.substring(lastIndexOf + 1);
    }

    /* renamed from: a */
    private static String m58074a(byte[] bArr) {
        int length;
        if (bArr == null || (length = bArr.length) <= 0) {
            return "";
        }
        char[] cArr = new char[length << 1];
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i + 1;
            char[] cArr2 = f11100b;
            cArr[i] = cArr2[(bArr[i2] >> 4) & 15];
            i = i3 + 1;
            cArr[i3] = cArr2[bArr[i2] & C16075n.f50006m];
        }
        return new String(cArr);
    }

    /* renamed from: a */
    private static String m58091a(long j) {
        if (j < 0) {
            return "shouldn't be less than zero!";
        }
        if (j < 1024) {
            return String.format(Locale.getDefault(), "%.3fB", Double.valueOf(j));
        }
        if (j < 1048576) {
            Locale locale = Locale.getDefault();
            double d = j;
            Double.isNaN(d);
            return String.format(locale, "%.3fKB", Double.valueOf(d / 1024.0d));
        } else if (j < 1073741824) {
            Locale locale2 = Locale.getDefault();
            double d2 = j;
            Double.isNaN(d2);
            return String.format(locale2, "%.3fMB", Double.valueOf(d2 / 1048576.0d));
        } else {
            Locale locale3 = Locale.getDefault();
            double d3 = j;
            Double.isNaN(d3);
            return String.format(locale3, "%.3fGB", Double.valueOf(d3 / 1.073741824E9d));
        }
    }

    /* renamed from: A */
    private static boolean m58092A(String str) {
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
    private static boolean m58083a(File file, InputStream inputStream) {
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
