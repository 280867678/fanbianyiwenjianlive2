package cc.shinichi.library.p072b.p073a.p076c;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.blankj.utilcode.constant.RegexConstants;
import com.google.android.exoplayer2.source.hls.DefaultHlsExtractorFactory;
import com.google.android.exoplayer2.util.MimeTypes;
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
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: cc.shinichi.library.b.a.c.a */
/* loaded from: classes.dex */
public final class FileUtil {

    /* renamed from: a */
    public static final String[][] f8607a = {new String[]{".3gp", MimeTypes.f18433g}, new String[]{".apk", "application/vnd.android.package-archive"}, new String[]{".asf", "video/x-ms-asf"}, new String[]{".avi", "video/x-msvideo"}, new String[]{".bin", "application/octet-stream"}, new String[]{".bmp", "image/bmp"}, new String[]{".c", "text/plain"}, new String[]{".class", "application/octet-stream"}, new String[]{".conf", "text/plain"}, new String[]{".cpp", "text/plain"}, new String[]{".doc", "application/msword"}, new String[]{".docx", "application/vnd.openxmlformats-officedocument.wordprocessingml.document"}, new String[]{".xls", "application/vnd.ms-excel"}, new String[]{".xlsx", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"}, new String[]{".exe", "application/octet-stream"}, new String[]{".gif", "image/gif"}, new String[]{".gtar", "application/x-gtar"}, new String[]{".gz", "application/x-gzip"}, new String[]{".h", "text/plain"}, new String[]{".htm", "text/html"}, new String[]{".html", "text/html"}, new String[]{".jar", "application/java-archive"}, new String[]{".java", "text/plain"}, new String[]{".jpeg", "image/jpeg"}, new String[]{".jpg", "image/jpeg"}, new String[]{".js", "application/x-javascript"}, new String[]{".log", "text/plain"}, new String[]{".m3u", "audio/x-mpegurl"}, new String[]{".m4a", MimeTypes.f18444r}, new String[]{".m4b", MimeTypes.f18444r}, new String[]{".m4p", MimeTypes.f18444r}, new String[]{".m4u", "video/vnd.mpegurl"}, new String[]{".m4v", "video/x-m4v"}, new String[]{".mov", "video/quicktime"}, new String[]{".mp2", "audio/x-mpeg"}, new String[]{DefaultHlsExtractorFactory.f16281d, "audio/x-mpeg"}, new String[]{".mp4", MimeTypes.f18431e}, new String[]{".mpc", "application/vnd.mpohun.certificate"}, new String[]{".mpe", MimeTypes.f18439m}, new String[]{".mpeg", MimeTypes.f18439m}, new String[]{".mpg", MimeTypes.f18439m}, new String[]{".mpg4", MimeTypes.f18431e}, new String[]{".mpga", MimeTypes.f18446t}, new String[]{".msg", "application/vnd.ms-outlook"}, new String[]{".ogg", "audio/ogg"}, new String[]{".pdf", "application/pdf"}, new String[]{".png", "image/png"}, new String[]{".pps", "application/vnd.ms-powerpoint"}, new String[]{".ppt", "application/vnd.ms-powerpoint"}, new String[]{".pptx", "application/vnd.openxmlformats-officedocument.presentationml.presentation"}, new String[]{".prop", "text/plain"}, new String[]{".rc", "text/plain"}, new String[]{".rmvb", "audio/x-pn-realaudio"}, new String[]{".rtf", "application/rtf"}, new String[]{".sh", "text/plain"}, new String[]{".tar", "application/x-tar"}, new String[]{".tgz", "application/x-compressed"}, new String[]{".txt", "text/plain"}, new String[]{".wav", "audio/x-wav"}, new String[]{".wma", "audio/x-ms-wma"}, new String[]{".wmv", "audio/x-ms-wmv"}, new String[]{".wps", "application/vnd.ms-works"}, new String[]{".xml", "text/plain"}, new String[]{".z", "application/x-compress"}, new String[]{".zip", "application/x-zip-compressed"}, new String[]{"", "*/*"}};

    /* renamed from: b */
    private static final String f8608b = System.getProperty("line.separator");

    /* renamed from: c */
    private static final char[] f8609c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: d */
    private static int f8610d = 8192;

    /* compiled from: FileUtil.java */
    /* renamed from: cc.shinichi.library.b.a.c.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC1240a {
        /* renamed from: a */
        boolean mo30239a();
    }

    public FileUtil() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static boolean m30328a(String str, InputStream inputStream) {
        return m30342a(m30283f(str), inputStream, false);
    }

    /* renamed from: a */
    public static boolean m30327a(String str, InputStream inputStream, boolean z) {
        return m30342a(m30283f(str), inputStream, z);
    }

    /* renamed from: a */
    public static boolean m30343a(File file, InputStream inputStream) {
        return m30342a(file, inputStream, false);
    }

    /* renamed from: a */
    public static boolean m30342a(File file, InputStream inputStream, boolean z) {
        Throwable th;
        IOException e;
        BufferedOutputStream bufferedOutputStream;
        if (!m30273j(file) || inputStream == null) {
            return false;
        }
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            try {
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file, z));
            } catch (IOException e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            byte[] bArr = new byte[f8610d];
            while (true) {
                int read = inputStream.read(bArr, 0, f8610d);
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

    /* renamed from: a */
    public static boolean m30322a(String str, byte[] bArr) {
        return m30336a(m30283f(str), bArr, false);
    }

    /* renamed from: a */
    public static boolean m30321a(String str, byte[] bArr, boolean z) {
        return m30336a(m30283f(str), bArr, z);
    }

    /* renamed from: a */
    public static boolean m30337a(File file, byte[] bArr) {
        return m30336a(file, bArr, false);
    }

    /* renamed from: a */
    public static boolean m30336a(File file, byte[] bArr, boolean z) {
        Throwable th;
        IOException e;
        BufferedOutputStream bufferedOutputStream;
        if (bArr == null || !m30273j(file)) {
            return false;
        }
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            try {
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file, z));
            } catch (IOException e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            bufferedOutputStream.write(bArr);
            try {
                bufferedOutputStream.close();
            } catch (IOException e3) {
                e3.printStackTrace();
            }
            return true;
        } catch (IOException e4) {
            e = e4;
            bufferedOutputStream2 = bufferedOutputStream;
            e.printStackTrace();
            if (bufferedOutputStream2 != null) {
                try {
                    bufferedOutputStream2.close();
                } catch (IOException e5) {
                    e5.printStackTrace();
                }
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            bufferedOutputStream2 = bufferedOutputStream;
            if (bufferedOutputStream2 != null) {
                try {
                    bufferedOutputStream2.close();
                } catch (IOException e6) {
                    e6.printStackTrace();
                }
            }
            throw th;
        }
    }

    /* renamed from: b */
    public static boolean m30305b(String str, byte[] bArr, boolean z) {
        return m30335a(m30283f(str), bArr, false, z);
    }

    /* renamed from: a */
    public static boolean m30320a(String str, byte[] bArr, boolean z, boolean z2) {
        return m30335a(m30283f(str), bArr, z, z2);
    }

    /* renamed from: b */
    public static boolean m30311b(File file, byte[] bArr, boolean z) {
        return m30335a(file, bArr, false, z);
    }

    /* renamed from: a */
    public static boolean m30335a(File file, byte[] bArr, boolean z, boolean z2) {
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
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
                return true;
            } catch (IOException e2) {
                e2.printStackTrace();
                if (fileChannel != null) {
                    try {
                        fileChannel.close();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                }
                return false;
            }
        } catch (Throwable th) {
            if (fileChannel != null) {
                try {
                    fileChannel.close();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
            }
            throw th;
        }
    }

    /* renamed from: c */
    public static boolean m30295c(String str, byte[] bArr, boolean z) {
        return m30304b(str, bArr, false, z);
    }

    /* renamed from: b */
    public static boolean m30304b(String str, byte[] bArr, boolean z, boolean z2) {
        return m30310b(m30283f(str), bArr, z, z2);
    }

    /* renamed from: c */
    public static boolean m30299c(File file, byte[] bArr, boolean z) {
        return m30310b(file, bArr, false, z);
    }

    /* renamed from: b */
    public static boolean m30310b(File file, byte[] bArr, boolean z, boolean z2) {
        Throwable th;
        FileChannel fileChannel;
        IOException e;
        if (bArr == null || !m30273j(file)) {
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
        } catch (IOException e2) {
            e = e2;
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
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
            }
            return true;
        } catch (IOException e4) {
            e = e4;
            fileChannel2 = fileChannel;
            e.printStackTrace();
            if (fileChannel2 != null) {
                try {
                    fileChannel2.close();
                } catch (IOException e5) {
                    e5.printStackTrace();
                }
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            if (fileChannel != null) {
                try {
                    fileChannel.close();
                } catch (IOException e6) {
                    e6.printStackTrace();
                }
            }
            throw th;
        }
    }

    /* renamed from: a */
    public static boolean m30326a(String str, String str2) {
        return m30339a(m30283f(str), str2, false);
    }

    /* renamed from: a */
    public static boolean m30324a(String str, String str2, boolean z) {
        return m30339a(m30283f(str), str2, z);
    }

    /* renamed from: a */
    public static boolean m30341a(File file, String str) {
        return m30339a(file, str, false);
    }

    /* renamed from: a */
    public static boolean m30339a(File file, String str, boolean z) {
        Throwable th;
        IOException e;
        BufferedWriter bufferedWriter;
        if (file == null || str == null || !m30273j(file)) {
            return false;
        }
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                bufferedWriter = new BufferedWriter(new FileWriter(file, z));
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e2) {
            e = e2;
        }
        try {
            bufferedWriter.write(str);
            try {
                bufferedWriter.close();
            } catch (IOException e3) {
                e3.printStackTrace();
            }
            return true;
        } catch (IOException e4) {
            e = e4;
            bufferedWriter2 = bufferedWriter;
            e.printStackTrace();
            if (bufferedWriter2 != null) {
                try {
                    bufferedWriter2.close();
                } catch (IOException e5) {
                    e5.printStackTrace();
                }
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            bufferedWriter2 = bufferedWriter;
            if (bufferedWriter2 != null) {
                try {
                    bufferedWriter2.close();
                } catch (IOException e6) {
                    e6.printStackTrace();
                }
            }
            throw th;
        }
    }

    /* renamed from: a */
    public static List<String> m30333a(String str) {
        return m30312b(m30283f(str), (String) null);
    }

    /* renamed from: b */
    public static List<String> m30307b(String str, String str2) {
        return m30312b(m30283f(str), str2);
    }

    /* renamed from: a */
    public static List<String> m30352a(File file) {
        return m30350a(file, 0, Integer.MAX_VALUE, (String) null);
    }

    /* renamed from: b */
    public static List<String> m30312b(File file, String str) {
        return m30350a(file, 0, Integer.MAX_VALUE, str);
    }

    /* renamed from: a */
    public static List<String> m30332a(String str, int i, int i2) {
        return m30350a(m30283f(str), i, i2, (String) null);
    }

    /* renamed from: a */
    public static List<String> m30331a(String str, int i, int i2, String str2) {
        return m30350a(m30283f(str), i, i2, str2);
    }

    /* renamed from: a */
    public static List<String> m30351a(File file, int i, int i2) {
        return m30350a(file, i, i2, (String) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x006d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List<java.lang.String> m30350a(java.io.File r6, int r7, int r8, java.lang.String r9) {
        /*
            boolean r0 = m30284f(r6)
            r1 = 0
            if (r0 != 0) goto L_0x0008
            return r1
        L_0x0008:
            if (r7 <= r8) goto L_0x000b
            return r1
        L_0x000b:
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: all -> 0x0057, IOException -> 0x0059
            r0.<init>()     // Catch: all -> 0x0057, IOException -> 0x0059
            boolean r2 = m30356E(r9)     // Catch: all -> 0x0057, IOException -> 0x0059
            r3 = 1
            if (r2 == 0) goto L_0x0027
            java.io.BufferedReader r9 = new java.io.BufferedReader     // Catch: all -> 0x0057, IOException -> 0x0059
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: all -> 0x0057, IOException -> 0x0059
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch: all -> 0x0057, IOException -> 0x0059
            r4.<init>(r6)     // Catch: all -> 0x0057, IOException -> 0x0059
            r2.<init>(r4)     // Catch: all -> 0x0057, IOException -> 0x0059
            r9.<init>(r2)     // Catch: all -> 0x0057, IOException -> 0x0059
            goto L_0x0037
        L_0x0027:
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: all -> 0x0057, IOException -> 0x0059
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch: all -> 0x0057, IOException -> 0x0059
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch: all -> 0x0057, IOException -> 0x0059
            r5.<init>(r6)     // Catch: all -> 0x0057, IOException -> 0x0059
            r4.<init>(r5, r9)     // Catch: all -> 0x0057, IOException -> 0x0059
            r2.<init>(r4)     // Catch: all -> 0x0057, IOException -> 0x0059
            r9 = r2
        L_0x0037:
            java.lang.String r6 = r9.readLine()     // Catch: IOException -> 0x0055, all -> 0x0069
            if (r6 == 0) goto L_0x004a
            if (r3 <= r8) goto L_0x0040
            goto L_0x004a
        L_0x0040:
            if (r7 > r3) goto L_0x0047
            if (r3 > r8) goto L_0x0047
            r0.add(r6)     // Catch: IOException -> 0x0055, all -> 0x0069
        L_0x0047:
            int r3 = r3 + 1
            goto L_0x0037
        L_0x004a:
            if (r9 == 0) goto L_0x0054
            r9.close()     // Catch: IOException -> 0x0050
            goto L_0x0054
        L_0x0050:
            r6 = move-exception
            r6.printStackTrace()
        L_0x0054:
            return r0
        L_0x0055:
            r6 = move-exception
            goto L_0x005b
        L_0x0057:
            r6 = move-exception
            goto L_0x006b
        L_0x0059:
            r6 = move-exception
            r9 = r1
        L_0x005b:
            r6.printStackTrace()     // Catch: all -> 0x0069
            if (r9 == 0) goto L_0x0068
            r9.close()     // Catch: IOException -> 0x0064
            goto L_0x0068
        L_0x0064:
            r6 = move-exception
            r6.printStackTrace()
        L_0x0068:
            return r1
        L_0x0069:
            r6 = move-exception
            r1 = r9
        L_0x006b:
            if (r1 == 0) goto L_0x0075
            r1.close()     // Catch: IOException -> 0x0071
            goto L_0x0075
        L_0x0071:
            r7 = move-exception
            r7.printStackTrace()
        L_0x0075:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: cc.shinichi.library.p072b.p073a.p076c.FileUtil.m30350a(java.io.File, int, int, java.lang.String):java.util.List");
    }

    /* renamed from: b */
    public static String m30309b(String str) {
        return m30300c(m30283f(str), (String) null);
    }

    /* renamed from: c */
    public static String m30297c(String str, String str2) {
        return m30300c(m30283f(str), str2);
    }

    /* renamed from: b */
    public static String m30318b(File file) {
        return m30300c(file, (String) null);
    }

    /* renamed from: c */
    public static String m30300c(File file, String str) {
        byte[] c = m30303c(file);
        if (c == null) {
            return null;
        }
        if (m30356E(str)) {
            return new String(c);
        }
        try {
            return new String(c, str);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: c */
    public static byte[] m30298c(String str) {
        return m30303c(m30283f(str));
    }

    /* renamed from: c */
    public static byte[] m30303c(File file) {
        if (!m30284f(file)) {
            return null;
        }
        try {
            return m30334a(new FileInputStream(file));
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: d */
    public static byte[] m30290d(String str) {
        return m30294d(m30283f(str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* renamed from: d */
    public static byte[] m30294d(File file) {
        Throwable th;
        FileChannel fileChannel;
        IOException e;
        try {
            if (!m30284f(file)) {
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
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                    }
                    return array;
                } catch (IOException e3) {
                    e = e3;
                    e.printStackTrace();
                    if (fileChannel != null) {
                        try {
                            fileChannel.close();
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                    }
                    return null;
                }
            } catch (IOException e5) {
                e = e5;
                fileChannel = null;
            } catch (Throwable th2) {
                th = th2;
                file = 0;
                if (file != 0) {
                    try {
                        file.close();
                    } catch (IOException e6) {
                        e6.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: e */
    public static byte[] m30286e(String str) {
        return m30287e(m30283f(str));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x004f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] m30287e(java.io.File r9) {
        /*
            boolean r0 = m30284f(r9)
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
        throw new UnsupportedOperationException("Method not decompiled: cc.shinichi.library.p072b.p073a.p076c.FileUtil.m30287e(java.io.File):byte[]");
    }

    /* renamed from: a */
    public static void m30355a(int i) {
        f8610d = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x005a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static byte[] m30334a(java.io.InputStream r7) {
        /*
            r0 = 0
            if (r7 != 0) goto L_0x0004
            return r0
        L_0x0004:
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch: all -> 0x0032, IOException -> 0x0037
            r1.<init>()     // Catch: all -> 0x0032, IOException -> 0x0037
            int r2 = cc.shinichi.library.p072b.p073a.p076c.FileUtil.f8610d     // Catch: IOException -> 0x0030, all -> 0x004f
            byte[] r2 = new byte[r2]     // Catch: IOException -> 0x0030, all -> 0x004f
        L_0x000d:
            int r3 = cc.shinichi.library.p072b.p073a.p076c.FileUtil.f8610d     // Catch: IOException -> 0x0030, all -> 0x004f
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
        throw new UnsupportedOperationException("Method not decompiled: cc.shinichi.library.p072b.p073a.p076c.FileUtil.m30334a(java.io.InputStream):byte[]");
    }

    /* renamed from: f */
    public static File m30283f(String str) {
        if (m30356E(str)) {
            return null;
        }
        return new File(str);
    }

    /* renamed from: g */
    public static boolean m30280g(String str) {
        return m30284f(m30283f(str));
    }

    /* renamed from: f */
    public static boolean m30284f(File file) {
        return file != null && file.exists();
    }

    /* renamed from: d */
    public static boolean m30289d(String str, String str2) {
        return m30291d(m30283f(str), str2);
    }

    /* renamed from: d */
    public static boolean m30291d(File file, String str) {
        if (file == null || !file.exists() || m30356E(str)) {
            return false;
        }
        if (str.equals(file.getName())) {
            return true;
        }
        File file2 = new File(file.getParent() + File.separator + str);
        return !file2.exists() && file.renameTo(file2);
    }

    /* renamed from: h */
    public static boolean m30277h(String str) {
        return m30281g(m30283f(str));
    }

    /* renamed from: g */
    public static boolean m30281g(File file) {
        return file != null && file.exists() && file.isDirectory();
    }

    /* renamed from: i */
    public static boolean m30274i(String str) {
        return m30278h(m30283f(str));
    }

    /* renamed from: h */
    public static boolean m30278h(File file) {
        return file != null && file.exists() && file.isFile();
    }

    /* renamed from: j */
    public static boolean m30272j(String str) {
        return m30275i(m30283f(str));
    }

    /* renamed from: i */
    public static boolean m30275i(File file) {
        return file != null && (!file.exists() ? file.mkdirs() : file.isDirectory());
    }

    /* renamed from: k */
    public static boolean m30270k(String str) {
        return m30273j(m30283f(str));
    }

    /* renamed from: j */
    public static boolean m30273j(File file) {
        if (file == null) {
            return false;
        }
        if (file.exists()) {
            return file.isFile();
        }
        if (!m30275i(file.getParentFile())) {
            return false;
        }
        try {
            return file.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: l */
    public static boolean m30268l(String str) {
        return m30271k(m30283f(str));
    }

    /* renamed from: k */
    public static boolean m30271k(File file) {
        if (file == null) {
            return false;
        }
        if ((file.exists() && !file.delete()) || !m30275i(file.getParentFile())) {
            return false;
        }
        try {
            return file.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: e */
    public static boolean m30285e(String str, String str2) {
        return m30349a(m30283f(str), m30283f(str2));
    }

    /* renamed from: a */
    public static boolean m30325a(String str, String str2, AbstractC1240a aVar) {
        return m30348a(m30283f(str), m30283f(str2), aVar);
    }

    /* renamed from: a */
    public static boolean m30349a(File file, File file2) {
        return m30346a(file, file2, false);
    }

    /* renamed from: a */
    public static boolean m30348a(File file, File file2, AbstractC1240a aVar) {
        return m30347a(file, file2, aVar, false);
    }

    /* renamed from: f */
    public static boolean m30282f(String str, String str2) {
        return m30317b(m30283f(str), m30283f(str2));
    }

    /* renamed from: b */
    public static boolean m30306b(String str, String str2, AbstractC1240a aVar) {
        return m30316b(m30283f(str), m30283f(str2), aVar);
    }

    /* renamed from: b */
    public static boolean m30317b(File file, File file2) {
        return m30314b(file, file2, false);
    }

    /* renamed from: b */
    public static boolean m30316b(File file, File file2, AbstractC1240a aVar) {
        return m30315b(file, file2, aVar, false);
    }

    /* renamed from: g */
    public static boolean m30279g(String str, String str2) {
        return m30302c(m30283f(str), m30283f(str2));
    }

    /* renamed from: c */
    public static boolean m30296c(String str, String str2, AbstractC1240a aVar) {
        return m30301c(m30283f(str), m30283f(str2), aVar);
    }

    /* renamed from: c */
    public static boolean m30302c(File file, File file2) {
        return m30346a(file, file2, true);
    }

    /* renamed from: c */
    public static boolean m30301c(File file, File file2, AbstractC1240a aVar) {
        return m30347a(file, file2, aVar, true);
    }

    /* renamed from: h */
    public static boolean m30276h(String str, String str2) {
        return m30293d(m30283f(str), m30283f(str2));
    }

    /* renamed from: d */
    public static boolean m30288d(String str, String str2, AbstractC1240a aVar) {
        return m30292d(m30283f(str), m30283f(str2), aVar);
    }

    /* renamed from: d */
    public static boolean m30293d(File file, File file2) {
        return m30314b(file, file2, true);
    }

    /* renamed from: d */
    public static boolean m30292d(File file, File file2, AbstractC1240a aVar) {
        return m30315b(file, file2, aVar, true);
    }

    /* renamed from: a */
    private static boolean m30346a(File file, File file2, boolean z) {
        return m30347a(file, file2, new AbstractC1240a() { // from class: cc.shinichi.library.b.a.c.a.1
            @Override // cc.shinichi.library.p072b.p073a.p076c.FileUtil.AbstractC1240a
            /* renamed from: a */
            public boolean mo30239a() {
                return true;
            }
        }, z);
    }

    /* renamed from: a */
    private static boolean m30347a(File file, File file2, AbstractC1240a aVar, boolean z) {
        File[] listFiles;
        if (file == null || file2 == null) {
            return false;
        }
        String str = file2.getPath() + File.separator;
        if (!(!str.contains(file.getPath() + File.separator) && file.exists() && file.isDirectory())) {
            return false;
        }
        if (file2.exists()) {
            if (!(aVar == null || aVar.mo30239a())) {
                return true;
            }
            if (!m30265n(file2)) {
                return false;
            }
        }
        if (!m30275i(file2)) {
            return false;
        }
        for (File file3 : file.listFiles()) {
            File file4 = new File(str + file3.getName());
            if (file3.isFile()) {
                if (!m30315b(file3, file4, aVar, z)) {
                    return false;
                }
            } else if (file3.isDirectory() && !m30347a(file3, file4, aVar, z)) {
                return false;
            }
        }
        return !z || m30269l(file);
    }

    /* renamed from: b */
    private static boolean m30314b(File file, File file2, boolean z) {
        return m30315b(file, file2, new AbstractC1240a() { // from class: cc.shinichi.library.b.a.c.a.2
            @Override // cc.shinichi.library.p072b.p073a.p076c.FileUtil.AbstractC1240a
            /* renamed from: a */
            public boolean mo30239a() {
                return true;
            }
        }, z);
    }

    /* renamed from: b */
    private static boolean m30315b(File file, File file2, AbstractC1240a aVar, boolean z) {
        if (file == null || file2 == null || file.equals(file2) || !file.exists() || !file.isFile()) {
            return false;
        }
        if (file2.exists()) {
            if (aVar != null && !aVar.mo30239a()) {
                return true;
            }
            if (!file2.delete()) {
                return false;
            }
        }
        if (!m30275i(file2.getParentFile())) {
            return false;
        }
        try {
            if (!m30342a(file2, (InputStream) new FileInputStream(file), false)) {
                return false;
            }
            if (z) {
                if (!m30267m(file)) {
                    return false;
                }
            }
            return true;
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: m */
    public static boolean m30266m(String str) {
        return m30269l(m30283f(str));
    }

    /* renamed from: l */
    public static boolean m30269l(File file) {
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
                } else if (file2.isDirectory() && !m30269l(file2)) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    /* renamed from: n */
    public static boolean m30264n(String str) {
        return m30267m(m30283f(str));
    }

    /* renamed from: m */
    public static boolean m30267m(File file) {
        return file != null && (!file.exists() || (file.isFile() && file.delete()));
    }

    /* renamed from: o */
    public static boolean m30262o(String str) {
        return m30265n(m30283f(str));
    }

    /* renamed from: n */
    public static boolean m30265n(File file) {
        return m30345a(file, new FileFilter() { // from class: cc.shinichi.library.b.a.c.a.3
            @Override // java.io.FileFilter
            public boolean accept(File file2) {
                return true;
            }
        });
    }

    /* renamed from: p */
    public static boolean m30260p(String str) {
        return m30263o(m30283f(str));
    }

    /* renamed from: o */
    public static boolean m30263o(File file) {
        return m30345a(file, new FileFilter() { // from class: cc.shinichi.library.b.a.c.a.4
            @Override // java.io.FileFilter
            public boolean accept(File file2) {
                return file2.isFile();
            }
        });
    }

    /* renamed from: a */
    public static boolean m30330a(String str, FileFilter fileFilter) {
        return m30345a(m30283f(str), fileFilter);
    }

    /* renamed from: a */
    public static boolean m30345a(File file, FileFilter fileFilter) {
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
                    } else if (file2.isDirectory() && !m30269l(file2)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /* renamed from: q */
    public static List<File> m30258q(String str) {
        return m30323a(str, false);
    }

    /* renamed from: p */
    public static List<File> m30261p(File file) {
        return m30338a(file, false);
    }

    /* renamed from: a */
    public static List<File> m30323a(String str, boolean z) {
        return m30338a(m30283f(str), z);
    }

    /* renamed from: a */
    public static List<File> m30338a(File file, boolean z) {
        return m30344a(file, new FileFilter() { // from class: cc.shinichi.library.b.a.c.a.5
            @Override // java.io.FileFilter
            public boolean accept(File file2) {
                return true;
            }
        }, z);
    }

    /* renamed from: b */
    public static List<File> m30308b(String str, FileFilter fileFilter) {
        return m30344a(m30283f(str), fileFilter, false);
    }

    /* renamed from: b */
    public static List<File> m30313b(File file, FileFilter fileFilter) {
        return m30344a(file, fileFilter, false);
    }

    /* renamed from: a */
    public static List<File> m30329a(String str, FileFilter fileFilter, boolean z) {
        return m30344a(m30283f(str), fileFilter, z);
    }

    /* renamed from: a */
    public static List<File> m30344a(File file, FileFilter fileFilter, boolean z) {
        if (!m30281g(file)) {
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
                    arrayList.addAll(m30344a(file2, fileFilter, true));
                }
            }
        }
        return arrayList;
    }

    /* renamed from: r */
    public static long m30256r(String str) {
        return m30259q(m30283f(str));
    }

    /* renamed from: q */
    public static long m30259q(File file) {
        if (file == null) {
            return -1L;
        }
        return file.lastModified();
    }

    /* renamed from: s */
    public static String m30254s(String str) {
        return m30257r(m30283f(str));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x004e A[RETURN] */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m30257r(java.io.File r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: cc.shinichi.library.p072b.p073a.p076c.FileUtil.m30257r(java.io.File):java.lang.String");
    }

    /* renamed from: t */
    public static int m30252t(String str) {
        return m30255s(m30283f(str));
    }

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0033: MOVE  (r0 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r6 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:17:0x0032 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0053 -> B:49:0x0068). Please submit an issue!!! */
    /* renamed from: s */
    public static int m30255s(File file) {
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
                            if (!f8608b.endsWith("\n")) {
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

    /* renamed from: u */
    public static String m30250u(String str) {
        return m30253t(m30283f(str));
    }

    /* renamed from: t */
    public static String m30253t(File file) {
        long v = m30249v(file);
        return v == -1 ? "" : m30354a(v);
    }

    /* renamed from: v */
    public static String m30248v(String str) {
        long x = m30244x(str);
        return x == -1 ? "" : m30354a(x);
    }

    /* renamed from: u */
    public static String m30251u(File file) {
        long w = m30247w(file);
        return w == -1 ? "" : m30354a(w);
    }

    /* renamed from: w */
    public static long m30246w(String str) {
        return m30249v(m30283f(str));
    }

    /* renamed from: v */
    public static long m30249v(File file) {
        long j;
        if (!m30281g(file)) {
            return -1L;
        }
        long j2 = 0;
        File[] listFiles = file.listFiles();
        if (!(listFiles == null || listFiles.length == 0)) {
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    j = m30249v(file2);
                } else {
                    j = file2.length();
                }
                j2 += j;
            }
        }
        return j2;
    }

    /* renamed from: x */
    public static long m30244x(String str) {
        if (str.matches(RegexConstants.f10742g)) {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                httpURLConnection.setRequestProperty(HttpHeaders.HEAD_KEY_ACCEPT_ENCODING, "identity");
                httpURLConnection.connect();
                if (httpURLConnection.getResponseCode() == 200) {
                    return httpURLConnection.getContentLength();
                }
                return -1L;
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return m30247w(m30283f(str));
    }

    /* renamed from: w */
    public static long m30247w(File file) {
        if (!m30278h(file)) {
            return -1L;
        }
        return file.length();
    }

    /* renamed from: y */
    public static String m30242y(String str) {
        return m30245x(m30356E(str) ? null : new File(str));
    }

    /* renamed from: x */
    public static String m30245x(File file) {
        return m30319a(m30243y(file));
    }

    /* renamed from: z */
    public static byte[] m30240z(String str) {
        return m30243y(m30283f(str));
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0048: MOVE  (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:28:0x0048 */
    /* JADX WARN: Removed duplicated region for block: B:37:0x003e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] m30243y(java.io.File r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: cc.shinichi.library.p072b.p073a.p076c.FileUtil.m30243y(java.io.File):byte[]");
    }

    /* renamed from: z */
    public static String m30241z(File file) {
        return file == null ? "" : m30363A(file.getAbsolutePath());
    }

    /* renamed from: A */
    public static String m30363A(String str) {
        int lastIndexOf;
        return (!m30356E(str) && (lastIndexOf = str.lastIndexOf(File.separator)) != -1) ? str.substring(0, lastIndexOf + 1) : "";
    }

    /* renamed from: A */
    public static String m30364A(File file) {
        return file == null ? "" : m30361B(file.getAbsolutePath());
    }

    /* renamed from: B */
    public static String m30361B(String str) {
        if (m30356E(str)) {
            return "";
        }
        int lastIndexOf = str.lastIndexOf(File.separator);
        return lastIndexOf == -1 ? str : str.substring(lastIndexOf + 1);
    }

    /* renamed from: B */
    public static String m30362B(File file) {
        return file == null ? "" : m30359C(file.getPath());
    }

    /* renamed from: C */
    public static String m30359C(String str) {
        if (m30356E(str)) {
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

    /* renamed from: C */
    public static String m30360C(File file) {
        return file == null ? "" : m30357D(file.getPath());
    }

    /* renamed from: D */
    public static String m30357D(String str) {
        if (m30356E(str)) {
            return "";
        }
        int lastIndexOf = str.lastIndexOf(46);
        return (lastIndexOf == -1 || str.lastIndexOf(File.separator) >= lastIndexOf) ? "" : str.substring(lastIndexOf + 1);
    }

    /* renamed from: a */
    private static String m30319a(byte[] bArr) {
        int length;
        if (bArr == null || (length = bArr.length) <= 0) {
            return "";
        }
        char[] cArr = new char[length << 1];
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i + 1;
            char[] cArr2 = f8609c;
            cArr[i] = cArr2[(bArr[i2] >> 4) & 15];
            i = i3 + 1;
            cArr[i3] = cArr2[bArr[i2] & 15];
        }
        return new String(cArr);
    }

    @SuppressLint({"DefaultLocale"})
    /* renamed from: a */
    private static String m30354a(long j) {
        return j < 0 ? "shouldn't be less than zero!" : j < 1024 ? String.format("%.3fB", Double.valueOf(j)) : j < 1048576 ? String.format("%.3fKB", Double.valueOf(j / 1024.0d)) : j < IjkMediaMeta.f34419X ? String.format("%.3fMB", Double.valueOf(j / 1048576.0d)) : String.format("%.3fGB", Double.valueOf(j / 1.073741824E9d));
    }

    /* renamed from: E */
    private static boolean m30356E(String str) {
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
    public static void m30353a(Context context, File file) {
        Intent intent = new Intent();
        intent.addFlags(268435456);
        intent.setAction("android.intent.action.VIEW");
        intent.setDataAndType(Uri.fromFile(file), m30358D(file));
        context.startActivity(intent);
    }

    /* renamed from: D */
    public static String m30358D(File file) {
        String lowerCase;
        String name = file.getName();
        int lastIndexOf = name.lastIndexOf(".");
        if (lastIndexOf < 0 || (lowerCase = name.substring(lastIndexOf, name.length()).toLowerCase()) == "") {
            return "*/*";
        }
        String str = "*/*";
        int i = 0;
        while (true) {
            String[][] strArr = f8607a;
            if (i >= strArr.length) {
                return str;
            }
            if (lowerCase.equals(strArr[i][0])) {
                str = f8607a[i][1];
            }
            i++;
        }
    }

    /* renamed from: a */
    public static boolean m30340a(File file, String str, String str2) {
        if (file == null || TextUtils.isEmpty(str)) {
            return false;
        }
        File file2 = new File(str);
        if (file2.exists()) {
            file2.delete();
        } else {
            try {
                file2.mkdirs();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        File file3 = new File(str.concat(str2));
        if (file3.exists()) {
            file3.delete();
        } else {
            try {
                file3.createNewFile();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        }
        try {
            FileChannel channel = new FileInputStream(file).getChannel();
            FileChannel channel2 = new FileOutputStream(file3).getChannel();
            channel.transferTo(0L, channel.size(), channel2);
            try {
                channel.close();
                channel2.close();
            } catch (IOException e3) {
                e3.printStackTrace();
            }
            return true;
        } catch (FileNotFoundException e4) {
            e4.printStackTrace();
            return false;
        } catch (IOException e5) {
            e5.printStackTrace();
            return false;
        }
    }
}
