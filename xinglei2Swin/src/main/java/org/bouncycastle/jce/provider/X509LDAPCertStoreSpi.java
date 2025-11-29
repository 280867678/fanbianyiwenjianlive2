package org.bouncycastle.jce.provider;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.cert.CRL;
import java.security.cert.CRLSelector;
import java.security.cert.CertStoreException;
import java.security.cert.CertStoreParameters;
import java.security.cert.CertStoreSpi;
import java.security.cert.CertificateFactory;
import java.security.cert.X509CRLSelector;
import java.security.cert.X509CertSelector;
import java.util.Collection;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Properties;
import java.util.Set;
import javax.naming.NamingException;
import javax.naming.directory.DirContext;
import javax.naming.directory.InitialDirContext;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.jce.X509LDAPCertStoreParameters;

public class X509LDAPCertStoreSpi extends CertStoreSpi {
    private static String LDAP_PROVIDER = "com.sun.jndi.ldap.LdapCtxFactory";
    private static String REFERRALS_IGNORE = "ignore";
    private static final String SEARCH_SECURITY_LEVEL = "none";
    private static final String URL_CONTEXT_PREFIX = "com.sun.jndi.url";
    private X509LDAPCertStoreParameters params;

    public X509LDAPCertStoreSpi(CertStoreParameters certStoreParameters) throws InvalidAlgorithmParameterException {
        super(certStoreParameters);
        if (certStoreParameters instanceof X509LDAPCertStoreParameters) {
            this.params = (X509LDAPCertStoreParameters) certStoreParameters;
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(X509LDAPCertStoreSpi.class.getName());
        stringBuilder.append(": parameter must be a ");
        stringBuilder.append(X509LDAPCertStoreParameters.class.getName());
        stringBuilder.append(" object\n");
        stringBuilder.append(certStoreParameters.toString());
        throw new InvalidAlgorithmParameterException(stringBuilder.toString());
    }

    private Set certSubjectSerialSearch(X509CertSelector x509CertSelector, String[] strArr, String str, String str2) throws CertStoreException {
        StringBuilder stringBuilder;
        Set hashSet = new HashSet();
        try {
            Collection search;
            String str3;
            String str4 = "*";
            if (x509CertSelector.getSubjectAsBytes() == null) {
                if (x509CertSelector.getSubjectAsString() == null) {
                    if (x509CertSelector.getCertificate() == null) {
                        search = search(str, str4, strArr);
                        hashSet.addAll(search);
                        return hashSet;
                    }
                }
            }
            String str5 = null;
            String str6 = "RFC1779";
            if (x509CertSelector.getCertificate() != null) {
                String name = x509CertSelector.getCertificate().getSubjectX500Principal().getName(str6);
                str5 = x509CertSelector.getCertificate().getSerialNumber().toString();
                str3 = name;
            } else {
                str3 = x509CertSelector.getSubjectAsBytes() != null ? new X500Principal(x509CertSelector.getSubjectAsBytes()).getName(str6) : x509CertSelector.getSubjectAsString();
            }
            str3 = parseDN(str3, str2);
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(str4);
            stringBuilder2.append(str3);
            stringBuilder2.append(str4);
            hashSet.addAll(search(str, stringBuilder2.toString(), strArr));
            if (!(str5 == null || this.params.getSearchForSerialNumberIn() == null)) {
                str3 = this.params.getSearchForSerialNumberIn();
                stringBuilder = new StringBuilder();
                stringBuilder.append(str4);
                stringBuilder.append(str5);
                stringBuilder.append(str4);
                search = search(str3, stringBuilder.toString(), strArr);
                hashSet.addAll(search);
            }
            return hashSet;
        } catch (IOException e) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("exception processing selector: ");
            stringBuilder.append(e);
            throw new CertStoreException(stringBuilder.toString());
        }
    }

    private DirContext connectLDAP() throws NamingException {
        Hashtable properties = new Properties();
        properties.setProperty("java.naming.factory.initial", LDAP_PROVIDER);
        properties.setProperty("java.naming.batchsize", "0");
        properties.setProperty("java.naming.provider.url", this.params.getLdapURL());
        properties.setProperty("java.naming.factory.url.pkgs", URL_CONTEXT_PREFIX);
        properties.setProperty("java.naming.referral", REFERRALS_IGNORE);
        properties.setProperty("java.naming.security.authentication", "none");
        return new InitialDirContext(properties);
    }

