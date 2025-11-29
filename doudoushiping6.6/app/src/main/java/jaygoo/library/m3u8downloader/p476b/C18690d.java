package jaygoo.library.m3u8downloader.p476b;

import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.net.URL;
import jaygoo.library.m3u8downloader.C18707f;
import jaygoo.library.m3u8downloader.bean.C18694c;
import jaygoo.library.m3u8downloader.bean.M3U8;

/* renamed from: jaygoo.library.m3u8downloader.b.d */
/* loaded from: classes2.dex */
public class C18690d {

    /* renamed from: a */
    private static float f59434a = 1024.0f;

    /* renamed from: b */
    private static float f59435b = f59434a * 1024.0f;

    /* renamed from: c */
    private static float f59436c = f59435b * 1024.0f;

    /* renamed from: a */
    public static byte[] m14877a(long j) {
        return new byte[]{(byte) ((j / 16777216) % 256), (byte) ((j / 65536) % 256), (byte) ((j / 256) % 256), (byte) (j % 256)};
    }

    /* renamed from: a */
    public static byte[] m14869a(String str, byte[] bArr) {
        int i;
        try {
            InputStream openStream = new URL(str).openStream();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(1024);
            PrintStream printStream = System.out;
            printStream.println("Available bytes:" + openStream.available());
            byte[] bArr2 = new byte[1024];
            while (true) {
                int read = openStream.read(bArr2);
                if (read == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr2, 0, read);
            }
            openStream.close();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            PrintStream printStream2 = System.out;
            printStream2.println("Readed bytes count:" + byteArray.length);
            byte[] bArr3 = new byte[byteArray.length];
            for (i = 0; i < byteArray.length; i++) {
                bArr3[i] = byteArray[i];
            }
            return bArr3;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static File m14867a(byte[] bArr, String str) {
        FileOutputStream fileOutputStream;
        File file;
        Exception e;
        BufferedOutputStream bufferedOutputStream;
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            file = new File(str);
            try {
                fileOutputStream = new FileOutputStream(file);
                try {
                    try {
                        bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                    } catch (Exception e2) {
                        e = e2;
                    }
                } catch (Throwable unused) {
                }
            } catch (Exception e3) {
                e = e3;
                fileOutputStream = null;
            } catch (Throwable unused2) {
                fileOutputStream = null;
            }
            try {
                bufferedOutputStream.write(bArr);
                try {
                    bufferedOutputStream.close();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
                try {
                    fileOutputStream.close();
                } catch (IOException e5) {
                    e5.printStackTrace();
                }
                return file;
            } catch (Exception e6) {
                e = e6;
                bufferedOutputStream2 = bufferedOutputStream;
                e.printStackTrace();
                if (bufferedOutputStream2 != null) {
                    try {
                        bufferedOutputStream2.close();
                    } catch (IOException e7) {
                        e7.printStackTrace();
                    }
                }
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException e8) {
                        e8.printStackTrace();
                    }
                }
                return file;
            } catch (Throwable unused3) {
                bufferedOutputStream2 = bufferedOutputStream;
                if (bufferedOutputStream2 != null) {
                    try {
                        bufferedOutputStream2.close();
                    } catch (IOException e9) {
                        e9.printStackTrace();
                    }
                }
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException e10) {
                        e10.printStackTrace();
                    }
                }
                return file;
            }
        } catch (Exception e11) {
            e = e11;
            fileOutputStream = null;
            file = null;
        } catch (Throwable unused4) {
            fileOutputStream = null;
            file = null;
        }
    }

    /* renamed from: a */
    public static byte[] m14872a(File file, byte[] bArr) {
        int i;
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(1024);
            byte[] bArr2 = new byte[1024];
            while (true) {
                int read = fileInputStream.read(bArr2);
                if (read == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr2, 0, read);
            }
            fileInputStream.close();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byte[] bArr3 = new byte[byteArray.length];
            for (i = 0; i < byteArray.length; i++) {
                bArr3[i] = byteArray[i];
            }
            return bArr3;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00b9, code lost:
        if (r9.endsWith(com.tencent.ijk.media.player.IjkMediaMeta.IJKM_KEY_M3U8) == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00ce, code lost:
        return m14870a(r2 + r9, r13);
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static jaygoo.library.m3u8downloader.bean.M3U8 m14870a(java.lang.String r12, long r13) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 281
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jaygoo.library.m3u8downloader.p476b.C18690d.m14870a(java.lang.String, long):jaygoo.library.m3u8downloader.bean.M3U8");
    }

    /* renamed from: a */
    private static void m14873a(File file, StringBuffer stringBuffer) {
        try {
            File file2 = new File(file.getAbsolutePath());
            if (file2.exists() && !file2.delete()) {
                PrintStream printStream = System.err;
                printStream.println("删除文件" + file2 + "失败");
            }
            if (file2.createNewFile()) {
                PrintWriter printWriter = new PrintWriter(new FileOutputStream(file2.getAbsolutePath()));
                printWriter.write(stringBuffer.toString());
                printWriter.close();
                return;
            }
            PrintStream printStream2 = System.err;
            printStream2.println("创建文件：" + file2 + "失败");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m14868a(StringBuffer stringBuffer, byte[] bArr) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArr)));
        for (String readLine = bufferedReader.readLine(); readLine != null; readLine = bufferedReader.readLine()) {
            if (readLine != null && readLine.trim().toLowerCase().endsWith(".ts")) {
                stringBuffer.append(readLine);
                stringBuffer.append(System.getProperty("line.separator"));
            } else if (readLine == null || !readLine.trim().toUpperCase().startsWith("#EXTINF")) {
                if (readLine.startsWith("#EXT-SECRET-KEY:")) {
                    readLine.substring(16);
                } else if (readLine.startsWith("#EXT-SECRET-KEY-INDEX:")) {
                    Integer.parseInt(readLine.substring(22));
                }
                stringBuffer.append(readLine);
                stringBuffer.append(System.getProperty("line.separator"));
            } else {
                stringBuffer.append(readLine);
                stringBuffer.append(System.getProperty("line.separator"));
            }
        }
        bufferedReader.close();
    }

    /* renamed from: a */
    public static boolean m14876a(File file) {
        if (!file.exists()) {
            return true;
        }
        if (file.isFile()) {
            return file.delete();
        }
        if (!file.isDirectory()) {
            return true;
        }
        for (File file2 : file.listFiles()) {
            m14876a(file2);
        }
        return file.delete();
    }

    /* renamed from: b */
    public static String m14866b(long j) {
        float f = (float) j;
        float f2 = f59436c;
        if (f >= f2) {
            return String.format("%.1f GB", Float.valueOf(f / f2));
        }
        float f3 = f59435b;
        if (f >= f3) {
            float f4 = f / f3;
            return String.format(f4 > 100.0f ? "%.0f MB" : "%.1f MB", Float.valueOf(f4));
        }
        float f5 = f59434a;
        if (f < f5) {
            return String.format("%d B", Long.valueOf(j));
        }
        float f6 = f / f5;
        return String.format(f6 > 100.0f ? "%.0f KB" : "%.1f KB", Float.valueOf(f6));
    }

    /* renamed from: a */
    public static File m14875a(File file, String str, M3U8 m3u8, long j) throws IOException {
        File a = m14874a(file, str, m3u8, (String) null);
        return m14867a(m14872a(a, m14877a(j)), a.getAbsolutePath());
    }

    /* renamed from: a */
    public static File m14874a(File file, String str, M3U8 m3u8, String str2) throws IOException {
        File file2 = new File(file, str);
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file2, false));
        bufferedWriter.write("#EXTM3U\n");
        bufferedWriter.write("#EXT-X-VERSION:3\n");
        bufferedWriter.write("#EXT-X-MEDIA-SEQUENCE:1\n");
        bufferedWriter.write("#EXT-X-TARGETDURATION:10\n");
        bufferedWriter.write("#EXT-X-ALLOW-CACHE:YES\n");
        bufferedWriter.write("#EXT-X-PLAYLIST-TYPE:VOD\n");
        bufferedWriter.write("#EXT-X-KEY:METHOD=AES-128,URI=\"" + m3u8.getM3U8Key().obtainKeyFileName() + "\"\n");
        for (C18694c cVar : m3u8.getTsList()) {
            bufferedWriter.write("#EXTINF:" + cVar.m14823b() + ",\n");
            bufferedWriter.write(cVar.m14821c());
            bufferedWriter.newLine();
        }
        bufferedWriter.write("#EXT-X-ENDLIST");
        bufferedWriter.flush();
        bufferedWriter.close();
        return file2;
    }

    /* renamed from: a */
    public static byte[] m14871a(String str) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(new File(str));
        byte[] bArr = new byte[fileInputStream.available()];
        fileInputStream.read(bArr);
        fileInputStream.close();
        return bArr;
    }

    /* renamed from: b */
    public static void m14864b(byte[] bArr, String str) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(new File(str));
        fileOutputStream.write(bArr);
        fileOutputStream.flush();
        fileOutputStream.close();
    }

    /* renamed from: b */
    public static String m14865b(String str) {
        return C18707f.m14772a() + File.separator + C18689c.m14878b(str);
    }
}
