package com.amazonaws;

import com.amazonaws.auth.RegionAwareSigner;
import com.amazonaws.auth.Signer;
import com.amazonaws.auth.SignerFactory;
import com.amazonaws.handlers.RequestHandler;
import com.amazonaws.handlers.RequestHandler2;
import com.amazonaws.http.AmazonHttpClient;
import com.amazonaws.http.ExecutionContext;
import com.amazonaws.http.HttpClient;
import com.amazonaws.http.UrlHttpClient;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.metrics.AwsSdkMetrics;
import com.amazonaws.metrics.RequestMetricCollector;
import com.amazonaws.regions.Region;
import com.amazonaws.regions.Regions;
import com.amazonaws.util.AWSRequestMetrics;
import com.amazonaws.util.AwsHostNameUtils;
import com.amazonaws.util.Classes;
import com.amazonaws.util.StringUtils;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes2.dex */
public abstract class AmazonWebServiceClient {

    /* renamed from: a */
    public static final boolean f5867a = true;

    /* renamed from: h */
    private static final String f5868h = "Amazon";

    /* renamed from: i */
    private static final String f5869i = "AWS";

    /* renamed from: j */
    private static final Log f5870j = LogFactory.m65837a(AmazonWebServiceClient.class);

    /* renamed from: b */
    protected volatile URI f5871b;

    /* renamed from: c */
    protected ClientConfiguration f5872c;

    /* renamed from: d */
    protected AmazonHttpClient f5873d;

    /* renamed from: e */
    protected final List<RequestHandler2> f5874e;

    /* renamed from: f */
    protected int f5875f;

    /* renamed from: g */
    protected volatile String f5876g;

    /* renamed from: k */
    private volatile String f5877k;

    /* renamed from: l */
    private volatile Signer f5878l;

    /* renamed from: m */
    private volatile String f5879m;

    /* renamed from: n */
    private volatile Region f5880n;

    @Deprecated
    /* renamed from: a */
    protected void m66434a(String str, String str2) {
    }

    @Deprecated
    /* renamed from: a */
    protected void m66431a(URI uri) {
    }

