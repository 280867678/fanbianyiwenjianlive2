package com.amazonaws.auth;

import com.amazonaws.ClientConfiguration;
import com.amazonaws.services.securitytoken.AWSSecurityTokenService;
import com.amazonaws.services.securitytoken.AWSSecurityTokenServiceClient;
import com.amazonaws.services.securitytoken.model.AssumeRoleRequest;
import com.amazonaws.services.securitytoken.model.Credentials;
import java.util.Date;

/* loaded from: classes2.dex */
public class STSAssumeRoleSessionCredentialsProvider implements AWSCredentialsProvider {

    /* renamed from: a */
    public static final int f6057a = 900;

    /* renamed from: b */
    private static final int f6058b = 60000;

    /* renamed from: c */
    private final AWSSecurityTokenService f6059c;

    /* renamed from: d */
    private AWSSessionCredentials f6060d;

    /* renamed from: e */
    private Date f6061e;

    /* renamed from: f */
    private String f6062f;

    /* renamed from: g */
    private String f6063g;

    public STSAssumeRoleSessionCredentialsProvider(String str, String str2) {
        this.f6062f = str;
        this.f6063g = str2;
        this.f6059c = new AWSSecurityTokenServiceClient();
    }

    public STSAssumeRoleSessionCredentialsProvider(AWSCredentials aWSCredentials, String str, String str2) {
        this(aWSCredentials, str, str2, new ClientConfiguration());
    }

    public STSAssumeRoleSessionCredentialsProvider(AWSCredentials aWSCredentials, String str, String str2, ClientConfiguration clientConfiguration) {
        this.f6062f = str;
        this.f6063g = str2;
        this.f6059c = new AWSSecurityTokenServiceClient(aWSCredentials, clientConfiguration);
    }

    public STSAssumeRoleSessionCredentialsProvider(AWSCredentialsProvider aWSCredentialsProvider, String str, String str2) {
        this.f6062f = str;
        this.f6063g = str2;
        this.f6059c = new AWSSecurityTokenServiceClient(aWSCredentialsProvider);
    }

    public STSAssumeRoleSessionCredentialsProvider(AWSCredentialsProvider aWSCredentialsProvider, String str, String str2, ClientConfiguration clientConfiguration) {
        this.f6062f = str;
        this.f6063g = str2;
        this.f6059c = new AWSSecurityTokenServiceClient(aWSCredentialsProvider, clientConfiguration);
    }

    /* renamed from: a */
    public void m66167a(String str) {
        this.f6059c.m62151a(str);
        this.f6060d = null;
    }

    @Override // com.amazonaws.auth.AWSCredentialsProvider
    /* renamed from: a */
    public AWSCredentials mo65666a() {
        if (m66165d()) {
            m66166c();
        }
        return this.f6060d;
    }

    @Override // com.amazonaws.auth.AWSCredentialsProvider
    /* renamed from: b */
    public void mo65615b() {
        m66166c();
    }

    /* renamed from: c */
    private void m66166c() {
        Credentials credentials = this.f6059c.mo62147a(new AssumeRoleRequest().withRoleArn(this.f6062f).withDurationSeconds(900).withRoleSessionName(this.f6063g)).getCredentials();
        this.f6060d = new BasicSessionCredentials(credentials.getAccessKeyId(), credentials.getSecretAccessKey(), credentials.getSessionToken());
        this.f6061e = credentials.getExpiration();
    }

    /* renamed from: d */
    private boolean m66165d() {
        return this.f6060d == null || this.f6061e.getTime() - System.currentTimeMillis() < 60000;
    }
}
