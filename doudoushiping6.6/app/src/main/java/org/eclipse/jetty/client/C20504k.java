package org.eclipse.jetty.client;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.util.concurrent.atomic.AtomicInteger;
import org.eclipse.jetty.http.C20538h;
import org.eclipse.jetty.http.C20552k;
import org.eclipse.jetty.http.C20556n;
import org.eclipse.jetty.http.C20558p;
import org.eclipse.jetty.http.C20559q;
import org.eclipse.jetty.p561io.AbstractC20592e;
import org.eclipse.jetty.p561io.AbstractC20603m;
import org.eclipse.jetty.p561io.AbstractC20604n;
import org.eclipse.jetty.p561io.C20594f;
import org.eclipse.jetty.p561io.C20599j;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;
import org.eclipse.jetty.util.p579h.C20946e;

/* renamed from: org.eclipse.jetty.client.k */
/* loaded from: classes.dex */
public class C20504k {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    static final AbstractC20904e LOG = C20902d.m3444a(C20504k.class);
    public static final int STATUS_CANCELLED = 11;
    public static final int STATUS_CANCELLING = 10;
    public static final int STATUS_COMPLETED = 7;
    public static final int STATUS_EXCEPTED = 9;
    public static final int STATUS_EXPIRED = 8;
    public static final int STATUS_PARSING_CONTENT = 6;
    public static final int STATUS_PARSING_HEADERS = 5;
    public static final int STATUS_SENDING_REQUEST = 3;
    public static final int STATUS_START = 0;
    public static final int STATUS_WAITING_FOR_COMMIT = 2;
    public static final int STATUS_WAITING_FOR_CONNECTION = 1;
    public static final int STATUS_WAITING_FOR_RESPONSE = 4;
    private C20487b _address;
    private volatile AbstractC20473a _connection;
    boolean _onDone;
    boolean _onRequestCompleteDone;
    boolean _onResponseCompleteDone;
    private AbstractC20592e _requestContent;
    private InputStream _requestContentSource;
    private volatile C20946e.C20947a _timeoutTask;
    private String _uri;
    private String _method = "GET";
    private AbstractC20592e _scheme = C20556n.f63712c;
    private int _version = 11;
    private final C20538h _requestFields = new C20538h();
    private AtomicInteger _status = new AtomicInteger(0);
    private boolean _retryStatus = false;
    private boolean _configureListeners = true;
    private AbstractC20502i _listener = new C20508c();
    private C20487b _localAddress = null;
    private long _timeout = -1;
    private long _lastStateChange = System.currentTimeMillis();
    private long _sent = -1;
    private int _lastState = -1;
    private int _lastStatePeriod = -1;

    @Deprecated
    /* renamed from: org.eclipse.jetty.client.k$b */
    /* loaded from: classes.dex */
    public static class C20507b extends C20495f {
    }

    public static String toState(int i) {
        switch (i) {
            case 0:
                return "START";
            case 1:
                return "CONNECTING";
            case 2:
                return "CONNECTED";
            case 3:
                return "SENDING";
            case 4:
                return "WAITING";
            case 5:
                return "HEADERS";
            case 6:
                return "CONTENT";
            case 7:
                return "COMPLETED";
            case 8:
                return "EXPIRED";
            case 9:
                return "EXCEPTED";
            case 10:
                return "CANCELLING";
            case 11:
                return "CANCELLED";
            default:
                return "UNKNOWN";
        }
    }

    protected void onRequestCommitted() throws IOException {
    }

