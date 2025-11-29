package com.amazonaws.http;

import com.amazonaws.AmazonWebServiceClient;
import com.amazonaws.auth.AWSCredentials;
import com.amazonaws.auth.Signer;
import com.amazonaws.handlers.RequestHandler2;
import com.amazonaws.util.AWSRequestMetrics;
import com.amazonaws.util.AWSRequestMetricsFullSupport;
import java.net.URI;
import java.util.List;

/* loaded from: classes2.dex */
public class ExecutionContext {

    /* renamed from: a */
    private final AWSRequestMetrics f6259a;

    /* renamed from: b */
    private final List<RequestHandler2> f6260b;

    /* renamed from: c */
    private String f6261c;

    /* renamed from: d */
    private final AmazonWebServiceClient f6262d;

    /* renamed from: e */
    private AWSCredentials f6263e;

    /* renamed from: a */
    public void mo63271a(Signer signer) {
    }

    @Deprecated
    public ExecutionContext(boolean z) {
        this(null, z, null);
    }

    public ExecutionContext() {
        this(null, false, null);
    }

    public ExecutionContext(List<RequestHandler2> list, boolean z, AmazonWebServiceClient amazonWebServiceClient) {
        this.f6260b = list;
        this.f6259a = z ? new AWSRequestMetricsFullSupport() : new AWSRequestMetrics();
        this.f6262d = amazonWebServiceClient;
    }

    /* renamed from: a */
    public String m65983a() {
        return this.f6261c;
    }

    /* renamed from: a */
    public void m65981a(String str) {
        this.f6261c = str;
    }

    /* renamed from: b */
    public List<RequestHandler2> m65980b() {
        return this.f6260b;
    }

    @Deprecated
    /* renamed from: c */
    public AWSRequestMetrics m65979c() {
        return this.f6259a;
    }

    /* renamed from: a */
    public Signer mo63270a(URI uri) {
        AmazonWebServiceClient amazonWebServiceClient = this.f6262d;
        if (amazonWebServiceClient == null) {
            return null;
        }
        return amazonWebServiceClient.m66424b(uri);
    }

    /* renamed from: d */
    public AWSCredentials m65978d() {
        return this.f6263e;
    }

    /* renamed from: a */
    public void m65982a(AWSCredentials aWSCredentials) {
        this.f6263e = aWSCredentials;
    }
}
