package com.amazonaws.auth;

import android.content.Context;
import com.amazonaws.ClientConfiguration;
import com.amazonaws.internal.keyvaluestore.AWSKeyValueStore;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.mobile.config.AWSConfiguration;
import com.amazonaws.regions.Regions;
import com.amazonaws.services.cognitoidentity.AmazonCognitoIdentityClient;
import com.amazonaws.services.cognitoidentity.model.NotAuthorizedException;
import com.amazonaws.services.securitytoken.AWSSecurityTokenService;
import com.amazonaws.util.VersionInfoUtils;
import java.util.Date;
import java.util.Map;

/* loaded from: classes2.dex */
public class CognitoCachingCredentialsProvider extends CognitoCredentialsProvider {

    /* renamed from: p */
    private static final String f6016p = CognitoCachingCredentialsProvider.class.getName() + "/" + VersionInfoUtils.m61844a();

    /* renamed from: q */
    private static final Log f6017q = LogFactory.m65837a(CognitoCachingCredentialsProvider.class);

    /* renamed from: r */
    private static final String f6018r = "com.amazonaws.android.auth";

    /* renamed from: s */
    private static final String f6019s = "identityId";

    /* renamed from: t */
    private static final String f6020t = "accessKey";

    /* renamed from: u */
    private static final String f6021u = "secretKey";

    /* renamed from: v */
    private static final String f6022v = "sessionToken";

    /* renamed from: w */
    private static final String f6023w = "expirationDate";

    /* renamed from: b */
    AWSKeyValueStore f6025b;

    /* renamed from: x */
    private String f6026x;

    /* renamed from: a */
    volatile boolean f6024a = false;

    /* renamed from: y */
    private final IdentityChangedListener f6027y = new IdentityChangedListener() { // from class: com.amazonaws.auth.CognitoCachingCredentialsProvider.1
        @Override // com.amazonaws.auth.IdentityChangedListener
        /* renamed from: a */
        public void mo66176a(String str, String str2) {
            CognitoCachingCredentialsProvider.f6017q.mo65850b("Identity id is changed");
            CognitoCachingCredentialsProvider.this.m66224c(str2);
            CognitoCachingCredentialsProvider.this.mo66196f();
        }
    };

    /* renamed from: z */
    private boolean f6028z = true;

    public CognitoCachingCredentialsProvider(Context context, String str, String str2, String str3, String str4, Regions regions) {
        super(str, str2, str3, str4, regions);
        if (context != null) {
            m66228a(context);
            return;
        }
        throw new IllegalArgumentException("context can't be null");
    }

    public CognitoCachingCredentialsProvider(Context context, String str, String str2, String str3, String str4, Regions regions, ClientConfiguration clientConfiguration) {
        super(str, str2, str3, str4, regions, clientConfiguration);
        if (context != null) {
            m66228a(context);
            return;
        }
        throw new IllegalArgumentException("context can't be null");
    }

    public CognitoCachingCredentialsProvider(Context context, String str, Regions regions) {
        super(str, regions);
        if (context != null) {
            m66228a(context);
            return;
        }
        throw new IllegalArgumentException("context can't be null");
    }

    public CognitoCachingCredentialsProvider(Context context, AWSConfiguration aWSConfiguration) {
        super(aWSConfiguration);
        if (context != null) {
            m66228a(context);
            return;
        }
        throw new IllegalArgumentException("context can't be null");
    }

    public CognitoCachingCredentialsProvider(Context context, String str, Regions regions, ClientConfiguration clientConfiguration) {
        super(str, regions, clientConfiguration);
        if (context != null) {
            m66228a(context);
            return;
        }
        throw new IllegalArgumentException("context can't be null");
    }

    public CognitoCachingCredentialsProvider(Context context, String str, String str2, String str3, String str4, AmazonCognitoIdentityClient amazonCognitoIdentityClient, AWSSecurityTokenService aWSSecurityTokenService) {
        super(str, str2, str3, str4, amazonCognitoIdentityClient, aWSSecurityTokenService);
        if (context != null) {
            m66228a(context);
            return;
        }
        throw new IllegalArgumentException("context can't be null");
    }

