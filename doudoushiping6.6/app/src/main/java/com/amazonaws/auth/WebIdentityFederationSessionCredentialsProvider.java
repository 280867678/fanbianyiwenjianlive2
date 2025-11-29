package com.amazonaws.auth;

import com.amazonaws.ClientConfiguration;
import com.amazonaws.services.securitytoken.AWSSecurityTokenService;
import com.amazonaws.services.securitytoken.AWSSecurityTokenServiceClient;
import com.amazonaws.services.securitytoken.model.AssumeRoleWithWebIdentityRequest;
import com.amazonaws.services.securitytoken.model.AssumeRoleWithWebIdentityResult;
import com.amazonaws.services.securitytoken.model.Credentials;
import java.util.Date;

/* loaded from: classes2.dex */
public class WebIdentityFederationSessionCredentialsProvider implements AWSCredentialsProvider {

    /* renamed from: a */
    public static final int f6084a = 3600;

    /* renamed from: b */
    public static final int f6085b = 500;

    /* renamed from: c */
    private final AWSSecurityTokenService f6086c;

    /* renamed from: d */
    private AWSSessionCredentials f6087d;

    /* renamed from: e */
    private Date f6088e;

    /* renamed from: f */
    private final String f6089f;

    /* renamed from: g */
    private final String f6090g;

    /* renamed from: h */
    private final String f6091h;

    /* renamed from: i */
    private int f6092i;

    /* renamed from: j */
    private int f6093j;

    /* renamed from: k */
    private String f6094k;

    public WebIdentityFederationSessionCredentialsProvider(String str, String str2, String str3) {
        this(str, str2, str3, new ClientConfiguration());
    }

    public WebIdentityFederationSessionCredentialsProvider(String str, String str2, String str3, ClientConfiguration clientConfiguration) {
        this(str, str2, str3, new AWSSecurityTokenServiceClient(new AnonymousAWSCredentials(), clientConfiguration));
    }

    public WebIdentityFederationSessionCredentialsProvider(String str, String str2, String str3, AWSSecurityTokenService aWSSecurityTokenService) {
        this.f6086c = aWSSecurityTokenService;
        this.f6090g = str2;
        this.f6089f = str;
        this.f6091h = str3;
        this.f6092i = 3600;
        this.f6093j = 500;
    }

    @Override // com.amazonaws.auth.AWSCredentialsProvider
    /* renamed from: a */
    public AWSCredentials mo65666a() {
        if (m66139g()) {
            m66140f();
        }
        return this.f6087d;
    }

    @Override // com.amazonaws.auth.AWSCredentialsProvider
    /* renamed from: b */
    public void mo65615b() {
        m66140f();
    }

    /* renamed from: a */
    public void m66147a(int i) {
        this.f6092i = i;
    }

    /* renamed from: b */
    public WebIdentityFederationSessionCredentialsProvider m66146b(int i) {
        m66147a(i);
        return this;
    }

    /* renamed from: c */
    public int m66145c() {
        return this.f6092i;
    }

    /* renamed from: c */
    public void m66144c(int i) {
        this.f6093j = i;
    }

    /* renamed from: d */
    public WebIdentityFederationSessionCredentialsProvider m66142d(int i) {
        m66144c(i);
        return this;
    }

    /* renamed from: d */
    public int m66143d() {
        return this.f6093j;
    }

    /* renamed from: e */
    public String m66141e() {
        return this.f6094k;
    }

    /* renamed from: f */
    private void m66140f() {
        AssumeRoleWithWebIdentityResult a = this.f6086c.mo62145a(new AssumeRoleWithWebIdentityRequest().withWebIdentityToken(this.f6089f).withProviderId(this.f6090g).withRoleArn(this.f6091h).withRoleSessionName("ProviderSession").withDurationSeconds(Integer.valueOf(this.f6092i)));
        Credentials credentials = a.getCredentials();
        this.f6094k = a.getSubjectFromWebIdentityToken();
        this.f6087d = new BasicSessionCredentials(credentials.getAccessKeyId(), credentials.getSecretAccessKey(), credentials.getSessionToken());
        this.f6088e = credentials.getExpiration();
    }

    /* renamed from: g */
    private boolean m66139g() {
        return this.f6087d == null || this.f6088e.getTime() - System.currentTimeMillis() < ((long) (this.f6093j * 1000));
    }
}
