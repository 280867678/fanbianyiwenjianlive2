package com.google.common.net;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Objects;
import java.io.Serializable;

@Beta
@GwtCompatible
/* loaded from: classes2.dex */
public final class HostAndPort implements Serializable {

    /* renamed from: a */
    public final String f26089a;

    /* renamed from: b */
    public final int f26090b;

    /* renamed from: b */
    public boolean m17224b() {
        return this.f26090b >= 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HostAndPort)) {
            return false;
        }
        HostAndPort hostAndPort = (HostAndPort) obj;
        return Objects.m19052a(this.f26089a, hostAndPort.f26089a) && this.f26090b == hostAndPort.f26090b;
    }

    public int hashCode() {
        return Objects.m19051a(this.f26089a, Integer.valueOf(this.f26090b));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.f26089a.length() + 8);
        if (this.f26089a.indexOf(58) >= 0) {
            sb.append('[');
            sb.append(this.f26089a);
            sb.append(']');
        } else {
            sb.append(this.f26089a);
        }
        if (m17224b()) {
            sb.append(':');
            sb.append(this.f26090b);
        }
        return sb.toString();
    }
}
