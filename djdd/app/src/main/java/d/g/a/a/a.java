package d.g.a.a;

import android.content.Context;
import android.os.Looper;
import android.util.Log;
import com.ali.auth.third.login.LoginConstants;
import com.duoduo.ui.widgets.KeyboardListenRelativeLayout;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PushbackInputStream;
import java.net.URI;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.zip.GZIPInputStream;
import org.apache.http.Header;
import org.apache.http.HeaderElement;
import org.apache.http.HttpEntity;
import org.apache.http.HttpException;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.HttpRequestInterceptor;
import org.apache.http.HttpResponse;
import org.apache.http.HttpResponseInterceptor;
import org.apache.http.HttpVersion;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.AuthState;
import org.apache.http.auth.Credentials;
import org.apache.http.auth.UsernamePasswordCredentials;
import org.apache.http.client.CookieStore;
import org.apache.http.client.CredentialsProvider;
import org.apache.http.client.HttpClient;
import org.apache.http.client.RedirectHandler;
import org.apache.http.client.methods.HttpDelete;
import org.apache.http.client.methods.HttpEntityEnclosingRequestBase;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpHead;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpPut;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.conn.params.ConnManagerParams;
import org.apache.http.conn.params.ConnPerRouteBean;
import org.apache.http.conn.scheme.PlainSocketFactory;
import org.apache.http.conn.scheme.Scheme;
import org.apache.http.conn.scheme.SchemeRegistry;
import org.apache.http.conn.ssl.SSLSocketFactory;
import org.apache.http.entity.HttpEntityWrapper;
import org.apache.http.impl.auth.BasicScheme;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpParams;
import org.apache.http.params.HttpProtocolParams;
import org.apache.http.protocol.BasicHttpContext;
import org.apache.http.protocol.HttpContext;
import org.apache.http.protocol.SyncBasicHttpContext;

/* compiled from: AsyncHttpClient.java */
/* loaded from: classes.dex */
public class a {
    public static final int DEFAULT_MAX_CONNECTIONS = 10;
    public static final int DEFAULT_MAX_RETRIES = 5;
    public static final int DEFAULT_RETRY_SLEEP_TIME_MILLIS = 1500;
    public static final int DEFAULT_SOCKET_BUFFER_SIZE = 8192;
    public static final int DEFAULT_SOCKET_TIMEOUT = 10000;
    public static final String ENCODING_GZIP = "gzip";
    public static final String HEADER_ACCEPT_ENCODING = "Accept-Encoding";
    public static final String LOG_TAG = "AsyncHttpClient";

    /* renamed from: a  reason: collision with root package name */
    private int f9377a;

    /* renamed from: b  reason: collision with root package name */
    private int f9378b;

    /* renamed from: c  reason: collision with root package name */
    private final DefaultHttpClient f9379c;

    /* renamed from: d  reason: collision with root package name */
    private final HttpContext f9380d;

    /* renamed from: e  reason: collision with root package name */
    private ExecutorService f9381e;

    /* renamed from: f  reason: collision with root package name */
    private final Map<Context, List<s>> f9382f;

    /* renamed from: g  reason: collision with root package name */
    private final Map<String, String> f9383g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f9384h;

    /* compiled from: AsyncHttpClient.java */
    /* renamed from: d.g.a.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0277a implements HttpRequestInterceptor {
        C0277a() {
        }

        public void process(HttpRequest httpRequest, HttpContext httpContext) {
            if (!httpRequest.containsHeader(a.HEADER_ACCEPT_ENCODING)) {
                httpRequest.addHeader(a.HEADER_ACCEPT_ENCODING, "gzip");
            }
            for (String str : a.this.f9383g.keySet()) {
                if (httpRequest.containsHeader(str)) {
                    Header firstHeader = httpRequest.getFirstHeader(str);
                    Log.d(a.LOG_TAG, String.format("Headers were overwritten! (%s | %s) overwrites (%s | %s)", str, a.this.f9383g.get(str), firstHeader.getName(), firstHeader.getValue()));
                }
                httpRequest.addHeader(str, (String) a.this.f9383g.get(str));
            }
        }
    }

    /* compiled from: AsyncHttpClient.java */
    /* loaded from: classes.dex */
    class b implements HttpResponseInterceptor {
        b() {
        }

