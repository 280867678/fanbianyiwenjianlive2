package com;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;

/* compiled from: ۢۖۖۖۢۢۖۢۖۢۖۢۢۢۖۖۖۖۢۢۖۖۖۖۖۖۢۢۖۖ */
/* renamed from: com.oX */
/* loaded from: classes6.dex */
public final class C8590oX extends AbstractC8589oW {

    /* renamed from: a */
    public final X509TrustManager f27689a;

    /* renamed from: b */
    public final Method f27690b;

    public C8590oX(X509TrustManager x509TrustManager, Method method) {
        this.f27690b = method;
        this.f27689a = x509TrustManager;
    }

    @Override // com.AbstractC8589oW
    /* renamed from: a */
    public X509Certificate mo42089a(X509Certificate x509Certificate) {
        try {
            TrustAnchor trustAnchor = (TrustAnchor) this.f27690b.invoke(this.f27689a, x509Certificate);
            if (trustAnchor != null) {
                return trustAnchor.getTrustedCert();
            }
            return null;
        } catch (IllegalAccessException unused) {
            throw new AssertionError();
        } catch (InvocationTargetException unused2) {
            return null;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C8590oX)) {
            return false;
        }
        C8590oX oXVar = (C8590oX) obj;
        return this.f27689a.equals(oXVar.f27689a) && this.f27690b.equals(oXVar.f27690b);
    }

    public int hashCode() {
        return (this.f27690b.hashCode() * 31) + this.f27689a.hashCode();
    }
}
