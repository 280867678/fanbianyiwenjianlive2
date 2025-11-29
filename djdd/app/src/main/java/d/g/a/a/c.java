package d.g.a.a;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.StatusLine;
import org.apache.http.client.HttpResponseException;
import org.apache.http.util.ByteArrayBuffer;

/* compiled from: AsyncHttpResponseHandler.java */
/* loaded from: classes.dex */
public abstract class c implements u {
    public static final String DEFAULT_CHARSET = "UTF-8";

    /* renamed from: f  reason: collision with root package name */
    private static final String f9399f = "AsyncHttpResponseHandler";

    /* renamed from: g  reason: collision with root package name */
    protected static final int f9400g = 0;

    /* renamed from: h  reason: collision with root package name */
    protected static final int f9401h = 1;

    /* renamed from: i  reason: collision with root package name */
    protected static final int f9402i = 2;

    /* renamed from: j  reason: collision with root package name */
    protected static final int f9403j = 3;

    /* renamed from: k  reason: collision with root package name */
    protected static final int f9404k = 4;
    protected static final int l = 5;
    protected static final int m = 6;
    protected static final int n = 4096;

    /* renamed from: b  reason: collision with root package name */
    private Handler f9406b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f9407c;

    /* renamed from: a  reason: collision with root package name */
    private String f9405a = "UTF-8";

    /* renamed from: d  reason: collision with root package name */
    private URI f9408d = null;

    /* renamed from: e  reason: collision with root package name */
    private Header[] f9409e = null;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AsyncHttpResponseHandler.java */
    /* loaded from: classes.dex */
    public static class a extends Handler {

        /* renamed from: a  reason: collision with root package name */
        private final c f9410a;

        a(c cVar) {
            this.f9410a = cVar;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            this.f9410a.a(message);
        }
    }

    public c() {
        a(false);
    }

    @Override // d.g.a.a.u
    public Header[] a() {
        return this.f9409e;
    }

    public abstract void b(int i2, Header[] headerArr, byte[] bArr);

    public abstract void b(int i2, Header[] headerArr, byte[] bArr, Throwable th);

    @Override // d.g.a.a.u
    public boolean b() {
        return this.f9407c;
    }

    @Override // d.g.a.a.u
    public final void c() {
        b(a(2, (Object) null));
    }

    @Override // d.g.a.a.u
    public final void d() {
        b(a(3, (Object) null));
    }

    @Override // d.g.a.a.u
    public final void e() {
        b(a(6, (Object) null));
    }

    @Override // d.g.a.a.u
    public URI f() {
        return this.f9408d;
    }

    public String g() {
        String str = this.f9405a;
        return str == null ? "UTF-8" : str;
    }

    public void h() {
        Log.d(f9399f, "Request got cancelled");
    }

    public void i() {
    }

    public void j() {
    }

    @Override // d.g.a.a.u
    public void a(URI uri) {
        this.f9408d = uri;
    }

    public void b(int i2, int i3) {
        double d2;
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(i2);
        objArr[1] = Integer.valueOf(i3);
        if (i3 > 0) {
            double d3 = i2;
            Double.isNaN(d3);
            double d4 = i3;
            Double.isNaN(d4);
            d2 = ((d3 * 1.0d) / d4) * 100.0d;
        } else {
            d2 = -1.0d;
        }
        objArr[2] = Double.valueOf(d2);
        Log.v(f9399f, String.format("Progress %d from %d (%2.0f%%)", objArr));
    }

    @Override // d.g.a.a.u
    public void a(Header[] headerArr) {
        this.f9409e = headerArr;
    }

    public void b(int i2) {
        Log.d(f9399f, String.format("Request retry no. %d", Integer.valueOf(i2)));
    }

