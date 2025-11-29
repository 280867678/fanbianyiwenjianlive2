package cc.shinichi.library.p074b.p075a.p078c;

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

/* compiled from: FileUtil.java */
/* renamed from: cc.shinichi.library.b.a.c.a */
/* loaded from: classes.dex */
public final class C1440a {

    /* renamed from: a */
    public static final String[][] f10131a = {new String[]{".3gp", MimeTypes.f20459g}, new String[]{".apk", "application/vnd.android.package-archive"}, new String[]{".asf", "video/x-ms-asf"}, new String[]{".avi", "video/x-msvideo"}, new String[]{".bin", "application/octet-stream"}, new String[]{".bmp", "image/bmp"}, new String[]{".c", "text/plain"}, new String[]{".class", "application/octet-stream"}, new String[]{".conf", "text/plain"}, new String[]{".cpp", "text/plain"}, new String[]{".doc", "application/msword"}, new String[]{".docx", "application/vnd.openxmlformats-officedocument.wordprocessingml.document"}, new String[]{".xls", "application/vnd.ms-excel"}, new String[]{".xlsx", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"}, new String[]{".exe", "application/octet-stream"}, new String[]{".gif", "image/gif"}, new String[]{".gtar", "application/x-gtar"}, new String[]{".gz", "application/x-gzip"}, new String[]{".h", "text/plain"}, new String[]{".htm", "text/html"}, new String[]{".html", "text/html"}, new String[]{".jar", "application/java-archive"}, new String[]{".java", "text/plain"}, new String[]{".jpeg", "image/jpeg"}, new String[]{".jpg", "image/jpeg"}, new String[]{".js", "application/x-javascript"}, new String[]{".log", "text/plain"}, new String[]{".m3u", "audio/x-mpegurl"}, new String[]{".m4a", MimeTypes.f20470r}, new String[]{".m4b", MimeTypes.f20470r}, new String[]{".m4p", MimeTypes.f20470r}, new String[]{".m4u", "video/vnd.mpegurl"}, new String[]{".m4v", "video/x-m4v"}, new String[]{".mov", "video/quicktime"}, new String[]{".mp2", "audio/x-mpeg"}, new String[]{DefaultHlsExtractorFactory.f18307d, "audio/x-mpeg"}, new String[]{".mp4", MimeTypes.f20457e}, new String[]{".mpc", "application/vnd.mpohun.certificate"}, new String[]{".mpe", MimeTypes.f20465m}, new String[]{".mpeg", MimeTypes.f20465m}, new String[]{".mpg", MimeTypes.f20465m}, new String[]{".mpg4", MimeTypes.f20457e}, new String[]{".mpga", MimeTypes.f20472t}, new String[]{".msg", "application/vnd.ms-outlook"}, new String[]{".ogg", "audio/ogg"}, new String[]{".pdf", "application/pdf"}, new String[]{".png", "image/png"}, new String[]{".pps", "application/vnd.ms-powerpoint"}, new String[]{".ppt", "application/vnd.ms-powerpoint"}, new String[]{".pptx", "application/vnd.openxmlformats-officedocument.presentationml.presentation"}, new String[]{".prop", "text/plain"}, new String[]{".rc", "text/plain"}, new String[]{".rmvb", "audio/x-pn-realaudio"}, new String[]{".rtf", "application/rtf"}, new String[]{".sh", "text/plain"}, new String[]{".tar", "application/x-tar"}, new String[]{".tgz", "application/x-compressed"}, new String[]{".txt", "text/plain"}, new String[]{".wav", "audio/x-wav"}, new String[]{".wma", "audio/x-ms-wma"}, new String[]{".wmv", "audio/x-ms-wmv"}, new String[]{".wps", "application/vnd.ms-works"}, new String[]{".xml", "text/plain"}, new String[]{".z", "application/x-compress"}, new String[]{".zip", "application/x-zip-compressed"}, new String[]{"", "*/*"}};

    /* renamed from: b */
    private static final String f10132b = System.getProperty("line.separator");

    /* renamed from: c */
    private static final char[] f10133c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: d */
    private static int f10134d = 8192;

    /* compiled from: FileUtil.java */
    /* renamed from: cc.shinichi.library.b.a.c.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC1446a {
        /* renamed from: a */
        boolean mo34096a();
    }

    public C1440a() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static boolean m34185a(String str, InputStream inputStream) {
        return m34199a(m34140f(str), inputStream, false);
    }

    /* renamed from: a */
    public static boolean m34184a(String str, InputStream inputStream, boolean z) {
        return m34199a(m34140f(str), inputStream, z);
    }

    /* renamed from: a */
    public static boolean m34200a(File file, InputStream inputStream) {
        return m34199a(file, inputStream, false);
    }

    /* renamed from: a */
    public static boolean m34199a(File file, InputStream inputStream, boolean z) {
        Throwable th;
        IOException e;
        BufferedOutputStream bufferedOutputStream;
        if (!m34130j(file) || inputStream == null) {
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
            byte[] bArr = new byte[f10134d];
            while (true) {
                int read = inputStream.read(bArr, 0, f10134d);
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
    public static boolean m34179a(String str, byte[] bArr) {
        return m34193a(m34140f(str), bArr, false);
    }

    /* renamed from: a */
    public static boolean m34178a(String str, byte[] bArr, boolean z) {
        return m34193a(m34140f(str), bArr, z);
    }

    /* renamed from: a */
    public static boolean m34194a(File file, byte[] bArr) {
        return m34193a(file, bArr, false);
    }

    /* renamed from: a */
    public static boolean m34193a(File file, byte[] bArr, boolean z) {
        Throwable th;
        IOException e;
        BufferedOutputStream bufferedOutputStream;
        if (bArr == null || !m34130j(file)) {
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
    public static boolean m34162b(String str, byte[] bArr, boolean z) {
        return m34192a(m34140f(str), bArr, false, z);
    }

    /* renamed from: a */
    public static boolean m34177a(String str, byte[] bArr, boolean z, boolean z2) {
        return m34192a(m34140f(str), bArr, z, z2);
    }

    /* renamed from: b */
    public static boolean m34168b(File file, byte[] bArr, boolean z) {
        return m34192a(file, bArr, false, z);
    }

    /* renamed from: a */
    public static boolean m34192a(File file, byte[] bArr, boolean z, boolean z2) {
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
    public static boolean m34152c(String str, byte[] bArr, boolean z) {
        return m34161b(str, bArr, false, z);
    }

    /* renamed from: b */
    public static boolean m34161b(String str, byte[] bArr, boolean z, boolean z2) {
        return m34167b(m34140f(str), bArr, z, z2);
    }

    /* renamed from: c */
    public static boolean m34156c(File file, byte[] bArr, boolean z) {
        return m34167b(file, bArr, false, z);
    }

    /* renamed from: b */
    public static boolean m34167b(File file, byte[] bArr, boolean z, boolean z2) {
        Throwable th;
        FileChannel fileChannel;
        IOException e;
        if (bArr == null || !m34130j(file)) {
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
    public static boolean m34183a(String str, String str2) {
        return m34196a(m34140f(str), str2, false);
    }

    /* renamed from: a */
    public static boolean m34181a(String str, String str2, boolean z) {
        return m34196a(m34140f(str), str2, z);
    }

    /* renamed from: a */
    public static boolean m34198a(File file, String str) {
        return m34196a(file, str, false);
    }

    /* renamed from: a */
    public static boolean m34196a(File file, String str, boolean z) {
        Throwable th;
        IOException e;
        BufferedWriter bufferedWriter;
        if (file == null || str == null || !m34130j(file)) {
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
    public static List<String> m34190a(String str) {
        return m34169b(m34140f(str), (String) null);
    }

    /* renamed from: b */
    public static List<String> m34164b(String str, String str2) {
        return m34169b(m34140f(str), str2);
    }

    /* renamed from: a */
    public static List<String> m34209a(File file) {
        return m34207a(file, 0, Integer.MAX_VALUE, (String) null);
    }

    /* renamed from: b */
    public static List<String> m34169b(File file, String str) {
        return m34207a(file, 0, Integer.MAX_VALUE, str);
    }

    /* renamed from: a */
    public static List<String> m34189a(String str, int i, int i2) {
        return m34207a(m34140f(str), i, i2, (String) null);
    }

    /* renamed from: a */
    public static List<String> m34188a(String str, int i, int i2, String str2) {
        return m34207a(m34140f(str), i, i2, str2);
    }

    /* renamed from: a */
    public static List<String> m34208a(File file, int i, int i2) {
        return m34207a(file, i, i2, (String) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x006d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List<java.lang.String> m34207a(java.io.File r6, int r7, int r8, java.lang.String r9) {
        /*
            boolean r0 = m34141f(r6)
            r1 = 0
            if (r0 != 0) goto L_0x0008
            return r1
        L_0x0008:
            if (r7 <= r8) goto L_0x000b
            return r1
        L_0x000b:
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: all -> 0x0057, IOException -> 0x0059
            r0.<init>()     // Catch: all -> 0x0057, IOException -> 0x0059
            boolean r2 = m34213E(r9)     // Catch: all -> 0x0057, IOException -> 0x0059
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
        throw new UnsupportedOperationException("Method not decompiled: cc.shinichi.library.p074b.p075a.p078c.C1440a.m34207a(java.io.File, int, int, java.lang.String):java.util.List");
    }

    /* renamed from: b */
    public static String m34166b(String str) {
        return m34157c(m34140f(str), (String) null);
    }

    /* renamed from: c */
    public static String m34154c(String str, String str2) {
        return m34157c(m34140f(str), str2);
    }

    /* renamed from: b */
    public static String m34175b(File file) {
        return m34157c(file, (String) null);
    }

    /* renamed from: c */
    public static String m34157c(File file, String str) {
        byte[] c = m34160c(file);
        if (c == null) {
            return null;
        }
        if (m34213E(str)) {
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
    public static byte[] m34155c(String str) {
        return m34160c(m34140f(str));
    }

    /* renamed from: c */
    public static byte[] m34160c(File file) {
        if (!m34141f(file)) {
            return null;
        }
        try {
            return m34191a(new FileInputStream(file));
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: d */
    public static byte[] m34147d(String str) {
        return m34151d(m34140f(str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* renamed from: d */
    public static byte[] m34151d(File file) {
        Throwable th;
        FileChannel fileChannel;
        IOException e;
        try {
            if (!m34141f(file)) {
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
    public static byte[] m34143e(String str) {
        return m34144e(m34140f(str));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x004f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] m34144e(java.io.File r9) {
        /*
            boolean r0 = m34141f(r9)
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
        throw new UnsupportedOperationException("Method not decompiled: cc.shinichi.library.p074b.p075a.p078c.C1440a.m34144e(java.io.File):byte[]");
    }

    /* renamed from: a */
    public static void m34212a(int i) {
        f10134d = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x005a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static byte[] m34191a(java.io.InputStream r7) {
        /*
            r0 = 0
            if (r7 != 0) goto L_0x0004
            return r0
        L_0x0004:
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch: all -> 0x0032, IOException -> 0x0037
            r1.<init>()     // Catch: all -> 0x0032, IOException -> 0x0037
            int r2 = cc.shinichi.library.p074b.p075a.p078c.C1440a.f10134d     // Catch: IOException -> 0x0030, all -> 0x004f
            byte[] r2 = new byte[r2]     // Catch: IOException -> 0x0030, all -> 0x004f
        L_0x000d:
            int r3 = cc.shinichi.library.p074b.p075a.p078c.C1440a.f10134d     // Catch: IOException -> 0x0030, all -> 0x004f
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
        throw new UnsupportedOperationException("Method not decompiled: cc.shinichi.library.p074b.p075a.p078c.C1440a.m34191a(java.io.InputStream):byte[]");
    }

    /* renamed from: f */
    public static File m34140f(String str) {
        if (m34213E(str)) {
            return null;
        }
        return new File(str);
    }

    /* renamed from: g */
    public static boolean m34137g(String str) {
        return m34141f(m34140f(str));
    }

    /* renamed from: f */
    public static boolean m34141f(File file) {
        return file != null && file.exists();
    }

    /* renamed from: d */
    public static boolean m34146d(String str, String str2) {
        return m34148d(m34140f(str), str2);
    }

    /* renamed from: d */
    public static boolean m34148d(File file, String str) {
        if (file == null || !file.exists() || m34213E(str)) {
            return false;
        }
        if (str.equals(file.getName())) {
            return true;
        }
        File file2 = new File(file.getParent() + File.separator + str);
        return !file2.exists() && file.renameTo(file2);
    }

    /* renamed from: h */
    public static boolean m34134h(String str) {
        return m34138g(m34140f(str));
    }

    /* renamed from: g */
    public static boolean m34138g(File file) {
        return file != null && file.exists() && file.isDirectory();
    }

    /* renamed from: i */
    public static boolean m34131i(String str) {
        return m34135h(m34140f(str));
    }

    /* renamed from: h */
    public static boolean m34135h(File file) {
        return file != null && file.exists() && file.isFile();
    }

    /* renamed from: j */
    public static boolean m34129j(String str) {
        return m34132i(m34140f(str));
    }

    /* renamed from: i */
    public static boolean m34132i(File file) {
        return file != null && (!file.exists() ? file.mkdirs() : file.isDirectory());
    }

    /* renamed from: k */
    public static boolean m34127k(String str) {
        return m34130j(m34140f(str));
    }

    /* renamed from: j */
    public static boolean m34130j(File file) {
        if (file == null) {
            return false;
        }
        if (file.exists()) {
            return file.isFile();
        }
        if (!m34132i(file.getParentFile())) {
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
    public static boolean m34125l(String str) {
        return m34128k(m34140f(str));
    }

    /* renamed from: k */
    public static boolean m34128k(File file) {
        if (file == null) {
            return false;
        }
        if ((file.exists() && !file.delete()) || !m34132i(file.getParentFile())) {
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
    public static boolean m34142e(String str, String str2) {
        return m34206a(m34140f(str), m34140f(str2));
    }

    /* renamed from: a */
    public static boolean m34182a(String str, String str2, AbstractC1446a aVar) {
        return m34205a(m34140f(str), m34140f(str2), aVar);
    }

    /* renamed from: a */
    public static boolean m34206a(File file, File file2) {
        return m34203a(file, file2, false);
    }

    /* renamed from: a */
    public static boolean m34205a(File file, File file2, AbstractC1446a aVar) {
        return m34204a(file, file2, aVar, false);
    }

    /* renamed from: f */
    public static boolean m34139f(String str, String str2) {
        return m34174b(m34140f(str), m34140f(str2));
    }

    /* renamed from: b */
    public static boolean m34163b(String str, String str2, AbstractC1446a aVar) {
        return m34173b(m34140f(str), m34140f(str2), aVar);
    }

    /* renamed from: b */
    public static boolean m34174b(File file, File file2) {
        return m34171b(file, file2, false);
    }

    /* renamed from: b */
    public static boolean m34173b(File file, File file2, AbstractC1446a aVar) {
        return m34172b(file, file2, aVar, false);
    }

    /* renamed from: g */
    public static boolean m34136g(String str, String str2) {
        return m34159c(m34140f(str), m34140f(str2));
    }

    /* renamed from: c */
    public static boolean m34153c(String str, String str2, AbstractC1446a aVar) {
        return m34158c(m34140f(str), m34140f(str2), aVar);
    }

    /* renamed from: c */
    public static boolean m34159c(File file, File file2) {
        return m34203a(file, file2, true);
    }

    /* renamed from: c */
    public static boolean m34158c(File file, File file2, AbstractC1446a aVar) {
        return m34204a(file, file2, aVar, true);
    }

    /* renamed from: h */
    public static boolean m34133h(String str, String str2) {
        return m34150d(m34140f(str), m34140f(str2));
    }

    /* renamed from: d */
    public static boolean m34145d(String str, String str2, AbstractC1446a aVar) {
        return m34149d(m34140f(str), m34140f(str2), aVar);
    }

    /* renamed from: d */
    public static boolean m34150d(File file, File file2) {
        return m34171b(file, file2, true);
    }

    /* renamed from: d */
    public static boolean m34149d(File file, File file2, AbstractC1446a aVar) {
        return m34172b(file, file2, aVar, true);
    }

    /* renamed from: a */
    private static boolean m34203a(File file, File file2, boolean z) {
        return m34204a(file, file2, new AbstractC1446a() { // from class: cc.shinichi.library.b.a.c.a.1
            @Override // cc.shinichi.library.p074b.p075a.p078c.C1440a.AbstractC1446a
            /* renamed from: a */
            public boolean mo34096a() {
                return true;
            }
        }, z);
    }

    /* renamed from: a */
    private static boolean m34204a(File file, File file2, AbstractC1446a aVar, boolean z) {
        File[] listFiles;
        if (file == null || file2 == null) {
            return false;
        }
        String str = file2.getPath() + File.separator;
        if (!(!str.contains(file.getPath() + File.separator) && file.exists() && file.isDirectory())) {
            return false;
        }
        if (file2.exists()) {
            if (!(aVar == null || aVar.mo34096a())) {
                return true;
            }
            if (!m34122n(file2)) {
                return false;
            }
        }
        if (!m34132i(file2)) {
            return false;
        }
        for (File file3 : file.listFiles()) {
            File file4 = new File(str + file3.getName());
            if (file3.isFile()) {
                if (!m34172b(file3, file4, aVar, z)) {
                    return false;
                }
            } else if (file3.isDirectory() && !m34204a(file3, file4, aVar, z)) {
                return false;
            }
        }
        return !z || m34126l(file);
    }

    /* renamed from: b */
    private static boolean m34171b(File file, File file2, boolean z) {
        return m34172b(file, file2, new AbstractC1446a() { // from class: cc.shinichi.library.b.a.c.a.2
            @Override // cc.shinichi.library.p074b.p075a.p078c.C1440a.AbstractC1446a
            /* renamed from: a */
            public boolean mo34096a() {
                return true;
            }
        }, z);
    }

    /* renamed from: b */
    private static boolean m34172b(File file, File file2, AbstractC1446a aVar, boolean z) {
        if (file == null || file2 == null || file.equals(file2) || !file.exists() || !file.isFile()) {
            return false;
        }
        if (file2.exists()) {
            if (aVar != null && !aVar.mo34096a()) {
                return true;
            }
            if (!file2.delete()) {
                return false;
            }
        }
        if (!m34132i(file2.getParentFile())) {
            return false;
        }
        try {
            if (!m34199a(file2, (InputStream) new FileInputStream(file), false)) {
                return false;
            }
            if (z) {
                if (!m34124m(file)) {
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
    public static boolean m34123m(String str) {
        return m34126l(m34140f(str));
    }

    /* renamed from: l */
    public static boolean m34126l(File file) {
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
                } else if (file2.isDirectory() && !m34126l(file2)) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    /* renamed from: n */
    public static boolean m34121n(String str) {
        return m34124m(m34140f(str));
    }

    /* renamed from: m */
    public static boolean m34124m(File file) {
        return file != null && (!file.exists() || (file.isFile() && file.delete()));
    }

    /* renamed from: o */
    public static boolean m34119o(String str) {
        return m34122n(m34140f(str));
    }

    /* renamed from: n */
    public static boolean m34122n(File file) {
        return m34202a(file, new FileFilter() { // from class: cc.shinichi.library.b.a.c.a.3
            @Override // java.io.FileFilter
            public boolean accept(File file2) {
                return true;
            }
        });
    }

    /* renamed from: p */
    public static boolean m34117p(String str) {
        return m34120o(m34140f(str));
    }

    /* renamed from: o */
    public static boolean m34120o(File file) {
        return m34202a(file, new FileFilter() { // from class: cc.shinichi.library.b.a.c.a.4
            @Override // java.io.FileFilter
            public boolean accept(File file2) {
                return file2.isFile();
            }
        });
    }

    /* renamed from: a */
    public static boolean m34187a(String str, FileFilter fileFilter) {
        return m34202a(m34140f(str), fileFilter);
    }

    /* renamed from: a */
    public static boolean m34202a(File file, FileFilter fileFilter) {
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
                    } else if (file2.isDirectory() && !m34126l(file2)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /* renamed from: q */
    public static List<File> m34115q(String str) {
        return m34180a(str, false);
    }

    /* renamed from: p */
    public static List<File> m34118p(File file) {
        return m34195a(file, false);
    }

    /* renamed from: a */
    public static List<File> m34180a(String str, boolean z) {
        return m34195a(m34140f(str), z);
    }

    /* renamed from: a */
    public static List<File> m34195a(File file, boolean z) {
        return m34201a(file, new FileFilter() { // from class: cc.shinichi.library.b.a.c.a.5
            @Override // java.io.FileFilter
            public boolean accept(File file2) {
                return true;
            }
        }, z);
    }

    /* renamed from: b */
    public static List<File> m34165b(String str, FileFilter fileFilter) {
        return m34201a(m34140f(str), fileFilter, false);
    }

    /* renamed from: b */
    public static List<File> m34170b(File file, FileFilter fileFilter) {
        return m34201a(file, fileFilter, false);
    }

    /* renamed from: a */
    public static List<File> m34186a(String str, FileFilter fileFilter, boolean z) {
        return m34201a(m34140f(str), fileFilter, z);
    }

    /* renamed from: a */
    public static List<File> m34201a(File file, FileFilter fileFilter, boolean z) {
        if (!m34138g(file)) {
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
                    arrayList.addAll(m34201a(file2, fileFilter, true));
                }
            }
        }
        return arrayList;
    }

    /* renamed from: r */
    public static long m34113r(String str) {
        return m34116q(m34140f(str));
    }

    /* renamed from: q */
    public static long m34116q(File file) {
        if (file == null) {
            return -1L;
        }
        return file.lastModified();
    }

    /* renamed from: s */
    public static String m34111s(String str) {
        return m34114r(m34140f(str));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x004e A[RETURN] */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m34114r(java.io.File r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: cc.shinichi.library.p074b.p075a.p078c.C1440a.m34114r(java.io.File):java.lang.String");
    }

    /* renamed from: t */
    public static int m34109t(String str) {
        return m34112s(m34140f(str));
    }

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0033: MOVE  (r0 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r6 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:17:0x0032 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0053 -> B:49:0x0068). Please submit an issue!!! */
    /* renamed from: s */
    public static int m34112s(File file) {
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
                            if (!f10132b.endsWith("\n")) {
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
    public static String m34107u(String str) {
        return m34110t(m34140f(str));
    }

    /* renamed from: t */
    public static String m34110t(File file) {
        long v = m34106v(file);
        return v == -1 ? "" : m34211a(v);
    }

    /* renamed from: v */
    public static String m34105v(String str) {
        long x = m34101x(str);
        return x == -1 ? "" : m34211a(x);
    }

    /* renamed from: u */
    public static String m34108u(File file) {
        long w = m34104w(file);
        return w == -1 ? "" : m34211a(w);
    }

    /* renamed from: w */
    public static long m34103w(String str) {
        return m34106v(m34140f(str));
    }

    /* renamed from: v */
    public static long m34106v(File file) {
        long j;
        if (!m34138g(file)) {
            return -1L;
        }
        long j2 = 0;
        File[] listFiles = file.listFiles();
        if (!(listFiles == null || listFiles.length == 0)) {
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    j = m34106v(file2);
                } else {
                    j = file2.length();
                }
                j2 += j;
            }
        }
        return j2;
    }

    /* renamed from: x */
    public static long m34101x(String str) {
        if (str.matches(RegexConstants.f12267g)) {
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
        return m34104w(m34140f(str));
    }

    /* renamed from: w */
    public static long m34104w(File file) {
        if (!m34135h(file)) {
            return -1L;
        }
        return file.length();
    }

    /* renamed from: y */
    public static String m34099y(String str) {
        return m34102x(m34213E(str) ? null : new File(str));
    }

    /* renamed from: x */
    public static String m34102x(File file) {
        return m34176a(m34100y(file));
    }

    /* renamed from: z */
    public static byte[] m34097z(String str) {
        return m34100y(m34140f(str));
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0048: MOVE  (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:28:0x0048 */
    /* JADX WARN: Removed duplicated region for block: B:37:0x003e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] m34100y(java.io.File r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: cc.shinichi.library.p074b.p075a.p078c.C1440a.m34100y(java.io.File):byte[]");
    }

    /* renamed from: z */
    public static String m34098z(File file) {
        return file == null ? "" : m34220A(file.getAbsolutePath());
    }

    /* renamed from: A */
    public static String m34220A(String str) {
        int lastIndexOf;
        return (!m34213E(str) && (lastIndexOf = str.lastIndexOf(File.separator)) != -1) ? str.substring(0, lastIndexOf + 1) : "";
    }

    /* renamed from: A */
    public static String m34221A(File file) {
        return file == null ? "" : m34218B(file.getAbsolutePath());
    }

    /* renamed from: B */
    public static String m34218B(String str) {
        if (m34213E(str)) {
            return "";
        }
        int lastIndexOf = str.lastIndexOf(File.separator);
        return lastIndexOf == -1 ? str : str.substring(lastIndexOf + 1);
    }

    /* renamed from: B */
    public static String m34219B(File file) {
        return file == null ? "" : m34216C(file.getPath());
    }

    /* renamed from: C */
    public static String m34216C(String str) {
        if (m34213E(str)) {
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
    public static String m34217C(File file) {
        return file == null ? "" : m34214D(file.getPath());
    }

    /* renamed from: D */
    public static String m34214D(String str) {
        if (m34213E(str)) {
            return "";
        }
        int lastIndexOf = str.lastIndexOf(46);
        return (lastIndexOf == -1 || str.lastIndexOf(File.separator) >= lastIndexOf) ? "" : str.substring(lastIndexOf + 1);
    }

    /* renamed from: a */
    private static String m34176a(byte[] bArr) {
        int length;
        if (bArr == null || (length = bArr.length) <= 0) {
            return "";
        }
        char[] cArr = new char[length << 1];
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i + 1;
            char[] cArr2 = f10133c;
            cArr[i] = cArr2[(bArr[i2] >> 4) & 15];
            i = i3 + 1;
            cArr[i3] = cArr2[bArr[i2] & 15];
        }
        return new String(cArr);
    }

    @SuppressLint({"DefaultLocale"})
    /* renamed from: a */
    private static String m34211a(long j) {
        return j < 0 ? "shouldn't be less than zero!" : j < 1024 ? String.format("%.3fB", Double.valueOf(j)) : j < 1048576 ? String.format("%.3fKB", Double.valueOf(j / 1024.0d)) : j < IjkMediaMeta.f37937X ? String.format("%.3fMB", Double.valueOf(j / 1048576.0d)) : String.format("%.3fGB", Double.valueOf(j / 1.073741824E9d));
    }

    /* renamed from: E */
    private static boolean m34213E(String str) {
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
    public static void m34210a(Context context, File file) {
        Intent intent = new Intent();
        intent.addFlags(268435456);
        intent.setAction("android.intent.action.VIEW");
        intent.setDataAndType(Uri.fromFile(file), m34215D(file));
        context.startActivity(intent);
    }

    /* renamed from: D */
    public static String m34215D(File file) {
        String lowerCase;
        String name = file.getName();
        int lastIndexOf = name.lastIndexOf(".");
        if (lastIndexOf < 0 || (lowerCase = name.substring(lastIndexOf, name.length()).toLowerCase()) == "") {
            return "*/*";
        }
        String str = "*/*";
        int i = 0;
        while (true) {
            String[][] strArr = f10131a;
            if (i >= strArr.length) {
                return str;
            }
            if (lowerCase.equals(strArr[i][0])) {
                str = f10131a[i][1];
            }
            i++;
        }
    }

    /* renamed from: a */
    public static boolean m34197a(File file, String str, String str2) {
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
