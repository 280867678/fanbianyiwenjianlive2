package p067e.p068a;

import com.amazonaws.ServiceNameFactory;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.metrics.AwsSdkMetrics;
import com.amazonaws.util.AWSRequestMetrics;
import com.amazonaws.util.Classes;
import com.tencent.cos.xml.BeaconService;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p067e.p068a.p069j.RegionAwareSigner;
import p067e.p068a.p069j.Signer;
import p067e.p068a.p069j.SignerFactory;
import p067e.p068a.p071l.RequestHandler2;
import p067e.p068a.p072m.AmazonHttpClient;
import p067e.p068a.p072m.HttpClient;
import p067e.p068a.p076p.RequestMetricCollector;
import p067e.p068a.p087s.Region;
import p067e.p068a.p097w.AwsHostNameUtils;
import p067e.p068a.p097w.StringUtils;

/* renamed from: e.a.a */
/* loaded from: classes.dex */
public abstract class AmazonWebServiceClient {

    /* renamed from: a */
    public volatile URI f11723a;

    /* renamed from: b */
    public volatile String f11724b;

    /* renamed from: c */
    public ClientConfiguration f11725c;

    /* renamed from: d */
    public AmazonHttpClient f11726d;

    /* renamed from: e */
    public final List<RequestHandler2> f11727e = new CopyOnWriteArrayList();

    /* renamed from: f */
    public int f11728f;

    /* renamed from: g */
    public volatile String f11729g;

    /* renamed from: h */
    public volatile String f11730h;

    static {
        LogFactory.m21444a(AmazonWebServiceClient.class);
    }

    public AmazonWebServiceClient(ClientConfiguration dVar, HttpClient cVar) {
        this.f11725c = dVar;
        this.f11726d = new AmazonHttpClient(dVar, cVar);
    }

    @Deprecated
    /* renamed from: h */
    public static boolean m11007h() {
        return System.getProperty("com.amazonaws.sdk.enableRuntimeProfiling") != null;
    }

    /* renamed from: a */
    public void mo10629a(String str) {
        URI b = m11013b(str);
        m11015a(b, this.f11724b, false);
        synchronized (this) {
            this.f11723a = b;
        }
    }

    /* renamed from: b */
    public String m11014b() {
        return this.f11730h;
    }

    @Deprecated
    /* renamed from: c */
    public RequestMetricCollector m11012c() {
        return this.f11726d.m10871a();
    }

    /* renamed from: d */
    public String m11011d() {
        if (this.f11729g == null) {
            synchronized (this) {
                if (this.f11729g == null) {
                    this.f11729g = m11022a();
                    return this.f11729g;
                }
            }
        }
        return this.f11729g;
    }

    /* renamed from: e */
    public final String m11010e() {
        return this.f11724b;
    }

    @Deprecated
    /* renamed from: f */
    public final boolean m11009f() {
        RequestMetricCollector g = m11008g();
        return g != null && g.mo10769a();
    }

    @Deprecated
    /* renamed from: g */
    public RequestMetricCollector m11008g() {
        RequestMetricCollector a = this.f11726d.m10871a();
        return a == null ? AwsSdkMetrics.getRequestMetricCollector() : a;
    }

    /* renamed from: b */
    public final URI m11013b(String str) {
        if (!str.contains("://")) {
            str = this.f11725c.m10997c().toString() + "://" + str;
        }
        try {
            return new URI(str);
        } catch (URISyntaxException e) {
            throw new IllegalArgumentException(e);
        }
    }

    /* renamed from: a */
    public Signer m11016a(URI uri) {
        return m11015a(uri, this.f11724b, true);
    }

    /* renamed from: a */
    public final Signer m11015a(URI uri, String str, boolean z) {
        if (uri != null) {
            String d = m11011d();
            return m11017a(d, AwsHostNameUtils.m10510a(uri.getHost(), d), str, z);
        }
        throw new IllegalArgumentException("Endpoint is not set. Use setEndpoint to set an endpoint before performing any request.");
    }

