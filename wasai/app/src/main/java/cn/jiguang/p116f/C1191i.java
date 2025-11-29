package cn.jiguang.p116f;

import android.os.SystemClock;
import com.tencent.imsdk.TIMImageElem;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.security.SecureRandom;
import java.util.Collection;
import java.util.LinkedList;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* renamed from: cn.jiguang.f.i */
/* loaded from: classes.dex */
public class C1191i {
    /* renamed from: a */
    public static <T> LinkedList<T> m19395a(Collection<T> collection) {
        LinkedList<T> linkedList = new LinkedList<>();
        int i = 0;
        int size = collection != null ? collection.size() : 0;
        if (size == 0) {
            return linkedList;
        }
        if (size == 1) {
            linkedList.addAll(collection);
            return linkedList;
        }
        SecureRandom secureRandom = new SecureRandom();
        for (T t : collection) {
            i++;
            linkedList.add(secureRandom.nextInt(i), t);
        }
        return linkedList;
    }

    /* renamed from: a */
    public static void m19397a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public static boolean m19398a(long j, long j2) {
        if (j2 > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            return j <= 0 || elapsedRealtime <= j || elapsedRealtime > j + j2;
        }
        throw new AssertionError();
    }

    /* renamed from: a */
    public static byte[] m19396a(InputStream inputStream) {
        if (inputStream != null) {
            byte[] bArr = new byte[inputStream.available()];
            inputStream.read(bArr);
            return bArr;
        }
        throw new IOException("InputStream is null");
    }

    /* renamed from: a */
    public static byte[] m19394a(byte[] bArr) {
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
                m19397a(byteArrayOutputStream);
                m19397a(gZIPOutputStream);
                return byteArray;
            } catch (Throwable th2) {
                th = th2;
                m19397a(byteArrayOutputStream);
                m19397a(gZIPOutputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: b */
    public static byte[] m19393b(InputStream inputStream) {
        Throwable th;
        if (inputStream != null) {
            ByteArrayOutputStream byteArrayOutputStream = null;
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = inputStream.read(bArr);
                        if (read != -1) {
                            byteArrayOutputStream.write(bArr, 0, read);
                        } else {
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            m19397a(byteArrayOutputStream);
                            return byteArray;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    m19397a(byteArrayOutputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            throw new IOException("InputStream is null");
        }
    }

    /* renamed from: b */
    public static byte[] m19392b(byte[] bArr) {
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
                        m19397a(byteArrayOutputStream);
                        m19397a((Closeable) byteArrayInputStream);
                        m19397a((Closeable) gZIPInputStream);
                        return byteArray;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                m19397a(byteArrayOutputStream);
                m19397a((Closeable) byteArrayInputStream);
                m19397a((Closeable) gZIPInputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static short m19391c(byte[] bArr) {
        int i;
        if (bArr == 0 || bArr.length == 0) {
            throw new Exception("byte could not be empty");
        }
        if (bArr.length == 1) {
            i = bArr[0];
        } else {
            i = ((short) (bArr[1] & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN)) | ((short) ((bArr[0] & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN) << 8));
        }
        return (short) i;
    }
}