    private Set getCACertificates(X509CertSelector x509CertSelector) throws CertStoreException {
        String[] strArr = new String[]{this.params.getCACertificateAttribute()};
        Set certSubjectSerialSearch = certSubjectSerialSearch(x509CertSelector, strArr, this.params.getLdapCACertificateAttributeName(), this.params.getCACertificateSubjectAttributeName());
        if (certSubjectSerialSearch.isEmpty()) {
            certSubjectSerialSearch.addAll(search(null, "*", strArr));
        }
        return certSubjectSerialSearch;
    }

    private Set getCrossCertificates(X509CertSelector x509CertSelector) throws CertStoreException {
        String[] strArr = new String[]{this.params.getCrossCertificateAttribute()};
        Set certSubjectSerialSearch = certSubjectSerialSearch(x509CertSelector, strArr, this.params.getLdapCrossCertificateAttributeName(), this.params.getCrossCertificateSubjectAttributeName());
        if (certSubjectSerialSearch.isEmpty()) {
            certSubjectSerialSearch.addAll(search(null, "*", strArr));
        }
        return certSubjectSerialSearch;
    }

    private Set getEndCertificates(X509CertSelector x509CertSelector) throws CertStoreException {
        return certSubjectSerialSearch(x509CertSelector, new String[]{this.params.getUserCertificateAttribute()}, this.params.getLdapUserCertificateAttributeName(), this.params.getUserCertificateSubjectAttributeName());
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.lang.String parseDN(java.lang.String r5, java.lang.String r6) {
        /*
        r4 = this;
        r0 = r5.toLowerCase();
        r1 = r6.toLowerCase();
        r0 = r0.indexOf(r1);
        r6 = r6.length();
        r0 = r0 + r6;
        r5 = r5.substring(r0);
        r6 = 44;
        r0 = r5.indexOf(r6);
        r1 = -1;
        if (r0 != r1) goto L_0x0022;
    L_0x001e:
        r0 = r5.length();
    L_0x0022:
        r2 = r0 + -1;
        r2 = r5.charAt(r2);
        r3 = 92;
        if (r2 != r3) goto L_0x0035;
    L_0x002c:
        r0 = r0 + 1;
        r0 = r5.indexOf(r6, r0);
        if (r0 != r1) goto L_0x0022;
    L_0x0034:
        goto L_0x001e;
    L_0x0035:
        r6 = 0;
        r5 = r5.substring(r6, r0);
        r0 = 61;
        r0 = r5.indexOf(r0);
        r1 = 1;
        r0 = r0 + r1;
        r5 = r5.substring(r0);
        r0 = r5.charAt(r6);
        r2 = 32;
        if (r0 != r2) goto L_0x0052;
    L_0x004e:
        r5 = r5.substring(r1);
    L_0x0052:
        r0 = "\"";
        r2 = r5.startsWith(r0);
        if (r2 == 0) goto L_0x005e;
    L_0x005a:
        r5 = r5.substring(r1);
    L_0x005e:
        r0 = r5.endsWith(r0);
        if (r0 == 0) goto L_0x006d;
    L_0x0064:
        r0 = r5.length();
        r0 = r0 - r1;
        r5 = r5.substring(r6, r0);
    L_0x006d:
        return r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.X509LDAPCertStoreSpi.parseDN(java.lang.String, java.lang.String):java.lang.String");
    }

    private java.util.Set search(java.lang.String r8, java.lang.String r9, java.lang.String[] r10) throws java.security.cert.CertStoreException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r7 = this;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r0.append(r8);
        r1 = "=";
        r0.append(r1);
        r0.append(r9);
        r9 = r0.toString();
        r0 = 0;
        if (r8 != 0) goto L_0x0018;
    L_0x0017:
        r9 = r0;
    L_0x0018:
        r8 = new java.util.HashSet;
        r8.<init>();
        r0 = r7.connectLDAP();	 Catch:{ Exception -> 0x00b9 }
        r1 = new javax.naming.directory.SearchControls;	 Catch:{ Exception -> 0x00b9 }
        r1.<init>();	 Catch:{ Exception -> 0x00b9 }
        r2 = 2;	 Catch:{ Exception -> 0x00b9 }
        r1.setSearchScope(r2);	 Catch:{ Exception -> 0x00b9 }
        r2 = 0;	 Catch:{ Exception -> 0x00b9 }
        r1.setCountLimit(r2);	 Catch:{ Exception -> 0x00b9 }
        r2 = 0;	 Catch:{ Exception -> 0x00b9 }
        r3 = 0;	 Catch:{ Exception -> 0x00b9 }
    L_0x0031:
        r4 = r10.length;	 Catch:{ Exception -> 0x00b9 }
        if (r3 >= r4) goto L_0x00b1;	 Catch:{ Exception -> 0x00b9 }
    L_0x0034:
        r4 = 1;	 Catch:{ Exception -> 0x00b9 }
        r4 = new java.lang.String[r4];	 Catch:{ Exception -> 0x00b9 }
        r5 = r10[r3];	 Catch:{ Exception -> 0x00b9 }
        r4[r2] = r5;	 Catch:{ Exception -> 0x00b9 }
        r1.setReturningAttributes(r4);	 Catch:{ Exception -> 0x00b9 }
        r5 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x00b9 }
        r5.<init>();	 Catch:{ Exception -> 0x00b9 }
        r6 = "(&(";	 Catch:{ Exception -> 0x00b9 }
        r5.append(r6);	 Catch:{ Exception -> 0x00b9 }
        r5.append(r9);	 Catch:{ Exception -> 0x00b9 }
        r6 = ")(";	 Catch:{ Exception -> 0x00b9 }
        r5.append(r6);	 Catch:{ Exception -> 0x00b9 }
        r6 = r4[r2];	 Catch:{ Exception -> 0x00b9 }
        r5.append(r6);	 Catch:{ Exception -> 0x00b9 }
        r6 = "=*))";	 Catch:{ Exception -> 0x00b9 }
        r5.append(r6);	 Catch:{ Exception -> 0x00b9 }
        r5 = r5.toString();	 Catch:{ Exception -> 0x00b9 }
        if (r9 != 0) goto L_0x0078;	 Catch:{ Exception -> 0x00b9 }
    L_0x0060:
        r5 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x00b9 }
        r5.<init>();	 Catch:{ Exception -> 0x00b9 }
        r6 = "(";	 Catch:{ Exception -> 0x00b9 }
        r5.append(r6);	 Catch:{ Exception -> 0x00b9 }
        r4 = r4[r2];	 Catch:{ Exception -> 0x00b9 }
        r5.append(r4);	 Catch:{ Exception -> 0x00b9 }
        r4 = "=*)";	 Catch:{ Exception -> 0x00b9 }
        r5.append(r4);	 Catch:{ Exception -> 0x00b9 }
        r5 = r5.toString();	 Catch:{ Exception -> 0x00b9 }
    L_0x0078:
        r4 = r7.params;	 Catch:{ Exception -> 0x00b9 }
        r4 = r4.getBaseDN();	 Catch:{ Exception -> 0x00b9 }
        r4 = r0.search(r4, r5, r1);	 Catch:{ Exception -> 0x00b9 }
    L_0x0082:
        r5 = r4.hasMoreElements();	 Catch:{ Exception -> 0x00b9 }
        if (r5 == 0) goto L_0x00ae;	 Catch:{ Exception -> 0x00b9 }
    L_0x0088:
        r5 = r4.next();	 Catch:{ Exception -> 0x00b9 }
        r5 = (javax.naming.directory.SearchResult) r5;	 Catch:{ Exception -> 0x00b9 }
        r5 = r5.getAttributes();	 Catch:{ Exception -> 0x00b9 }
        r5 = r5.getAll();	 Catch:{ Exception -> 0x00b9 }
        r5 = r5.next();	 Catch:{ Exception -> 0x00b9 }
        r5 = (javax.naming.directory.Attribute) r5;	 Catch:{ Exception -> 0x00b9 }
        r5 = r5.getAll();	 Catch:{ Exception -> 0x00b9 }
    L_0x00a0:
        r6 = r5.hasMore();	 Catch:{ Exception -> 0x00b9 }
        if (r6 == 0) goto L_0x0082;	 Catch:{ Exception -> 0x00b9 }
    L_0x00a6:
        r6 = r5.next();	 Catch:{ Exception -> 0x00b9 }
        r8.add(r6);	 Catch:{ Exception -> 0x00b9 }
        goto L_0x00a0;
    L_0x00ae:
        r3 = r3 + 1;
        goto L_0x0031;
    L_0x00b1:
        if (r0 == 0) goto L_0x00b6;
    L_0x00b3:
        r0.close();	 Catch:{ Exception -> 0x00b6 }
    L_0x00b6:
        return r8;
    L_0x00b7:
        r8 = move-exception;
        goto L_0x00d1;
    L_0x00b9:
        r8 = move-exception;
        r9 = new java.security.cert.CertStoreException;	 Catch:{ all -> 0x00b7 }
        r10 = new java.lang.StringBuilder;	 Catch:{ all -> 0x00b7 }
        r10.<init>();	 Catch:{ all -> 0x00b7 }
        r1 = "Error getting results from LDAP directory ";	 Catch:{ all -> 0x00b7 }
        r10.append(r1);	 Catch:{ all -> 0x00b7 }
        r10.append(r8);	 Catch:{ all -> 0x00b7 }
        r8 = r10.toString();	 Catch:{ all -> 0x00b7 }
        r9.<init>(r8);	 Catch:{ all -> 0x00b7 }
        throw r9;	 Catch:{ all -> 0x00b7 }
    L_0x00d1:
        if (r0 == 0) goto L_0x00d6;
    L_0x00d3:
        r0.close();	 Catch:{ Exception -> 0x00d6 }
    L_0x00d6:
        goto L_0x00d8;
    L_0x00d7:
        throw r8;
    L_0x00d8:
        goto L_0x00d7;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.X509LDAPCertStoreSpi.search(java.lang.String, java.lang.String, java.lang.String[]):java.util.Set");
    }

    public Collection engineGetCRLs(CRLSelector cRLSelector) throws CertStoreException {
        String[] strArr = new String[]{this.params.getCertificateRevocationListAttribute()};
        if (cRLSelector instanceof X509CRLSelector) {
            X509CRLSelector x509CRLSelector = (X509CRLSelector) cRLSelector;
            Collection hashSet = new HashSet();
            String ldapCertificateRevocationListAttributeName = this.params.getLdapCertificateRevocationListAttributeName();
            Set<byte[]> hashSet2 = new HashSet();
            String str = "*";
            if (x509CRLSelector.getIssuerNames() != null) {
                for (Object next : x509CRLSelector.getIssuerNames()) {
                    String certificateRevocationListIssuerAttributeName;
                    String str2;
                    if (next instanceof String) {
                        certificateRevocationListIssuerAttributeName = this.params.getCertificateRevocationListIssuerAttributeName();
                        str2 = (String) next;
                    } else {
                        certificateRevocationListIssuerAttributeName = this.params.getCertificateRevocationListIssuerAttributeName();
                        str2 = new X500Principal((byte[]) next).getName("RFC1779");
                    }
                    str2 = parseDN(str2, certificateRevocationListIssuerAttributeName);
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(str);
                    stringBuilder.append(str2);
                    stringBuilder.append(str);
                    hashSet2.addAll(search(ldapCertificateRevocationListAttributeName, stringBuilder.toString(), strArr));
                }
            } else {
                hashSet2.addAll(search(ldapCertificateRevocationListAttributeName, str, strArr));
            }
            hashSet2.addAll(search(null, str, strArr));
            try {
                CertificateFactory instance = CertificateFactory.getInstance("X.509", BouncyCastleProvider.PROVIDER_NAME);
                for (byte[] byteArrayInputStream : hashSet2) {
                    CRL generateCRL = instance.generateCRL(new ByteArrayInputStream(byteArrayInputStream));
                    if (x509CRLSelector.match(generateCRL)) {
                        hashSet.add(generateCRL);
                    }
                }
                return hashSet;
            } catch (Exception e) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("CRL cannot be constructed from LDAP result ");
                stringBuilder2.append(e);
                throw new CertStoreException(stringBuilder2.toString());
            }
        }
        throw new CertStoreException("selector is not a X509CRLSelector");
    }

    public java.util.Collection engineGetCertificates(java.security.cert.CertSelector r7) throws java.security.cert.CertStoreException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r6 = this;
        r0 = r7 instanceof java.security.cert.X509CertSelector;
        if (r0 == 0) goto L_0x00b1;
    L_0x0004:
        r7 = (java.security.cert.X509CertSelector) r7;
        r0 = new java.util.HashSet;
        r0.<init>();
        r1 = r6.getEndCertificates(r7);
        r2 = r6.getCACertificates(r7);
        r1.addAll(r2);
        r2 = r6.getCrossCertificates(r7);
        r1.addAll(r2);
        r1 = r1.iterator();
        r2 = "X.509";	 Catch:{ Exception -> 0x0099 }
        r3 = "BC";	 Catch:{ Exception -> 0x0099 }
        r2 = java.security.cert.CertificateFactory.getInstance(r2, r3);	 Catch:{ Exception -> 0x0099 }
    L_0x0029:
        r3 = r1.hasNext();	 Catch:{ Exception -> 0x0099 }
        if (r3 == 0) goto L_0x0098;	 Catch:{ Exception -> 0x0099 }
    L_0x002f:
        r3 = r1.next();	 Catch:{ Exception -> 0x0099 }
        r3 = (byte[]) r3;	 Catch:{ Exception -> 0x0099 }
        if (r3 == 0) goto L_0x0029;	 Catch:{ Exception -> 0x0099 }
    L_0x0037:
        r4 = r3.length;	 Catch:{ Exception -> 0x0099 }
        if (r4 != 0) goto L_0x003b;	 Catch:{ Exception -> 0x0099 }
    L_0x003a:
        goto L_0x0029;	 Catch:{ Exception -> 0x0099 }
    L_0x003b:
        r4 = new java.util.ArrayList;	 Catch:{ Exception -> 0x0099 }
        r4.<init>();	 Catch:{ Exception -> 0x0099 }
        r4.add(r3);	 Catch:{ Exception -> 0x0099 }
        r5 = new org.bouncycastle.asn1.ASN1InputStream;	 Catch:{ IOException -> 0x0075, IOException -> 0x0075 }
        r5.<init>(r3);	 Catch:{ IOException -> 0x0075, IOException -> 0x0075 }
        r3 = r5.readObject();	 Catch:{ IOException -> 0x0075, IOException -> 0x0075 }
        r3 = org.bouncycastle.asn1.x509.CertificatePair.getInstance(r3);	 Catch:{ IOException -> 0x0075, IOException -> 0x0075 }
        r4.clear();	 Catch:{ IOException -> 0x0075, IOException -> 0x0075 }
        r5 = r3.getForward();	 Catch:{ IOException -> 0x0075, IOException -> 0x0075 }
        if (r5 == 0) goto L_0x0064;	 Catch:{ IOException -> 0x0075, IOException -> 0x0075 }
    L_0x0059:
        r5 = r3.getForward();	 Catch:{ IOException -> 0x0075, IOException -> 0x0075 }
        r5 = r5.getEncoded();	 Catch:{ IOException -> 0x0075, IOException -> 0x0075 }
        r4.add(r5);	 Catch:{ IOException -> 0x0075, IOException -> 0x0075 }
    L_0x0064:
        r5 = r3.getReverse();	 Catch:{ IOException -> 0x0075, IOException -> 0x0075 }
        if (r5 == 0) goto L_0x0075;	 Catch:{ IOException -> 0x0075, IOException -> 0x0075 }
    L_0x006a:
        r3 = r3.getReverse();	 Catch:{ IOException -> 0x0075, IOException -> 0x0075 }
        r3 = r3.getEncoded();	 Catch:{ IOException -> 0x0075, IOException -> 0x0075 }
        r4.add(r3);	 Catch:{ IOException -> 0x0075, IOException -> 0x0075 }
    L_0x0075:
        r3 = r4.iterator();	 Catch:{ Exception -> 0x0099 }
    L_0x0079:
        r4 = r3.hasNext();	 Catch:{ Exception -> 0x0099 }
        if (r4 == 0) goto L_0x0029;	 Catch:{ Exception -> 0x0099 }
    L_0x007f:
        r4 = new java.io.ByteArrayInputStream;	 Catch:{ Exception -> 0x0099 }
        r5 = r3.next();	 Catch:{ Exception -> 0x0099 }
        r5 = (byte[]) r5;	 Catch:{ Exception -> 0x0099 }
        r4.<init>(r5);	 Catch:{ Exception -> 0x0099 }
        r4 = r2.generateCertificate(r4);	 Catch:{ Exception -> 0x0079 }
        r5 = r7.match(r4);	 Catch:{ Exception -> 0x0079 }
        if (r5 == 0) goto L_0x0079;	 Catch:{ Exception -> 0x0079 }
    L_0x0094:
        r0.add(r4);	 Catch:{ Exception -> 0x0079 }
        goto L_0x0079;
    L_0x0098:
        return r0;
    L_0x0099:
        r7 = move-exception;
        r0 = new java.security.cert.CertStoreException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "certificate cannot be constructed from LDAP result: ";
        r1.append(r2);
        r1.append(r7);
        r7 = r1.toString();
        r0.<init>(r7);
        throw r0;
    L_0x00b1:
        r7 = new java.security.cert.CertStoreException;
        r0 = "selector is not a X509CertSelector";
        r7.<init>(r0);
        goto L_0x00ba;
    L_0x00b9:
        throw r7;
    L_0x00ba:
        goto L_0x00b9;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.X509LDAPCertStoreSpi.engineGetCertificates(java.security.cert.CertSelector):java.util.Collection");
    }
}
