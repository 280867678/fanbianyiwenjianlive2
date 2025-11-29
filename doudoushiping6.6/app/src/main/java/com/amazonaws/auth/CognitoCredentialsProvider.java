package com.amazonaws.auth;

import com.amazonaws.AmazonServiceException;
import com.amazonaws.AmazonWebServiceClient;
import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.ClientConfiguration;
import com.amazonaws.SDKGlobalConfiguration;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.mobile.config.AWSConfiguration;
import com.amazonaws.regions.Region;
import com.amazonaws.regions.Regions;
import com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity;
import com.amazonaws.services.cognitoidentity.AmazonCognitoIdentityClient;
import com.amazonaws.services.cognitoidentity.model.Credentials;
import com.amazonaws.services.cognitoidentity.model.GetCredentialsForIdentityRequest;
import com.amazonaws.services.cognitoidentity.model.GetCredentialsForIdentityResult;
import com.amazonaws.services.cognitoidentity.model.ResourceNotFoundException;
import com.amazonaws.services.securitytoken.AWSSecurityTokenService;
import com.amazonaws.services.securitytoken.AWSSecurityTokenServiceClient;
import com.amazonaws.services.securitytoken.model.AssumeRoleWithWebIdentityRequest;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes2.dex */
public class CognitoCredentialsProvider implements AWSCredentialsProvider {

    /* renamed from: a */
    private static final Log f6030a = LogFactory.m65837a(AWSCredentialsProviderChain.class);

    /* renamed from: c */
    public static final int f6031c = 3600;

    /* renamed from: d */
    public static final int f6032d = 500;

    /* renamed from: b */
    private final String f6033b;

    /* renamed from: e */
    protected AWSSessionCredentials f6034e;

    /* renamed from: f */
    protected Date f6035f;

    /* renamed from: g */
    protected String f6036g;

    /* renamed from: h */
    protected AWSSecurityTokenService f6037h;

    /* renamed from: i */
    protected int f6038i;

    /* renamed from: j */
    protected int f6039j;

    /* renamed from: k */
    protected String f6040k;

    /* renamed from: l */
    protected String f6041l;

    /* renamed from: m */
    protected String f6042m;

    /* renamed from: n */
    protected final boolean f6043n;

    /* renamed from: o */
    protected final ReentrantReadWriteLock f6044o;

    /* renamed from: p */
    private AmazonCognitoIdentity f6045p;

    /* renamed from: q */
    private final AWSCognitoIdentityProvider f6046q;

    /* renamed from: h */
    protected String mo66194h() {
        return "";
    }

    public CognitoCredentialsProvider(String str, String str2, String str3, String str4, Regions regions) {
        this(str, str2, str3, str4, regions, new ClientConfiguration());
    }

    public CognitoCredentialsProvider(String str, String str2, String str3, String str4, Regions regions, ClientConfiguration clientConfiguration) {
        this(str, str2, str3, str4, m66215a(clientConfiguration, regions), (str3 == null && str4 == null) ? null : new AWSSecurityTokenServiceClient(new AnonymousAWSCredentials(), clientConfiguration));
    }

    /* renamed from: a */
    private static AmazonCognitoIdentityClient m66215a(ClientConfiguration clientConfiguration, Regions regions) {
        AmazonCognitoIdentityClient amazonCognitoIdentityClient = new AmazonCognitoIdentityClient(new AnonymousAWSCredentials(), clientConfiguration);
        amazonCognitoIdentityClient.mo63583a(Region.m64599a(regions));
        return amazonCognitoIdentityClient;
    }

    public CognitoCredentialsProvider(AWSConfiguration aWSConfiguration) {
        this((String) null, m66213a(aWSConfiguration), (String) null, (String) null, m66207b(aWSConfiguration), m66202c(aWSConfiguration));
    }

    /* renamed from: a */
    private static String m66213a(AWSConfiguration aWSConfiguration) {
        try {
            return aWSConfiguration.m65304a("CredentialsProvider").optJSONObject("CognitoIdentity").getJSONObject(aWSConfiguration.m65303b()).getString("PoolId");
        } catch (Exception e) {
            throw new IllegalArgumentException("Failed to read CognitoIdentity please check your setup or awsconfiguration.json file", e);
        }
    }

