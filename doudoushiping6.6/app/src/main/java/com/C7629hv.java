package com;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;

/* compiled from: ۖۢۢۖۖۢۢۖۢۢۢۢۖۖۖۖۢۢۢۢۢۖۢۖۢۖۖۢۢۢ */
/* renamed from: com.hv */
/* loaded from: classes6.dex */
public final class C7629hv extends AbstractC7610hu {

    /* renamed from: a */
    public final Object f25454a;

    /* renamed from: b */
    public final Method f25455b;

    public C7629hv(Object obj, Method method) {
        this.f25454a = obj;
        this.f25455b = method;
    }

    @Override // com.AbstractC7610hu
    /* renamed from: a */
    public List<Certificate> mo43544a(List<Certificate> list, String str) {
        try {
            return (List) this.f25455b.invoke(this.f25454a, (X509Certificate[]) list.toArray(new X509Certificate[list.size()]), "RSA", str);
        } catch (IllegalAccessException e) {
            throw new AssertionError(e);
        } catch (InvocationTargetException e2) {
            SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e2.getMessage());
            sSLPeerUnverifiedException.initCause(e2);
            throw sSLPeerUnverifiedException;
        }
    }

    public boolean equals(Object obj) {
        return obj instanceof C7629hv;
    }

    public int hashCode() {
        return 0;
    }
}