    protected void onRequestComplete() throws IOException {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onResponseComplete() throws IOException {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onResponseContent(AbstractC20592e eVar) throws IOException {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onResponseHeader(AbstractC20592e eVar, AbstractC20592e eVar2) throws IOException {
    }

    protected void onResponseHeaderComplete() throws IOException {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onResponseStatus(AbstractC20592e eVar, int i, AbstractC20592e eVar2) throws IOException {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC20603m onSwitchProtocol(AbstractC20604n nVar) throws IOException {
        return null;
    }

    protected void expire(C20500h hVar) {
        AbstractC20473a aVar = this._connection;
        if (getStatus() < 7) {
            setStatus(8);
        }
        hVar.m5869d(this);
        if (aVar != null) {
            aVar.mo5965b(this);
        }
    }

    public int getStatus() {
        return this._status.get();
    }

    @Deprecated
    public void waitForStatus(int i) throws InterruptedException {
        throw new UnsupportedOperationException();
    }

    public int waitForDone() throws InterruptedException {
        int i;
        synchronized (this) {
            while (!isDone()) {
                wait();
            }
            i = this._status.get();
        }
        return i;
    }

    public void reset() {
        synchronized (this) {
            this._timeoutTask = null;
            this._onRequestCompleteDone = false;
            this._onResponseCompleteDone = false;
            this._onDone = false;
            setStatus(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0123 A[ADDED_TO_REGION] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean setStatus(int r8) {
        /*
            Method dump skipped, instructions count: 490
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.client.C20504k.setStatus(int):boolean");
    }

    private boolean setStatusExpired(int i, int i2) {
        boolean compareAndSet = this._status.compareAndSet(i2, i);
        if (compareAndSet) {
            getEventListener().mo5847e();
        }
        return compareAndSet;
    }

    public boolean isDone() {
        boolean z;
        synchronized (this) {
            z = this._onDone;
        }
        return z;
    }

    @Deprecated
    public boolean isDone(int i) {
        return isDone();
    }

    public AbstractC20502i getEventListener() {
        return this._listener;
    }

    public void setEventListener(AbstractC20502i iVar) {
        this._listener = iVar;
    }

    public void setTimeout(long j) {
        this._timeout = j;
    }

    public long getTimeout() {
        return this._timeout;
    }

    public void setURL(String str) {
        setURI(URI.create(str));
    }

    public void setAddress(C20487b bVar) {
        this._address = bVar;
    }

    public C20487b getAddress() {
        return this._address;
    }

    public C20487b getLocalAddress() {
        return this._localAddress;
    }

    public void setScheme(AbstractC20592e eVar) {
        this._scheme = eVar;
    }

    public void setScheme(String str) {
        if (str == null) {
            return;
        }
        if ("http".equalsIgnoreCase(str)) {
            setScheme(C20556n.f63712c);
        } else if ("https".equalsIgnoreCase(str)) {
            setScheme(C20556n.f63713d);
        } else {
            setScheme(new C20599j(str));
        }
    }

    public AbstractC20592e getScheme() {
        return this._scheme;
    }

    public void setVersion(int i) {
        this._version = i;
    }

    public void setVersion(String str) {
        C20594f.C20595a a = C20559q.f63758g.m5432a(str);
        if (a == null) {
            this._version = 10;
        } else {
            this._version = a.m5422C();
        }
    }

    public int getVersion() {
        return this._version;
    }

    public void setMethod(String str) {
        this._method = str;
    }

    public String getMethod() {
        return this._method;
    }

    @Deprecated
    public String getURI() {
        return getRequestURI();
    }

    public String getRequestURI() {
        return this._uri;
    }

    @Deprecated
    public void setURI(String str) {
        setRequestURI(str);
    }

    public void setRequestURI(String str) {
        this._uri = str;
    }

    public void setURI(URI uri) {
        if (!uri.isAbsolute()) {
            throw new IllegalArgumentException("!Absolute URI: " + uri);
        } else if (!uri.isOpaque()) {
            if (LOG.mo3403b()) {
                LOG.mo3394c("URI = {}", uri.toASCIIString());
            }
            String scheme = uri.getScheme();
            int port = uri.getPort();
            if (port <= 0) {
                port = "https".equalsIgnoreCase(scheme) ? 443 : 80;
            }
            setScheme(scheme);
            setAddress(new C20487b(uri.getHost(), port));
            String h = new C20558p(uri).mo5611h();
            if (h == null) {
                h = "/";
            }
            setRequestURI(h);
        } else {
            throw new IllegalArgumentException("Opaque URI: " + uri);
        }
    }

    public void addRequestHeader(String str, String str2) {
        getRequestFields().m5707c(str, str2);
    }

    public void addRequestHeader(AbstractC20592e eVar, AbstractC20592e eVar2) {
        getRequestFields().m5711b(eVar, eVar2);
    }

    public void setRequestHeader(String str, String str2) {
        getRequestFields().m5714b(str, str2);
    }

    public void setRequestHeader(AbstractC20592e eVar, AbstractC20592e eVar2) {
        getRequestFields().m5719a(eVar, eVar2);
    }

    public void setRequestContentType(String str) {
        getRequestFields().m5720a(C20552k.f63547bP, str);
    }

    public C20538h getRequestFields() {
        return this._requestFields;
    }

    public void setRequestContent(AbstractC20592e eVar) {
        this._requestContent = eVar;
    }

    public void setRequestContentSource(InputStream inputStream) {
        this._requestContentSource = inputStream;
        InputStream inputStream2 = this._requestContentSource;
        if (inputStream2 != null && inputStream2.markSupported()) {
            this._requestContentSource.mark(Integer.MAX_VALUE);
        }
    }

    public InputStream getRequestContentSource() {
        return this._requestContentSource;
    }

    public AbstractC20592e getRequestContentChunk(AbstractC20592e eVar) throws IOException {
        synchronized (this) {
            if (this._requestContentSource != null) {
                if (eVar == null) {
                    eVar = new C20599j(8192);
                }
                int read = this._requestContentSource.read(eVar.mo5365A(), eVar.mo5437s(), eVar.mo5403x());
                if (read >= 0) {
                    eVar.mo5447f(eVar.mo5437s() + read);
                    return eVar;
                }
            }
            return null;
        }
    }

    public AbstractC20592e getRequestContent() {
        return this._requestContent;
    }

    public boolean getRetryStatus() {
        return this._retryStatus;
    }

    public void setRetryStatus(boolean z) {
        this._retryStatus = z;
    }

    public void cancel() {
        setStatus(10);
        abort();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void done() {
        synchronized (this) {
            disassociate();
            this._onDone = true;
            notifyAll();
        }
    }

    private void abort() {
        AbstractC20473a aVar = this._connection;
        try {
            if (aVar != null) {
                try {
                    aVar.m5994j();
                } catch (IOException e) {
                    LOG.mo3393c(e);
                }
            }
        } finally {
            disassociate();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void associate(AbstractC20473a aVar) {
        if (aVar.m5474q().mo5388m() != null) {
            this._localAddress = new C20487b(aVar.m5474q().mo5388m(), aVar.m5474q().mo5386o());
        }
        this._connection = aVar;
        if (getStatus() == 10) {
            abort();
        }
    }

    boolean isAssociated() {
        return this._connection != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC20473a disassociate() {
        AbstractC20473a aVar = this._connection;
        this._connection = null;
        if (getStatus() == 10) {
            setStatus(11);
        }
        return aVar;
    }

    public String toString() {
        String state = toState(getStatus());
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - this._lastStateChange;
        String format = this._lastState >= 0 ? String.format("%s@%x=%s//%s%s#%s(%dms)->%s(%dms)", getClass().getSimpleName(), Integer.valueOf(hashCode()), this._method, this._address, this._uri, toState(this._lastState), Integer.valueOf(this._lastStatePeriod), state, Long.valueOf(j)) : String.format("%s@%x=%s//%s%s#%s(%dms)", getClass().getSimpleName(), Integer.valueOf(hashCode()), this._method, this._address, this._uri, state, Long.valueOf(j));
        if (getStatus() < 3 || this._sent <= 0) {
            return format;
        }
        return format + "sent=" + (currentTimeMillis - this._sent) + "ms";
    }

    protected void onConnectionFailed(Throwable th) {
        AbstractC20904e eVar = LOG;
        eVar.mo3415a("CONNECTION FAILED " + this, th);
    }

    protected void onException(Throwable th) {
        AbstractC20904e eVar = LOG;
        eVar.mo3415a(C20902d.f65082a + this, th);
    }

    protected void onExpire() {
        AbstractC20904e eVar = LOG;
        eVar.mo3414a("EXPIRED " + this, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onRetry() throws IOException {
        InputStream inputStream = this._requestContentSource;
        if (inputStream == null) {
            return;
        }
        if (inputStream.markSupported()) {
            this._requestContent = null;
            this._requestContentSource.reset();
            return;
        }
        throw new IOException("Unsupported retry attempt");
    }

    public boolean configureListeners() {
        return this._configureListeners;
    }

    public void setConfigureListeners(boolean z) {
        this._configureListeners = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void scheduleTimeout(final C20500h hVar) {
        this._timeoutTask = new C20946e.C20947a() { // from class: org.eclipse.jetty.client.k.1
            @Override // org.eclipse.jetty.util.p579h.C20946e.C20947a
            /* renamed from: a */
            public void mo3124a() {
                C20504k.this.expire(hVar);
            }
        };
        C20496g a = hVar.m5891a();
        long timeout = getTimeout();
        if (timeout > 0) {
            a.m5937a(this._timeoutTask, timeout);
        } else {
            a.m5938a(this._timeoutTask);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void cancelTimeout(C20496g gVar) {
        C20946e.C20947a aVar = this._timeoutTask;
        if (aVar != null) {
            gVar.m5926c(aVar);
        }
        this._timeoutTask = null;
    }

    /* renamed from: org.eclipse.jetty.client.k$c */
    /* loaded from: classes.dex */
    private class C20508c implements AbstractC20502i {
        private C20508c() {
        }

        @Override // org.eclipse.jetty.client.AbstractC20502i
        /* renamed from: a */
        public void mo5846a(Throwable th) {
            try {
                C20504k.this.onConnectionFailed(th);
            } finally {
                C20504k.this.done();
            }
        }

        @Override // org.eclipse.jetty.client.AbstractC20502i
        /* renamed from: b */
        public void mo5842b(Throwable th) {
            try {
                C20504k.this.onException(th);
            } finally {
                C20504k.this.done();
            }
        }

        @Override // org.eclipse.jetty.client.AbstractC20502i
        /* renamed from: e */
        public void mo5847e() {
            try {
                C20504k.this.onExpire();
            } finally {
                C20504k.this.done();
            }
        }

        @Override // org.eclipse.jetty.client.AbstractC20502i
        /* renamed from: a */
        public void mo5850a() throws IOException {
            C20504k.this.onRequestCommitted();
        }

        @Override // org.eclipse.jetty.client.AbstractC20502i
        /* renamed from: b */
        public void mo5843b() throws IOException {
            try {
                C20504k.this.onRequestComplete();
                synchronized (C20504k.this) {
                    C20504k.this._onRequestCompleteDone = true;
                    C20504k.this._onDone |= C20504k.this._onResponseCompleteDone;
                    if (C20504k.this._onDone) {
                        C20504k.this.disassociate();
                    }
                    C20504k.this.notifyAll();
                }
            } catch (Throwable th) {
                synchronized (C20504k.this) {
                    C20504k.this._onRequestCompleteDone = true;
                    C20504k.this._onDone |= C20504k.this._onResponseCompleteDone;
                    if (C20504k.this._onDone) {
                        C20504k.this.disassociate();
                    }
                    C20504k.this.notifyAll();
                    throw th;
                }
            }
        }

        @Override // org.eclipse.jetty.client.AbstractC20502i
        /* renamed from: d */
        public void mo5841d() throws IOException {
            try {
                C20504k.this.onResponseComplete();
                synchronized (C20504k.this) {
                    C20504k.this._onResponseCompleteDone = true;
                    C20504k.this._onDone |= C20504k.this._onRequestCompleteDone;
                    if (C20504k.this._onDone) {
                        C20504k.this.disassociate();
                    }
                    C20504k.this.notifyAll();
                }
            } catch (Throwable th) {
                synchronized (C20504k.this) {
                    C20504k.this._onResponseCompleteDone = true;
                    C20504k.this._onDone |= C20504k.this._onRequestCompleteDone;
                    if (C20504k.this._onDone) {
                        C20504k.this.disassociate();
                    }
                    C20504k.this.notifyAll();
                    throw th;
                }
            }
        }

        @Override // org.eclipse.jetty.client.AbstractC20502i
        /* renamed from: a */
        public void mo5849a(AbstractC20592e eVar) throws IOException {
            C20504k.this.onResponseContent(eVar);
        }

        @Override // org.eclipse.jetty.client.AbstractC20502i
        /* renamed from: a */
        public void mo5844a(AbstractC20592e eVar, AbstractC20592e eVar2) throws IOException {
            C20504k.this.onResponseHeader(eVar, eVar2);
        }

        @Override // org.eclipse.jetty.client.AbstractC20502i
        /* renamed from: c */
        public void mo5848c() throws IOException {
            C20504k.this.onResponseHeaderComplete();
        }

        @Override // org.eclipse.jetty.client.AbstractC20502i
        /* renamed from: a */
        public void mo5845a(AbstractC20592e eVar, int i, AbstractC20592e eVar2) throws IOException {
            C20504k.this.onResponseStatus(eVar, i, eVar2);
        }

        @Override // org.eclipse.jetty.client.AbstractC20502i
        /* renamed from: f */
        public void mo5840f() {
            C20504k.this.setRetryStatus(true);
            try {
                C20504k.this.onRetry();
            } catch (IOException e) {
                C20504k.LOG.mo3393c(e);
            }
        }
    }

    @Deprecated
    /* renamed from: org.eclipse.jetty.client.k$a */
    /* loaded from: classes.dex */
    public static class C20506a extends C20494e {
        public C20506a(boolean z) {
            super(z);
        }
    }
}
