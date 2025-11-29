package com.huawei.hms.p321f;

import com.huawei.hms.support.p344d.HMSLog;
import com.huawei.p290a.p291a.p292a.p299c.C3175a;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;

/* renamed from: com.huawei.hms.f.r */
/* loaded from: classes.dex */
public abstract class StreamUtil {
    /* renamed from: a */
    private static void m8964a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
                HMSLog.m7976c("StreamUtil", "close IOException");
            }
        }
    }

    /* renamed from: a */
    public static void m8962a(HttpURLConnection httpURLConnection) {
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Throwable unused) {
                HMSLog.m7976c("StreamUtil", "close HttpURLConnection Exception");
            }
        }
    }

    /* renamed from: a */
    public static String m8963a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int read = inputStream.read();
        while (-1 != read) {
            byteArrayOutputStream.write(read);
            read = inputStream.read();
        }
        String byteArrayOutputStream2 = byteArrayOutputStream.toString("UTF-8");
        m8964a((Closeable) inputStream);
        C3175a.m9485a((OutputStream) byteArrayOutputStream);
        return byteArrayOutputStream2;
    }
}