    /* renamed from: b */
    private static Regions m66207b(AWSConfiguration aWSConfiguration) {
        try {
            return Regions.fromName(aWSConfiguration.m65304a("CredentialsProvider").optJSONObject("CognitoIdentity").getJSONObject(aWSConfiguration.m65303b()).getString("Region"));
        } catch (Exception e) {
            throw new IllegalArgumentException("Failed to read CognitoIdentity please check your setup or awsconfiguration.json file", e);
        }
    }

    /* renamed from: c */
    private static ClientConfiguration m66202c(AWSConfiguration aWSConfiguration) {
        ClientConfiguration clientConfiguration = new ClientConfiguration();
        clientConfiguration.m66393a(aWSConfiguration.m65307a());
        return clientConfiguration;
    }

    public CognitoCredentialsProvider(String str, Regions regions) {
        this((String) null, str, (String) null, (String) null, regions, new ClientConfiguration());
    }

    public CognitoCredentialsProvider(String str, Regions regions, ClientConfiguration clientConfiguration) {
        this((String) null, str, (String) null, (String) null, regions, clientConfiguration);
    }

    public CognitoCredentialsProvider(String str, String str2, String str3, String str4, AmazonCognitoIdentityClient amazonCognitoIdentityClient, AWSSecurityTokenService aWSSecurityTokenService) {
        this.f6045p = amazonCognitoIdentityClient;
        this.f6033b = amazonCognitoIdentityClient.m66414i_().getName();
        this.f6037h = aWSSecurityTokenService;
        this.f6040k = str3;
        this.f6041l = str4;
        this.f6038i = 3600;
        this.f6039j = 500;
        this.f6043n = str3 == null && str4 == null;
        if (this.f6043n) {
            this.f6046q = new AWSEnhancedCognitoIdentityProvider(str, str2, amazonCognitoIdentityClient);
        } else {
            this.f6046q = new AWSBasicCognitoIdentityProvider(str, str2, amazonCognitoIdentityClient);
        }
        this.f6044o = new ReentrantReadWriteLock(true);
    }

    public CognitoCredentialsProvider(AWSCognitoIdentityProvider aWSCognitoIdentityProvider, String str, String str2) {
        this(aWSCognitoIdentityProvider, str, str2, new AWSSecurityTokenServiceClient(new AnonymousAWSCredentials(), new ClientConfiguration()));
    }

    public CognitoCredentialsProvider(AWSCognitoIdentityProvider aWSCognitoIdentityProvider, String str, String str2, AWSSecurityTokenService aWSSecurityTokenService) {
        this.f6046q = aWSCognitoIdentityProvider;
        if (aWSCognitoIdentityProvider instanceof AWSAbstractCognitoIdentityProvider) {
            AWSAbstractCognitoIdentityProvider aWSAbstractCognitoIdentityProvider = (AWSAbstractCognitoIdentityProvider) aWSCognitoIdentityProvider;
            if ((aWSAbstractCognitoIdentityProvider.f5969a instanceof AmazonWebServiceClient) && ((AmazonWebServiceClient) aWSAbstractCognitoIdentityProvider.f5969a).m66414i_() != null) {
                this.f6033b = ((AmazonWebServiceClient) aWSAbstractCognitoIdentityProvider.f5969a).m66414i_().getName();
                this.f6040k = str;
                this.f6041l = str2;
                this.f6037h = aWSSecurityTokenService;
                this.f6038i = 3600;
                this.f6039j = 500;
                this.f6043n = false;
                this.f6044o = new ReentrantReadWriteLock(true);
            }
        }
        f6030a.mo65844d("Could not determine region of the Cognito Identity client, using default us-east-1");
        this.f6033b = Regions.US_EAST_1.getName();
        this.f6040k = str;
        this.f6041l = str2;
        this.f6037h = aWSSecurityTokenService;
        this.f6038i = 3600;
        this.f6039j = 500;
        this.f6043n = false;
        this.f6044o = new ReentrantReadWriteLock(true);
    }

    public CognitoCredentialsProvider(AWSCognitoIdentityProvider aWSCognitoIdentityProvider, Regions regions) {
        this(aWSCognitoIdentityProvider, regions, new ClientConfiguration());
    }

