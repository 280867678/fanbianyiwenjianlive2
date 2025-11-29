package com.amazonaws.auth;

import com.amazonaws.ClientConfiguration;
import com.amazonaws.services.securitytoken.AWSSecurityTokenService;
import com.amazonaws.services.securitytoken.AWSSecurityTokenServiceClient;
import com.amazonaws.services.securitytoken.model.Credentials;
import com.amazonaws.services.securitytoken.model.GetSessionTokenRequest;
import java.util.Date;

/* loaded from: classes2.dex */
public class STSSessionCredentialsProvider implements AWSCredentialsProvider {

    /* renamed from: a */
    public static final int f6068a = 3600;

    /* renamed from: b */
    private final AWSSecurityTokenService f6069b;

    /* renamed from: c */
    private AWSSessionCredentials f6070c;

    /* renamed from: d */
    private Date f6071d;

    public STSSessionCredentialsProvider(AWSCredentials aWSCredentials) {
        this(aWSCredentials, new ClientConfiguration());
    }

    public STSSessionCredentialsProvider(AWSCredentials aWSCredentials, ClientConfiguration clientConfiguration) {
        this.f6069b = new AWSSecurityTokenServiceClient(aWSCredentials, clientConfiguration);
    }

    public STSSessionCredentialsProvider(AWSCredentialsProvider aWSCredentialsProvider) {
        this.f6069b = new AWSSecurityTokenServiceClient(aWSCredentialsProvider);
    }

    public STSSessionCredentialsProvider(AWSCredentialsProvider aWSCredentialsProvider, ClientConfiguration clientConfiguration) {
        this.f6069b = new AWSSecurityTokenServiceClient(aWSCredentialsProvider, clientConfiguration);
    }

    /* renamed from: a */
    public void m66157a(String str) {
        this.f6069b.m62151a(str);
        this.f6070c = null;
    }

    @Override // com.amazonaws.auth.AWSCredentialsProvider
    /* renamed from: a */
    public AWSCredentials mo65666a() {
        if (m66155d()) {
            m66156c();
        }
        return this.f6070c;
    }

    @Override // com.amazonaws.auth.AWSCredentialsProvider
    /* renamed from: b */
    public void mo65615b() {
        m66156c();
    }

    /* renamed from: c */
    private void m66156c() {
        Credentials credentials = this.f6069b.mo62140a(new GetSessionTokenRequest().withDurationSeconds(3600)).getCredentials();
        this.f6070c = new BasicSessionCredentials(credentials.getAccessKeyId(), credentials.getSecretAccessKey(), credentials.getSessionToken());
        this.f6071d = credentials.getExpiration();
    }

    /* renamed from: d */
    private boolean m66155d() {
        return this.f6070c == null || this.f6071d.getTime() - System.currentTimeMillis() < 60000;
    }
}
