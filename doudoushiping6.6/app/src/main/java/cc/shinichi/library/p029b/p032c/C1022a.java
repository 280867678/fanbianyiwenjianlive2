package cc.shinichi.library.p029b.p032c;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import cd.AbstractC23039;
import com.amazonaws.services.p092s3.util.Mimetypes;
import com.blankj.utilcode.p116a.C3549d;
import com.google.android.exoplayer2.source.hls.C6482d;
import com.google.android.exoplayer2.util.C6828n;
import com.one.cucumber.utils.C10723w;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import com.umeng.commonsdk.proguard.C16075n;
import com.umeng.socialize.net.dplus.C16398a;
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
import org.fourthline.cling.support.model.dlna.DLNAProfiles;

/* renamed from: cc.shinichi.library.b.c.a */
/* loaded from: classes2.dex */
public final class C1022a {

    /* renamed from: a */
    public static final String[][] f3040a = {new String[]{".3gp", "video/3gpp"}, new String[]{".apk", "application/vnd.android.package-archive"}, new String[]{".asf", DLNAProfiles.DLNAMimeTypes.MIME_VIDEO_ASF}, new String[]{".avi", DLNAProfiles.DLNAMimeTypes.MIME_VIDEO_XMS_AVI}, new String[]{".bin", "application/octet-stream"}, new String[]{".bmp", "image/bmp"}, new String[]{".c", "text/plain"}, new String[]{".class", "application/octet-stream"}, new String[]{".conf", "text/plain"}, new String[]{".cpp", "text/plain"}, new String[]{".doc", "application/msword"}, new String[]{".docx", "application/vnd.openxmlformats-officedocument.wordprocessingml.document"}, new String[]{".xls", "application/vnd.ms-excel"}, new String[]{".xlsx", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"}, new String[]{".exe", "application/octet-stream"}, new String[]{".gif", "image/gif"}, new String[]{".gtar", "application/x-gtar"}, new String[]{".gz", Mimetypes.f9036d}, new String[]{".h", "text/plain"}, new String[]{".htm", "text/html"}, new String[]{".html", "text/html"}, new String[]{ShareConstants.JAR_SUFFIX, "application/java-archive"}, new String[]{".java", "text/plain"}, new String[]{".jpeg", DLNAProfiles.DLNAMimeTypes.MIME_IMAGE_JPEG}, new String[]{C10723w.f36402a, DLNAProfiles.DLNAMimeTypes.MIME_IMAGE_JPEG}, new String[]{".js", "application/x-javascript"}, new String[]{".log", "text/plain"}, new String[]{".m3u", "audio/x-mpegurl"}, new String[]{".m4a", C6828n.f22589r}, new String[]{".m4b", C6828n.f22589r}, new String[]{".m4p", C6828n.f22589r}, new String[]{".m4u", "video/vnd.mpegurl"}, new String[]{".m4v", "video/x-m4v"}, new String[]{".mov", "video/quicktime"}, new String[]{".mp2", "audio/x-mpeg"}, new String[]{C6482d.f20430d, "audio/x-mpeg"}, new String[]{".mp4", "video/mp4"}, new String[]{".mpc", "application/vnd.mpohun.certificate"}, new String[]{".mpe", "video/mpeg"}, new String[]{".mpeg", "video/mpeg"}, new String[]{".mpg", "video/mpeg"}, new String[]{".mpg4", "video/mp4"}, new String[]{".mpga", "audio/mpeg"}, new String[]{".msg", "application/vnd.ms-outlook"}, new String[]{".ogg", "audio/ogg"}, new String[]{".pdf", "application/pdf"}, new String[]{".png", DLNAProfiles.DLNAMimeTypes.MIME_IMAGE_PNG}, new String[]{".pps", "application/vnd.ms-powerpoint"}, new String[]{".ppt", "application/vnd.ms-powerpoint"}, new String[]{".pptx", "application/vnd.openxmlformats-officedocument.presentationml.presentation"}, new String[]{".prop", "text/plain"}, new String[]{".rc", "text/plain"}, new String[]{".rmvb", "audio/x-pn-realaudio"}, new String[]{".rtf", "application/rtf"}, new String[]{".sh", "text/plain"}, new String[]{".tar", "application/x-tar"}, new String[]{".tgz", "application/x-compressed"}, new String[]{".txt", "text/plain"}, new String[]{".wav", "audio/x-wav"}, new String[]{".wma", DLNAProfiles.DLNAMimeTypes.MIME_AUDIO_WMA}, new String[]{".wmv", "audio/x-ms-wmv"}, new String[]{".wps", "application/vnd.ms-works"}, new String[]{".xml", "text/plain"}, new String[]{".z", "application/x-compress"}, new String[]{".zip", "application/x-zip-compressed"}, new String[]{"", AbstractC23039.f69749}};

    /* renamed from: b */
    private static final String f3041b = System.getProperty("line.separator");

    /* renamed from: c */
    private static final char[] f3042c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: d */
    private static int f3043d = 8192;

    /* renamed from: cc.shinichi.library.b.c.a$a */
    /* loaded from: classes2.dex */
    public interface AbstractC1028a {
        /* renamed from: a */
        boolean mo70145a();
    }

    public C1022a() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static boolean m70234a(String str, InputStream inputStream) {
        return m70248a(m70189f(str), inputStream, false);
    }

    /* renamed from: a */
    public static boolean m70233a(String str, InputStream inputStream, boolean z) {
        return m70248a(m70189f(str), inputStream, z);
    }

    /* renamed from: a */
    public static boolean m70249a(File file, InputStream inputStream) {
        return m70248a(file, inputStream, false);
    }

    /* renamed from: a */
    public static boolean m70248a(File file, InputStream inputStream, boolean z) {
        Throwable th;
        IOException e;
        BufferedOutputStream bufferedOutputStream;
        if (!m70179j(file) || inputStream == null) {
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
            byte[] bArr = new byte[f3043d];
            while (true) {
                int read = inputStream.read(bArr, 0, f3043d);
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
    public static boolean m70228a(String str, byte[] bArr) {
        return m70242a(m70189f(str), bArr, false);
    }

    /* renamed from: a */
    public static boolean m70227a(String str, byte[] bArr, boolean z) {
        return m70242a(m70189f(str), bArr, z);
    }

    /* renamed from: a */
    public static boolean m70243a(File file, byte[] bArr) {
        return m70242a(file, bArr, false);
    }

    /* renamed from: a */
    public static boolean m70242a(File file, byte[] bArr, boolean z) {
        Throwable th;
        IOException e;
        BufferedOutputStream bufferedOutputStream;
        if (bArr == null || !m70179j(file)) {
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
    public static boolean m70211b(String str, byte[] bArr, boolean z) {
        return m70241a(m70189f(str), bArr, false, z);
    }

    /* renamed from: a */
    public static boolean m70226a(String str, byte[] bArr, boolean z, boolean z2) {
        return m70241a(m70189f(str), bArr, z, z2);
    }

    /* renamed from: b */
    public static boolean m70217b(File file, byte[] bArr, boolean z) {
        return m70241a(file, bArr, false, z);
    }

    /* renamed from: a */
    public static boolean m70241a(File file, byte[] bArr, boolean z, boolean z2) {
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
    public static boolean m70201c(String str, byte[] bArr, boolean z) {
        return m70210b(str, bArr, false, z);
    }

    /* renamed from: b */
    public static boolean m70210b(String str, byte[] bArr, boolean z, boolean z2) {
        return m70216b(m70189f(str), bArr, z, z2);
    }

    /* renamed from: c */
    public static boolean m70205c(File file, byte[] bArr, boolean z) {
        return m70216b(file, bArr, false, z);
    }

    /* renamed from: b */
    public static boolean m70216b(File file, byte[] bArr, boolean z, boolean z2) {
        Throwable th;
        FileChannel fileChannel;
        IOException e;
        if (bArr == null || !m70179j(file)) {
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
    public static boolean m70232a(String str, String str2) {
        return m70245a(m70189f(str), str2, false);
    }

    /* renamed from: a */
    public static boolean m70230a(String str, String str2, boolean z) {
        return m70245a(m70189f(str), str2, z);
    }

    /* renamed from: a */
    public static boolean m70247a(File file, String str) {
        return m70245a(file, str, false);
    }

    /* renamed from: a */
    public static boolean m70245a(File file, String str, boolean z) {
        Throwable th;
        IOException e;
        BufferedWriter bufferedWriter;
        if (file == null || str == null || !m70179j(file)) {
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
    public static List<String> m70239a(String str) {
        return m70218b(m70189f(str), (String) null);
    }

    /* renamed from: b */
    public static List<String> m70213b(String str, String str2) {
        return m70218b(m70189f(str), str2);
    }

    /* renamed from: a */
    public static List<String> m70258a(File file) {
        return m70256a(file, 0, Integer.MAX_VALUE, (String) null);
    }

    /* renamed from: b */
    public static List<String> m70218b(File file, String str) {
        return m70256a(file, 0, Integer.MAX_VALUE, str);
    }

    /* renamed from: a */
    public static List<String> m70238a(String str, int i, int i2) {
        return m70256a(m70189f(str), i, i2, (String) null);
    }

    /* renamed from: a */
    public static List<String> m70237a(String str, int i, int i2, String str2) {
        return m70256a(m70189f(str), i, i2, str2);
    }

    /* renamed from: a */
    public static List<String> m70257a(File file, int i, int i2) {
        return m70256a(file, i, i2, (String) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x006b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List<java.lang.String> m70256a(java.io.File r6, int r7, int r8, java.lang.String r9) {
        /*
            boolean r0 = m70190f(r6)
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            if (r7 <= r8) goto Lb
            return r1
        Lb:
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L57
            r0.<init>()     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L57
            boolean r2 = m70262E(r9)     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L57
            r3 = 1
            if (r2 == 0) goto L27
            java.io.BufferedReader r9 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L57
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L57
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L57
            r4.<init>(r6)     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L57
            r2.<init>(r4)     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L57
            r9.<init>(r2)     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L57
            goto L37
        L27:
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L57
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L57
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L57
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L57
            r4.<init>(r5, r9)     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L57
            r2.<init>(r4)     // Catch: java.lang.Throwable -> L55 java.io.IOException -> L57
            r9 = r2
        L37:
            java.lang.String r6 = r9.readLine()     // Catch: java.io.IOException -> L53 java.lang.Throwable -> L67
            if (r6 == 0) goto L4a
            if (r3 <= r8) goto L40
            goto L4a
        L40:
            if (r7 > r3) goto L47
            if (r3 > r8) goto L47
            r0.add(r6)     // Catch: java.io.IOException -> L53 java.lang.Throwable -> L67
        L47:
            int r3 = r3 + 1
            goto L37
        L4a:
            r9.close()     // Catch: java.io.IOException -> L4e
            goto L52
        L4e:
            r6 = move-exception
            r6.printStackTrace()
        L52:
            return r0
        L53:
            r6 = move-exception
            goto L59
        L55:
            r6 = move-exception
            goto L69
        L57:
            r6 = move-exception
            r9 = r1
        L59:
            r6.printStackTrace()     // Catch: java.lang.Throwable -> L67
            if (r9 == 0) goto L66
            r9.close()     // Catch: java.io.IOException -> L62
            goto L66
        L62:
            r6 = move-exception
            r6.printStackTrace()
        L66:
            return r1
        L67:
            r6 = move-exception
            r1 = r9
        L69:
            if (r1 == 0) goto L73
            r1.close()     // Catch: java.io.IOException -> L6f
            goto L73
        L6f:
            r7 = move-exception
            r7.printStackTrace()
        L73:
            goto L75
        L74:
            throw r6
        L75:
            goto L74
        */
        throw new UnsupportedOperationException("Method not decompiled: cc.shinichi.library.p029b.p032c.C1022a.m70256a(java.io.File, int, int, java.lang.String):java.util.List");
    }

    /* renamed from: b */
    public static String m70215b(String str) {
        return m70206c(m70189f(str), (String) null);
    }

    /* renamed from: c */
    public static String m70203c(String str, String str2) {
        return m70206c(m70189f(str), str2);
    }

    /* renamed from: b */
    public static String m70224b(File file) {
        return m70206c(file, (String) null);
    }

    /* renamed from: c */
    public static String m70206c(File file, String str) {
        byte[] c = m70209c(file);
        if (c == null) {
            return null;
        }
        if (m70262E(str)) {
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
    public static byte[] m70204c(String str) {
        return m70209c(m70189f(str));
    }

    /* renamed from: c */
    public static byte[] m70209c(File file) {
        if (!m70190f(file)) {
            return null;
        }
        try {
            return m70240a(new FileInputStream(file));
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: d */
    public static byte[] m70196d(String str) {
        return m70200d(m70189f(str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* renamed from: d */
    public static byte[] m70200d(File file) {
        Throwable th;
        FileChannel fileChannel;
        IOException e;
        try {
            if (!m70190f(file)) {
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
    public static byte[] m70192e(String str) {
        return m70193e(m70189f(str));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x004f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] m70193e(java.io.File r9) {
        /*
            boolean r0 = m70190f(r9)
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            java.io.RandomAccessFile r0 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L3c
            java.lang.String r2 = "r"
            r0.<init>(r9, r2)     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L3c
            java.nio.channels.FileChannel r9 = r0.getChannel()     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L3c
            long r2 = r9.size()     // Catch: java.io.IOException -> L37 java.lang.Throwable -> L4c
            int r0 = (int) r2     // Catch: java.io.IOException -> L37 java.lang.Throwable -> L4c
            java.nio.channels.FileChannel$MapMode r4 = java.nio.channels.FileChannel.MapMode.READ_ONLY     // Catch: java.io.IOException -> L37 java.lang.Throwable -> L4c
            r5 = 0
            long r7 = (long) r0     // Catch: java.io.IOException -> L37 java.lang.Throwable -> L4c
            r3 = r9
            java.nio.MappedByteBuffer r2 = r3.map(r4, r5, r7)     // Catch: java.io.IOException -> L37 java.lang.Throwable -> L4c
            java.nio.MappedByteBuffer r2 = r2.load()     // Catch: java.io.IOException -> L37 java.lang.Throwable -> L4c
            byte[] r3 = new byte[r0]     // Catch: java.io.IOException -> L37 java.lang.Throwable -> L4c
            r4 = 0
            r2.get(r3, r4, r0)     // Catch: java.io.IOException -> L37 java.lang.Throwable -> L4c
            if (r9 == 0) goto L36
            r9.close()     // Catch: java.io.IOException -> L32
            goto L36
        L32:
            r9 = move-exception
            r9.printStackTrace()
        L36:
            return r3
        L37:
            r0 = move-exception
            goto L3e
        L39:
            r0 = move-exception
            r9 = r1
            goto L4d
        L3c:
            r0 = move-exception
            r9 = r1
        L3e:
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L4c
            if (r9 == 0) goto L4b
            r9.close()     // Catch: java.io.IOException -> L47
            goto L4b
        L47:
            r9 = move-exception
            r9.printStackTrace()
        L4b:
            return r1
        L4c:
            r0 = move-exception
        L4d:
            if (r9 == 0) goto L57
            r9.close()     // Catch: java.io.IOException -> L53
            goto L57
        L53:
            r9 = move-exception
            r9.printStackTrace()
        L57:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cc.shinichi.library.p029b.p032c.C1022a.m70193e(java.io.File):byte[]");
    }

    /* renamed from: a */
    public static void m70261a(int i) {
        f3043d = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x005a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static byte[] m70240a(java.io.InputStream r7) {
        /*
            r0 = 0
            if (r7 != 0) goto L4
            return r0
        L4:
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L32 java.io.IOException -> L37
            r1.<init>()     // Catch: java.lang.Throwable -> L32 java.io.IOException -> L37
            int r2 = cc.shinichi.library.p029b.p032c.C1022a.f3043d     // Catch: java.io.IOException -> L30 java.lang.Throwable -> L4f
            byte[] r2 = new byte[r2]     // Catch: java.io.IOException -> L30 java.lang.Throwable -> L4f
        Ld:
            int r3 = cc.shinichi.library.p029b.p032c.C1022a.f3043d     // Catch: java.io.IOException -> L30 java.lang.Throwable -> L4f
            r4 = 0
            int r3 = r7.read(r2, r4, r3)     // Catch: java.io.IOException -> L30 java.lang.Throwable -> L4f
            r5 = -1
            if (r3 == r5) goto L1b
            r1.write(r2, r4, r3)     // Catch: java.io.IOException -> L30 java.lang.Throwable -> L4f
            goto Ld
        L1b:
            byte[] r0 = r1.toByteArray()     // Catch: java.io.IOException -> L30 java.lang.Throwable -> L4f
            r7.close()     // Catch: java.io.IOException -> L23
            goto L27
        L23:
            r7 = move-exception
            r7.printStackTrace()
        L27:
            r1.close()     // Catch: java.io.IOException -> L2b
            goto L2f
        L2b:
            r7 = move-exception
            r7.printStackTrace()
        L2f:
            return r0
        L30:
            r2 = move-exception
            goto L39
        L32:
            r1 = move-exception
            r6 = r1
            r1 = r0
            r0 = r6
            goto L50
        L37:
            r2 = move-exception
            r1 = r0
        L39:
            r2.printStackTrace()     // Catch: java.lang.Throwable -> L4f
            r7.close()     // Catch: java.io.IOException -> L40
            goto L44
        L40:
            r7 = move-exception
            r7.printStackTrace()
        L44:
            if (r1 == 0) goto L4e
            r1.close()     // Catch: java.io.IOException -> L4a
            goto L4e
        L4a:
            r7 = move-exception
            r7.printStackTrace()
        L4e:
            return r0
        L4f:
            r0 = move-exception
        L50:
            r7.close()     // Catch: java.io.IOException -> L54
            goto L58
        L54:
            r7 = move-exception
            r7.printStackTrace()
        L58:
            if (r1 == 0) goto L62
            r1.close()     // Catch: java.io.IOException -> L5e
            goto L62
        L5e:
            r7 = move-exception
            r7.printStackTrace()
        L62:
            goto L64
        L63:
            throw r0
        L64:
            goto L63
        */
        throw new UnsupportedOperationException("Method not decompiled: cc.shinichi.library.p029b.p032c.C1022a.m70240a(java.io.InputStream):byte[]");
    }

    /* renamed from: f */
    public static File m70189f(String str) {
        if (m70262E(str)) {
            return null;
        }
        return new File(str);
    }

    /* renamed from: g */
    public static boolean m70186g(String str) {
        return m70190f(m70189f(str));
    }

    /* renamed from: f */
    public static boolean m70190f(File file) {
        return file != null && file.exists();
    }

    /* renamed from: d */
    public static boolean m70195d(String str, String str2) {
        return m70197d(m70189f(str), str2);
    }

    /* renamed from: d */
    public static boolean m70197d(File file, String str) {
        if (file == null || !file.exists() || m70262E(str)) {
            return false;
        }
        if (str.equals(file.getName())) {
            return true;
        }
        File file2 = new File(file.getParent() + File.separator + str);
        return !file2.exists() && file.renameTo(file2);
    }

    /* renamed from: h */
    public static boolean m70183h(String str) {
        return m70187g(m70189f(str));
    }

    /* renamed from: g */
    public static boolean m70187g(File file) {
        return file != null && file.exists() && file.isDirectory();
    }

    /* renamed from: i */
    public static boolean m70180i(String str) {
        return m70184h(m70189f(str));
    }

    /* renamed from: h */
    public static boolean m70184h(File file) {
        return file != null && file.exists() && file.isFile();
    }

    /* renamed from: j */
    public static boolean m70178j(String str) {
        return m70181i(m70189f(str));
    }

    /* renamed from: i */
    public static boolean m70181i(File file) {
        return file != null && (!file.exists() ? file.mkdirs() : file.isDirectory());
    }

    /* renamed from: k */
    public static boolean m70176k(String str) {
        return m70179j(m70189f(str));
    }

    /* renamed from: j */
    public static boolean m70179j(File file) {
        if (file == null) {
            return false;
        }
        if (file.exists()) {
            return file.isFile();
        }
        if (!m70181i(file.getParentFile())) {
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
    public static boolean m70174l(String str) {
        return m70177k(m70189f(str));
    }

    /* renamed from: k */
    public static boolean m70177k(File file) {
        if (file == null) {
            return false;
        }
        if ((file.exists() && !file.delete()) || !m70181i(file.getParentFile())) {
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
    public static boolean m70191e(String str, String str2) {
        return m70255a(m70189f(str), m70189f(str2));
    }

    /* renamed from: a */
    public static boolean m70231a(String str, String str2, AbstractC1028a aVar) {
        return m70254a(m70189f(str), m70189f(str2), aVar);
    }

    /* renamed from: a */
    public static boolean m70255a(File file, File file2) {
        return m70252a(file, file2, false);
    }

    /* renamed from: a */
    public static boolean m70254a(File file, File file2, AbstractC1028a aVar) {
        return m70253a(file, file2, aVar, false);
    }

    /* renamed from: f */
    public static boolean m70188f(String str, String str2) {
        return m70223b(m70189f(str), m70189f(str2));
    }

    /* renamed from: b */
    public static boolean m70212b(String str, String str2, AbstractC1028a aVar) {
        return m70222b(m70189f(str), m70189f(str2), aVar);
    }

    /* renamed from: b */
    public static boolean m70223b(File file, File file2) {
        return m70220b(file, file2, false);
    }

    /* renamed from: b */
    public static boolean m70222b(File file, File file2, AbstractC1028a aVar) {
        return m70221b(file, file2, aVar, false);
    }

    /* renamed from: g */
    public static boolean m70185g(String str, String str2) {
        return m70208c(m70189f(str), m70189f(str2));
    }

    /* renamed from: c */
    public static boolean m70202c(String str, String str2, AbstractC1028a aVar) {
        return m70207c(m70189f(str), m70189f(str2), aVar);
    }

    /* renamed from: c */
    public static boolean m70208c(File file, File file2) {
        return m70252a(file, file2, true);
    }

    /* renamed from: c */
    public static boolean m70207c(File file, File file2, AbstractC1028a aVar) {
        return m70253a(file, file2, aVar, true);
    }

    /* renamed from: h */
    public static boolean m70182h(String str, String str2) {
        return m70199d(m70189f(str), m70189f(str2));
    }

    /* renamed from: d */
    public static boolean m70194d(String str, String str2, AbstractC1028a aVar) {
        return m70198d(m70189f(str), m70189f(str2), aVar);
    }

    /* renamed from: d */
    public static boolean m70199d(File file, File file2) {
        return m70220b(file, file2, true);
    }

    /* renamed from: d */
    public static boolean m70198d(File file, File file2, AbstractC1028a aVar) {
        return m70221b(file, file2, aVar, true);
    }

    /* renamed from: a */
    private static boolean m70252a(File file, File file2, boolean z) {
        return m70253a(file, file2, new AbstractC1028a() { // from class: cc.shinichi.library.b.c.a.1
            @Override // cc.shinichi.library.p029b.p032c.C1022a.AbstractC1028a
            /* renamed from: a */
            public boolean mo70145a() {
                return true;
            }
        }, z);
    }

    /* renamed from: a */
    private static boolean m70253a(File file, File file2, AbstractC1028a aVar, boolean z) {
        File[] listFiles;
        if (file == null || file2 == null) {
            return false;
        }
        String str = file2.getPath() + File.separator;
        if (!(!str.contains(file.getPath() + File.separator) && file.exists() && file.isDirectory())) {
            return false;
        }
        if (file2.exists()) {
            if (!(aVar == null || aVar.mo70145a())) {
                return true;
            }
            if (!m70171n(file2)) {
                return false;
            }
        }
        if (!m70181i(file2)) {
            return false;
        }
        for (File file3 : file.listFiles()) {
            File file4 = new File(str + file3.getName());
            if (file3.isFile()) {
                if (!m70221b(file3, file4, aVar, z)) {
                    return false;
                }
            } else if (file3.isDirectory() && !m70253a(file3, file4, aVar, z)) {
                return false;
            }
        }
        return !z || m70175l(file);
    }

    /* renamed from: b */
    private static boolean m70220b(File file, File file2, boolean z) {
        return m70221b(file, file2, new AbstractC1028a() { // from class: cc.shinichi.library.b.c.a.2
            @Override // cc.shinichi.library.p029b.p032c.C1022a.AbstractC1028a
            /* renamed from: a */
            public boolean mo70145a() {
                return true;
            }
        }, z);
    }

    /* renamed from: b */
    private static boolean m70221b(File file, File file2, AbstractC1028a aVar, boolean z) {
        if (file != null && file2 != null && !file.equals(file2) && file.exists() && file.isFile()) {
            if (file2.exists()) {
                if (aVar != null && !aVar.mo70145a()) {
                    return true;
                }
                if (!file2.delete()) {
                    return false;
                }
            }
            if (!m70181i(file2.getParentFile())) {
                return false;
            }
            try {
                if (!m70248a(file2, (InputStream) new FileInputStream(file), false)) {
                    return false;
                }
                if (z) {
                    if (!m70173m(file)) {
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

    /* renamed from: m */
    public static boolean m70172m(String str) {
        return m70175l(m70189f(str));
    }

    /* renamed from: l */
    public static boolean m70175l(File file) {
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
                } else if (file2.isDirectory() && !m70175l(file2)) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    /* renamed from: n */
    public static boolean m70170n(String str) {
        return m70173m(m70189f(str));
    }

    /* renamed from: m */
    public static boolean m70173m(File file) {
        return file != null && (!file.exists() || (file.isFile() && file.delete()));
    }

    /* renamed from: o */
    public static boolean m70168o(String str) {
        return m70171n(m70189f(str));
    }

    /* renamed from: n */
    public static boolean m70171n(File file) {
        return m70251a(file, new FileFilter() { // from class: cc.shinichi.library.b.c.a.3
            @Override // java.io.FileFilter
            public boolean accept(File file2) {
                return true;
            }
        });
    }

    /* renamed from: p */
    public static boolean m70166p(String str) {
        return m70169o(m70189f(str));
    }

    /* renamed from: o */
    public static boolean m70169o(File file) {
        return m70251a(file, new FileFilter() { // from class: cc.shinichi.library.b.c.a.4
            @Override // java.io.FileFilter
            public boolean accept(File file2) {
                return file2.isFile();
            }
        });
    }

    /* renamed from: a */
    public static boolean m70236a(String str, FileFilter fileFilter) {
        return m70251a(m70189f(str), fileFilter);
    }

    /* renamed from: a */
    public static boolean m70251a(File file, FileFilter fileFilter) {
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
                    } else if (file2.isDirectory() && !m70175l(file2)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /* renamed from: q */
    public static List<File> m70164q(String str) {
        return m70229a(str, false);
    }

    /* renamed from: p */
    public static List<File> m70167p(File file) {
        return m70244a(file, false);
    }

    /* renamed from: a */
    public static List<File> m70229a(String str, boolean z) {
        return m70244a(m70189f(str), z);
    }

    /* renamed from: a */
    public static List<File> m70244a(File file, boolean z) {
        return m70250a(file, new FileFilter() { // from class: cc.shinichi.library.b.c.a.5
            @Override // java.io.FileFilter
            public boolean accept(File file2) {
                return true;
            }
        }, z);
    }

    /* renamed from: b */
    public static List<File> m70214b(String str, FileFilter fileFilter) {
        return m70250a(m70189f(str), fileFilter, false);
    }

    /* renamed from: b */
    public static List<File> m70219b(File file, FileFilter fileFilter) {
        return m70250a(file, fileFilter, false);
    }

    /* renamed from: a */
    public static List<File> m70235a(String str, FileFilter fileFilter, boolean z) {
        return m70250a(m70189f(str), fileFilter, z);
    }

    /* renamed from: a */
    public static List<File> m70250a(File file, FileFilter fileFilter, boolean z) {
        if (!m70187g(file)) {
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
                    arrayList.addAll(m70250a(file2, fileFilter, true));
                }
            }
        }
        return arrayList;
    }

    /* renamed from: r */
    public static long m70162r(String str) {
        return m70165q(m70189f(str));
    }

    /* renamed from: q */
    public static long m70165q(File file) {
        if (file == null) {
            return -1L;
        }
        return file.lastModified();
    }

    /* renamed from: s */
    public static String m70160s(String str) {
        return m70163r(m70189f(str));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x004e A[RETURN] */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m70163r(java.io.File r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: cc.shinichi.library.p029b.p032c.C1022a.m70163r(java.io.File):java.lang.String");
    }

    /* renamed from: t */
    public static int m70158t(String str) {
        return m70161s(m70189f(str));
    }

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0033: MOVE  (r0 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r6 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:17:0x0032 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0053 -> B:49:0x0068). Please submit an issue!!! */
    /* renamed from: s */
    public static int m70161s(File file) {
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
                            if (!f3041b.endsWith("\n")) {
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

    /* renamed from: u */
    public static String m70156u(String str) {
        return m70159t(m70189f(str));
    }

    /* renamed from: t */
    public static String m70159t(File file) {
        long v = m70155v(file);
        return v == -1 ? "" : m70260a(v);
    }

    /* renamed from: v */
    public static String m70154v(String str) {
        long x = m70150x(str);
        return x == -1 ? "" : m70260a(x);
    }

    /* renamed from: u */
    public static String m70157u(File file) {
        long w = m70153w(file);
        return w == -1 ? "" : m70260a(w);
    }

    /* renamed from: w */
    public static long m70152w(String str) {
        return m70155v(m70189f(str));
    }

    /* renamed from: v */
    public static long m70155v(File file) {
        long j;
        if (!m70187g(file)) {
            return -1L;
        }
        long j2 = 0;
        File[] listFiles = file.listFiles();
        if (!(listFiles == null || listFiles.length == 0)) {
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    j = m70155v(file2);
                } else {
                    j = file2.length();
                }
                j2 += j;
            }
        }
        return j2;
    }

    /* renamed from: x */
    public static long m70150x(String str) {
        if (str.matches(C3549d.f10625g)) {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
                httpURLConnection.connect();
                if (httpURLConnection.getResponseCode() == 200) {
                    return httpURLConnection.getContentLength();
                }
                return -1L;
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return m70153w(m70189f(str));
    }

    /* renamed from: w */
    public static long m70153w(File file) {
        if (!m70184h(file)) {
            return -1L;
        }
        return file.length();
    }

    /* renamed from: y */
    public static String m70148y(String str) {
        return m70151x(m70262E(str) ? null : new File(str));
    }

    /* renamed from: x */
    public static String m70151x(File file) {
        return m70225a(m70149y(file));
    }

    /* renamed from: z */
    public static byte[] m70146z(String str) {
        return m70149y(m70189f(str));
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0048: MOVE  (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:28:0x0048 */
    /* JADX WARN: Removed duplicated region for block: B:37:0x003e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] m70149y(java.io.File r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: cc.shinichi.library.p029b.p032c.C1022a.m70149y(java.io.File):byte[]");
    }

    /* renamed from: z */
    public static String m70147z(File file) {
        return file == null ? "" : m70269A(file.getAbsolutePath());
    }

    /* renamed from: A */
    public static String m70269A(String str) {
        int lastIndexOf;
        return (!m70262E(str) && (lastIndexOf = str.lastIndexOf(File.separator)) != -1) ? str.substring(0, lastIndexOf + 1) : "";
    }

    /* renamed from: A */
    public static String m70270A(File file) {
        return file == null ? "" : m70267B(file.getAbsolutePath());
    }

    /* renamed from: B */
    public static String m70267B(String str) {
        if (m70262E(str)) {
            return "";
        }
        int lastIndexOf = str.lastIndexOf(File.separator);
        return lastIndexOf == -1 ? str : str.substring(lastIndexOf + 1);
    }

    /* renamed from: B */
    public static String m70268B(File file) {
        return file == null ? "" : m70265C(file.getPath());
    }

    /* renamed from: C */
    public static String m70265C(String str) {
        if (m70262E(str)) {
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
    public static String m70266C(File file) {
        return file == null ? "" : m70263D(file.getPath());
    }

    /* renamed from: D */
    public static String m70263D(String str) {
        if (m70262E(str)) {
            return "";
        }
        int lastIndexOf = str.lastIndexOf(46);
        return (lastIndexOf == -1 || str.lastIndexOf(File.separator) >= lastIndexOf) ? "" : str.substring(lastIndexOf + 1);
    }

    /* renamed from: a */
    private static String m70225a(byte[] bArr) {
        int length;
        if (bArr == null || (length = bArr.length) <= 0) {
            return "";
        }
        char[] cArr = new char[length << 1];
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i + 1;
            char[] cArr2 = f3042c;
            cArr[i] = cArr2[(bArr[i2] >> 4) & 15];
            i = i3 + 1;
            cArr[i3] = cArr2[bArr[i2] & C16075n.f50006m];
        }
        return new String(cArr);
    }

    @SuppressLint({"DefaultLocale"})
    /* renamed from: a */
    private static String m70260a(long j) {
        if (j < 0) {
            return "shouldn't be less than zero!";
        }
        if (j < 1024) {
            return String.format("%.3fB", Double.valueOf(j));
        }
        if (j < 1048576) {
            double d = j;
            Double.isNaN(d);
            return String.format("%.3fKB", Double.valueOf(d / 1024.0d));
        } else if (j < 1073741824) {
            double d2 = j;
            Double.isNaN(d2);
            return String.format("%.3fMB", Double.valueOf(d2 / 1048576.0d));
        } else {
            double d3 = j;
            Double.isNaN(d3);
            return String.format("%.3fGB", Double.valueOf(d3 / 1.073741824E9d));
        }
    }

    /* renamed from: E */
    private static boolean m70262E(String str) {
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
    public static void m70259a(Context context, File file) {
        Intent intent = new Intent();
        intent.addFlags(C16398a.f51297ad);
        intent.setAction("android.intent.action.VIEW");
        intent.setDataAndType(Uri.fromFile(file), m70264D(file));
        context.startActivity(intent);
    }

    /* renamed from: D */
    public static String m70264D(File file) {
        String lowerCase;
        String name = file.getName();
        int lastIndexOf = name.lastIndexOf(".");
        if (lastIndexOf < 0 || (lowerCase = name.substring(lastIndexOf).toLowerCase()) == "") {
            return AbstractC23039.f69749;
        }
        String str = AbstractC23039.f69749;
        int i = 0;
        while (true) {
            String[][] strArr = f3040a;
            if (i >= strArr.length) {
                return str;
            }
            if (lowerCase.equals(strArr[i][0])) {
                str = f3040a[i][1];
            }
            i++;
        }
    }

    /* renamed from: a */
    public static boolean m70246a(File file, String str, String str2) {
        if (file != null && !TextUtils.isEmpty(str)) {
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
            } catch (IOException e5) {
                e5.printStackTrace();
                return false;
            }
        }
        return false;
    }
}
