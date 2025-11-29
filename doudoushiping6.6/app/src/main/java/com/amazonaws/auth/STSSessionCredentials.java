package com.amazonaws.auth;

import com.amazonaws.services.securitytoken.AWSSecurityTokenService;
import com.amazonaws.services.securitytoken.AWSSecurityTokenServiceClient;
import com.amazonaws.services.securitytoken.model.Credentials;
import com.amazonaws.services.securitytoken.model.GetSessionTokenRequest;

@Deprecated
/* loaded from: classes2.dex */
public class STSSessionCredentials implements AWSRefreshableSessionCredentials {

    /* renamed from: a */
    public static final int f6064a = 3600;

    /* renamed from: b */
    private final AWSSecurityTokenService f6065b;

    /* renamed from: c */
    private final int f6066c;

    /* renamed from: d */
    private Credentials f6067d;

    public STSSessionCredentials(AWSCredentials aWSCredentials) {
        this(aWSCredentials, 3600);
    }

    public STSSessionCredentials(AWSCredentials aWSCredentials, int i) {
        this.f6065b = new AWSSecurityTokenServiceClient(aWSCredentials);
        this.f6066c = i;
    }

    public STSSessionCredentials(AWSSecurityTokenService aWSSecurityTokenService) {
        this(aWSSecurityTokenService, 3600);
    }

    public STSSessionCredentials(AWSSecurityTokenService aWSSecurityTokenService, int i) {
        this.f6065b = aWSSecurityTokenService;
        this.f6066c = i;
    }

    @Override // com.amazonaws.auth.AWSCredentials
    /* renamed from: a */
    public synchronized String mo66164a() {
        return m66159f().getAccessKeyId();
    }

    @Override // com.amazonaws.auth.AWSCredentials
    /* renamed from: b */
    public synchronized String mo66163b() {
        return m66159f().getSecretAccessKey();
    }

    @Override // com.amazonaws.auth.AWSSessionCredentials
    /* renamed from: d */
    public synchronized String mo66161d() {
        return m66159f().getSessionToken();
    }

    /* renamed from: e */
    public synchronized AWSSessionCredentials m66160e() {
        Credentials f;
        f = m66159f();
        return new BasicSessionCredentials(f.getAccessKeyId(), f.getSecretAccessKey(), f.getSessionToken());
    }

    @Override // com.amazonaws.auth.AWSRefreshableSessionCredentials
    /* renamed from: c */
    public synchronized void mo66162c() {
        this.f6067d = this.f6065b.mo62140a(new GetSessionTokenRequest().withDurationSeconds(Integer.valueOf(this.f6066c))).getCredentials();
    }

    /* renamed from: f */
    private synchronized Credentials m66159f() {
        if (m66158g()) {
            mo66162c();
        }
        return this.f6067d;
    }

    /* renamed from: g */
    private boolean m66158g() {
        Credentials credentials = this.f6067d;
        return credentials == null || credentials.getExpiration().getTime() - System.currentTimeMillis() < 60000;
    }
}
