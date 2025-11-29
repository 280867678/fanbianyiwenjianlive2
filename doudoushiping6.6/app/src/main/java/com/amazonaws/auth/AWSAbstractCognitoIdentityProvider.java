package com.amazonaws.auth;

import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.ClientConfiguration;
import com.amazonaws.regions.Region;
import com.amazonaws.regions.Regions;
import com.amazonaws.services.cognitoidentity.AmazonCognitoIdentity;
import com.amazonaws.services.cognitoidentity.AmazonCognitoIdentityClient;
import com.amazonaws.services.cognitoidentity.model.GetIdRequest;
import com.amazonaws.services.cognitoidentity.model.GetIdResult;
import com.amazonaws.services.cognitoidentity.model.GetOpenIdTokenRequest;
import com.amazonaws.services.cognitoidentity.model.GetOpenIdTokenResult;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public abstract class AWSAbstractCognitoIdentityProvider implements AWSCognitoIdentityProvider {

    /* renamed from: a */
    protected final AmazonCognitoIdentity f5969a;

    /* renamed from: b */
    protected String f5970b;

    /* renamed from: c */
    protected String f5971c;

    /* renamed from: d */
    protected List<IdentityChangedListener> f5972d;

    /* renamed from: e */
    protected Map<String, String> f5973e;

    /* renamed from: f */
    private final String f5974f;

    /* renamed from: g */
    private final String f5975g;

    /* renamed from: a */
    public abstract String mo65500a();

    /* renamed from: i */
    protected String mo65498i() {
        return "";
    }

    public AWSAbstractCognitoIdentityProvider(String str, String str2, AmazonCognitoIdentity amazonCognitoIdentity) {
        this.f5974f = str;
        this.f5975g = str2;
        this.f5973e = new HashMap();
        this.f5972d = new ArrayList();
        this.f5969a = amazonCognitoIdentity;
    }

    @Deprecated
    public AWSAbstractCognitoIdentityProvider(String str, String str2, ClientConfiguration clientConfiguration) {
        this(str, str2, new AmazonCognitoIdentityClient(new AnonymousAWSCredentials(), clientConfiguration));
    }

    public AWSAbstractCognitoIdentityProvider(String str, String str2, ClientConfiguration clientConfiguration, Regions regions) {
        this(str, str2, new AmazonCognitoIdentityClient(new AnonymousAWSCredentials(), clientConfiguration));
        this.f5969a.m64551a(Region.m64599a(regions));
    }

    @Deprecated
    public AWSAbstractCognitoIdentityProvider(String str, String str2) {
        this(str, str2, new ClientConfiguration());
    }

    public AWSAbstractCognitoIdentityProvider(String str, String str2, Regions regions) {
        this(str, str2, new ClientConfiguration(), regions);
    }

    @Override // com.amazonaws.auth.AWSCognitoIdentityProvider
    /* renamed from: b */
    public String mo66269b() {
        if (this.f5970b == null) {
            GetIdRequest withLogins = new GetIdRequest().withAccountId(m66272e()).withIdentityPoolId(mo66266d()).withLogins(this.f5973e);
            m66276a(withLogins, mo65498i());
            GetIdResult a = this.f5969a.mo64541a(withLogins);
            if (a.getIdentityId() != null) {
                mo66267c(a.getIdentityId());
            }
        }
        return this.f5970b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m66275a(String str) {
        this.f5970b = str;
    }

    @Override // com.amazonaws.auth.AWSIdentityProvider
    /* renamed from: c */
    public String mo66260c() {
        if (this.f5971c == null) {
            GetOpenIdTokenRequest withLogins = new GetOpenIdTokenRequest().withIdentityId(mo66269b()).withLogins(this.f5973e);
            m66276a(withLogins, mo65498i());
            GetOpenIdTokenResult a = this.f5969a.mo64538a(withLogins);
            if (!a.getIdentityId().equals(mo66269b())) {
                mo66267c(a.getIdentityId());
            }
            this.f5971c = a.getToken();
        }
        return this.f5971c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void m66273b(String str) {
        this.f5971c = str;
    }

    @Override // com.amazonaws.auth.AWSCognitoIdentityProvider
    /* renamed from: d */
    public String mo66266d() {
        return this.f5975g;
    }

    /* renamed from: e */
    public String m66272e() {
        return this.f5974f;
    }

    @Override // com.amazonaws.auth.AWSCognitoIdentityProvider
    /* renamed from: f */
    public Map<String, String> mo66265f() {
        return this.f5973e;
    }

    @Override // com.amazonaws.auth.AWSCognitoIdentityProvider
    /* renamed from: a */
    public void mo66270a(Map<String, String> map) {
        this.f5973e = map;
    }

    @Override // com.amazonaws.auth.AWSCognitoIdentityProvider
    /* renamed from: g */
    public boolean mo66264g() {
        Map<String, String> map = this.f5973e;
        return map != null && map.size() > 0;
    }

    @Override // com.amazonaws.auth.AWSCognitoIdentityProvider
    /* renamed from: a */
    public void mo66271a(IdentityChangedListener identityChangedListener) {
        this.f5972d.remove(identityChangedListener);
    }

    @Override // com.amazonaws.auth.AWSCognitoIdentityProvider
    /* renamed from: b */
    public void mo66268b(IdentityChangedListener identityChangedListener) {
        this.f5972d.add(identityChangedListener);
    }

    @Override // com.amazonaws.auth.AWSCognitoIdentityProvider
    /* renamed from: c */
    public void mo66267c(String str) {
        String str2 = this.f5970b;
        if (str2 == null || !str2.equals(str)) {
            String str3 = this.f5970b;
            this.f5970b = str;
            for (IdentityChangedListener identityChangedListener : this.f5972d) {
                identityChangedListener.mo66176a(str3, this.f5970b);
            }
        }
    }

    /* renamed from: a */
    protected void m66276a(AmazonWebServiceRequest amazonWebServiceRequest, String str) {
        amazonWebServiceRequest.getRequestClientOptions().m66307b(str);
    }

    @Override // com.amazonaws.auth.AWSCognitoIdentityProvider
    /* renamed from: h */
    public void mo66263h() {
        this.f5972d.clear();
    }

    /* renamed from: a */
    protected void m66274a(String str, String str2) {
        String str3 = this.f5970b;
        if (str3 == null || !str3.equals(str)) {
            mo66267c(str);
        }
        String str4 = this.f5971c;
        if (str4 == null || !str4.equals(str2)) {
            this.f5971c = str2;
        }
    }

    @Override // com.amazonaws.auth.AWSIdentityProvider
    /* renamed from: j */
    public String mo65497j() {
        mo66269b();
        String c = mo66260c();
        m66274a(mo66269b(), c);
        return c;
    }
}
