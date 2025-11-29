package master.flame.danmaku.danmaku.p519c;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: master.flame.danmaku.danmaku.c.b */
/* loaded from: classes.dex */
public class C19864b {
    /* renamed from: a */
    public static String m9102a(InputStream inputStream) {
        byte[] b = m9100b(inputStream);
        if (b == null) {
            return null;
        }
        return new String(b);
    }

    /* renamed from: b */
    public static byte[] m9100b(InputStream inputStream) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[8192];
            while (true) {
                int read = inputStream.read(bArr);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    inputStream.close();
                    return byteArrayOutputStream.toByteArray();
                }
            }
        } catch (IOException unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static void m9099c(InputStream inputStream) {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m9101a(OutputStream outputStream) {
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException unused) {
            }
        }
    }
}
