package cn.jiguang.p136z;

import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* renamed from: cn.jiguang.z.f */
/* loaded from: classes.dex */
public class C1298f {

    /* renamed from: a */
    private static final Object f6455a = new Object();

    /* renamed from: b */
    private static ConcurrentHashMap<String, ThreadLocal<SimpleDateFormat>> f6456b = new ConcurrentHashMap<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cn.jiguang.z.f$a */
    /* loaded from: classes.dex */
    public static class C1299a extends ThreadLocal<SimpleDateFormat> {

        /* renamed from: a */
        private String f6457a;

        C1299a(String str) {
            this.f6457a = str;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat(this.f6457a, Locale.ENGLISH);
        }
    }

    /* renamed from: a */
    public static String m18802a(long j) {
        return m18799a("yyyyMMdd HH:mm:ss.SSS").format(new Date(j));
    }

    /* renamed from: a */
    public static SimpleDateFormat m18799a(String str) {
        ThreadLocal<SimpleDateFormat> threadLocal = f6456b.get(str);
        if (threadLocal == null) {
            synchronized (f6455a) {
                threadLocal = f6456b.get(str);
                if (threadLocal == null) {
                    threadLocal = new C1299a(str);
                    f6456b.put(str, threadLocal);
                }
            }
        }
        return threadLocal.get();
    }

    /* renamed from: a */
    public static void m18800a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public static boolean m18801a(long j, long j2) {
        if (j2 > 0) {
            return j <= 0 || System.currentTimeMillis() > j + j2;
        }
        throw new AssertionError();
    }

    /* renamed from: a */
    public static byte[] m18798a(byte[] bArr) {
        Throwable th;
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        GZIPOutputStream gZIPOutputStream = null;
        try {
            gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            try {
                gZIPOutputStream.write(bArr);
                gZIPOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                m18800a(byteArrayOutputStream);
                m18800a(gZIPOutputStream);
                return byteArray;
            } catch (Throwable th2) {
                th = th2;
                m18800a(byteArrayOutputStream);
                m18800a(gZIPOutputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: b */
    public static String m18797b(String str) {
        return new String(Base64.decode(str.getBytes(), 2));
    }

    /* renamed from: b */
    public static byte[] m18796b(byte[] bArr) {
        Throwable th;
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        GZIPInputStream gZIPInputStream = null;
        try {
            gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
            try {
                byte[] bArr2 = new byte[256];
                while (true) {
                    int read = gZIPInputStream.read(bArr2);
                    if (read >= 0) {
                        byteArrayOutputStream.write(bArr2, 0, read);
                    } else {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        m18800a(byteArrayOutputStream);
                        m18800a(byteArrayInputStream);
                        m18800a(gZIPInputStream);
                        return byteArray;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                m18800a(byteArrayOutputStream);
                m18800a(byteArrayInputStream);
                m18800a(gZIPInputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: c */
    public static String m18795c(String str) {
        return Base64.encodeToString(str.getBytes(), 2);
    }
}
