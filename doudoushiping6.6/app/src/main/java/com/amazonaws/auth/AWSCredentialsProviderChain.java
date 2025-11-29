package com.amazonaws.auth;

import com.amazonaws.AmazonClientException;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes2.dex */
public class AWSCredentialsProviderChain implements AWSCredentialsProvider {

    /* renamed from: a */
    private static final Log f5976a = LogFactory.m65837a(AWSCredentialsProviderChain.class);

    /* renamed from: b */
    private List<AWSCredentialsProvider> f5977b = new LinkedList();

    /* renamed from: c */
    private boolean f5978c = true;

    /* renamed from: d */
    private AWSCredentialsProvider f5979d;

    public AWSCredentialsProviderChain(AWSCredentialsProvider... aWSCredentialsProviderArr) {
        if (aWSCredentialsProviderArr == null || aWSCredentialsProviderArr.length == 0) {
            throw new IllegalArgumentException("No credential providers specified");
        }
        for (AWSCredentialsProvider aWSCredentialsProvider : aWSCredentialsProviderArr) {
            this.f5977b.add(aWSCredentialsProvider);
        }
    }

    /* renamed from: c */
    public boolean m66261c() {
        return this.f5978c;
    }

    /* renamed from: a */
    public void m66262a(boolean z) {
        this.f5978c = z;
    }

    @Override // com.amazonaws.auth.AWSCredentialsProvider
    /* renamed from: a */
    public AWSCredentials mo65666a() {
        AWSCredentialsProvider aWSCredentialsProvider;
        if (this.f5978c && (aWSCredentialsProvider = this.f5979d) != null) {
            return aWSCredentialsProvider.mo65666a();
        }
        for (AWSCredentialsProvider aWSCredentialsProvider2 : this.f5977b) {
            try {
                AWSCredentials a = aWSCredentialsProvider2.mo65666a();
                if (!(a.mo66164a() == null || a.mo66163b() == null)) {
                    Log log = f5976a;
                    log.mo65850b("Loading credentials from " + aWSCredentialsProvider2.toString());
                    this.f5979d = aWSCredentialsProvider2;
                    return a;
                }
            } catch (Exception e) {
                Log log2 = f5976a;
                log2.mo65850b("Unable to load credentials from " + aWSCredentialsProvider2.toString() + ": " + e.getMessage());
            }
        }
        throw new AmazonClientException("Unable to load AWS credentials from any provider in the chain");
    }

    @Override // com.amazonaws.auth.AWSCredentialsProvider
    /* renamed from: b */
    public void mo65615b() {
        for (AWSCredentialsProvider aWSCredentialsProvider : this.f5977b) {
            aWSCredentialsProvider.mo65615b();
        }
    }
}
