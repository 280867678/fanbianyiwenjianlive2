package d.c.b.a.e;

import a.b.a.h0;
import a.b.a.i;
import a.b.a.t;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import d.c.b.a.e.p;
import d.c.b.a.e.r;
import d.c.b.a.g.b;
import d.c.b.a.g.e;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Collections;
import java.util.Map;

/* compiled from: Request.java */
/* loaded from: classes.dex */
public abstract class c<T> implements Comparable<c<T>> {
    public static final int METHOD_DELETE = 3;
    public static final int METHOD_DEPRECATED_GET_OR_POST = -1;
    public static final int METHOD_GET = 0;
    public static final int METHOD_HEAD = 4;
    public static final int METHOD_OPTIONS = 5;
    public static final int METHOD_PATCH = 7;
    public static final int METHOD_POST = 1;
    public static final int METHOD_PUT = 2;
    public static final int METHOD_TRACE = 6;
    @h0
    @t("mLock")

    /* renamed from: a  reason: collision with root package name */
    protected p.a<T> f7373a;

    /* renamed from: b  reason: collision with root package name */
    protected Handler f7374b;

    /* renamed from: c  reason: collision with root package name */
    private final r.a f7375c;

    /* renamed from: d  reason: collision with root package name */
    private final int f7376d;

    /* renamed from: e  reason: collision with root package name */
    private final String f7377e;

    /* renamed from: f  reason: collision with root package name */
    private String f7378f;

    /* renamed from: g  reason: collision with root package name */
    private final int f7379g;

    /* renamed from: h  reason: collision with root package name */
    private final Object f7380h;

    /* renamed from: i  reason: collision with root package name */
    private Integer f7381i;

    /* renamed from: j  reason: collision with root package name */
    private o f7382j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f7383k;
    @t("mLock")
    private boolean l;
    @t("mLock")
    private boolean m;
    private boolean n;
    private e o;
    private b.a p;
    private Object q;
    private long r;
    private long s;
    private boolean t;
    @t("mLock")
    private b u;

    /* compiled from: Request.java */
    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f7384a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ long f7385b;