        public void process(HttpResponse httpResponse, HttpContext httpContext) {
            Header contentEncoding;
            HttpEntity entity = httpResponse.getEntity();
            if (!(entity == null || (contentEncoding = entity.getContentEncoding()) == null)) {
                for (HeaderElement headerElement : contentEncoding.getElements()) {
                    if (headerElement.getName().equalsIgnoreCase("gzip")) {
                        httpResponse.setEntity(new e(entity));
                        return;
                    }
                }
            }
        }
    }

    /* compiled from: AsyncHttpClient.java */
    /* loaded from: classes.dex */
    class c implements HttpRequestInterceptor {
        c() {
        }

        public void process(HttpRequest httpRequest, HttpContext httpContext) throws HttpException, IOException {
            Credentials credentials;
            AuthState authState = (AuthState) httpContext.getAttribute("http.auth.target-scope");
            CredentialsProvider credentialsProvider = (CredentialsProvider) httpContext.getAttribute("http.auth.credentials-provider");
            HttpHost httpHost = (HttpHost) httpContext.getAttribute("http.target_host");
            if (authState.getAuthScheme() == null && (credentials = credentialsProvider.getCredentials(new AuthScope(httpHost.getHostName(), httpHost.getPort()))) != null) {
                authState.setAuthScheme(new BasicScheme());
                authState.setCredentials(credentials);
            }
        }
    }

    /* compiled from: AsyncHttpClient.java */
    /* loaded from: classes.dex */
    class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f9388a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f9389b;