    public CognitoCredentialsProvider(AWSCognitoIdentityProvider aWSCognitoIdentityProvider, Regions regions, ClientConfiguration clientConfiguration) {
        this(aWSCognitoIdentityProvider, m66215a(clientConfiguration, regions));
    }

    public CognitoCredentialsProvider(AWSCognitoIdentityProvider aWSCognitoIdentityProvider, AmazonCognitoIdentityClient amazonCognitoIdentityClient) {
        this.f6045p = amazonCognitoIdentityClient;
        this.f6033b = amazonCognitoIdentityClient.m66414i_().getName();
        this.f6046q = aWSCognitoIdentityProvider;
        this.f6040k = null;
        this.f6041l = null;
        this.f6037h = null;
        this.f6038i = 3600;
        this.f6039j = 500;
        this.f6043n = true;
        this.f6044o = new ReentrantReadWriteLock(true);
    }

    /* renamed from: c */
    public String mo66204c() {
        return this.f6046q.mo66269b();
    }

    /* renamed from: j */
    public String m66192j() {
        return this.f6046q.mo66260c();
    }

    /* renamed from: k */
    public AWSIdentityProvider m66191k() {
        return this.f6046q;
    }

    /* renamed from: a */
    public void m66211a(Date date) {
        this.f6044o.writeLock().lock();
        try {
            this.f6035f = date;
        } finally {
            this.f6044o.writeLock().unlock();
        }
    }

    /* renamed from: l */
    public Date m66190l() {
        this.f6044o.readLock().lock();
        try {
            return this.f6035f;
        } finally {
            this.f6044o.readLock().unlock();
        }
    }

    /* renamed from: m */
    public String m66189m() {
        return this.f6046q.mo66266d();
    }

    /* renamed from: d */
    public AWSSessionCredentials mo65666a() {
        this.f6044o.writeLock().lock();
        try {
            if (m66182t()) {
                m66184r();
            }
            return this.f6034e;
        } finally {
            this.f6044o.writeLock().unlock();
        }
    }

    /* renamed from: a */
    public void m66217a(int i) {
        this.f6038i = i;
    }

    /* renamed from: b */
    public CognitoCredentialsProvider m66209b(int i) {
        m66217a(i);
        return this;
    }

    /* renamed from: n */
    public int m66188n() {
        return this.f6038i;
    }

    /* renamed from: c */
    public void m66203c(int i) {
        this.f6039j = i;
    }

    /* renamed from: d */
    public CognitoCredentialsProvider m66199d(int i) {
        m66203c(i);
        return this;
    }

