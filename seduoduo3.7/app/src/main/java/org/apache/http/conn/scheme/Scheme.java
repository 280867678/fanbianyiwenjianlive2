package org.apache.http.conn.scheme;

import java.util.Locale;
import org.apache.http.util.Args;
import org.apache.http.util.LangUtils;

@Deprecated
/* loaded from: classes3.dex */
public final class Scheme {

    /* renamed from: a */
    public final String f42861a;

    /* renamed from: b */
    public final SchemeSocketFactory f42862b;

    /* renamed from: c */
    public final int f42863c;

    /* renamed from: d */
    public final boolean f42864d;

    /* renamed from: e */
    public String f42865e;

    public Scheme(String str, int i, SchemeSocketFactory schemeSocketFactory) {
        Args.m475a(str, "Scheme name");
        Args.m473a(i > 0 && i <= 65535, "Port is invalid");
        Args.m475a(schemeSocketFactory, "Socket factory");
        this.f42861a = str.toLowerCase(Locale.ENGLISH);
        this.f42863c = i;
        if (schemeSocketFactory instanceof SchemeLayeredSocketFactory) {
            this.f42864d = true;
            this.f42862b = schemeSocketFactory;
        } else if (schemeSocketFactory instanceof LayeredSchemeSocketFactory) {
            this.f42864d = true;
            this.f42862b = new SchemeLayeredSocketFactoryAdaptor2((LayeredSchemeSocketFactory) schemeSocketFactory);
        } else {
            this.f42864d = false;
            this.f42862b = schemeSocketFactory;
        }
    }

    /* renamed from: a */
    public final int m1824a() {
        return this.f42863c;
    }

    /* renamed from: b */
    public final String m1822b() {
        return this.f42861a;
    }

    /* renamed from: c */
    public final SchemeSocketFactory m1821c() {
        return this.f42862b;
    }

    /* renamed from: d */
    public final boolean m1820d() {
        return this.f42864d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scheme)) {
            return false;
        }
        Scheme scheme = (Scheme) obj;
        return this.f42861a.equals(scheme.f42861a) && this.f42863c == scheme.f42863c && this.f42864d == scheme.f42864d;
    }

    public int hashCode() {
        return LangUtils.m431a(LangUtils.m432a(LangUtils.m433a(17, this.f42863c), this.f42861a), this.f42864d);
    }

    public final String toString() {
        if (this.f42865e == null) {
            this.f42865e = this.f42861a + ':' + Integer.toString(this.f42863c);
        }
        return this.f42865e;
    }

    /* renamed from: a */
    public final int m1823a(int i) {
        return i <= 0 ? this.f42863c : i;
    }

    @Deprecated
    public Scheme(String str, SocketFactory socketFactory, int i) {
        Args.m475a(str, "Scheme name");
        Args.m475a(socketFactory, "Socket factory");
        Args.m473a(i > 0 && i <= 65535, "Port is invalid");
        this.f42861a = str.toLowerCase(Locale.ENGLISH);
        if (socketFactory instanceof LayeredSocketFactory) {
            this.f42862b = new SchemeLayeredSocketFactoryAdaptor((LayeredSocketFactory) socketFactory);
            this.f42864d = true;
        } else {
            this.f42862b = new SchemeSocketFactoryAdaptor(socketFactory);
            this.f42864d = false;
        }
        this.f42863c = i;
    }
}
