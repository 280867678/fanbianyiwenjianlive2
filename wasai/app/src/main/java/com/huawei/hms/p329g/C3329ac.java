package com.huawei.hms.p329g;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.util.zip.Deflater;

/* renamed from: com.huawei.hms.g.ac */
/* loaded from: classes.dex */
public final class C3329ac {
    /* renamed from: a */
    public static String m8722a(File file) {
        Throwable th;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(file);
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = null;
            }
            try {
                C3406y yVar = new C3406y(1024);
                byte[] bArr = new byte[1024];
                while (true) {
                    int read = fileInputStream.read(bArr);
                    if (read == -1) {
                        break;
                    }
                    yVar.m8341a(bArr, read);
                }
                if (yVar.m8342a() == 0) {
                    m8723a((Closeable) fileInputStream);
                    return "";
                }
                String str = new String(yVar.m8340b(), "UTF-8");
                m8723a((Closeable) fileInputStream);
                return str;
            } catch (FileNotFoundException unused) {
                fileInputStream2 = fileInputStream;
                C3385g.m8413c("StreamUtil", "getInfoFromFile(): No files need to be read");
                m8723a((Closeable) fileInputStream2);
                return "";
            } catch (IOException unused2) {
                fileInputStream2 = fileInputStream;
                C3385g.m8413c("StreamUtil", "getInfoFromFile(): stream.read or new string exception");
                m8723a((Closeable) fileInputStream2);
                return "";
            } catch (Throwable th3) {
                th = th3;
                m8723a((Closeable) fileInputStream);
                throw th;
            }
        } catch (FileNotFoundException unused3) {
        } catch (IOException unused4) {
        }
    }

    /* renamed from: a */
    public static String m8720a(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    return byteArrayOutputStream.toString("UTF-8");
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
        } finally {
            m8723a((Closeable) byteArrayOutputStream);
        }
    }

    /* renamed from: a */
    public static void m8723a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
                C3385g.m8413c("StreamUtil", "closeQuietly(): Exception when closing the closeable!");
            }
        }
    }

    /* renamed from: a */
    public static void m8721a(File file, String str) {
        Throwable th;
        String str2;
        String str3;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (FileNotFoundException unused) {
        } catch (IOException unused2) {
        }
        try {
            fileOutputStream.write(str.getBytes("UTF-8"));
            fileOutputStream.flush();
            m8723a((Closeable) fileOutputStream);
        } catch (FileNotFoundException unused3) {
            fileOutputStream2 = fileOutputStream;
            str2 = "StreamUtil";
            str3 = "saveInfoToFile(): No files need to be read";
            C3385g.m8413c(str2, str3);
            m8723a((Closeable) fileOutputStream2);
        } catch (IOException unused4) {
            fileOutputStream2 = fileOutputStream;
            str2 = "StreamUtil";
            str3 = "saveInfoToFile(): io exc from write info to file!";
            C3385g.m8413c(str2, str3);
            m8723a((Closeable) fileOutputStream2);
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream2 = fileOutputStream;
            m8723a((Closeable) fileOutputStream2);
            throw th;
        }
    }

    /* renamed from: a */
    private static void m8719a(OutputStream outputStream) {
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException unused) {
                C3385g.m8413c("StreamUtil", "closeStream(): Exception: close OutputStream error!");
            }
        }
    }

    /* renamed from: a */
    public static void m8718a(HttpURLConnection httpURLConnection) {
        try {
            httpURLConnection.getInputStream().close();
        } catch (Exception unused) {
            C3385g.m8413c("StreamUtil", "closeQuietly(): Exception when connHttp.getInputStream()!,There may be no network, or no INTERNET permission");
        }
        httpURLConnection.disconnect();
        C3385g.m8418a("StreamUtil", " connHttp disconnect");
    }

    /* renamed from: a */
    public static byte[] m8717a(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Deflater deflater = new Deflater();
        deflater.setInput(bArr);
        deflater.finish();
        byte[] bArr2 = new byte[1024];
        while (!deflater.finished()) {
            byteArrayOutputStream.write(bArr2, 0, deflater.deflate(bArr2));
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        deflater.end();
        m8719a((OutputStream) byteArrayOutputStream);
        return byteArray;
    }
}
