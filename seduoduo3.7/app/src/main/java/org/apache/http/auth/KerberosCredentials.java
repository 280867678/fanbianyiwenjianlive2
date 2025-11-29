package org.apache.http.auth;

import java.io.Serializable;
import java.security.Principal;
import org.ietf.jgss.GSSCredential;

/* loaded from: classes3.dex */
public class KerberosCredentials implements Credentials, Serializable {

    /* renamed from: a */
    public final GSSCredential f42605a;

    @Override // org.apache.http.auth.Credentials
    /* renamed from: b */
    public Principal mo2077b() {
        return null;
    }

    /* renamed from: c */
    public GSSCredential m2083c() {
        return this.f42605a;
    }

    @Override // org.apache.http.auth.Credentials
    public String getPassword() {
        return null;
    }
}
