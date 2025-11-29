package org.apache.http.auth;

import java.io.Serializable;
import java.security.Principal;
import java.util.Locale;
import org.apache.http.util.Args;
import org.apache.http.util.LangUtils;

/* loaded from: classes3.dex */
public class NTUserPrincipal implements Principal, Serializable {

    /* renamed from: a */
    public final String f42609a;

    /* renamed from: b */
    public final String f42610b;

    /* renamed from: c */
    public final String f42611c;

    public NTUserPrincipal(String str, String str2) {
        Args.m475a(str2, "User name");
        this.f42609a = str2;
        if (str != null) {
            this.f42610b = str.toUpperCase(Locale.ROOT);
        } else {
            this.f42610b = null;
        }
        String str3 = this.f42610b;
        if (str3 == null || str3.isEmpty()) {
            this.f42611c = this.f42609a;
            return;
        }
        this.f42611c = this.f42610b + '\\' + this.f42609a;
    }

    /* renamed from: b */
    public String m2079b() {
        return this.f42610b;
    }

    /* renamed from: c */
    public String m2078c() {
        return this.f42609a;
    }

    @Override // java.security.Principal
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NTUserPrincipal)) {
            return false;
        }
        NTUserPrincipal nTUserPrincipal = (NTUserPrincipal) obj;
        return LangUtils.m430a(this.f42609a, nTUserPrincipal.f42609a) && LangUtils.m430a(this.f42610b, nTUserPrincipal.f42610b);
    }

    @Override // java.security.Principal
    public String getName() {
        return this.f42611c;
    }

    @Override // java.security.Principal
    public int hashCode() {
        return LangUtils.m432a(LangUtils.m432a(17, this.f42609a), this.f42610b);
    }

    @Override // java.security.Principal
    public String toString() {
        return this.f42611c;
    }
}