    protected AmazonWebServiceClient(ClientConfiguration clientConfiguration) {
        this(clientConfiguration, new UrlHttpClient(clientConfiguration));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Deprecated
    public AmazonWebServiceClient(ClientConfiguration clientConfiguration, RequestMetricCollector requestMetricCollector) {
        this(clientConfiguration, new UrlHttpClient(clientConfiguration), null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AmazonWebServiceClient(ClientConfiguration clientConfiguration, HttpClient httpClient) {
        this.f5872c = clientConfiguration;
        this.f5873d = new AmazonHttpClient(clientConfiguration, httpClient);
        this.f5874e = new CopyOnWriteArrayList();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Deprecated
    public AmazonWebServiceClient(ClientConfiguration clientConfiguration, HttpClient httpClient, RequestMetricCollector requestMetricCollector) {
        this.f5872c = clientConfiguration;
        this.f5873d = new AmazonHttpClient(clientConfiguration, httpClient, requestMetricCollector);
        this.f5874e = new CopyOnWriteArrayList();
    }

    /* renamed from: f_ */
    protected Signer m66418f_() {
        return this.f5878l;
    }

    /* renamed from: a */
    public void mo63509a(String str) {
        URI d = m66421d(str);
        Signer a = m66430a(d, this.f5877k, false);
        synchronized (this) {
            this.f5871b = d;
            this.f5878l = a;
        }
    }

    /* renamed from: j_ */
    public String m66412j_() {
        String uri;
        synchronized (this) {
            uri = this.f5871b.toString();
        }
        return uri;
    }

    /* renamed from: c */
    public String m66422c() {
        return this.f5876g;
    }

    /* renamed from: d */
    private URI m66421d(String str) {
        if (!str.contains("://")) {
            str = this.f5872c.m66399a().toString() + "://" + str;
        }
        try {
            return new URI(str);
        } catch (URISyntaxException e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Deprecated
    /* renamed from: a */
    public void m66433a(String str, String str2, String str3) {
        URI d = m66421d(str);
        Signer a = m66432a(str2, str3, str3, true);
        synchronized (this) {
            this.f5878l = a;
            this.f5871b = d;
            this.f5877k = str3;
        }
    }

    /* renamed from: b */
    public Signer m66424b(URI uri) {
        return m66430a(uri, this.f5877k, true);
    }

    /* renamed from: a */
    private Signer m66430a(URI uri, String str, boolean z) {
        if (uri != null) {
            String m = m66409m();
            return m66432a(m, AwsHostNameUtils.m61991a(uri.getHost(), m), str, z);
        }
        throw new IllegalArgumentException("Endpoint is not set. Use setEndpoint to set an endpoint before performing any request.");
    }

    /* renamed from: a */
    private Signer m66432a(String str, String str2, String str3, boolean z) {
        Signer signer;
        String q = this.f5872c.m66341q();
        if (q == null) {
            signer = SignerFactory.m66151a(str, str2);
        } else {
            signer = SignerFactory.m66150b(q, str);
        }
        if (signer instanceof RegionAwareSigner) {
            RegionAwareSigner regionAwareSigner = (RegionAwareSigner) signer;
            if (str3 != null) {
                regionAwareSigner.mo66168b(str3);
            } else if (str2 != null && z) {
                regionAwareSigner.mo66168b(str2);
            }
        }
        synchronized (this) {
            this.f5880n = Region.m64597a(str2);
        }
        return signer;
    }

    /* renamed from: a */
    public void mo63583a(Region region) {
        String str;
        if (region != null) {
            String m = m66409m();
            if (region.m64593c(m)) {
                str = region.m64595b(m);
                int indexOf = str.indexOf("://");
                if (indexOf >= 0) {
                    str = str.substring(indexOf + 3);
                }
            } else {
                str = String.format("%s.%s.%s", m66422c(), region.m64600a(), region.m64596b());
            }
            URI d = m66421d(str);
            Signer a = m66432a(m, region.m64600a(), this.f5877k, false);
            synchronized (this) {
                this.f5871b = d;
                this.f5878l = a;
            }
            return;
        }
        throw new IllegalArgumentException("No region provided");
    }

    /* renamed from: i_ */
    public Regions m66414i_() {
        Regions fromName;
        synchronized (this) {
            fromName = Regions.fromName(this.f5880n.m64600a());
        }
        return fromName;
    }

    @Deprecated
    /* renamed from: a */
    public void m66440a(ClientConfiguration clientConfiguration) {
        RequestMetricCollector requestMetricCollector;
        AmazonHttpClient amazonHttpClient = this.f5873d;
        if (amazonHttpClient != null) {
            requestMetricCollector = amazonHttpClient.m65990b();
            amazonHttpClient.m66007a();
        } else {
            requestMetricCollector = null;
        }
        this.f5872c = clientConfiguration;
        this.f5873d = new AmazonHttpClient(clientConfiguration, requestMetricCollector);
    }

    /* renamed from: e */
    public void mo63388e() {
        this.f5873d.m66007a();
    }

    @Deprecated
    /* renamed from: a */
    public void m66437a(RequestHandler requestHandler) {
        this.f5874e.add(RequestHandler2.m66011a(requestHandler));
    }

    /* renamed from: a */
    public void m66438a(RequestHandler2 requestHandler2) {
        this.f5874e.add(requestHandler2);
    }

    @Deprecated
    /* renamed from: b */
    public void m66425b(RequestHandler requestHandler) {
        this.f5874e.remove(RequestHandler2.m66011a(requestHandler));
    }

    /* renamed from: b */
    public void m66426b(RequestHandler2 requestHandler2) {
        this.f5874e.remove(requestHandler2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public ExecutionContext mo63605a(AmazonWebServiceRequest amazonWebServiceRequest) {
        return new ExecutionContext(this.f5874e, m66420d_(amazonWebServiceRequest) || m66417g(), this);
    }

    /* renamed from: a */
    protected final ExecutionContext m66439a(Request<?> request) {
        return mo63605a(request.mo66336a());
    }

    @Deprecated
    /* renamed from: f */
    protected final ExecutionContext m66419f() {
        return new ExecutionContext(this.f5874e, m66407o() || m66417g(), this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Deprecated
    /* renamed from: g */
    public static boolean m66417g() {
        return System.getProperty(SDKGlobalConfiguration.f5940i) != null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Deprecated
    /* renamed from: d_ */
    public final boolean m66420d_(AmazonWebServiceRequest amazonWebServiceRequest) {
        RequestMetricCollector requestMetricCollector = amazonWebServiceRequest.getRequestMetricCollector();
        if (requestMetricCollector == null || !requestMetricCollector.mo65810a()) {
            return m66407o();
        }
        return true;
    }

    @Deprecated
    /* renamed from: o */
    private boolean m66407o() {
        RequestMetricCollector j = m66413j();
        return j != null && j.mo65810a();
    }

    /* renamed from: a */
    public void m66441a(int i) {
        this.f5875f = i;
    }

    /* renamed from: b */
    public AmazonWebServiceClient m66428b(int i) {
        m66441a(i);
        return this;
    }

    /* renamed from: h */
    public int m66416h() {
        return this.f5875f;
    }

    @Deprecated
    /* renamed from: i */
    public RequestMetricCollector m66415i() {
        return this.f5873d.m65990b();
    }

    @Deprecated
    /* renamed from: j */
    protected RequestMetricCollector m66413j() {
        RequestMetricCollector b = this.f5873d.m65990b();
        return b == null ? AwsSdkMetrics.getRequestMetricCollector() : b;
    }

    @Deprecated
    /* renamed from: b */
    protected final RequestMetricCollector m66427b(Request<?> request) {
        RequestMetricCollector requestMetricCollector = request.mo66336a().getRequestMetricCollector();
        if (requestMetricCollector != null) {
            return requestMetricCollector;
        }
        RequestMetricCollector i = m66415i();
        return i == null ? AwsSdkMetrics.getRequestMetricCollector() : i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Deprecated
    /* renamed from: a */
    public final void m66436a(AWSRequestMetrics aWSRequestMetrics, Request<?> request, Response<?> response) {
        m66435a(aWSRequestMetrics, request, response, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Deprecated
    /* renamed from: a */
    public final void m66435a(AWSRequestMetrics aWSRequestMetrics, Request<?> request, Response<?> response, boolean z) {
        if (request != null) {
            aWSRequestMetrics.mo62007b(AWSRequestMetrics.Field.ClientExecuteTime);
            aWSRequestMetrics.m62016a().mo61852q();
            m66427b(request).mo65809a(request, response);
        }
        if (z) {
            aWSRequestMetrics.mo62005c();
        }
    }

    @Deprecated
    /* renamed from: k */
    protected String m66411k() {
        return m66409m();
    }

    /* renamed from: l */
    public String m66410l() {
        return m66409m();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: m */
    public String m66409m() {
        if (this.f5879m == null) {
            synchronized (this) {
                if (this.f5879m == null) {
                    this.f5879m = m66406p();
                    return this.f5879m;
                }
            }
        }
        return this.f5879m;
    }

    /* renamed from: a_ */
    public final void m66429a_(String str) {
        this.f5879m = str;
    }

    /* renamed from: p */
    private String m66406p() {
        int i;
        String simpleName = Classes.childClassOf(AmazonWebServiceClient.class, this).getSimpleName();
        String serviceName = ServiceNameFactory.getServiceName(simpleName);
        if (serviceName != null) {
            return serviceName;
        }
        int indexOf = simpleName.indexOf("JavaClient");
        if (indexOf == -1 && (indexOf = simpleName.indexOf("Client")) == -1) {
            throw new IllegalStateException("Unrecognized suffix for the AWS http client class name " + simpleName);
        }
        int indexOf2 = simpleName.indexOf(f5868h);
        if (indexOf2 == -1) {
            indexOf2 = simpleName.indexOf(f5869i);
            if (indexOf2 != -1) {
                i = 3;
            } else {
                throw new IllegalStateException("Unrecognized prefix for the AWS http client class name " + simpleName);
            }
        } else {
            i = 6;
        }
        if (indexOf2 < indexOf) {
            return StringUtils.m61888d(simpleName.substring(indexOf2 + i, indexOf));
        }
        throw new IllegalStateException("Unrecognized AWS http client class name " + simpleName);
    }

    /* renamed from: n */
    public final String m66408n() {
        return this.f5877k;
    }

    /* renamed from: b_ */
    public final void m66423b_(String str) {
        Signer a = m66430a(this.f5871b, str, true);
        synchronized (this) {
            this.f5878l = a;
            this.f5877k = str;
        }
    }
}
