package org.bouncycastle.est.jcajce;

import java.security.GeneralSecurityException;
import java.util.Set;
import javax.net.ssl.SSLSocketFactory;
import org.bouncycastle.est.ESTClientSourceProvider;

class DefaultESTClientSourceProvider implements ESTClientSourceProvider {
    private final Long absoluteLimit;
    private final ChannelBindingProvider bindingProvider;
    private final Set<String> cipherSuites;
    private final boolean filterSupportedSuites;
    private final JsseHostnameAuthorizer hostNameAuthorizer;
    private final SSLSocketFactory sslSocketFactory;
    private final int timeout;

    public DefaultESTClientSourceProvider(SSLSocketFactory sSLSocketFactory, JsseHostnameAuthorizer jsseHostnameAuthorizer, int i, ChannelBindingProvider channelBindingProvider, Set<String> set, Long l, boolean z) throws GeneralSecurityException {
        this.sslSocketFactory = sSLSocketFactory;
        this.hostNameAuthorizer = jsseHostnameAuthorizer;
        this.timeout = i;
        this.bindingProvider = channelBindingProvider;
        this.cipherSuites = set;
        this.absoluteLimit = l;
        this.filterSupportedSuites = z;
    }

    public org.bouncycastle.est.Source makeSource(java.lang.String r6, int r7) throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
        r0 = r5.sslSocketFactory;
        r7 = r0.createSocket(r6, r7);
        r7 = (javax.net.ssl.SSLSocket) r7;
        r0 = r5.timeout;
        r7.setSoTimeout(r0);
        r0 = r5.cipherSuites;
        if (r0 == 0) goto L_0x0080;
    L_0x0011:
        r0 = r0.isEmpty();
        if (r0 != 0) goto L_0x0080;
    L_0x0017:
        r0 = r5.filterSupportedSuites;
        if (r0 == 0) goto L_0x006f;
    L_0x001b:
        r0 = new java.util.HashSet;
        r0.<init>();
        r1 = r7.getSupportedCipherSuites();
        r2 = 0;
    L_0x0025:
        r3 = r1.length;
        if (r2 == r3) goto L_0x0030;
    L_0x0028:
        r3 = r1[r2];
        r0.add(r3);
        r2 = r2 + 1;
        goto L_0x0025;
    L_0x0030:
        r1 = new java.util.ArrayList;
        r1.<init>();
        r2 = r5.cipherSuites;
        r2 = r2.iterator();
    L_0x003b:
        r3 = r2.hasNext();
        if (r3 == 0) goto L_0x0051;
    L_0x0041:
        r3 = r2.next();
        r3 = (java.lang.String) r3;
        r4 = r0.contains(r3);
        if (r4 == 0) goto L_0x003b;
    L_0x004d:
        r1.add(r3);
        goto L_0x003b;
    L_0x0051:
        r0 = r1.isEmpty();
        if (r0 != 0) goto L_0x0067;
    L_0x0057:
        r0 = r1.size();
        r0 = new java.lang.String[r0];
        r0 = r1.toArray(r0);
        r0 = (java.lang.String[]) r0;
        r7.setEnabledCipherSuites(r0);
        goto L_0x0080;
    L_0x0067:
        r6 = new java.lang.IllegalStateException;
        r7 = "No supplied cipher suite is supported by the provider.";
        r6.<init>(r7);
        throw r6;
    L_0x006f:
        r0 = r5.cipherSuites;
        r1 = r0.size();
        r1 = new java.lang.String[r1];
        r0 = r0.toArray(r1);
        r0 = (java.lang.String[]) r0;
        r7.setEnabledCipherSuites(r0);
    L_0x0080:
        r7.startHandshake();
        r0 = r5.hostNameAuthorizer;
        if (r0 == 0) goto L_0x009a;
    L_0x0087:
        r1 = r7.getSession();
        r0 = r0.verified(r6, r1);
        if (r0 == 0) goto L_0x0092;
    L_0x0091:
        goto L_0x009a;
    L_0x0092:
        r6 = new java.io.IOException;
        r7 = "Host name could not be verified.";
        r6.<init>(r7);
        throw r6;
    L_0x009a:
        r0 = r7.getSession();
        r0 = r0.getCipherSuite();
        r0 = org.bouncycastle.util.Strings.toLowerCase(r0);
        r1 = "_des_";
        r1 = r0.contains(r1);
        if (r1 != 0) goto L_0x015d;
    L_0x00ae:
        r1 = "_des40_";
        r1 = r0.contains(r1);
        if (r1 != 0) goto L_0x015d;
    L_0x00b6:
        r1 = "_3des_";
        r0 = r0.contains(r1);
        if (r0 != 0) goto L_0x015d;
    L_0x00be:
        r0 = r7.getSession();
        r0 = r0.getCipherSuite();
        r0 = org.bouncycastle.util.Strings.toLowerCase(r0);
        r1 = "null";
        r0 = r0.contains(r1);
        if (r0 != 0) goto L_0x0155;
    L_0x00d2:
        r0 = r7.getSession();
        r0 = r0.getCipherSuite();
        r0 = org.bouncycastle.util.Strings.toLowerCase(r0);
        r1 = "anon";
        r0 = r0.contains(r1);
        if (r0 != 0) goto L_0x014d;
    L_0x00e6:
        r0 = r7.getSession();
        r0 = r0.getCipherSuite();
        r0 = org.bouncycastle.util.Strings.toLowerCase(r0);
        r1 = "export";
        r0 = r0.contains(r1);
        if (r0 != 0) goto L_0x0145;
    L_0x00fa:
        r0 = r7.getSession();
        r0 = r0.getProtocol();
        r1 = "tlsv1";
        r0 = r0.equalsIgnoreCase(r1);
        if (r0 != 0) goto L_0x013a;
    L_0x010a:
        r0 = r5.hostNameAuthorizer;
        if (r0 == 0) goto L_0x0130;
    L_0x010e:
        r1 = r7.getSession();
        r0 = r0.verified(r6, r1);
        if (r0 == 0) goto L_0x0119;
    L_0x0118:
        goto L_0x0130;
    L_0x0119:
        r7 = new java.io.IOException;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "Hostname was not verified: ";
        r0.append(r1);
        r0.append(r6);
        r6 = r0.toString();
        r7.<init>(r6);
        throw r7;
    L_0x0130:
        r6 = new org.bouncycastle.est.jcajce.LimitedSSLSocketSource;
        r0 = r5.bindingProvider;
        r1 = r5.absoluteLimit;
        r6.<init>(r7, r0, r1);
        return r6;
    L_0x013a:
        r7.close();	 Catch:{ Exception -> 0x013d }
    L_0x013d:
        r6 = new java.io.IOException;
        r7 = "EST clients must not use TLSv1";
        r6.<init>(r7);
        throw r6;
    L_0x0145:
        r6 = new java.io.IOException;
        r7 = "EST clients must not use export ciphers";
        r6.<init>(r7);
        throw r6;
    L_0x014d:
        r6 = new java.io.IOException;
        r7 = "EST clients must not use anon ciphers";
        r6.<init>(r7);
        throw r6;
    L_0x0155:
        r6 = new java.io.IOException;
        r7 = "EST clients must not use NULL ciphers";
        r6.<init>(r7);
        throw r6;
    L_0x015d:
        r6 = new java.io.IOException;
        r7 = "EST clients must not use DES ciphers";
        r6.<init>(r7);
        goto L_0x0166;
    L_0x0165:
        throw r6;
    L_0x0166:
        goto L_0x0165;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.est.jcajce.DefaultESTClientSourceProvider.makeSource(java.lang.String, int):org.bouncycastle.est.Source");
    }
}