    @Override // d.g.a.a.u
    public void a(boolean z) {
        if (!z && Looper.myLooper() == null) {
            z = true;
            Log.w(f9399f, "Current thread has not called Looper.prepare(). Forcing synchronous mode.");
        }
        if (!z && this.f9406b == null) {
            this.f9406b = new a(this);
        } else if (z && this.f9406b != null) {
            this.f9406b = null;
        }
        this.f9407c = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void b(Message message) {
        if (b() || this.f9406b == null) {
            a(message);
        } else if (!Thread.currentThread().isInterrupted()) {
            this.f9406b.sendMessage(message);
        }
    }

    public void a(String str) {
        this.f9405a = str;
    }

    @Override // d.g.a.a.u
    public final void a(int i2, int i3) {
        b(a(4, new Object[]{Integer.valueOf(i2), Integer.valueOf(i3)}));
    }

    @Override // d.g.a.a.u
    public final void a(int i2, Header[] headerArr, byte[] bArr) {
        b(a(0, new Object[]{Integer.valueOf(i2), headerArr, bArr}));
    }

    @Override // d.g.a.a.u
    public final void a(int i2, Header[] headerArr, byte[] bArr, Throwable th) {
        b(a(1, new Object[]{Integer.valueOf(i2), headerArr, bArr, th}));
    }

    @Override // d.g.a.a.u
    public final void a(int i2) {
        b(a(5, new Object[]{Integer.valueOf(i2)}));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(Message message) {
        switch (message.what) {
            case 0:
                Object[] objArr = (Object[]) message.obj;
                if (objArr == null || objArr.length < 3) {
                    Log.e(f9399f, "SUCCESS_MESSAGE didn't got enough params");
                    return;
                } else {
                    b(((Integer) objArr[0]).intValue(), (Header[]) objArr[1], (byte[]) objArr[2]);
                    return;
                }
            case 1:
                Object[] objArr2 = (Object[]) message.obj;
                if (objArr2 == null || objArr2.length < 4) {
                    Log.e(f9399f, "FAILURE_MESSAGE didn't got enough params");
                    return;
                } else {
                    b(((Integer) objArr2[0]).intValue(), (Header[]) objArr2[1], (byte[]) objArr2[2], (Throwable) objArr2[3]);
                    return;
                }
            case 2:
                j();
                return;
            case 3:
                i();
                return;
            case 4:
                Object[] objArr3 = (Object[]) message.obj;
                if (objArr3 == null || objArr3.length < 2) {
                    Log.e(f9399f, "PROGRESS_MESSAGE didn't got enough params");
                    return;
                }
                try {
                    b(((Integer) objArr3[0]).intValue(), ((Integer) objArr3[1]).intValue());
                    return;
                } catch (Throwable th) {
                    Log.e(f9399f, "custom onProgress contains an error", th);
                    return;
                }
            case 5:
                Object[] objArr4 = (Object[]) message.obj;
                if (objArr4 == null || objArr4.length != 1) {
                    Log.e(f9399f, "RETRY_MESSAGE didn't get enough params");
                    return;
                } else {
                    b(((Integer) objArr4[0]).intValue());
                    return;
                }
            case 6:
                h();
                return;
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(Runnable runnable) {
        Handler handler;
        if (runnable == null) {
            return;
        }
        if (b() || (handler = this.f9406b) == null) {
            runnable.run();
        } else {
            handler.post(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Message a(int i2, Object obj) {
        Handler handler = this.f9406b;
        if (handler != null) {
            return Message.obtain(handler, i2, obj);
        }
        Message obtain = Message.obtain();
        if (obtain == null) {
            return obtain;
        }
        obtain.what = i2;
        obtain.obj = obj;
        return obtain;
    }

    @Override // d.g.a.a.u
    public void a(HttpResponse httpResponse) throws IOException {
        if (!Thread.currentThread().isInterrupted()) {
            StatusLine statusLine = httpResponse.getStatusLine();
            byte[] a2 = a(httpResponse.getEntity());
            if (Thread.currentThread().isInterrupted()) {
                return;
            }
            if (statusLine.getStatusCode() >= 300) {
                a(statusLine.getStatusCode(), httpResponse.getAllHeaders(), a2, new HttpResponseException(statusLine.getStatusCode(), statusLine.getReasonPhrase()));
            } else {
                a(statusLine.getStatusCode(), httpResponse.getAllHeaders(), a2);
            }
        }
    }

    byte[] a(HttpEntity httpEntity) throws IOException {
        InputStream content;
        if (httpEntity == null || (content = httpEntity.getContent()) == null) {
            return null;
        }
        long contentLength = httpEntity.getContentLength();
        if (contentLength <= 2147483647L) {
            try {
                ByteArrayBuffer byteArrayBuffer = new ByteArrayBuffer(contentLength <= 0 ? 4096 : (int) contentLength);
                byte[] bArr = new byte[4096];
                int i2 = 0;
                while (true) {
                    int read = content.read(bArr);
                    if (read == -1 || Thread.currentThread().isInterrupted()) {
                        break;
                    }
                    i2 += read;
                    byteArrayBuffer.append(bArr, 0, read);
                    a(i2, (int) (contentLength <= 0 ? 1L : contentLength));
                }
                d.g.a.a.a.a(content);
                return byteArrayBuffer.toByteArray();
            } catch (OutOfMemoryError unused) {
                System.gc();
                throw new IOException("File too large to fit into available memory");
            }
        } else {
            throw new IllegalArgumentException("HTTP entity too large to be buffered in memory");
        }
    }
}