    public CognitoCachingCredentialsProvider(Context context, AWSCognitoIdentityProvider aWSCognitoIdentityProvider, String str, String str2) {
        super(aWSCognitoIdentityProvider, str, str2);
        if (context != null) {
            m66228a(context);
            return;
        }
        throw new IllegalArgumentException("context can't be null");
    }

    public CognitoCachingCredentialsProvider(Context context, AWSCognitoIdentityProvider aWSCognitoIdentityProvider, String str, String str2, AWSSecurityTokenService aWSSecurityTokenService) {
        super(aWSCognitoIdentityProvider, str, str2, aWSSecurityTokenService);
        if (context != null) {
            m66228a(context);
            return;
        }
        throw new IllegalArgumentException("context can't be null");
    }

    public CognitoCachingCredentialsProvider(Context context, AWSCognitoIdentityProvider aWSCognitoIdentityProvider, Regions regions) {
        super(aWSCognitoIdentityProvider, regions);
        if (context != null) {
            m66228a(context);
            return;
        }
        throw new IllegalArgumentException("context can't be null");
    }

    public CognitoCachingCredentialsProvider(Context context, AWSCognitoIdentityProvider aWSCognitoIdentityProvider, Regions regions, ClientConfiguration clientConfiguration) {
        super(aWSCognitoIdentityProvider, regions, clientConfiguration);
        if (context != null) {
            m66228a(context);
            return;
        }
        throw new IllegalArgumentException("context can't be null");
    }

    /* renamed from: a */
    private void m66228a(Context context) {
        this.f6025b = new AWSKeyValueStore(context, f6018r, this.f6028z);
        m66218w();
        this.f6026x = m66222g();
        m66220u();
        m66214a(this.f6027y);
    }

    @Override // com.amazonaws.auth.CognitoCredentialsProvider
    /* renamed from: c */
    public String mo66204c() {
        if (this.f6024a) {
            this.f6024a = false;
            mo65615b();
            this.f6026x = super.mo66204c();
            m66224c(this.f6026x);
        }
        this.f6026x = m66222g();
        if (this.f6026x == null) {
            this.f6026x = super.mo66204c();
            m66224c(this.f6026x);
        }
        return this.f6026x;
    }

    @Override // com.amazonaws.auth.CognitoCredentialsProvider
    /* renamed from: d */
    public AWSSessionCredentials mo65666a() {
        AWSSessionCredentials aWSSessionCredentials;
        this.f6044o.writeLock().lock();
        try {
            try {
                if (this.f6034e == null) {
                    m66220u();
                }
                if (this.f6035f == null || m66182t()) {
                    f6017q.mo65850b("Making a network call to fetch credentials.");
                    super.mo65666a();
                    if (this.f6035f != null) {
                        m66227a(this.f6034e, this.f6035f.getTime());
                    }
                    aWSSessionCredentials = this.f6034e;
                } else {
                    aWSSessionCredentials = this.f6034e;
                }
            } catch (NotAuthorizedException e) {
                f6017q.mo65840e("Failure to get credentials", e);
                if (m66185q() != null) {
                    super.m66212a((String) null);
                    super.mo65666a();
                    aWSSessionCredentials = this.f6034e;
                } else {
                    throw e;
                }
            }
            return aWSSessionCredentials;
        } finally {
            this.f6044o.writeLock().unlock();
        }
    }

    @Override // com.amazonaws.auth.CognitoCredentialsProvider, com.amazonaws.auth.AWSCredentialsProvider
    /* renamed from: b */
    public void mo65615b() {
        this.f6044o.writeLock().lock();
        try {
            super.mo65615b();
            if (this.f6035f != null) {
                m66227a(this.f6034e, this.f6035f.getTime());
            }
        } finally {
            this.f6044o.writeLock().unlock();
        }
    }

    @Override // com.amazonaws.auth.CognitoCredentialsProvider
    /* renamed from: a */
    public void mo66210a(Map<String, String> map) {
        this.f6044o.writeLock().lock();
        try {
            super.mo66210a(map);
            this.f6024a = true;
            mo66196f();
        } finally {
            this.f6044o.writeLock().unlock();
        }
    }

