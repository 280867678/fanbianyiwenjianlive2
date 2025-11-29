package okhttp3.internal.connection;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import okhttp3.Address;
import okhttp3.Call;
import okhttp3.CertificatePinner;
import okhttp3.EventListener;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.internal.Internal;
import okhttp3.internal.Util;
import okhttp3.internal.platform.Platform;
import okio.AsyncTimeout;

/* loaded from: classes3.dex */
public final class Transmitter {

    /* renamed from: a */
    public final OkHttpClient f41844a;

    /* renamed from: b */
    public final RealConnectionPool f41845b;

    /* renamed from: c */
    public final Call f41846c;

    /* renamed from: d */
    public final EventListener f41847d;

    /* renamed from: e */
    public final AsyncTimeout f41848e = new AsyncTimeout() { // from class: okhttp3.internal.connection.Transmitter.1
        @Override // okio.AsyncTimeout
        /* renamed from: j */
        public void mo2492j() {
            Transmitter.this.m2894c();
        }
    };

    /* renamed from: f */
    public Object f41849f;

    /* renamed from: g */
    public Request f41850g;

    /* renamed from: h */
    public ExchangeFinder f41851h;

    /* renamed from: i */
    public RealConnection f41852i;

    /* renamed from: j */
    public Exchange f41853j;

    /* renamed from: k */
    public boolean f41854k;

    /* renamed from: l */
    public boolean f41855l;

    /* renamed from: m */
    public boolean f41856m;

    /* renamed from: n */
    public boolean f41857n;

    /* renamed from: o */
    public boolean f41858o;

    /* loaded from: classes3.dex */
    static final class TransmitterReference extends WeakReference<Transmitter> {

        /* renamed from: a */
        public final Object f41859a;

        public TransmitterReference(Transmitter transmitter, Object obj) {
            super(transmitter);
            this.f41859a = obj;
        }
    }

    public Transmitter(OkHttpClient okHttpClient, Call call) {
        this.f41844a = okHttpClient;
        this.f41845b = Internal.f41690a.mo3081a(okHttpClient.m3207f());
        this.f41846c = call;
        this.f41847d = okHttpClient.m3202k().mo3321a(call);
        this.f41848e.mo2419a(okHttpClient.m3210c(), TimeUnit.MILLISECONDS);
    }

    /* renamed from: a */
    public void m2904a() {
        this.f41849f = Platform.m2614d().mo2630a("response.body().close()");
        this.f41847d.m3331b(this.f41846c);
    }

