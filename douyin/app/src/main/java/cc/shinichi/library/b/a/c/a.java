package cc.shinichi.library.b.a.c;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.util.n;
import com.lzy.okgo.model.HttpHeaders;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.List;
import tv.danmaku.ijk.media.player.i;

/* compiled from: FileUtil.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final String[][] f2841a = {new String[]{".3gp", n.g}, new String[]{".apk", "application/vnd.android.package-archive"}, new String[]{".asf", "video/x-ms-asf"}, new String[]{".avi", "video/x-msvideo"}, new String[]{".bin", "application/octet-stream"}, new String[]{".bmp", "image/bmp"}, new String[]{".c", "text/plain"}, new String[]{".class", "application/octet-stream"}, new String[]{".conf", "text/plain"}, new String[]{".cpp", "text/plain"}, new String[]{".doc", "application/msword"}, new String[]{".docx", "application/vnd.openxmlformats-officedocument.wordprocessingml.document"}, new String[]{".xls", "application/vnd.ms-excel"}, new String[]{".xlsx", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"}, new String[]{".exe", "application/octet-stream"}, new String[]{".gif", "image/gif"}, new String[]{".gtar", "application/x-gtar"}, new String[]{".gz", "application/x-gzip"}, new String[]{".h", "text/plain"}, new String[]{".htm", "text/html"}, new String[]{".html", "text/html"}, new String[]{".jar", "application/java-archive"}, new String[]{".java", "text/plain"}, new String[]{".jpeg", "image/jpeg"}, new String[]{".jpg", "image/jpeg"}, new String[]{".js", "application/x-javascript"}, new String[]{".log", "text/plain"}, new String[]{".m3u", "audio/x-mpegurl"}, new String[]{".m4a", n.r}, new String[]{".m4b", n.r}, new String[]{".m4p", n.r}, new String[]{".m4u", "video/vnd.mpegurl"}, new String[]{".m4v", "video/x-m4v"}, new String[]{".mov", "video/quicktime"}, new String[]{".mp2", "audio/x-mpeg"}, new String[]{com.google.android.exoplayer2.source.hls.d.e, "audio/x-mpeg"}, new String[]{".mp4", n.e}, new String[]{".mpc", "application/vnd.mpohun.certificate"}, new String[]{".mpe", n.m}, new String[]{".mpeg", n.m}, new String[]{".mpg", n.m}, new String[]{".mpg4", n.e}, new String[]{".mpga", n.t}, new String[]{".msg", "application/vnd.ms-outlook"}, new String[]{".ogg", "audio/ogg"}, new String[]{".pdf", "application/pdf"}, new String[]{".png", "image/png"}, new String[]{".pps", "application/vnd.ms-powerpoint"}, new String[]{".ppt", "application/vnd.ms-powerpoint"}, new String[]{".pptx", "application/vnd.openxmlformats-officedocument.presentationml.presentation"}, new String[]{".prop", "text/plain"}, new String[]{".rc", "text/plain"}, new String[]{".rmvb", "audio/x-pn-realaudio"}, new String[]{".rtf", "application/rtf"}, new String[]{".sh", "text/plain"}, new String[]{".tar", "application/x-tar"}, new String[]{".tgz", "application/x-compressed"}, new String[]{".txt", "text/plain"}, new String[]{".wav", "audio/x-wav"}, new String[]{".wma", "audio/x-ms-wma"}, new String[]{".wmv", "audio/x-ms-wmv"}, new String[]{".wps", "application/vnd.ms-works"}, new String[]{".xml", "text/plain"}, new String[]{".z", "application/x-compress"}, new String[]{".zip", "application/x-zip-compressed"}, new String[]{"", "*/*"}};

    /* renamed from: b  reason: collision with root package name */
    private static final String f2842b = System.getProperty("line.separator");

    /* renamed from: c  reason: collision with root package name */
    private static final char[] f2843c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: d  reason: collision with root package name */
    private static int f2844d = 8192;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FileUtil.java */
    /* renamed from: cc.shinichi.library.b.a.c.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0106a implements f {
        C0106a() {
        }

        @Override // cc.shinichi.library.b.a.c.a.f
        public boolean a() {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FileUtil.java */
    /* loaded from: classes.dex */
    public static class b implements f {
        b() {
        }

        @Override // cc.shinichi.library.b.a.c.a.f
        public boolean a() {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FileUtil.java */
    /* loaded from: classes.dex */
    public static class c implements FileFilter {
        c() {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FileUtil.java */
    /* loaded from: classes.dex */
    public static class d implements FileFilter {
        d() {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return file.isFile();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FileUtil.java */
    /* loaded from: classes.dex */
    public static class e implements FileFilter {
        e() {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return true;
        }
    }

    /* compiled from: FileUtil.java */
    /* loaded from: classes.dex */
    public interface f {
        boolean a();
    }

    public a() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static byte[] A(String str) {
        return z(k(str));
    }

    public static byte[] B(File file) {
        if (!x(file)) {
            return null;
        }
        try {
            return a(new FileInputStream(file));
        } catch (FileNotFoundException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static List<String> C(File file) {
        return a(file, 0, Integer.MAX_VALUE, (String) null);
    }

    public static List<String> D(String str) {
        return a(k(str), (String) null);
    }

    public static String E(String str) {
        return b(k(str), (String) null);
    }

    public static boolean a(String str, InputStream inputStream) {
        return a(k(str), inputStream, false);
    }

    public static boolean b(String str, byte[] bArr, boolean z) {
        return b(str, bArr, false, z);
    }

    public static boolean c(String str, byte[] bArr, boolean z) {
        return c(k(str), bArr, z);
    }

    public static boolean d(File file, String str) {
        return a(file, str, false);
    }

    public static List<String> e(String str, String str2) {
        return a(k(str), str2);
    }

    public static String f(String str, String str2) {
        return b(k(str), str2);
    }

    public static boolean g(String str, String str2) {
        return c(k(str), str2);
    }

    public static boolean h(String str, String str2) {
        return a(k(str), str2, false);
    }

    public static String i(File file) {
        return file == null ? "" : i(file.getAbsolutePath());
    }

    public static String j(String str) {
        return j(k(str));
    }

    public static File k(String str) {
        if (y(str)) {
            return null;
        }
        return new File(str);
    }

    public static String l(String str) {
        return k(k(str));
    }

    public static long m(File file) {
        if (file == null) {
            return -1L;
        }
        return file.lastModified();
    }

    public static long n(String str) {
        return m(k(str));
    }

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0033: MOVE  (r0 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r6 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:17:0x0032 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0053 -> B:49:0x0068). Please submit an issue!!! */
    public static int o(File file) {
        Throwable th;
        IOException e2;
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
                        } catch (IOException e3) {
                            e2 = e3;
                            bufferedInputStream = bufferedInputStream;
                        }
                        try {
                            if (!f2842b.endsWith("\n")) {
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
                        } catch (IOException e4) {
                            e2 = e4;
                            bufferedInputStream = bufferedInputStream;
                            e2.printStackTrace();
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
                            } catch (IOException e5) {
                                e5.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (IOException e6) {
                    e6.printStackTrace();
                }
            } catch (IOException e7) {
                e2 = e7;
            }
            return i;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static int p(String str) {
        return o(k(str));
    }

    public static String q(File file) {
        return a(p(file));
    }

    public static String r(String str) {
        return q(y(str) ? null : new File(str));
    }

    public static String s(String str) {
        if (y(str)) {
            return "";
        }
        int lastIndexOf = str.lastIndexOf(File.separator);
        return lastIndexOf == -1 ? str : str.substring(lastIndexOf + 1);
    }

    public static String t(File file) {
        long n = n(file);
        return n == -1 ? "" : a(n);
    }

    public static String u(String str) {
        long o = o(str);
        return o == -1 ? "" : a(o);
    }

    public static boolean v(String str) {
        return v(k(str));
    }

    public static boolean w(String str) {
        return w(k(str));
    }

    public static boolean x(String str) {
        return x(k(str));
    }

    public static List<File> y(File file) {
        return a(file, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6 */
    public static byte[] z(File file) {
        Throwable th;
        FileChannel fileChannel;
        IOException e2;
        try {
            if (!x(file)) {
                return null;
            }
            try {
                fileChannel = new RandomAccessFile(file, "r").getChannel();
                try {
                    ByteBuffer allocate = ByteBuffer.allocate((int) fileChannel.size());
                    do {
                    } while (fileChannel.read(allocate) > 0);
                    byte[] array = allocate.array();
                    if (fileChannel != null) {
                        try {
                            fileChannel.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                    }
                    return array;
                } catch (IOException e4) {
                    e2 = e4;
                    e2.printStackTrace();
                    if (fileChannel != null) {
                        try {
                            fileChannel.close();
                        } catch (IOException e5) {
                            e5.printStackTrace();
                        }
                    }
                    return null;
                }
            } catch (IOException e6) {
                e2 = e6;
                fileChannel = null;
            } catch (Throwable th2) {
                th = th2;
                file = 0;
                if (file != 0) {
                    try {
                        file.close();
                    } catch (IOException e7) {
                        e7.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x004f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] A(java.io.File r9) {
        /*
            boolean r0 = x(r9)
            r1 = 0
            if (r0 != 0) goto L_0x0008
            return r1
        L_0x0008:
            java.io.RandomAccessFile r0 = new java.io.RandomAccessFile     // Catch: all -> 0x0039, IOException -> 0x003c
            java.lang.String r2 = "r"
            r0.<init>(r9, r2)     // Catch: all -> 0x0039, IOException -> 0x003c
            java.nio.channels.FileChannel r9 = r0.getChannel()     // Catch: all -> 0x0039, IOException -> 0x003c
            long r2 = r9.size()     // Catch: IOException -> 0x0037, all -> 0x004c
            int r0 = (int) r2     // Catch: IOException -> 0x0037, all -> 0x004c
            java.nio.channels.FileChannel$MapMode r4 = java.nio.channels.FileChannel.MapMode.READ_ONLY     // Catch: IOException -> 0x0037, all -> 0x004c
            r5 = 0
            long r7 = (long) r0     // Catch: IOException -> 0x0037, all -> 0x004c
            r3 = r9
            java.nio.MappedByteBuffer r2 = r3.map(r4, r5, r7)     // Catch: IOException -> 0x0037, all -> 0x004c
            java.nio.MappedByteBuffer r2 = r2.load()     // Catch: IOException -> 0x0037, all -> 0x004c
            byte[] r3 = new byte[r0]     // Catch: IOException -> 0x0037, all -> 0x004c
            r4 = 0
            r2.get(r3, r4, r0)     // Catch: IOException -> 0x0037, all -> 0x004c
            if (r9 == 0) goto L_0x0036
            r9.close()     // Catch: IOException -> 0x0032
            goto L_0x0036
        L_0x0032:
            r9 = move-exception
            r9.printStackTrace()
        L_0x0036:
            return r3
        L_0x0037:
            r0 = move-exception
            goto L_0x003e
        L_0x0039:
            r0 = move-exception
            r9 = r1
            goto L_0x004d
        L_0x003c:
            r0 = move-exception
            r9 = r1
        L_0x003e:
            r0.printStackTrace()     // Catch: all -> 0x004c
            if (r9 == 0) goto L_0x004b
            r9.close()     // Catch: IOException -> 0x0047
            goto L_0x004b
        L_0x0047:
            r9 = move-exception
            r9.printStackTrace()
        L_0x004b:
            return r1
        L_0x004c:
            r0 = move-exception
        L_0x004d:
            if (r9 == 0) goto L_0x0057
            r9.close()     // Catch: IOException -> 0x0053
            goto L_0x0057
        L_0x0053:
            r9 = move-exception
            r9.printStackTrace()
        L_0x0057:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cc.shinichi.library.b.a.c.a.A(java.io.File):byte[]");
    }

    public static byte[] C(String str) {
        return B(k(str));
    }

    public static String D(File file) {
        return b(file, (String) null);
    }

    public static boolean a(String str, InputStream inputStream, boolean z) {
        return a(k(str), inputStream, z);
    }

    public static boolean b(String str, byte[] bArr, boolean z, boolean z2) {
        return b(k(str), bArr, z, z2);
    }

    public static boolean c(File file, byte[] bArr, boolean z) {
        Throwable th;
        IOException e2;
        BufferedOutputStream bufferedOutputStream;
        if (bArr == null || !c(file)) {
            return false;
        }
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            try {
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file, z));
            } catch (IOException e3) {
                e2 = e3;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            bufferedOutputStream.write(bArr);
            try {
                bufferedOutputStream.close();
            } catch (IOException e4) {
                e4.printStackTrace();
            }
            return true;
        } catch (IOException e5) {
            e2 = e5;
            bufferedOutputStream2 = bufferedOutputStream;
            e2.printStackTrace();
            if (bufferedOutputStream2 != null) {
                try {
                    bufferedOutputStream2.close();
                } catch (IOException e6) {
                    e6.printStackTrace();
                }
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            bufferedOutputStream2 = bufferedOutputStream;
            if (bufferedOutputStream2 != null) {
                try {
                    bufferedOutputStream2.close();
                } catch (IOException e7) {
                    e7.printStackTrace();
                }
            }
            throw th;
        }
    }

    public static boolean d(String str, String str2) {
        return d(k(str), k(str2));
    }

    public static boolean e(String str) {
        return e(k(str));
    }

    public static boolean f(String str) {
        return f(k(str));
    }

    public static boolean g(String str) {
        return g(k(str));
    }

    public static long h(String str) {
        return h(k(str));
    }

    public static String i(String str) {
        int lastIndexOf;
        return (!y(str) && (lastIndexOf = str.lastIndexOf(File.separator)) != -1) ? str.substring(0, lastIndexOf + 1) : "";
    }

    public static String j(File file) {
        long h = h(file);
        return h == -1 ? "" : a(h);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x004e A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String k(java.io.File r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: cc.shinichi.library.b.a.c.a.k(java.io.File):java.lang.String");
    }

    public static String l(File file) {
        return file == null ? "" : m(file.getPath());
    }

    public static String m(String str) {
        if (y(str)) {
            return "";
        }
        int lastIndexOf = str.lastIndexOf(46);
        return (lastIndexOf == -1 || str.lastIndexOf(File.separator) >= lastIndexOf) ? "" : str.substring(lastIndexOf + 1);
    }

    public static long n(File file) {
        if (!w(file)) {
            return -1L;
        }
        return file.length();
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0048: MOVE  (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:28:0x0048 */
    /* JADX WARN: Removed duplicated region for block: B:37:0x003e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] p(java.io.File r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: cc.shinichi.library.b.a.c.a.p(java.io.File):byte[]");
    }

    public static byte[] q(String str) {
        return p(k(str));
    }

    public static boolean v(File file) {
        return file != null && file.exists() && file.isDirectory();
    }

    public static boolean w(File file) {
        return file != null && file.exists() && file.isFile();
    }

    public static boolean x(File file) {
        return file != null && file.exists();
    }

    private static boolean y(String str) {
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

    public static boolean a(File file, InputStream inputStream) {
        return a(file, inputStream, false);
    }

    public static boolean b(File file, byte[] bArr, boolean z) {
        return b(file, bArr, false, z);
    }

    public static boolean d(String str, String str2, f fVar) {
        return d(k(str), k(str2), fVar);
    }

    public static boolean e(File file) {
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
                } else if (file2.isDirectory() && !e(file2)) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    public static boolean f(File file) {
        return file != null && (!file.exists() || (file.isFile() && file.delete()));
    }

    public static boolean g(File file) {
        return a(file, new d());
    }

    public static long h(File file) {
        long j;
        if (!v(file)) {
            return -1L;
        }
        long j2 = 0;
        File[] listFiles = file.listFiles();
        if (!(listFiles == null || listFiles.length == 0)) {
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    j = h(file2);
                } else {
                    j = file2.length();
                }
                j2 += j;
            }
        }
        return j2;
    }

    public static String r(File file) {
        return file == null ? "" : s(file.getAbsolutePath());
    }

    public static String t(String str) {
        if (y(str)) {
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

    public static String u(File file) {
        String lowerCase;
        String name = file.getName();
        int lastIndexOf = name.lastIndexOf(".");
        if (lastIndexOf < 0 || (lowerCase = name.substring(lastIndexOf, name.length()).toLowerCase()) == "") {
            return "*/*";
        }
        String str = "*/*";
        int i = 0;
        while (true) {
            String[][] strArr = f2841a;
            if (i >= strArr.length) {
                return str;
            }
            if (lowerCase.equals(strArr[i][0])) {
                str = f2841a[i][1];
            }
            i++;
        }
    }

    public static byte[] B(String str) {
        return A(k(str));
    }

    public static boolean a(File file, InputStream inputStream, boolean z) {
        Throwable th;
        IOException e2;
        BufferedOutputStream bufferedOutputStream;
        if (!c(file) || inputStream == null) {
            return false;
        }
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            try {
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file, z));
            } catch (IOException e3) {
                e2 = e3;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            byte[] bArr = new byte[f2844d];
            while (true) {
                int read = inputStream.read(bArr, 0, f2844d);
                if (read == -1) {
                    break;
                }
                bufferedOutputStream.write(bArr, 0, read);
            }
            try {
                inputStream.close();
            } catch (IOException e4) {
                e4.printStackTrace();
            }
            try {
                bufferedOutputStream.close();
            } catch (IOException e5) {
                e5.printStackTrace();
            }
            return true;
        } catch (IOException e6) {
            e2 = e6;
            bufferedOutputStream2 = bufferedOutputStream;
            e2.printStackTrace();
            try {
                inputStream.close();
            } catch (IOException e7) {
                e7.printStackTrace();
            }
            if (bufferedOutputStream2 != null) {
                try {
                    bufferedOutputStream2.close();
                } catch (IOException e8) {
                    e8.printStackTrace();
                }
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            bufferedOutputStream2 = bufferedOutputStream;
            try {
                inputStream.close();
            } catch (IOException e9) {
                e9.printStackTrace();
            }
            if (bufferedOutputStream2 != null) {
                try {
                    bufferedOutputStream2.close();
                } catch (IOException e10) {
                    e10.printStackTrace();
                }
            }
            throw th;
        }
    }

    public static boolean b(File file, byte[] bArr, boolean z, boolean z2) {
        Throwable th;
        FileChannel fileChannel;
        IOException e2;
        if (bArr == null || !c(file)) {
            return false;
        }
        FileChannel fileChannel2 = null;
        try {
            try {
                fileChannel = new FileOutputStream(file, z).getChannel();
            } catch (Throwable th2) {
                th = th2;
                fileChannel = null;
            }
        } catch (IOException e3) {
            e2 = e3;
        }
        try {
            MappedByteBuffer map = fileChannel.map(FileChannel.MapMode.READ_WRITE, fileChannel.size(), bArr.length);
            map.put(bArr);
            if (z2) {
                map.force();
            }
            if (fileChannel != null) {
                try {
                    fileChannel.close();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
            }
            return true;
        } catch (IOException e5) {
            e2 = e5;
            fileChannel2 = fileChannel;
            e2.printStackTrace();
            if (fileChannel2 != null) {
                try {
                    fileChannel2.close();
                } catch (IOException e6) {
                    e6.printStackTrace();
                }
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            if (fileChannel != null) {
                try {
                    fileChannel.close();
                } catch (IOException e7) {
                    e7.printStackTrace();
                }
            }
            throw th;
        }
    }

    public static boolean d(File file, File file2) {
        return b(file, file2, true);
    }

    public static String s(File file) {
        return file == null ? "" : t(file.getPath());
    }

    public static boolean d(File file, File file2, f fVar) {
        return b(file, file2, fVar, true);
    }

    public static boolean d(String str) {
        return d(k(str));
    }

    public static boolean d(File file) {
        return a(file, new c());
    }

    public static boolean c(File file, String str) {
        if (file == null || !file.exists() || y(str)) {
            return false;
        }
        if (str.equals(file.getName())) {
            return true;
        }
        File file2 = new File(file.getParent() + File.separator + str);
        return !file2.exists() && file.renameTo(file2);
    }

    public static long o(String str) {
        if (str.matches(com.blankj.utilcode.constant.b.g)) {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                httpURLConnection.setRequestProperty(HttpHeaders.HEAD_KEY_ACCEPT_ENCODING, "identity");
                httpURLConnection.connect();
                if (httpURLConnection.getResponseCode() == 200) {
                    return httpURLConnection.getContentLength();
                }
                return -1L;
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        }
        return n(k(str));
    }

    public static List<File> z(String str) {
        return a(str, false);
    }

    public static String b(File file, String str) {
        byte[] B = B(file);
        if (B == null) {
            return null;
        }
        if (y(str)) {
            return new String(B);
        }
        try {
            return new String(B, str);
        } catch (UnsupportedEncodingException e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public static boolean c(String str) {
        return c(k(str));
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
        } catch (IOException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public static boolean b(String str) {
        return b(k(str));
    }

    public static boolean a(String str, byte[] bArr) {
        return c(k(str), bArr, false);
    }

    public static boolean b(File file) {
        return file != null && (!file.exists() ? file.mkdirs() : file.isDirectory());
    }

    public static boolean c(String str, String str2) {
        return c(k(str), k(str2));
    }

    public static boolean a(File file, byte[] bArr) {
        return c(file, bArr, false);
    }

    public static boolean b(String str, String str2) {
        return b(k(str), k(str2));
    }

    public static boolean c(String str, String str2, f fVar) {
        return c(k(str), k(str2), fVar);
    }

    public static boolean a(String str, byte[] bArr, boolean z) {
        return a(k(str), bArr, false, z);
    }

    public static boolean b(String str, String str2, f fVar) {
        return b(k(str), k(str2), fVar);
    }

    public static boolean c(File file, File file2) {
        return a(file, file2, true);
    }

    public static boolean a(String str, byte[] bArr, boolean z, boolean z2) {
        return a(k(str), bArr, z, z2);
    }

    public static boolean b(File file, File file2) {
        return b(file, file2, false);
    }

    public static boolean c(File file, File file2, f fVar) {
        return a(file, file2, fVar, true);
    }

    public static boolean a(File file, byte[] bArr, boolean z) {
        return a(file, bArr, false, z);
    }

    public static boolean b(File file, File file2, f fVar) {
        return b(file, file2, fVar, false);
    }

    public static boolean a(File file, byte[] bArr, boolean z, boolean z2) {
        if (bArr == null) {
            return false;
        }
        FileChannel fileChannel = null;
        try {
            try {
                fileChannel = new FileOutputStream(file, z).getChannel();
                fileChannel.position(fileChannel.size());
                fileChannel.write(ByteBuffer.wrap(bArr));
                if (z2) {
                    fileChannel.force(true);
                }
                if (fileChannel != null) {
                    try {
                        fileChannel.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                }
                return true;
            } catch (IOException e3) {
                e3.printStackTrace();
                if (fileChannel != null) {
                    try {
                        fileChannel.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                }
                return false;
            }
        } catch (Throwable th) {
            if (fileChannel != null) {
                try {
                    fileChannel.close();
                } catch (IOException e5) {
                    e5.printStackTrace();
                }
            }
            throw th;
        }
    }

    private static boolean b(File file, File file2, boolean z) {
        return b(file, file2, new b(), z);
    }

    private static boolean b(File file, File file2, f fVar, boolean z) {
        if (file != null && file2 != null && !file.equals(file2) && file.exists() && file.isFile()) {
            if (file2.exists()) {
                if (fVar != null && !fVar.a()) {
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
                if (!a(file2, (InputStream) new FileInputStream(file), false)) {
                    return false;
                }
                if (z) {
                    if (!f(file)) {
                        return false;
                    }
                }
                return true;
            } catch (FileNotFoundException e2) {
                e2.printStackTrace();
            }
        }
        return false;
    }

    public static List<File> b(String str, FileFilter fileFilter) {
        return a(k(str), fileFilter, false);
    }

    public static List<File> b(File file, FileFilter fileFilter) {
        return a(file, fileFilter, false);
    }

    public static boolean a(String str, String str2, boolean z) {
        return a(k(str), str2, z);
    }

    public static boolean a(File file, String str, boolean z) {
        Throwable th;
        IOException e2;
        BufferedWriter bufferedWriter;
        if (file == null || str == null || !c(file)) {
            return false;
        }
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                bufferedWriter = new BufferedWriter(new FileWriter(file, z));
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e3) {
            e2 = e3;
        }
        try {
            bufferedWriter.write(str);
            try {
                bufferedWriter.close();
            } catch (IOException e4) {
                e4.printStackTrace();
            }
            return true;
        } catch (IOException e5) {
            e2 = e5;
            bufferedWriter2 = bufferedWriter;
            e2.printStackTrace();
            if (bufferedWriter2 != null) {
                try {
                    bufferedWriter2.close();
                } catch (IOException e6) {
                    e6.printStackTrace();
                }
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            bufferedWriter2 = bufferedWriter;
            if (bufferedWriter2 != null) {
                try {
                    bufferedWriter2.close();
                } catch (IOException e7) {
                    e7.printStackTrace();
                }
            }
            throw th;
        }
    }

    public static List<String> a(File file, String str) {
        return a(file, 0, Integer.MAX_VALUE, str);
    }

    public static List<String> a(String str, int i, int i2) {
        return a(k(str), i, i2, (String) null);
    }

    public static List<String> a(String str, int i, int i2, String str2) {
        return a(k(str), i, i2, str2);
    }

    public static List<String> a(File file, int i, int i2) {
        return a(file, i, i2, (String) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x006b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List<java.lang.String> a(java.io.File r6, int r7, int r8, java.lang.String r9) {
        /*
            boolean r0 = x(r6)
            r1 = 0
            if (r0 != 0) goto L_0x0008
            return r1
        L_0x0008:
            if (r7 <= r8) goto L_0x000b
            return r1
        L_0x000b:
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: all -> 0x0055, IOException -> 0x0057
            r0.<init>()     // Catch: all -> 0x0055, IOException -> 0x0057
            boolean r2 = y(r9)     // Catch: all -> 0x0055, IOException -> 0x0057
            r3 = 1
            if (r2 == 0) goto L_0x0027
            java.io.BufferedReader r9 = new java.io.BufferedReader     // Catch: all -> 0x0055, IOException -> 0x0057
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: all -> 0x0055, IOException -> 0x0057
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch: all -> 0x0055, IOException -> 0x0057
            r4.<init>(r6)     // Catch: all -> 0x0055, IOException -> 0x0057
            r2.<init>(r4)     // Catch: all -> 0x0055, IOException -> 0x0057
            r9.<init>(r2)     // Catch: all -> 0x0055, IOException -> 0x0057
            goto L_0x0037
        L_0x0027:
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: all -> 0x0055, IOException -> 0x0057
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch: all -> 0x0055, IOException -> 0x0057
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch: all -> 0x0055, IOException -> 0x0057
            r5.<init>(r6)     // Catch: all -> 0x0055, IOException -> 0x0057
            r4.<init>(r5, r9)     // Catch: all -> 0x0055, IOException -> 0x0057
            r2.<init>(r4)     // Catch: all -> 0x0055, IOException -> 0x0057
            r9 = r2
        L_0x0037:
            java.lang.String r6 = r9.readLine()     // Catch: IOException -> 0x0053, all -> 0x0067
            if (r6 == 0) goto L_0x004a
            if (r3 <= r8) goto L_0x0040
            goto L_0x004a
        L_0x0040:
            if (r7 > r3) goto L_0x0047
            if (r3 > r8) goto L_0x0047
            r0.add(r6)     // Catch: IOException -> 0x0053, all -> 0x0067
        L_0x0047:
            int r3 = r3 + 1
            goto L_0x0037
        L_0x004a:
            r9.close()     // Catch: IOException -> 0x004e
            goto L_0x0052
        L_0x004e:
            r6 = move-exception
            r6.printStackTrace()
        L_0x0052:
            return r0
        L_0x0053:
            r6 = move-exception
            goto L_0x0059
        L_0x0055:
            r6 = move-exception
            goto L_0x0069
        L_0x0057:
            r6 = move-exception
            r9 = r1
        L_0x0059:
            r6.printStackTrace()     // Catch: all -> 0x0067
            if (r9 == 0) goto L_0x0066
            r9.close()     // Catch: IOException -> 0x0062
            goto L_0x0066
        L_0x0062:
            r6 = move-exception
            r6.printStackTrace()
        L_0x0066:
            return r1
        L_0x0067:
            r6 = move-exception
            r1 = r9
        L_0x0069:
            if (r1 == 0) goto L_0x0073
            r1.close()     // Catch: IOException -> 0x006f
            goto L_0x0073
        L_0x006f:
            r7 = move-exception
            r7.printStackTrace()
        L_0x0073:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: cc.shinichi.library.b.a.c.a.a(java.io.File, int, int, java.lang.String):java.util.List");
    }

    public static void a(int i) {
        f2844d = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x005a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static byte[] a(java.io.InputStream r7) {
        /*
            r0 = 0
            if (r7 != 0) goto L_0x0004
            return r0
        L_0x0004:
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch: all -> 0x0032, IOException -> 0x0037
            r1.<init>()     // Catch: all -> 0x0032, IOException -> 0x0037
            int r2 = cc.shinichi.library.b.a.c.a.f2844d     // Catch: IOException -> 0x0030, all -> 0x004f
            byte[] r2 = new byte[r2]     // Catch: IOException -> 0x0030, all -> 0x004f
        L_0x000d:
            int r3 = cc.shinichi.library.b.a.c.a.f2844d     // Catch: IOException -> 0x0030, all -> 0x004f
            r4 = 0
            int r3 = r7.read(r2, r4, r3)     // Catch: IOException -> 0x0030, all -> 0x004f
            r5 = -1
            if (r3 == r5) goto L_0x001b
            r1.write(r2, r4, r3)     // Catch: IOException -> 0x0030, all -> 0x004f
            goto L_0x000d
        L_0x001b:
            byte[] r0 = r1.toByteArray()     // Catch: IOException -> 0x0030, all -> 0x004f
            r7.close()     // Catch: IOException -> 0x0023
            goto L_0x0027
        L_0x0023:
            r7 = move-exception
            r7.printStackTrace()
        L_0x0027:
            r1.close()     // Catch: IOException -> 0x002b
            goto L_0x002f
        L_0x002b:
            r7 = move-exception
            r7.printStackTrace()
        L_0x002f:
            return r0
        L_0x0030:
            r2 = move-exception
            goto L_0x0039
        L_0x0032:
            r1 = move-exception
            r6 = r1
            r1 = r0
            r0 = r6
            goto L_0x0050
        L_0x0037:
            r2 = move-exception
            r1 = r0
        L_0x0039:
            r2.printStackTrace()     // Catch: all -> 0x004f
            r7.close()     // Catch: IOException -> 0x0040
            goto L_0x0044
        L_0x0040:
            r7 = move-exception
            r7.printStackTrace()
        L_0x0044:
            if (r1 == 0) goto L_0x004e
            r1.close()     // Catch: IOException -> 0x004a
            goto L_0x004e
        L_0x004a:
            r7 = move-exception
            r7.printStackTrace()
        L_0x004e:
            return r0
        L_0x004f:
            r0 = move-exception
        L_0x0050:
            r7.close()     // Catch: IOException -> 0x0054
            goto L_0x0058
        L_0x0054:
            r7 = move-exception
            r7.printStackTrace()
        L_0x0058:
            if (r1 == 0) goto L_0x0062
            r1.close()     // Catch: IOException -> 0x005e
            goto L_0x0062
        L_0x005e:
            r7 = move-exception
            r7.printStackTrace()
        L_0x0062:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cc.shinichi.library.b.a.c.a.a(java.io.InputStream):byte[]");
    }

    public static boolean a(String str) {
        return a(k(str));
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
        } catch (IOException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public static boolean a(String str, String str2) {
        return a(k(str), k(str2));
    }

    public static boolean a(String str, String str2, f fVar) {
        return a(k(str), k(str2), fVar);
    }

    public static boolean a(File file, File file2) {
        return a(file, file2, false);
    }

    public static boolean a(File file, File file2, f fVar) {
        return a(file, file2, fVar, false);
    }

    private static boolean a(File file, File file2, boolean z) {
        return a(file, file2, new C0106a(), z);
    }

    private static boolean a(File file, File file2, f fVar, boolean z) {
        File[] listFiles;
        if (file == null || file2 == null) {
            return false;
        }
        String str = file2.getPath() + File.separator;
        if (!(!str.contains(file.getPath() + File.separator) && file.exists() && file.isDirectory())) {
            return false;
        }
        if (file2.exists()) {
            if (!(fVar == null || fVar.a())) {
                return true;
            }
            if (!d(file2)) {
                return false;
            }
        }
        if (!b(file2)) {
            return false;
        }
        for (File file3 : file.listFiles()) {
            File file4 = new File(str + file3.getName());
            if (file3.isFile()) {
                if (!b(file3, file4, fVar, z)) {
                    return false;
                }
            } else if (file3.isDirectory() && !a(file3, file4, fVar, z)) {
                return false;
            }
        }
        return !z || e(file);
    }

    public static boolean a(String str, FileFilter fileFilter) {
        return a(k(str), fileFilter);
    }

    public static boolean a(File file, FileFilter fileFilter) {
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
                    } else if (file2.isDirectory() && !e(file2)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static List<File> a(String str, boolean z) {
        return a(k(str), z);
    }

    public static List<File> a(File file, boolean z) {
        return a(file, new e(), z);
    }

    public static List<File> a(String str, FileFilter fileFilter, boolean z) {
        return a(k(str), fileFilter, z);
    }

    public static List<File> a(File file, FileFilter fileFilter, boolean z) {
        if (!v(file)) {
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
                    arrayList.addAll(a(file2, fileFilter, true));
                }
            }
        }
        return arrayList;
    }

    private static String a(byte[] bArr) {
        int length;
        if (bArr == null || (length = bArr.length) <= 0) {
            return "";
        }
        char[] cArr = new char[length << 1];
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i + 1;
            char[] cArr2 = f2843c;
            cArr[i] = cArr2[(bArr[i2] >> 4) & 15];
            i = i3 + 1;
            cArr[i3] = cArr2[bArr[i2] & 15];
        }
        return new String(cArr);
    }

    @SuppressLint({"DefaultLocale"})
    private static String a(long j) {
        return j < 0 ? "shouldn't be less than zero!" : j < 1024 ? String.format("%.3fB", Double.valueOf(j)) : j < 1048576 ? String.format("%.3fKB", Double.valueOf(j / 1024.0d)) : j < i.f0 ? String.format("%.3fMB", Double.valueOf(j / 1048576.0d)) : String.format("%.3fGB", Double.valueOf(j / 1.073741824E9d));
    }

    public static void a(Context context, File file) {
        Intent intent = new Intent();
        intent.addFlags(268435456);
        intent.setAction("android.intent.action.VIEW");
        intent.setDataAndType(Uri.fromFile(file), u(file));
        context.startActivity(intent);
    }

    public static boolean a(File file, String str, String str2) {
        if (file != null && !TextUtils.isEmpty(str)) {
            File file2 = new File(str);
            if (file2.exists()) {
                file2.delete();
            } else {
                try {
                    file2.mkdirs();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            File file3 = new File(str.concat(str2));
            if (file3.exists()) {
                file3.delete();
            } else {
                try {
                    file3.createNewFile();
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
            }
            try {
                FileChannel channel = new FileInputStream(file).getChannel();
                FileChannel channel2 = new FileOutputStream(file3).getChannel();
                channel.transferTo(0L, channel.size(), channel2);
                try {
                    channel.close();
                    channel2.close();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
                return true;
            } catch (FileNotFoundException e5) {
                e5.printStackTrace();
            } catch (IOException e6) {
                e6.printStackTrace();
                return false;
            }
        }
        return false;
    }
}
