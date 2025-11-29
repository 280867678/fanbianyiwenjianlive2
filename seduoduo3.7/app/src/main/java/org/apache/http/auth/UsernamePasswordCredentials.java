package org.apache.http.auth;

import java.io.Serializable;
import java.security.Principal;
import org.apache.http.util.Args;
import org.apache.http.util.LangUtils;

/* loaded from: classes3.dex */
public class UsernamePasswordCredentials implements Credentials, Serializable {

    /* renamed from: a */
    public final BasicUserPrincipal f42612a;

    /* renamed from: b */
    public final String f42613b;

    @Deprecated
    public UsernamePasswordCredentials(String str) {
        Args.m475a(str, "Username:password string");
        int indexOf = str.indexOf(58);
        if (indexOf >= 0) {
            this.f42612a = new BasicUserPrincipal(str.substring(0, indexOf));
            this.f42613b = str.substring(indexOf + 1);
            return;
        }
        this.f42612a = new BasicUserPrincipal(str);
        this.f42613b = null;
    }

    @Override // org.apache.http.auth.Credentials
    /* renamed from: b */
    public Principal mo2077b() {
        return this.f42612a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UsernamePasswordCredentials) && LangUtils.m430a(this.f42612a, ((UsernamePasswordCredentials) obj).f42612a);
    }

    @Override // org.apache.http.auth.Credentials
    public String getPassword() {
        return this.f42613b;
    }

    public int hashCode() {
        return this.f42612a.hashCode();
    }

    public String toString() {
        return this.f42612a.toString();
    }

    public UsernamePasswordCredentials(String str, String str2) {
        Args.m475a(str, "Username");
        this.f42612a = new BasicUserPrincipal(str);
        this.f42613b = str2;
    }
}
