package d.g.a.a;

import android.os.Message;
import android.util.Log;
import com.heytap.mcssdk.n.d;
import java.io.IOException;
import java.io.InputStream;
import org.apache.http.HttpEntity;
import org.apache.http.util.ByteArrayBuffer;

/* compiled from: DataAsyncHttpResponseHandler.java */
/* loaded from: classes.dex */
public abstract class i extends c {
    private static final String o = "DataAsyncHttpResponseHandler";
    protected static final int p = 7;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.g.a.a.c
    public void a(Message message) {
        super.a(message);
        if (message.what == 7) {
            Object[] objArr = (Object[]) message.obj;
            if (objArr == null || objArr.length < 1) {
                Log.e(o, "PROGRESS_DATA_MESSAGE didn't got enough params");
                return;
            }
            try {
                a((byte[]) objArr[0]);
            } catch (Throwable th) {
                Log.e(o, "custom onProgressData contains an error", th);
            }
        }
    }

    public void a(byte[] bArr) {
    }

    public final void b(byte[] bArr) {
        b(a(7, new Object[]{bArr}));
    }

    @Override // d.g.a.a.c
    byte[] a(HttpEntity httpEntity) throws IOException {
        InputStream content;
        if (httpEntity == null || (content = httpEntity.getContent()) == null) {
            return null;
        }
        long contentLength = httpEntity.getContentLength();
        if (contentLength <= 2147483647L) {
            if (contentLength < 0) {
                contentLength = 4096;
            }
            try {
                ByteArrayBuffer byteArrayBuffer = new ByteArrayBuffer((int) contentLength);
                byte[] bArr = new byte[d.MESSAGE_BASE];
                while (true) {
                    int read = content.read(bArr);
                    if (read == -1 || Thread.currentThread().isInterrupted()) {
                        break;
                    }
                    byteArrayBuffer.append(bArr, 0, read);
                    b(a(bArr, 0, read));
                }
                a.a(content);
                return byteArrayBuffer.toByteArray();
            } catch (OutOfMemoryError unused) {
                System.gc();
                throw new IOException("File too large to fit into available memory");
            }
        } else {
            throw new IllegalArgumentException("HTTP entity too large to be buffered in memory");
        }
    }

    public static byte[] a(byte[] bArr, int i2, int i3) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NullPointerException {
        if (i2 <= i3) {
            int length = bArr.length;
            if (i2 < 0 || i2 > length) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i4 = i3 - i2;
            int min = Math.min(i4, length - i2);
            byte[] bArr2 = new byte[i4];
            System.arraycopy(bArr, i2, bArr2, 0, min);
            return bArr2;
        }
        throw new IllegalArgumentException();
    }
}