    /* renamed from: a */
    public final Signer m11017a(String str, String str2, String str3, boolean z) {
        Signer uVar;
        String e = this.f11725c.m10993e();
        if (e == null) {
            uVar = SignerFactory.m10896b(str, str2);
        } else {
            uVar = SignerFactory.m10895c(e, str);
        }
        if (uVar instanceof RegionAwareSigner) {
            RegionAwareSigner sVar = (RegionAwareSigner) uVar;
            if (str3 != null) {
                sVar.mo10900b(str3);
            } else if (str2 != null && z) {
                sVar.mo10900b(str2);
            }
        }
        synchronized (this) {
            Region.m10664c(str2);
        }
        return uVar;
    }

    /* renamed from: a */
    public void mo10631a(Region aVar) {
        String str;
        if (aVar != null) {
            String d = m11011d();
            if (aVar.m10666b(d)) {
                str = aVar.m10668a(d);
                int indexOf = str.indexOf("://");
                if (indexOf >= 0) {
                    str = str.substring(indexOf + 3);
                }
            } else {
                str = String.format("%s.%s.%s", m11014b(), aVar.m10663d(), aVar.m10669a());
            }
            URI b = m11013b(str);
            m11017a(d, aVar.m10663d(), this.f11724b, false);
            synchronized (this) {
                this.f11723a = b;
            }
            return;
        }
        throw new IllegalArgumentException("No region provided");
    }

    @Deprecated
    /* renamed from: a */
    public final boolean m11019a(AmazonWebServiceRequest bVar) {
        RequestMetricCollector requestMetricCollector = bVar.getRequestMetricCollector();
        if (requestMetricCollector == null || !requestMetricCollector.mo10769a()) {
            return m11009f();
        }
        return true;
    }

    @Deprecated
    /* renamed from: a */
    public final RequestMetricCollector m11018a(Request<?> fVar) {
        RequestMetricCollector requestMetricCollector = fVar.mo10973d().getRequestMetricCollector();
        if (requestMetricCollector != null) {
            return requestMetricCollector;
        }
        RequestMetricCollector c = m11012c();
        return c == null ? AwsSdkMetrics.getRequestMetricCollector() : c;
    }

    @Deprecated
    /* renamed from: a */
    public final void m11021a(AWSRequestMetrics aWSRequestMetrics, Request<?> fVar, Response<?> gVar) {
        m11020a(aWSRequestMetrics, fVar, gVar, false);
    }

    @Deprecated
    /* renamed from: a */
    public final void m11020a(AWSRequestMetrics aWSRequestMetrics, Request<?> fVar, Response<?> gVar, boolean z) {
        if (fVar != null) {
            aWSRequestMetrics.mo10523a(AWSRequestMetrics.Field.ClientExecuteTime);
            aWSRequestMetrics.m21375a().mo10448a();
            m11018a(fVar).mo10768a(fVar, gVar);
        }
        if (z) {
            aWSRequestMetrics.mo10516b();
        }
    }

    /* renamed from: a */
    public final String m11022a() {
        int i;
        String simpleName = Classes.childClassOf(AmazonWebServiceClient.class, this).getSimpleName();
        String serviceName = ServiceNameFactory.getServiceName(simpleName);
        if (serviceName != null) {
            return serviceName;
        }
        int indexOf = simpleName.indexOf("JavaClient");
        if (indexOf == -1 && (indexOf = simpleName.indexOf(BeaconService.EVENT_PARAMS_CLIENT)) == -1) {
            throw new IllegalStateException("Unrecognized suffix for the AWS http client class name " + simpleName);
        }
        int indexOf2 = simpleName.indexOf("Amazon");
        if (indexOf2 == -1) {
            indexOf2 = simpleName.indexOf("AWS");
            if (indexOf2 != -1) {
                i = 3;
            } else {
                throw new IllegalStateException("Unrecognized prefix for the AWS http client class name " + simpleName);
            }
        } else {
            i = 6;
        }
        if (indexOf2 < indexOf) {
            return StringUtils.m10466a(simpleName.substring(indexOf2 + i, indexOf));
        }
        throw new IllegalStateException("Unrecognized AWS http client class name " + simpleName);
    }
}