        a(String str, long j2) {
            this.f7384a = str;
            this.f7385b = j2;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.f7375c.a(this.f7384a, this.f7385b);
            c.this.f7375c.a(c.this.toString());
        }
    }

    /* compiled from: Request.java */
    /* loaded from: classes.dex */
    interface b {
        void a(c<?> cVar);

        void a(c<?> cVar, p<?> pVar);
    }

    /* compiled from: Request.java */
    /* renamed from: d.c.b.a.e.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public enum EnumC0190c {
        LOW,
        NORMAL,
        HIGH,
        IMMEDIATE
    }

    @Deprecated
    public c(String str, p.a aVar) {
        this(-1, str, aVar);
    }

    private static int b(String str) {
        Uri parse;
        String host;
        if (TextUtils.isEmpty(str) || (parse = Uri.parse(str)) == null || (host = parse.getHost()) == null) {
            return 0;
        }
        return host.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract p<T> a(m mVar);

    /* JADX INFO: Access modifiers changed from: protected */
    public d.c.b.a.f.a a(d.c.b.a.f.a aVar) {
        return aVar;
    }

    protected void a(long j2, long j3) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void a(p<T> pVar);

    public void addMarker(String str) {
        if (r.a.f7471a) {
            this.f7375c.a(str, Thread.currentThread().getId());
        }
    }

    public void build(o oVar) {
        if (oVar != null) {
            oVar.a(this);
        }
    }

    protected Map<String, String> c() throws d.c.b.a.f.b {
        return null;
    }

    @i
    public void cancel() {
        synchronized (this.f7380h) {
            this.l = true;
            this.f7373a = null;
        }
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return compareTo((c) ((c) obj));
    }

    protected String d() {
        return "UTF-8";
    }

    public void deliverError(p<T> pVar) {
        p.a<T> aVar;
        synchronized (this.f7380h) {
            aVar = this.f7373a;
        }
        if (aVar != null) {
            aVar.b(pVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e() {
        b bVar;
        synchronized (this.f7380h) {
            bVar = this.u;
        }
        if (bVar != null) {
            bVar.a(this);
        }
    }

    @h0
    public p.a getBaseListener() {
        p.a<T> aVar;
        synchronized (this.f7380h) {
            aVar = this.f7373a;
        }
        return aVar;
    }

    public byte[] getBody() throws d.c.b.a.f.b {
        Map<String, String> c2 = c();
        if (c2 == null || c2.size() <= 0) {
            return null;
        }
        return a(c2, d());
    }

    public String getBodyContentType() {
        return "application/x-www-form-urlencoded; charset=" + d();
    }

    public b.a getCacheEntry() {
        return this.p;
    }

    public String getCacheKey() {
        String url = getUrl();
        int method = getMethod();
        if (method == 0 || method == -1) {
            return url;
        }
        return Integer.toString(method) + '-' + url;
    }

    public Map<String, String> getHeaders() throws d.c.b.a.f.b {
        return Collections.emptyMap();
    }

    public int getMethod() {
        return this.f7376d;
    }

    public long getNetDuration() {
        return this.s;
    }

    @Deprecated
    public byte[] getPostBody() throws d.c.b.a.f.b {
        Map<String, String> a2 = a();
        if (a2 == null || a2.size() <= 0) {
            return null;
        }
        return a(a2, b());
    }

    public EnumC0190c getPriority() {
        return EnumC0190c.NORMAL;
    }

    public final o getRequestQueue() {
        return this.f7382j;
    }

    public e getRetryPolicy() {
        return this.o;
    }

    public final int getSequence() {
        Integer num = this.f7381i;
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("getSequence called before setSequence");
    }

    public long getStartTime() {
        return this.r;
    }

    public Object getTag() {
        return this.q;
    }

    public final int getTimeoutMs() {
        return getRetryPolicy().a();
    }

    public int getTrafficStatsTag() {
        return this.f7379g;
    }

    public String getUrl() {
        return this.f7377e;
    }

    public String getUserAgent() {
        return this.f7378f;
    }

    public boolean hasHadResponseDelivered() {
        boolean z;
        synchronized (this.f7380h) {
            z = this.m;
        }
        return z;
    }

    public boolean isCanceled() {
        boolean z;
        synchronized (this.f7380h) {
            z = this.l;
        }
        return z;
    }

    public boolean isResponseOnMain() {
        return this.t;
    }

    public void markDelivered() {
        synchronized (this.f7380h) {
            this.m = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c<?> setCacheEntry(b.a aVar) {
        this.p = aVar;
        return this;
    }

    public void setNetDuration(long j2) {
        this.s = j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c<?> setRequestQueue(o oVar) {
        this.f7382j = oVar;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c<?> setResponseOnMain(boolean z) {
        this.t = z;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c<?> setRetryPolicy(e eVar) {
        this.o = eVar;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final c<?> setSequence(int i2) {
        this.f7381i = Integer.valueOf(i2);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final c<?> setShouldCache(boolean z) {
        this.f7383k = z;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final c<?> setShouldRetryServerErrors(boolean z) {
        this.n = z;
        return this;
    }

    public void setStartTime() {
        this.r = SystemClock.elapsedRealtime();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c<?> setTag(Object obj) {
        this.q = obj;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c<?> setUserAgent(String str) {
        this.f7378f = str;
        return this;
    }

    public final boolean shouldCache() {
        return this.f7383k;
    }

    public final boolean shouldRetryServerErrors() {
        return this.n;
    }

    public String toString() {
        String str = "0x" + Integer.toHexString(getTrafficStatsTag());
        StringBuilder sb = new StringBuilder();
        sb.append(isCanceled() ? "[X] " : "[ ] ");
        sb.append(getUrl());
        sb.append(" ");
        sb.append(str);
        sb.append(" ");
        sb.append(getPriority());
        sb.append(" ");
        sb.append(this.f7381i);
        return sb.toString();
    }

    public c(int i2, String str, @h0 p.a aVar) {
        this.f7375c = r.a.f7471a ? new r.a() : null;
        this.f7378f = "VADNetAgent/0";
        this.f7380h = new Object();
        this.f7383k = true;
        this.l = false;
        this.m = false;
        this.n = false;
        this.p = null;
        this.r = 0L;
        this.s = 0L;
        this.t = true;
        this.f7374b = new Handler(Looper.getMainLooper());
        this.f7376d = i2;
        this.f7377e = str;
        this.f7373a = aVar;
        setRetryPolicy(new h());
        this.f7379g = b(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str) {
        o oVar = this.f7382j;
        if (oVar != null) {
            oVar.b(this);
        }
        if (r.a.f7471a) {
            long id = Thread.currentThread().getId();
            if (Looper.myLooper() != Looper.getMainLooper()) {
                this.f7374b.post(new a(str, id));
                return;
            }
            this.f7375c.a(str, id);
            this.f7375c.a(toString());
        }
    }

    public int compareTo(c<T> cVar) {
        EnumC0190c priority = getPriority();
        EnumC0190c priority2 = cVar.getPriority();
        return priority == priority2 ? this.f7381i.intValue() - cVar.f7381i.intValue() : priority2.ordinal() - priority.ordinal();
    }

    @Deprecated
    protected String b() {
        return d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(p<?> pVar) {
        b bVar;
        synchronized (this.f7380h) {
            bVar = this.u;
        }
        if (bVar != null) {
            bVar.a(this, pVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(int i2) {
        o oVar = this.f7382j;
        if (oVar != null) {
            oVar.a(this, i2);
        }
    }

    @Deprecated
    protected Map<String, String> a() throws d.c.b.a.f.b {
        return c();
    }

    private byte[] a(Map<String, String> map, String str) {
        StringBuilder sb = new StringBuilder();
        try {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getKey() == null || entry.getValue() == null) {
                    throw new IllegalArgumentException(String.format("Request#getParams() or Request#getPostParams() returned a map containing a null key or value: (%s, %s). All keys and values must be non-null.", entry.getKey(), entry.getValue()));
                }
                sb.append(URLEncoder.encode(entry.getKey(), str));
                sb.append('=');
                sb.append(URLEncoder.encode(entry.getValue(), str));
                sb.append('&');
            }
            return sb.toString().getBytes(str);
        } catch (UnsupportedEncodingException e2) {
            throw new RuntimeException("Encoding not supported: " + str, e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(b bVar) {
        synchronized (this.f7380h) {
            this.u = bVar;
        }
    }
}
