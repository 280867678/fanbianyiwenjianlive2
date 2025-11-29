package e.a;

import com.amazonaws.ServiceNameFactory;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.metrics.AwsSdkMetrics;
import com.amazonaws.util.AWSRequestMetrics;
import com.amazonaws.util.Classes;
import com.tencent.cos.xml.BeaconService;
import e.a.j.s;
import e.a.j.u;
import e.a.j.v;
import e.a.l.c;
import e.a.p.f;
import e.a.w.b;
import e.a.w.m;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: AmazonWebServiceClient.java */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public volatile URI f7514a;

    /* renamed from: b  reason: collision with root package name */
    public volatile String f7515b;

    /* renamed from: c  reason: collision with root package name */
    public d f7516c;

    /* renamed from: d  reason: collision with root package name */
    public e.a.m.a f7517d;

    /* renamed from: e  reason: collision with root package name */
    public final List<c> f7518e = new CopyOnWriteArrayList();

    /* renamed from: f  reason: collision with root package name */
    public int f7519f;

    /* renamed from: g  reason: collision with root package name */
    public volatile String f7520g;

    /* renamed from: h  reason: collision with root package name */
    public volatile String f7521h;

    static {
        LogFactory.a(a.class);
    }

    public a(d dVar, e.a.m.c cVar) {
        this.f7516c = dVar;
        this.f7517d = new e.a.m.a(dVar, cVar);
    }

    @Deprecated
    public static boolean h() {
        return System.getProperty("com.amazonaws.sdk.enableRuntimeProfiling") != null;
    }

    public void a(String str) {
        URI b2 = b(str);
        a(b2, this.f7515b, false);
        synchronized (this) {
            this.f7514a = b2;
        }
    }

    public String b() {
        return this.f7521h;
    }

    @Deprecated
    public f c() {
        return this.f7517d.a();
    }

    public String d() {
        if (this.f7520g == null) {
            synchronized (this) {
                if (this.f7520g == null) {
                    this.f7520g = a();
                    return this.f7520g;
                }
            }
        }
        return this.f7520g;
    }

    public final String e() {
        return this.f7515b;
    }

    @Deprecated
    public final boolean f() {
        f g2 = g();
        return g2 != null && g2.a();
    }

    @Deprecated
    public f g() {
        f a2 = this.f7517d.a();
        return a2 == null ? AwsSdkMetrics.getRequestMetricCollector() : a2;
    }

    public final URI b(String str) {
        if (!str.contains("://")) {
            str = this.f7516c.c().toString() + "://" + str;
        }
        try {
            return new URI(str);
        } catch (URISyntaxException e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public u a(URI uri) {
        return a(uri, this.f7515b, true);
    }

    public final u a(URI uri, String str, boolean z) {
        if (uri != null) {
            String d2 = d();
            return a(d2, b.a(uri.getHost(), d2), str, z);
        }
        throw new IllegalArgumentException("Endpoint is not set. Use setEndpoint to set an endpoint before performing any request.");
    }

    public final u a(String str, String str2, String str3, boolean z) {
        u uVar;
        String e2 = this.f7516c.e();
        if (e2 == null) {
            uVar = v.b(str, str2);
        } else {
            uVar = v.c(e2, str);
        }
        if (uVar instanceof s) {
            s sVar = (s) uVar;
            if (str3 != null) {
                sVar.b(str3);
            } else if (str2 != null && z) {
                sVar.b(str2);
            }
        }
        synchronized (this) {
            e.a.s.a.c(str2);
        }
        return uVar;
    }

    public void a(e.a.s.a aVar) {
        String str;
        if (aVar != null) {
            String d2 = d();
            if (aVar.b(d2)) {
                str = aVar.a(d2);
                int indexOf = str.indexOf("://");
                if (indexOf >= 0) {
                    str = str.substring(indexOf + 3);
                }
            } else {
                str = String.format("%s.%s.%s", b(), aVar.d(), aVar.a());
            }
            URI b2 = b(str);
            a(d2, aVar.d(), this.f7515b, false);
            synchronized (this) {
                this.f7514a = b2;
            }
            return;
        }
        throw new IllegalArgumentException("No region provided");
    }

    @Deprecated
    public final boolean a(b bVar) {
        f requestMetricCollector = bVar.getRequestMetricCollector();
        if (requestMetricCollector == null || !requestMetricCollector.a()) {
            return f();
        }
        return true;
    }

    @Deprecated
    public final f a(f<?> fVar) {
        f requestMetricCollector = fVar.d().getRequestMetricCollector();
        if (requestMetricCollector != null) {
            return requestMetricCollector;
        }
        f c2 = c();
        return c2 == null ? AwsSdkMetrics.getRequestMetricCollector() : c2;
    }

    @Deprecated
    public final void a(AWSRequestMetrics aWSRequestMetrics, f<?> fVar, g<?> gVar) {
        a(aWSRequestMetrics, fVar, gVar, false);
    }

    @Deprecated
    public final void a(AWSRequestMetrics aWSRequestMetrics, f<?> fVar, g<?> gVar, boolean z) {
        if (fVar != null) {
            aWSRequestMetrics.a(AWSRequestMetrics.Field.ClientExecuteTime);
            aWSRequestMetrics.a().a();
            a(fVar).a(fVar, gVar);
        }
        if (z) {
            aWSRequestMetrics.b();
        }
    }

    public final String a() {
        int i2;
        String simpleName = Classes.childClassOf(a.class, this).getSimpleName();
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
                i2 = 3;
            } else {
                throw new IllegalStateException("Unrecognized prefix for the AWS http client class name " + simpleName);
            }
        } else {
            i2 = 6;
        }
        if (indexOf2 < indexOf) {
            return m.a(simpleName.substring(indexOf2 + i2, indexOf));
        }
        throw new IllegalStateException("Unrecognized AWS http client class name " + simpleName);
    }
}
