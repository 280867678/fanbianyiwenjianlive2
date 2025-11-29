package org.apache.http.auth;

import java.io.Serializable;
import java.security.Principal;
import org.apache.http.util.Args;
import org.apache.http.util.LangUtils;

/* loaded from: classes3.dex */
public final class BasicUserPrincipal implements Principal, Serializable {

    /* renamed from: a */
    public final String f42601a;

    public BasicUserPrincipal(String str) {
        Args.m475a(str, "User name");
        this.f42601a = str;
    }

    @Override // java.security.Principal
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BasicUserPrincipal) && LangUtils.m430a(this.f42601a, ((BasicUserPrincipal) obj).f42601a);
    }

    @Override // java.security.Principal
    public String getName() {
        return this.f42601a;
    }

    @Override // java.security.Principal
    public int hashCode() {
        return LangUtils.m432a(17, this.f42601a);
    }

    @Override // java.security.Principal
    public String toString() {
        return "[principal: " + this.f42601a + "]";
    }
}
