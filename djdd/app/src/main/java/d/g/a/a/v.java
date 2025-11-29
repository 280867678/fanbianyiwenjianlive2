package d.g.a.a;

import android.os.SystemClock;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.HashSet;
import java.util.Iterator;
import javax.net.ssl.SSLException;
import org.apache.http.NoHttpResponseException;
import org.apache.http.client.HttpRequestRetryHandler;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.protocol.HttpContext;

/* compiled from: RetryHandler.java */
/* loaded from: classes.dex */
class v implements HttpRequestRetryHandler {

    /* renamed from: c  reason: collision with root package name */
    private static final HashSet<Class<?>> f9509c = new HashSet<>();

    /* renamed from: d  reason: collision with root package name */
    private static final HashSet<Class<?>> f9510d = new HashSet<>();

    /* renamed from: a  reason: collision with root package name */
    private final int f9511a;

    /* renamed from: b  reason: collision with root package name */
    private final int f9512b;

    static {
        f9509c.add(NoHttpResponseException.class);
        f9509c.add(UnknownHostException.class);
        f9509c.add(SocketException.class);
        f9510d.add(InterruptedIOException.class);
        f9510d.add(SSLException.class);
    }

    public v(int i2, int i3) {
        this.f9511a = i2;
        this.f9512b = i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Class<?> cls) {
        f9510d.add(cls);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(Class<?> cls) {
        f9509c.add(cls);
    }

    public boolean retryRequest(IOException iOException, int i2, HttpContext httpContext) {
        Boolean bool = (Boolean) httpContext.getAttribute("http.request_sent");
        boolean z = true;
        if (bool == null || !bool.booleanValue()) {
        }
        if (i2 > this.f9511a || (!a(f9509c, iOException) && a(f9510d, iOException))) {
            z = false;
        }
        if (z && ((HttpUriRequest) httpContext.getAttribute("http.request")) == null) {
            return false;
        }
        if (z) {
            SystemClock.sleep(this.f9512b);
        } else {
            iOException.printStackTrace();
        }
        return z;
    }

    protected boolean a(HashSet<Class<?>> hashSet, Throwable th) {
        Iterator<Class<?>> it = hashSet.iterator();
        while (it.hasNext()) {
            if (it.next().isInstance(th)) {
                return true;
            }
        }
        return false;
    }
}
