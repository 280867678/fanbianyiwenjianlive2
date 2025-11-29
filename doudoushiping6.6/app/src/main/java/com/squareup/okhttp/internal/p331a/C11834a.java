package com.squareup.okhttp.internal.p331a;

import com.squareup.okhttp.AbstractC11811b;
import com.squareup.okhttp.C11825g;
import com.squareup.okhttp.C11938j;
import com.squareup.okhttp.C11952s;
import com.squareup.okhttp.C11958u;
import java.io.IOException;
import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.URL;
import java.util.List;

/* renamed from: com.squareup.okhttp.internal.a.a */
/* loaded from: classes5.dex */
public final class C11834a implements AbstractC11811b {

    /* renamed from: a */
    public static final AbstractC11811b f40175a = new C11834a();

    @Override // com.squareup.okhttp.AbstractC11811b
    /* renamed from: a */
    public C11952s mo32651a(Proxy proxy, C11958u uVar) throws IOException {
        PasswordAuthentication requestPasswordAuthentication;
        List<C11825g> n = uVar.m31917n();
        C11952s a = uVar.m31943a();
        URL a2 = a.m31988a();
        int size = n.size();
        for (int i = 0; i < size; i++) {
            C11825g gVar = n.get(i);
            if ("Basic".equalsIgnoreCase(gVar.m32690a()) && (requestPasswordAuthentication = Authenticator.requestPasswordAuthentication(a2.getHost(), m32650a(proxy, a2), a2.getPort(), a2.getProtocol(), gVar.m32689b(), gVar.m32690a(), a2, Authenticator.RequestorType.SERVER)) != null) {
                return a.m31973h().m31963a("Authorization", C11938j.m32100a(requestPasswordAuthentication.getUserName(), new String(requestPasswordAuthentication.getPassword()))).m31953d();
            }
        }
        return null;
    }

    @Override // com.squareup.okhttp.AbstractC11811b
    /* renamed from: b */
    public C11952s mo32648b(Proxy proxy, C11958u uVar) throws IOException {
        List<C11825g> n = uVar.m31917n();
        C11952s a = uVar.m31943a();
        URL a2 = a.m31988a();
        int size = n.size();
        for (int i = 0; i < size; i++) {
            C11825g gVar = n.get(i);
            if ("Basic".equalsIgnoreCase(gVar.m32690a())) {
                InetSocketAddress inetSocketAddress = (InetSocketAddress) proxy.address();
                PasswordAuthentication requestPasswordAuthentication = Authenticator.requestPasswordAuthentication(inetSocketAddress.getHostName(), m32650a(proxy, a2), inetSocketAddress.getPort(), a2.getProtocol(), gVar.m32689b(), gVar.m32690a(), a2, Authenticator.RequestorType.PROXY);
                if (requestPasswordAuthentication != null) {
                    return a.m31973h().m31963a("Proxy-Authorization", C11938j.m32100a(requestPasswordAuthentication.getUserName(), new String(requestPasswordAuthentication.getPassword()))).m31953d();
                }
            }
        }
        return null;
    }

    /* renamed from: a */
    private InetAddress m32650a(Proxy proxy, URL url) throws IOException {
        return (proxy == null || proxy.type() == Proxy.Type.DIRECT) ? InetAddress.getByName(url.getHost()) : ((InetSocketAddress) proxy.address()).getAddress();
    }
}
