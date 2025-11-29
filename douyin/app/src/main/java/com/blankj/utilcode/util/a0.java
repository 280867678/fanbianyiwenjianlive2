package com.blankj.utilcode.util;

import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Build;
import android.os.StatFs;
import android.text.TextUtils;
import com.lzy.okgo.model.HttpHeaders;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import javax.net.ssl.HttpsURLConnection;
import kotlin.jvm.internal.ByteCompanionObject;

/* compiled from: FileUtils.java */
/* loaded from: classes.dex */
public final class a0 {

    /* renamed from: a  reason: collision with root package name */
    private static final String f3531a = System.getProperty("line.separator");

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FileUtils.java */
    /* loaded from: classes.dex */
    public static class a implements FileFilter {
        a() {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FileUtils.java */
    /* loaded from: classes.dex */
    public static class b implements FileFilter {
        b() {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return file.isFile();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FileUtils.java */
    /* loaded from: classes.dex */
    public static class c implements FileFilter {
        c() {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return true;
        }
    }

    /* compiled from: FileUtils.java */
    /* loaded from: classes.dex */
    public interface d {
        boolean a(File file, File file2);
    }

    private a0() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static List<File> A(String str) {
        return a(str, (Comparator<File>) null);
    }

    public static List<File> B(File file) {
        return a(file, (Comparator<File>) null);
    }

    public static void C(File file) {
        if (file != null && file.exists()) {
            Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
            intent.setData(Uri.parse("file://" + file.getAbsolutePath()));
            g1.a().sendBroadcast(intent);
        }
    }

    public static boolean a(File file, String str) {
        if (file == null || !file.exists() || i1.n(str)) {
            return false;
        }
        if (str.equals(file.getName())) {
            return true;
        }
        File file2 = new File(file.getParent() + File.separator + str);
        return !file2.exists() && file.renameTo(file2);
    }

    public static boolean b(String str) {
        return b(h(str));
    }

    public static boolean c(String str, String str2) {
        return a(h(str), str2);
    }

    public static boolean d(File file, File file2, d dVar) {
        if (file == null) {
            return false;
        }
        if (file.isDirectory()) {
            return e(file, file2, dVar);
        }
        return f(file, file2, dVar);
    }

    public static boolean e(File file, File file2, d dVar) {
        return a(file, file2, dVar, true);
    }

    public static boolean f(File file, File file2, d dVar) {
        return b(file, file2, dVar, true);
    }

    private static boolean g(File file) {
        return file != null && (!file.exists() || (file.isFile() && file.delete()));
    }

    public static File h(String str) {
        if (i1.n(str)) {
            return null;
        }
        return new File(str);
    }

    public static String i(String str) {
        return l(h(str));
    }

    public static String j(File file) {
        return file == null ? "" : g(file.getAbsolutePath());
    }

    public static long k(String str) {
        return n(h(str));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String l(java.io.File r4) {
        /*
            if (r4 != 0) goto L_0x0005
            java.lang.String r4 = ""
            return r4
        L_0x0005:
            boolean r0 = A(r4)
            if (r0 == 0) goto L_0x000e
            java.lang.String r4 = "UTF-8"
            return r4
        L_0x000e:
            r0 = 0
            r1 = 0
            java.io.BufferedInputStream r2 = new java.io.BufferedInputStream     // Catch: all -> 0x0034, IOException -> 0x0036
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: all -> 0x0034, IOException -> 0x0036
            r3.<init>(r4)     // Catch: all -> 0x0034, IOException -> 0x0036
            r2.<init>(r3)     // Catch: all -> 0x0034, IOException -> 0x0036
            int r4 = r2.read()     // Catch: all -> 0x002e, IOException -> 0x0031
            int r4 = r4 << 8
            int r0 = r2.read()     // Catch: all -> 0x002e, IOException -> 0x0031
            int r0 = r0 + r4
            r2.close()     // Catch: IOException -> 0x0029
            goto L_0x003f
        L_0x0029:
            r4 = move-exception
            r4.printStackTrace()
            goto L_0x003f
        L_0x002e:
            r4 = move-exception
            r1 = r2
            goto L_0x0052
        L_0x0031:
            r4 = move-exception
            r1 = r2
            goto L_0x0037
        L_0x0034:
            r4 = move-exception
            goto L_0x0052
        L_0x0036:
            r4 = move-exception
        L_0x0037:
            r4.printStackTrace()     // Catch: all -> 0x0034
            if (r1 == 0) goto L_0x003f
            r1.close()     // Catch: IOException -> 0x0029
        L_0x003f:
            r4 = 65279(0xfeff, float:9.1475E-41)
            if (r0 == r4) goto L_0x004f
            r4 = 65534(0xfffe, float:9.1833E-41)
            if (r0 == r4) goto L_0x004c
            java.lang.String r4 = "GBK"
            return r4
        L_0x004c:
            java.lang.String r4 = "Unicode"
            return r4
        L_0x004f:
            java.lang.String r4 = "UTF-16BE"
            return r4
        L_0x0052:
            if (r1 == 0) goto L_0x005c
            r1.close()     // Catch: IOException -> 0x0058
            goto L_0x005c
        L_0x0058:
            r0 = move-exception
            r0.printStackTrace()
        L_0x005c:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.blankj.utilcode.util.a0.l(java.io.File):java.lang.String");
    }

    public static int m(String str) {
        return p(h(str));
    }

    public static long n(File file) {
        if (file == null) {
            return -1L;
        }
        return file.lastModified();
    }

    private static long o(File file) {
        if (!y(file)) {
            return -1L;
        }
        return file.length();
    }

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0033: MOVE  (r0 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r6 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:17:0x0032 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0053 -> B:49:0x0068). Please submit an issue!!! */
    public static int p(File file) {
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
                            if (!f3531a.endsWith("\n")) {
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

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0048: MOVE  (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:28:0x0048 */
    /* JADX WARN: Removed duplicated region for block: B:37:0x003e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] q(java.io.File r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.blankj.utilcode.util.a0.q(java.io.File):byte[]");
    }

    public static String r(File file) {
        return i1.e(q(file));
    }

    public static String s(File file) {
        return file == null ? "" : p(file.getAbsolutePath());
    }

    public static long t(String str) {
        return v(h(str));
    }

    public static String u(String str) {
        return w(h(str));
    }

    public static boolean v(String str) {
        return x(h(str));
    }

    public static boolean w(String str) {
        return y(h(str));
    }

    public static boolean x(String str) {
        File h = h(str);
        if (h == null) {
            return false;
        }
        if (h.exists()) {
            return true;
        }
        return y(str);
    }

    private static boolean y(String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            try {
                AssetFileDescriptor openAssetFileDescriptor = g1.a().getContentResolver().openAssetFileDescriptor(Uri.parse(str), "r");
                if (openAssetFileDescriptor == null) {
                    return false;
                }
                try {
                    openAssetFileDescriptor.close();
                    return true;
                } catch (IOException unused) {
                    return true;
                }
            } catch (FileNotFoundException unused2) {
            }
        }
        return false;
    }

    public static boolean z(File file) {
        if (file == null) {
            return false;
        }
        if (file.exists()) {
            return true;
        }
        return x(file.getAbsolutePath());
    }

    public static boolean A(File file) {
        Throwable th;
        IOException e;
        byte[] bArr;
        BufferedInputStream bufferedInputStream;
        boolean z = false;
        if (file == null) {
            return false;
        }
        BufferedInputStream bufferedInputStream2 = null;
        try {
            try {
                bArr = new byte[24];
                bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e2) {
            e = e2;
        }
        try {
            int read = bufferedInputStream.read(bArr);
            if (read != -1) {
                byte[] bArr2 = new byte[read];
                System.arraycopy(bArr, 0, bArr2, 0, read);
                if (a(bArr2) == 100) {
                    z = true;
                }
                try {
                    bufferedInputStream.close();
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
                return z;
            }
            try {
                bufferedInputStream.close();
            } catch (IOException e4) {
                e4.printStackTrace();
            }
            return false;
        } catch (IOException e5) {
            e = e5;
            bufferedInputStream2 = bufferedInputStream;
            e.printStackTrace();
            if (bufferedInputStream2 != null) {
                try {
                    bufferedInputStream2.close();
                } catch (IOException e6) {
                    e6.printStackTrace();
                }
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            bufferedInputStream2 = bufferedInputStream;
            if (bufferedInputStream2 != null) {
                try {
                    bufferedInputStream2.close();
                } catch (IOException e7) {
                    e7.printStackTrace();
                }
            }
            throw th;
        }
    }

    public static void B(String str) {
        C(h(str));
    }

    public static boolean b(File file) {
        return file != null && (!file.exists() ? file.mkdirs() : file.isDirectory());
    }

    public static boolean c(String str) {
        return c(h(str));
    }

    public static boolean e(String str) {
        return e(h(str));
    }

    private static boolean f(File file) {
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
        if (listFiles != null && listFiles.length > 0) {
            for (File file2 : listFiles) {
                if (file2.isFile()) {
                    if (!file2.delete()) {
                        return false;
                    }
                } else if (file2.isDirectory() && !f(file2)) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    public static String g(String str) {
        int lastIndexOf;
        return (!i1.n(str) && (lastIndexOf = str.lastIndexOf(File.separator)) != -1) ? str.substring(0, lastIndexOf + 1) : "";
    }

    public static boolean h(File file) {
        return a(file, new b());
    }

    private static long i(File file) {
        long j;
        long j2 = 0;
        if (!x(file)) {
            return 0L;
        }
        File[] listFiles = file.listFiles();
        if (listFiles != null && listFiles.length > 0) {
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    j = i(file2);
                } else {
                    j = file2.length();
                }
                j2 += j;
            }
        }
        return j2;
    }

    public static String j(String str) {
        if (i1.n(str)) {
            return "";
        }
        int lastIndexOf = str.lastIndexOf(46);
        return (lastIndexOf == -1 || str.lastIndexOf(File.separator) >= lastIndexOf) ? "" : str.substring(lastIndexOf + 1);
    }

    private static String k(File file) {
        long i = i(file);
        return i == -1 ? "" : i1.a(i);
    }

    public static String m(File file) {
        return file == null ? "" : j(file.getPath());
    }

    public static byte[] n(String str) {
        return q(h(str));
    }

    public static long r(String str) {
        long j;
        long j2;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        StatFs statFs = new StatFs(str);
        if (Build.VERSION.SDK_INT >= 18) {
            j2 = statFs.getBlockSizeLong();
            j = statFs.getAvailableBlocksLong();
        } else {
            j2 = statFs.getBlockSize();
            j = statFs.getAvailableBlocks();
        }
        return j2 * j;
    }

    public static long s(String str) {
        long j;
        long j2;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        StatFs statFs = new StatFs(str);
        if (Build.VERSION.SDK_INT >= 18) {
            j2 = statFs.getBlockSizeLong();
            j = statFs.getBlockCountLong();
        } else {
            j2 = statFs.getBlockSize();
            j = statFs.getBlockCount();
        }
        return j2 * j;
    }

    public static String t(File file) {
        return file == null ? "" : q(file.getPath());
    }

    private static String u(File file) {
        long o = o(file);
        return o == -1 ? "" : i1.a(o);
    }

    public static long v(File file) {
        if (file == null) {
            return 0L;
        }
        if (file.isDirectory()) {
            return i(file);
        }
        return o(file);
    }

    public static String w(File file) {
        if (file == null) {
            return "";
        }
        if (file.isDirectory()) {
            return k(file);
        }
        return u(file);
    }

    private static boolean b(File file, File file2, d dVar) {
        return a(file, file2, dVar, false);
    }

    public static boolean c(File file) {
        if (file == null) {
            return false;
        }
        if (file.exists()) {
            return file.isFile();
        }
        if (!b(file.getParentFile())) {
            return false;
        }
        try {
            return file.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean e(File file) {
        return a(file, new a());
    }

    public static String o(String str) {
        return r(i1.n(str) ? null : new File(str));
    }

    public static boolean z(String str) {
        return A(h(str));
    }

    public static boolean b(String str, String str2) {
        return d(h(str), h(str2), null);
    }

    public static boolean d(String str) {
        return d(h(str));
    }

    public static boolean x(File file) {
        return file != null && file.exists() && file.isDirectory();
    }

    public static boolean b(String str, String str2, d dVar) {
        return d(h(str), h(str2), dVar);
    }

    public static boolean d(File file) {
        if (file == null) {
            return false;
        }
        if (file.isDirectory()) {
            return f(file);
        }
        return g(file);
    }

    public static boolean b(File file, File file2) {
        return d(file, file2, null);
    }

    public static boolean y(File file) {
        return file != null && file.exists() && file.isFile();
    }

    public static boolean a(String str) {
        return a(h(str));
    }

    private static boolean b(File file, File file2, d dVar, boolean z) {
        if (file != null && file2 != null && !file.equals(file2) && file.exists() && file.isFile()) {
            if (file2.exists()) {
                if (dVar != null && !dVar.a(file, file2)) {
                    return true;
                }
                if (!file2.delete()) {
                    return false;
                }
            }
            if (!b(file2.getParentFile())) {
                return false;
            }
            try {
                if (!i1.a(file2.getAbsolutePath(), new FileInputStream(file))) {
                    return false;
                }
                if (z) {
                    if (!g(file)) {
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

    private static boolean c(File file, File file2, d dVar) {
        return b(file, file2, dVar, false);
    }

    public static boolean a(File file) {
        if (file == null) {
            return false;
        }
        if ((file.exists() && !file.delete()) || !b(file.getParentFile())) {
            return false;
        }
        try {
            return file.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static long l(String str) {
        if (str.matches(com.blankj.utilcode.constant.b.g)) {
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
        return o(h(str));
    }

    public static boolean a(String str, String str2) {
        return a(h(str), h(str2), (d) null);
    }

    public static boolean f(String str) {
        return h(h(str));
    }

    public static boolean a(String str, String str2, d dVar) {
        return a(h(str), h(str2), dVar);
    }

    public static String p(String str) {
        if (i1.n(str)) {
            return "";
        }
        int lastIndexOf = str.lastIndexOf(File.separator);
        return lastIndexOf == -1 ? str : str.substring(lastIndexOf + 1);
    }

    public static boolean a(File file, File file2) {
        return a(file, file2, (d) null);
    }

    public static boolean a(File file, File file2, d dVar) {
        if (file == null) {
            return false;
        }
        if (file.isDirectory()) {
            return b(file, file2, dVar);
        }
        return c(file, file2, dVar);
    }

    public static String q(String str) {
        if (i1.n(str)) {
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

    public static List<File> b(String str, FileFilter fileFilter) {
        return b(h(str), fileFilter);
    }

    public static List<File> b(File file, FileFilter fileFilter) {
        return a(file, fileFilter, false, (Comparator<File>) null);
    }

    private static boolean a(File file, File file2, d dVar, boolean z) {
        if (file == null || file2 == null) {
            return false;
        }
        String str = file2.getPath() + File.separator;
        if (!(!str.contains(file.getPath() + File.separator) && file.exists() && file.isDirectory() && b(file2))) {
            return false;
        }
        File[] listFiles = file.listFiles();
        if (listFiles != null && listFiles.length > 0) {
            for (File file3 : listFiles) {
                File file4 = new File(str + file3.getName());
                if (file3.isFile()) {
                    if (!b(file3, file4, dVar, z)) {
                        return false;
                    }
                } else if (file3.isDirectory() && !a(file3, file4, dVar, z)) {
                    return false;
                }
            }
        }
        return !z || f(file);
    }

    private static List<File> b(File file, FileFilter fileFilter, boolean z) {
        File[] listFiles;
        ArrayList arrayList = new ArrayList();
        if (x(file) && (listFiles = file.listFiles()) != null && listFiles.length > 0) {
            for (File file2 : listFiles) {
                if (fileFilter.accept(file2)) {
                    arrayList.add(file2);
                }
                if (z && file2.isDirectory()) {
                    arrayList.addAll(b(file2, fileFilter, true));
                }
            }
        }
        return arrayList;
    }

    public static boolean a(String str, FileFilter fileFilter) {
        return a(h(str), fileFilter);
    }

    public static boolean a(File file, FileFilter fileFilter) {
        if (file == null || fileFilter == null) {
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
                    } else if (file2.isDirectory() && !f(file2)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static List<File> a(String str, Comparator<File> comparator) {
        return a(h(str), false, comparator);
    }

    public static List<File> a(File file, Comparator<File> comparator) {
        return a(file, false, comparator);
    }

    public static List<File> a(String str, boolean z) {
        return a(h(str), z);
    }

    public static List<File> a(File file, boolean z) {
        return a(file, z, (Comparator<File>) null);
    }

    public static List<File> a(String str, boolean z, Comparator<File> comparator) {
        return a(h(str), z, comparator);
    }

    public static List<File> a(File file, boolean z, Comparator<File> comparator) {
        return a(file, new c(), z, comparator);
    }

    public static List<File> a(String str, FileFilter fileFilter, Comparator<File> comparator) {
        return a(h(str), fileFilter, comparator);
    }

    public static List<File> a(File file, FileFilter fileFilter, Comparator<File> comparator) {
        return a(file, fileFilter, false, comparator);
    }

    public static List<File> a(String str, FileFilter fileFilter, boolean z) {
        return a(h(str), fileFilter, z);
    }

    public static List<File> a(File file, FileFilter fileFilter, boolean z) {
        return a(file, fileFilter, z, (Comparator<File>) null);
    }

    public static List<File> a(String str, FileFilter fileFilter, boolean z, Comparator<File> comparator) {
        return a(h(str), fileFilter, z, comparator);
    }

    public static List<File> a(File file, FileFilter fileFilter, boolean z, Comparator<File> comparator) {
        List<File> b2 = b(file, fileFilter, z);
        if (comparator != null) {
            Collections.sort(b2, comparator);
        }
        return b2;
    }

    private static int a(byte[] bArr) {
        if (bArr.length > 3 && bArr[0] == -17 && bArr[1] == -69 && bArr[2] == -65) {
            return 100;
        }
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        loop0: while (true) {
            int i4 = 0;
            while (i < length) {
                if ((bArr[i] & (-1)) == -1 || (bArr[i] & (-2)) == -2) {
                    break loop0;
                } else if (i4 == 0) {
                    if ((bArr[i] & ByteCompanionObject.MAX_VALUE) == bArr[i] && bArr[i] != 0) {
                        i2++;
                    } else if ((bArr[i] & (-64)) == -64) {
                        i4 = i4;
                        int i5 = 0;
                        while (i5 < 8) {
                            byte b2 = (byte) (128 >> i5);
                            if ((bArr[i] & b2) != b2) {
                                break;
                            }
                            i5++;
                            i4 = i5;
                        }
                        i3++;
                    }
                    i++;
                } else {
                    if (bArr.length - i <= i4) {
                        i4 = bArr.length - i;
                    }
                    int i6 = i2;
                    boolean z = false;
                    for (int i7 = 0; i7 < i4; i7++) {
                        int i8 = i + i7;
                        if ((bArr[i8] & ByteCompanionObject.MIN_VALUE) != -128) {
                            if ((bArr[i8] & ByteCompanionObject.MAX_VALUE) == bArr[i8] && bArr[i] != 0) {
                                i6++;
                            }
                            z = true;
                        }
                    }
                    if (z) {
                        i3--;
                        i++;
                    } else {
                        i3 += i4;
                        i += i4;
                    }
                    i2 = i6;
                }
            }
            if (i2 == length) {
                return 100;
            }
            return (int) (((i3 + i2) / length) * 100.0f);
        }
        return 0;
    }
}
