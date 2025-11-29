package org.eclipse.jetty.util.p577f;

import java.net.Socket;
import java.security.Principal;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509KeyManager;

/* renamed from: org.eclipse.jetty.util.f.b */
/* loaded from: classes.dex */
public class C20931b implements X509KeyManager {

    /* renamed from: a */
    private String f65174a;

    /* renamed from: b */
    private X509KeyManager f65175b;

    public C20931b(String str, X509KeyManager x509KeyManager) throws Exception {
        this.f65174a = str;
        this.f65175b = x509KeyManager;
    }

    @Override // javax.net.ssl.X509KeyManager
    public String chooseClientAlias(String[] strArr, Principal[] principalArr, Socket socket) {
        String str = this.f65174a;
        return str == null ? this.f65175b.chooseClientAlias(strArr, principalArr, socket) : str;
    }

    @Override // javax.net.ssl.X509KeyManager
    public String chooseServerAlias(String str, Principal[] principalArr, Socket socket) {
        String str2 = this.f65174a;
        return str2 == null ? this.f65175b.chooseServerAlias(str, principalArr, socket) : str2;
    }

    @Override // javax.net.ssl.X509KeyManager
    public String[] getClientAliases(String str, Principal[] principalArr) {
        return this.f65175b.getClientAliases(str, principalArr);
    }

    @Override // javax.net.ssl.X509KeyManager
    public String[] getServerAliases(String str, Principal[] principalArr) {
        return this.f65175b.getServerAliases(str, principalArr);
    }

    @Override // javax.net.ssl.X509KeyManager
    public X509Certificate[] getCertificateChain(String str) {
        return this.f65175b.getCertificateChain(str);
    }

    @Override // javax.net.ssl.X509KeyManager
    public PrivateKey getPrivateKey(String str) {
        return this.f65175b.getPrivateKey(str);
    }
}