    @Override // com.amazonaws.auth.CognitoCredentialsProvider
    /* renamed from: e */
    public void mo66197e() {
        super.mo66197e();
        AWSKeyValueStore aWSKeyValueStore = this.f6025b;
        if (aWSKeyValueStore != null) {
            aWSKeyValueStore.m65880a();
        }
    }

    @Override // com.amazonaws.auth.CognitoCredentialsProvider
    /* renamed from: f */
    public void mo66196f() {
        this.f6044o.writeLock().lock();
        try {
            super.mo66196f();
            f6017q.mo65850b("Clearing credentials from SharedPreferences");
            this.f6025b.m65870c(m66223d(f6020t));
            this.f6025b.m65870c(m66223d(f6021u));
            this.f6025b.m65870c(m66223d(f6022v));
            this.f6025b.m65870c(m66223d(f6023w));
        } finally {
            this.f6044o.writeLock().unlock();
        }
    }

    /* renamed from: g */
    public String m66222g() {
        String b = this.f6025b.m65873b(m66223d(f6019s));
        if (b != null && this.f6026x == null) {
            super.m66212a(b);
        }
        return b;
    }

    /* renamed from: u */
    private void m66220u() {
        f6017q.mo65850b("Loading credentials from SharedPreferences");
        String b = this.f6025b.m65873b(m66223d(f6023w));
        if (b != null) {
            try {
                this.f6035f = new Date(Long.parseLong(b));
                if (!m66219v()) {
                    this.f6035f = null;
                    return;
                }
                String b2 = this.f6025b.m65873b(m66223d(f6020t));
                String b3 = this.f6025b.m65873b(m66223d(f6021u));
                String b4 = this.f6025b.m65873b(m66223d(f6022v));
                if (b2 == null || b3 == null || b4 == null) {
                    f6017q.mo65850b("No valid credentials found in SharedPreferences");
                    this.f6035f = null;
                    return;
                }
                this.f6034e = new BasicSessionCredentials(b2, b3, b4);
            } catch (NumberFormatException unused) {
                this.f6035f = null;
            }
        } else {
            this.f6035f = null;
        }
    }

    /* renamed from: v */
    private boolean m66219v() {
        boolean a = this.f6025b.m65879a(m66223d(f6020t));
        boolean a2 = this.f6025b.m65879a(m66223d(f6021u));
        boolean a3 = this.f6025b.m65879a(m66223d(f6022v));
        if (!a && !a2 && !a3) {
            return false;
        }
        f6017q.mo65850b("No valid credentials found in SharedPreferences");
        return true;
    }

    /* renamed from: a */
    private void m66227a(AWSSessionCredentials aWSSessionCredentials, long j) {
        f6017q.mo65850b("Saving credentials to SharedPreferences");
        if (aWSSessionCredentials != null) {
            this.f6025b.m65878a(m66223d(f6020t), aWSSessionCredentials.mo66164a());
            this.f6025b.m65878a(m66223d(f6021u), aWSSessionCredentials.mo66163b());
            this.f6025b.m65878a(m66223d(f6022v), aWSSessionCredentials.mo66161d());
            this.f6025b.m65878a(m66223d(f6023w), String.valueOf(j));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m66224c(String str) {
        f6017q.mo65850b("Saving identity id to SharedPreferences");
        this.f6026x = str;
        this.f6025b.m65878a(m66223d(f6019s), str);
    }

    @Override // com.amazonaws.auth.CognitoCredentialsProvider
    /* renamed from: h */
    protected String mo66194h() {
        return f6016p;
    }

    /* renamed from: w */
    private void m66218w() {
        if (this.f6025b.m65879a(f6019s)) {
            f6017q.mo65847c("Identity id without namespace is detected. It will be saved under new namespace.");
            String b = this.f6025b.m65873b(f6019s);
            this.f6025b.m65880a();
            this.f6025b.m65878a(m66223d(f6019s), b);
        }
    }

    /* renamed from: d */
    private String m66223d(String str) {
        return m66189m() + "." + str;
    }

    /* renamed from: a */
    public void m66225a(boolean z) {
        this.f6028z = z;
        this.f6025b.m65876a(z);
    }
}