    /* renamed from: b */
    public final IOException m2895b(IOException iOException) {
        if (this.f41857n || !this.f41848e.m2557i()) {
            return iOException;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    /* renamed from: c */
    public void m2894c() {
        Exchange exchange;
        RealConnection realConnection;
        synchronized (this.f41845b) {
            this.f41856m = true;
            exchange = this.f41853j;
            if (this.f41851h == null || this.f41851h.m2957a() == null) {
                realConnection = this.f41852i;
            } else {
                realConnection = this.f41851h.m2957a();
            }
        }
        if (exchange != null) {
            exchange.m2977a();
        } else if (realConnection != null) {
            realConnection.m2934b();
        }
    }

    /* renamed from: d */
    public void m2893d() {
        synchronized (this.f41845b) {
            if (!this.f41858o) {
                this.f41853j = null;
            } else {
                throw new IllegalStateException();
            }
        }
    }

    /* renamed from: e */
    public boolean m2892e() {
        boolean z;
        synchronized (this.f41845b) {
            z = this.f41853j != null;
        }
        return z;
    }

    /* renamed from: f */
    public boolean m2891f() {
        boolean z;
        synchronized (this.f41845b) {
            z = this.f41856m;
        }
        return z;
    }

    /* renamed from: g */
    public Socket m2890g() {
        int i = 0;
        int size = this.f41852i.f41821p.size();
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (this.f41852i.f41821p.get(i).get() == this) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1) {
            RealConnection realConnection = this.f41852i;
            realConnection.f41821p.remove(i);
            this.f41852i = null;
            if (!realConnection.f41821p.isEmpty()) {
                return null;
            }
            realConnection.f41822q = System.nanoTime();
            if (this.f41845b.m2923a(realConnection)) {
                return realConnection.m2928h();
            }
            return null;
        }
        throw new IllegalStateException();
    }

    /* renamed from: h */
    public void m2889h() {
        if (!this.f41857n) {
            this.f41857n = true;
            this.f41848e.m2557i();
            return;
        }
        throw new IllegalStateException();
    }

    /* renamed from: i */
    public void m2888i() {
        this.f41848e.m2558h();
    }

    /* renamed from: a */
    public void m2899a(Request request) {
        Request request2 = this.f41850g;
        if (request2 != null) {
            if (Util.m3052a(request2.m3156g(), request.m3156g()) && this.f41851h.m2953b()) {
                return;
            }
            if (this.f41853j != null) {
                throw new IllegalStateException();
            } else if (this.f41851h != null) {
                m2902a((IOException) null, true);
                this.f41851h = null;
            }
        }
        this.f41850g = request;
        this.f41851h = new ExchangeFinder(this, this.f41845b, m2901a(request.m3156g()), this.f41846c, this.f41847d);
    }

    /* renamed from: b */
    public boolean m2896b() {
        return this.f41851h.m2952c() && this.f41851h.m2953b();
    }

    /* renamed from: a */
    public final Address m2901a(HttpUrl httpUrl) {
        CertificatePinner certificatePinner;
        HostnameVerifier hostnameVerifier;
        SSLSocketFactory sSLSocketFactory = null;
        if (httpUrl.m3263h()) {
            sSLSocketFactory = this.f41844a.m3215E();
            hostnameVerifier = this.f41844a.m3199n();
            certificatePinner = this.f41844a.m3209d();
        } else {
            hostnameVerifier = null;
            certificatePinner = null;
        }
        return new Address(httpUrl.m3264g(), httpUrl.m3260k(), this.f41844a.m3203j(), this.f41844a.m3216D(), sSLSocketFactory, hostnameVerifier, certificatePinner, this.f41844a.m3191v(), this.f41844a.m3192u(), this.f41844a.m3193t(), this.f41844a.m3206g(), this.f41844a.m3190w());
    }

    /* renamed from: a */
    public Exchange m2900a(Interceptor.Chain chain, boolean z) {
        synchronized (this.f41845b) {
            if (this.f41858o) {
                throw new IllegalStateException("released");
            } else if (this.f41853j != null) {
                throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
            }
        }
        Exchange exchange = new Exchange(this, this.f41846c, this.f41847d, this.f41851h, this.f41851h.m2954a(this.f41844a, chain, z));
        synchronized (this.f41845b) {
            this.f41853j = exchange;
            this.f41854k = false;
            this.f41855l = false;
        }
        return exchange;
    }

    /* renamed from: a */
    public void m2897a(RealConnection realConnection) {
        if (this.f41852i == null) {
            this.f41852i = realConnection;
            realConnection.f41821p.add(new TransmitterReference(this, this.f41849f));
            return;
        }
        throw new IllegalStateException();
    }

    /* renamed from: a */
    public IOException m2898a(Exchange exchange, boolean z, boolean z2, IOException iOException) {
        boolean z3;
        synchronized (this.f41845b) {
            if (exchange != this.f41853j) {
                return iOException;
            }
            boolean z4 = true;
            if (z) {
                z3 = !this.f41854k;
                this.f41854k = true;
            } else {
                z3 = false;
            }
            if (z2) {
                if (!this.f41855l) {
                    z3 = true;
                }
                this.f41855l = true;
            }
            if (!this.f41854k || !this.f41855l || !z3) {
                z4 = false;
            } else {
                this.f41853j.m2970b().f41818m++;
                this.f41853j = null;
            }
            return z4 ? m2902a(iOException, false) : iOException;
        }
    }

    /* renamed from: a */
    public IOException m2903a(IOException iOException) {
        synchronized (this.f41845b) {
            this.f41858o = true;
        }
        return m2902a(iOException, false);
    }

    /* renamed from: a */
    public final IOException m2902a(IOException iOException, boolean z) {
        RealConnection realConnection;
        Socket g;
        boolean z2;
        boolean z3;
        synchronized (this.f41845b) {
            if (z) {
                if (this.f41853j != null) {
                    throw new IllegalStateException("cannot release connection while it is in use");
                }
            }
            realConnection = this.f41852i;
            g = (this.f41852i == null || this.f41853j != null || (!z && !this.f41858o)) ? null : m2890g();
            if (this.f41852i != null) {
                realConnection = null;
            }
            z2 = true;
            z3 = this.f41858o && this.f41853j == null;
        }
        Util.m3058a(g);
        if (realConnection != null) {
            this.f41847d.m3328b(this.f41846c, realConnection);
        }
        if (z3) {
            if (iOException == null) {
                z2 = false;
            }
            iOException = m2895b(iOException);
            if (z2) {
                this.f41847d.m3343a(this.f41846c, iOException);
            } else {
                this.f41847d.m3345a(this.f41846c);
            }
        }
        return iOException;
    }
}
