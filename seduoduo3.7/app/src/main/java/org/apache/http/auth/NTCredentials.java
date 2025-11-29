package org.apache.http.auth;

import java.io.Serializable;
import java.security.Principal;
import java.util.Locale;
import org.apache.http.util.Args;
import org.apache.http.util.LangUtils;

/* loaded from: classes3.dex */
public class NTCredentials implements Credentials, Serializable {

    /* renamed from: a */
    public final NTUserPrincipal f42606a;

    /* renamed from: b */
    public final String f42607b;

    /* renamed from: c */
    public final String f42608c;

    public NTCredentials(String str, String str2, String str3, String str4) {
        Args.m475a(str, "User name");
        this.f42606a = new NTUserPrincipal(str4, str);
        this.f42607b = str2;
        if (str3 != null) {
            this.f42608c = str3.toUpperCase(Locale.ROOT);
        } else {
            this.f42608c = null;
        }
    }

    @Override // org.apache.http.auth.Credentials
    /* renamed from: b */
    public Principal mo2077b() {
        return this.f42606a;
    }

    /* renamed from: c */
    public String m2082c() {
        return this.f42606a.m2079b();
    }

    /* renamed from: d */
    public String m2081d() {
        return this.f42606a.m2078c();
    }

    /* renamed from: e */
    public String m2080e() {
        return this.f42608c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NTCredentials)) {
            return false;
        }
        NTCredentials nTCredentials = (NTCredentials) obj;
        return LangUtils.m430a(this.f42606a, nTCredentials.f42606a) && LangUtils.m430a(this.f42608c, nTCredentials.f42608c);
    }

    @Override // org.apache.http.auth.Credentials
    public String getPassword() {
        return this.f42607b;
    }

    public int hashCode() {
        return LangUtils.m432a(LangUtils.m432a(17, this.f42606a), this.f42608c);
    }

    public String toString() {
        return "[principal: " + this.f42606a + "][workstation: " + this.f42608c + "]";
    }
}