        d(Context context, boolean z) {
            this.f9388a = context;
            this.f9389b = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            List<s> list = (List) a.this.f9382f.get(this.f9388a);
            if (list != null) {
                for (s sVar : list) {
                    sVar.a(this.f9389b);
                }
                a.this.f9382f.remove(this.f9388a);
            }
        }
    }

    /* compiled from: AsyncHttpClient.java */
    /* loaded from: classes.dex */
    private static class e extends HttpEntityWrapper {
        public e(HttpEntity httpEntity) {
            super(httpEntity);
        }

        public InputStream getContent() throws IOException {
            PushbackInputStream pushbackInputStream = new PushbackInputStream(((HttpEntityWrapper) this).wrappedEntity.getContent(), 2);
            return a.a(pushbackInputStream) ? new GZIPInputStream(pushbackInputStream) : pushbackInputStream;
        }

        public long getContentLength() {
            return -1L;
        }
    }

    public a() {
        this(false, 80, 443);
    }

    public HttpClient c() {
        return this.f9379c;
    }

    public HttpContext d() {
        return this.f9380d;
    }

    public int e() {
        return this.f9377a;
    }

    public ExecutorService f() {
        return this.f9381e;
    }

    public int g() {
        return this.f9378b;
    }

    public boolean h() {
        return this.f9384h;
    }

    public void i() {
        this.f9383g.clear();
    }

    public a(int i2) {
        this(false, i2, 443);
    }

    private static SchemeRegistry a(boolean z, int i2, int i3) {
        SSLSocketFactory sSLSocketFactory;
        if (z) {
            Log.d(LOG_TAG, "Beware! Using the fix is insecure, as it doesn't verify SSL certificates.");
        }
        if (i2 < 1) {
            i2 = 80;
            Log.d(LOG_TAG, "Invalid HTTP port number specified, defaulting to 80");
        }
        if (i3 < 1) {
            i3 = 443;
            Log.d(LOG_TAG, "Invalid HTTPS port number specified, defaulting to 443");
        }
        if (z) {
            sSLSocketFactory = o.b();
        } else {
            sSLSocketFactory = SSLSocketFactory.getSocketFactory();
        }
        SchemeRegistry schemeRegistry = new SchemeRegistry();
        schemeRegistry.register(new Scheme(e.a.a.d.c.b.SCHEME_HTTP_TAG, PlainSocketFactory.getSocketFactory(), i2));
        schemeRegistry.register(new Scheme(e.a.a.d.c.b.SCHEME_HTTPS_TAG, sSLSocketFactory, i3));
        return schemeRegistry;
    }

    public static void b(Class<?> cls) {
        if (cls != null) {
            v.a(cls);
        }
    }

    public void c(boolean z) {
        a(z, z, z);
    }

    public s d(String str, u uVar) {
        return c(null, str, null, uVar);
    }

    public s e(String str, u uVar) {
        return d(null, str, null, uVar);
    }

    public a(int i2, int i3) {
        this(false, i2, i3);
    }

    protected ExecutorService b() {
        return Executors.newCachedThreadPool();
    }

    public s c(String str, u uVar) {
        return b(null, str, null, uVar);
    }

    public s d(String str, t tVar, u uVar) {
        return d(null, str, tVar, uVar);
    }

    public a(boolean z, int i2, int i3) {
        this(a(z, i2, i3));
    }

    public void b(String str) {
        HttpProtocolParams.setUserAgent(this.f9379c.getParams(), str);
    }

    public s c(Context context, String str, u uVar) {
        return b(context, str, null, uVar);
    }

    public s d(Context context, String str, t tVar, u uVar) {
        return b(context, str, a(tVar, uVar), (String) null, uVar);
    }

    public a(SchemeRegistry schemeRegistry) {
        this.f9377a = 10;
        this.f9378b = 10000;
        this.f9384h = true;
        BasicHttpParams basicHttpParams = new BasicHttpParams();
        ConnManagerParams.setTimeout(basicHttpParams, this.f9378b);
        ConnManagerParams.setMaxConnectionsPerRoute(basicHttpParams, new ConnPerRouteBean(this.f9377a));
        ConnManagerParams.setMaxTotalConnections(basicHttpParams, 10);
        HttpConnectionParams.setSoTimeout(basicHttpParams, this.f9378b);
        HttpConnectionParams.setConnectionTimeout(basicHttpParams, this.f9378b);
        HttpConnectionParams.setTcpNoDelay(basicHttpParams, true);
        HttpConnectionParams.setSocketBufferSize(basicHttpParams, DEFAULT_SOCKET_BUFFER_SIZE);
        HttpProtocolParams.setVersion(basicHttpParams, HttpVersion.HTTP_1_1);
        ThreadSafeClientConnManager threadSafeClientConnManager = new ThreadSafeClientConnManager(basicHttpParams, schemeRegistry);
        this.f9381e = b();
        this.f9382f = Collections.synchronizedMap(new WeakHashMap());
        this.f9383g = new HashMap();
        this.f9380d = new SyncBasicHttpContext(new BasicHttpContext());
        this.f9379c = new DefaultHttpClient(threadSafeClientConnManager, basicHttpParams);
        this.f9379c.addRequestInterceptor(new C0277a());
        this.f9379c.addResponseInterceptor(new b());
        this.f9379c.addRequestInterceptor(new c(), 0);
        this.f9379c.setHttpRequestRetryHandler(new v(5, DEFAULT_RETRY_SLEEP_TIME_MILLIS));
    }

    public void b(int i2) {
        if (i2 < 1000) {
            i2 = 10000;
        }
        this.f9378b = i2;
        HttpParams params = this.f9379c.getParams();
        ConnManagerParams.setTimeout(params, this.f9378b);
        HttpConnectionParams.setSoTimeout(params, this.f9378b);
        HttpConnectionParams.setConnectionTimeout(params, this.f9378b);
    }

    public s c(Context context, String str, Header[] headerArr, t tVar, u uVar) {
        HttpHead httpHead = new HttpHead(a(this.f9384h, str, tVar));
        if (headerArr != null) {
            httpHead.setHeaders(headerArr);
        }
        return b(this.f9379c, this.f9380d, (HttpUriRequest) httpHead, (String) null, uVar, context);
    }

    public void d(boolean z) {
        this.f9384h = z;
    }

    public s c(String str, t tVar, u uVar) {
        return c(null, str, tVar, uVar);
    }

    public s c(Context context, String str, t tVar, u uVar) {
        return a(context, str, a(tVar, uVar), (String) null, uVar);
    }

    public static void a(Class<?> cls) {
        if (cls != null) {
            v.b(cls);
        }
    }

    public void b(String str, String str2) {
        a(str, str2, false);
    }

    public void a(CookieStore cookieStore) {
        this.f9380d.setAttribute("http.cookie-store", cookieStore);
    }

    public void b(boolean z) {
        if (z) {
            this.f9379c.addRequestInterceptor(new q(), 0);
        } else {
            this.f9379c.removeRequestInterceptorByClass(q.class);
        }
    }

    public void a(ExecutorService executorService) {
        this.f9381e = executorService;
    }

    public void a(boolean z, boolean z2, boolean z3) {
        this.f9379c.getParams().setBooleanParameter("http.protocol.reject-relative-redirect", !z2);
        this.f9379c.getParams().setBooleanParameter("http.protocol.allow-circular-redirects", z3);
        this.f9379c.setRedirectHandler(new n(z));
    }

    public s b(String str, t tVar, u uVar) {
        return b(null, str, tVar, uVar);
    }

    public s b(Context context, String str, t tVar, u uVar) {
        return b(this.f9379c, this.f9380d, (HttpUriRequest) new HttpHead(a(this.f9384h, str, tVar)), (String) null, uVar, context);
    }

    public s b(String str, u uVar) {
        return a((Context) null, str, (t) null, uVar);
    }

    public void a(boolean z, boolean z2) {
        a(z, z2, true);
    }

    public s b(Context context, String str, u uVar) {
        return a(context, str, (t) null, uVar);
    }

    public void a(RedirectHandler redirectHandler) {
        this.f9379c.setRedirectHandler(redirectHandler);
    }

    public s b(Context context, String str, Header[] headerArr, t tVar, u uVar) {
        HttpGet httpGet = new HttpGet(a(this.f9384h, str, tVar));
        if (headerArr != null) {
            httpGet.setHeaders(headerArr);
        }
        return b(this.f9379c, this.f9380d, (HttpUriRequest) httpGet, (String) null, uVar, context);
    }

    public void a(int i2) {
        if (i2 < 1) {
            i2 = 10;
        }
        this.f9377a = i2;
        ConnManagerParams.setMaxConnectionsPerRoute(this.f9379c.getParams(), new ConnPerRouteBean(this.f9377a));
    }

    public s b(Context context, String str, HttpEntity httpEntity, String str2, u uVar) {
        return b(this.f9379c, this.f9380d, (HttpUriRequest) a((HttpEntityEnclosingRequestBase) new HttpPut(URI.create(str).normalize()), httpEntity), str2, uVar, context);
    }

    public void a(String str, int i2) {
        this.f9379c.getParams().setParameter("http.route.default-proxy", new HttpHost(str, i2));
    }

    public s b(Context context, String str, Header[] headerArr, HttpEntity httpEntity, String str2, u uVar) {
        HttpEntityEnclosingRequestBase a2 = a((HttpEntityEnclosingRequestBase) new HttpPut(URI.create(str).normalize()), httpEntity);
        if (headerArr != null) {
            a2.setHeaders(headerArr);
        }
        return b(this.f9379c, this.f9380d, (HttpUriRequest) a2, str2, uVar, context);
    }

    public void a(String str, int i2, String str2, String str3) {
        this.f9379c.getCredentialsProvider().setCredentials(new AuthScope(str, i2), new UsernamePasswordCredentials(str2, str3));
        this.f9379c.getParams().setParameter("http.route.default-proxy", new HttpHost(str, i2));
    }

    protected s b(DefaultHttpClient defaultHttpClient, HttpContext httpContext, HttpUriRequest httpUriRequest, String str, u uVar, Context context) {
        if (httpUriRequest == null) {
            throw new IllegalArgumentException("HttpUriRequest must not be null");
        } else if (uVar == null) {
            throw new IllegalArgumentException("ResponseHandler must not be null");
        } else if (!uVar.b()) {
            if (str != null) {
                httpUriRequest.setHeader("Content-Type", str);
            }
            uVar.a(httpUriRequest.getAllHeaders());
            uVar.a(httpUriRequest.getURI());
            d.g.a.a.b a2 = a(defaultHttpClient, httpContext, httpUriRequest, str, uVar, context);
            this.f9381e.submit(a2);
            s sVar = new s(a2);
            if (context != null) {
                List<s> list = this.f9382f.get(context);
                if (list == null) {
                    list = new LinkedList<>();
                    this.f9382f.put(context, list);
                }
                if (uVar instanceof r) {
                    ((r) uVar).a(httpUriRequest);
                }
                list.add(sVar);
                Iterator<s> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next().c()) {
                        it.remove();
                    }
                }
            }
            return sVar;
        } else {
            throw new IllegalArgumentException("Synchronous ResponseHandler used in AsyncHttpClient. You should create your response handler in a looper thread or use SyncHttpClient instead.");
        }
    }

    public void a(SSLSocketFactory sSLSocketFactory) {
        this.f9379c.getConnectionManager().getSchemeRegistry().register(new Scheme(e.a.a.d.c.b.SCHEME_HTTPS_TAG, sSLSocketFactory, 443));
    }

    public void a(int i2, int i3) {
        this.f9379c.setHttpRequestRetryHandler(new v(i2, i3));
    }

    public void a(String str, String str2) {
        this.f9383g.put(str, str2);
    }

    public void a(String str) {
        this.f9383g.remove(str);
    }

    public void a(String str, String str2, boolean z) {
        a(str, str2, (AuthScope) null, z);
    }

    public void a(String str, String str2, AuthScope authScope) {
        a(str, str2, authScope, false);
    }

    public void a(String str, String str2, AuthScope authScope, boolean z) {
        UsernamePasswordCredentials usernamePasswordCredentials = new UsernamePasswordCredentials(str, str2);
        CredentialsProvider credentialsProvider = this.f9379c.getCredentialsProvider();
        if (authScope == null) {
            authScope = AuthScope.ANY;
        }
        credentialsProvider.setCredentials(authScope, usernamePasswordCredentials);
        b(z);
    }

    public void a() {
        this.f9379c.getCredentialsProvider().clear();
    }

    public void a(Context context, boolean z) {
        if (context == null) {
            Log.e(LOG_TAG, "Passed null Context to cancelRequests");
            return;
        }
        d dVar = new d(context, z);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            new Thread(dVar).start();
        } else {
            dVar.run();
        }
    }

    public void a(boolean z) {
        for (List<s> list : this.f9382f.values()) {
            if (list != null) {
                for (s sVar : list) {
                    sVar.a(z);
                }
            }
        }
        this.f9382f.clear();
    }

    public s a(String str, t tVar, u uVar) {
        return a((Context) null, str, tVar, uVar);
    }

    public s a(Context context, String str, t tVar, u uVar) {
        return b(this.f9379c, this.f9380d, (HttpUriRequest) new HttpGet(a(this.f9384h, str, tVar)), (String) null, uVar, context);
    }

    public s a(Context context, String str, HttpEntity httpEntity, String str2, u uVar) {
        return b(this.f9379c, this.f9380d, (HttpUriRequest) a((HttpEntityEnclosingRequestBase) new HttpPost(URI.create(str).normalize()), httpEntity), str2, uVar, context);
    }

    public s a(Context context, String str, Header[] headerArr, t tVar, String str2, u uVar) {
        HttpPost httpPost = new HttpPost(URI.create(str).normalize());
        if (tVar != null) {
            httpPost.setEntity(a(tVar, uVar));
        }
        if (headerArr != null) {
            httpPost.setHeaders(headerArr);
        }
        return b(this.f9379c, this.f9380d, (HttpUriRequest) httpPost, str2, uVar, context);
    }

    public s a(Context context, String str, Header[] headerArr, HttpEntity httpEntity, String str2, u uVar) {
        HttpEntityEnclosingRequestBase a2 = a((HttpEntityEnclosingRequestBase) new HttpPost(URI.create(str).normalize()), httpEntity);
        if (headerArr != null) {
            a2.setHeaders(headerArr);
        }
        return b(this.f9379c, this.f9380d, (HttpUriRequest) a2, str2, uVar, context);
    }

    public s a(String str, u uVar) {
        return a((Context) null, str, uVar);
    }

    public s a(Context context, String str, u uVar) {
        return b(this.f9379c, this.f9380d, (HttpUriRequest) new HttpDelete(URI.create(str).normalize()), (String) null, uVar, context);
    }

    public s a(Context context, String str, Header[] headerArr, u uVar) {
        HttpDelete httpDelete = new HttpDelete(URI.create(str).normalize());
        if (headerArr != null) {
            httpDelete.setHeaders(headerArr);
        }
        return b(this.f9379c, this.f9380d, (HttpUriRequest) httpDelete, (String) null, uVar, context);
    }

    public s a(Context context, String str, Header[] headerArr, t tVar, u uVar) {
        HttpDelete httpDelete = new HttpDelete(a(this.f9384h, str, tVar));
        if (headerArr != null) {
            httpDelete.setHeaders(headerArr);
        }
        return b(this.f9379c, this.f9380d, (HttpUriRequest) httpDelete, (String) null, uVar, context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public d.g.a.a.b a(DefaultHttpClient defaultHttpClient, HttpContext httpContext, HttpUriRequest httpUriRequest, String str, u uVar, Context context) {
        return new d.g.a.a.b(defaultHttpClient, httpContext, httpUriRequest, uVar);
    }

    public static String a(boolean z, String str, t tVar) {
        if (str == null) {
            return null;
        }
        if (z) {
            str = str.replace(" ", "%20");
        }
        if (tVar == null) {
            return str;
        }
        String trim = tVar.a().trim();
        if (trim.equals("")) {
            return str;
        }
        String str2 = "?";
        if (trim.equals(str2)) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        if (str.contains(str2)) {
            str2 = LoginConstants.AND;
        }
        sb.append(str2);
        String sb2 = sb.toString();
        return sb2 + trim;
    }

    public static boolean a(PushbackInputStream pushbackInputStream) throws IOException {
        if (pushbackInputStream == null) {
            return false;
        }
        byte[] bArr = new byte[2];
        int read = pushbackInputStream.read(bArr);
        pushbackInputStream.unread(bArr);
        return read == 2 && 35615 == ((bArr[0] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) | ((bArr[1] << 8) & 65280));
    }

    public static void a(InputStream inputStream) {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e2) {
                Log.w(LOG_TAG, "Cannot close input stream", e2);
            }
        }
    }

    public static void a(OutputStream outputStream) {
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException e2) {
                Log.w(LOG_TAG, "Cannot close output stream", e2);
            }
        }
    }

    private HttpEntity a(t tVar, u uVar) {
        if (tVar == null) {
            return null;
        }
        try {
            return tVar.a(uVar);
        } catch (IOException e2) {
            if (uVar != null) {
                uVar.a(0, null, null, e2);
                return null;
            }
            e2.printStackTrace();
            return null;
        }
    }

    private HttpEntityEnclosingRequestBase a(HttpEntityEnclosingRequestBase httpEntityEnclosingRequestBase, HttpEntity httpEntity) {
        if (httpEntity != null) {
            httpEntityEnclosingRequestBase.setEntity(httpEntity);
        }
        return httpEntityEnclosingRequestBase;
    }
}