    /* renamed from: o */
    public int m66187o() {
        return this.f6039j;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m66212a(String str) {
        this.f6046q.mo66267c(str);
    }

    /* renamed from: a */
    public void mo66210a(Map<String, String> map) {
        this.f6044o.writeLock().lock();
        try {
            this.f6046q.mo66270a(map);
            mo66196f();
        } finally {
            this.f6044o.writeLock().unlock();
        }
    }

    /* renamed from: p */
    public String m66186p() {
        return this.f6042m;
    }

    /* renamed from: b */
    public void m66206b(String str) {
        this.f6042m = str;
    }

    /* renamed from: b */
    public AWSCredentialsProvider m66205b(Map<String, String> map) {
        mo66210a(map);
        return this;
    }

    /* renamed from: q */
    public Map<String, String> m66185q() {
        return this.f6046q.mo66265f();
    }

    @Override // com.amazonaws.auth.AWSCredentialsProvider
    /* renamed from: b */
    public void mo65615b() {
        this.f6044o.writeLock().lock();
        try {
            m66184r();
        } finally {
            this.f6044o.writeLock().unlock();
        }
    }

    /* renamed from: e */
    public void mo66197e() {
        this.f6044o.writeLock().lock();
        try {
            mo66196f();
            m66212a((String) null);
            this.f6046q.mo66270a(new HashMap());
        } finally {
            this.f6044o.writeLock().unlock();
        }
    }

    /* renamed from: f */
    public void mo66196f() {
        this.f6044o.writeLock().lock();
        try {
            this.f6034e = null;
            this.f6035f = null;
        } finally {
            this.f6044o.writeLock().unlock();
        }
    }

    /* renamed from: r */
    protected void m66184r() {
        try {
            this.f6036g = this.f6046q.mo65497j();
        } catch (ResourceNotFoundException unused) {
            this.f6036g = m66195g();
        } catch (AmazonServiceException e) {
            if (e.getErrorCode().equals("ValidationException")) {
                this.f6036g = m66195g();
            } else {
                throw e;
            }
        }
        if (this.f6043n) {
            m66201c(this.f6036g);
        } else {
            m66198d(this.f6036g);
        }
    }

    /* renamed from: g */
    private String m66195g() {
        m66212a((String) null);
        this.f6036g = this.f6046q.mo65497j();
        return this.f6036g;
    }

    /* renamed from: s */
    protected String m66183s() {
        return Regions.CN_NORTH_1.getName().equals(this.f6033b) ? "cognito-identity.cn-north-1.amazonaws.com.cn" : "cognito-identity.amazonaws.com";
    }

    /* renamed from: i */
    private GetCredentialsForIdentityResult m66193i() {
        Map<String, String> map;
        this.f6036g = m66195g();
        String str = this.f6036g;
        if (str == null || str.isEmpty()) {
            map = m66185q();
        } else {
            map = new HashMap<>();
            map.put(m66183s(), this.f6036g);
        }
        return this.f6045p.mo64542a(new GetCredentialsForIdentityRequest().withIdentityId(mo66204c()).withLogins(map).withCustomRoleArn(this.f6042m));
    }

    /* renamed from: c */
    private void m66201c(String str) {
        Map<String, String> map;
        GetCredentialsForIdentityResult getCredentialsForIdentityResult;
        if (str == null || str.isEmpty()) {
            map = m66185q();
        } else {
            map = new HashMap<>();
            map.put(m66183s(), str);
        }
        try {
            getCredentialsForIdentityResult = this.f6045p.mo64542a(new GetCredentialsForIdentityRequest().withIdentityId(mo66204c()).withLogins(map).withCustomRoleArn(this.f6042m));
        } catch (ResourceNotFoundException unused) {
            getCredentialsForIdentityResult = m66193i();
        } catch (AmazonServiceException e) {
            if (e.getErrorCode().equals("ValidationException")) {
                getCredentialsForIdentityResult = m66193i();
            } else {
                throw e;
            }
        }
        Credentials credentials = getCredentialsForIdentityResult.getCredentials();
        this.f6034e = new BasicSessionCredentials(credentials.getAccessKeyId(), credentials.getSecretKey(), credentials.getSessionToken());
        m66211a(credentials.getExpiration());
        if (!getCredentialsForIdentityResult.getIdentityId().equals(mo66204c())) {
            m66212a(getCredentialsForIdentityResult.getIdentityId());
        }
    }

    /* renamed from: d */
    private void m66198d(String str) {
        AssumeRoleWithWebIdentityRequest withDurationSeconds = new AssumeRoleWithWebIdentityRequest().withWebIdentityToken(str).withRoleArn(this.f6046q.mo66264g() ? this.f6041l : this.f6040k).withRoleSessionName("ProviderSession").withDurationSeconds(Integer.valueOf(this.f6038i));
        m66216a(withDurationSeconds, mo66194h());
        com.amazonaws.services.securitytoken.model.Credentials credentials = this.f6037h.mo62145a(withDurationSeconds).getCredentials();
        this.f6034e = new BasicSessionCredentials(credentials.getAccessKeyId(), credentials.getSecretAccessKey(), credentials.getSessionToken());
        m66211a(credentials.getExpiration());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: t */
    public boolean m66182t() {
        if (this.f6034e == null) {
            return true;
        }
        return this.f6035f.getTime() - (System.currentTimeMillis() - ((long) (SDKGlobalConfiguration.m66303a() * 1000))) < ((long) (this.f6039j * 1000));
    }

    /* renamed from: a */
    private void m66216a(AmazonWebServiceRequest amazonWebServiceRequest, String str) {
        amazonWebServiceRequest.getRequestClientOptions().m66307b(str);
    }

    /* renamed from: a */
    public void m66214a(IdentityChangedListener identityChangedListener) {
        this.f6046q.mo66268b(identityChangedListener);
    }

    /* renamed from: b */
    public void m66208b(IdentityChangedListener identityChangedListener) {
        this.f6046q.mo66271a(identityChangedListener);
    }
}
