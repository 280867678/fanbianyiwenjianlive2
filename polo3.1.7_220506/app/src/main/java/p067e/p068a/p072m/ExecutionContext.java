package p067e.p068a.p072m;

import com.amazonaws.util.AWSRequestMetrics;
import java.net.URI;
import java.util.List;
import p067e.p068a.AmazonWebServiceClient;
import p067e.p068a.p069j.AWSCredentials;
import p067e.p068a.p069j.Signer;
import p067e.p068a.p071l.RequestHandler2;
import p067e.p068a.p097w.AWSRequestMetricsFullSupport;

/* renamed from: e.a.m.b */
/* loaded from: classes.dex */
public class ExecutionContext {

    /* renamed from: a */
    public final AWSRequestMetrics f11825a;

    /* renamed from: b */
    public final List<RequestHandler2> f11826b;

    /* renamed from: c */
    public String f11827c;

    /* renamed from: d */
    public AWSCredentials f11828d;

    public ExecutionContext(List<RequestHandler2> list, boolean z, AmazonWebServiceClient aVar) {
        this.f11826b = list;
        this.f11825a = z ? new AWSRequestMetricsFullSupport() : new AWSRequestMetrics();
    }

    @Deprecated
    /* renamed from: a */
    public AWSRequestMetrics m10852a() {
        return this.f11825a;
    }

    /* renamed from: a */
    public Signer mo10584a(URI uri) {
        throw null;
    }

    /* renamed from: a */
    public void mo10585a(Signer uVar) {
        throw null;
    }

    /* renamed from: b */
    public String m10850b() {
        return this.f11827c;
    }

    /* renamed from: c */
    public AWSCredentials m10849c() {
        return this.f11828d;
    }

    /* renamed from: d */
    public List<RequestHandler2> m10848d() {
        return this.f11826b;
    }

    /* renamed from: a */
    public void m10851a(AWSCredentials cVar) {
        this.f11828d = cVar;
    }
}
