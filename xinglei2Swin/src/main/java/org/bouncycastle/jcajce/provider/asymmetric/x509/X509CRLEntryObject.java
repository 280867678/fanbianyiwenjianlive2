package org.bouncycastle.jcajce.provider.asymmetric.x509;

import java.io.IOException;
import java.math.BigInteger;
import java.security.cert.CRLException;
import java.security.cert.X509CRLEntry;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Set;
import org.bouncycastle.asn1.ASN1Encoding;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x509.Extension;
import org.bouncycastle.asn1.x509.Extensions;
import org.bouncycastle.asn1.x509.TBSCertList.CRLEntry;

class X509CRLEntryObject extends X509CRLEntry {
    private CRLEntry c;
    private X500Name certificateIssuer;
    private volatile int hashValue;
    private volatile boolean hashValueSet;

    protected X509CRLEntryObject(CRLEntry cRLEntry) {
        this.c = cRLEntry;
        this.certificateIssuer = null;
    }

    protected X509CRLEntryObject(CRLEntry cRLEntry, boolean z, X500Name x500Name) {
        this.c = cRLEntry;
        this.certificateIssuer = loadCertificateIssuer(z, x500Name);
    }

    private Extension getExtension(ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        Extensions extensions = this.c.getExtensions();
        return extensions != null ? extensions.getExtension(aSN1ObjectIdentifier) : null;
    }

    private Set getExtensionOIDs(boolean z) {
        Extensions extensions = this.c.getExtensions();
        if (extensions == null) {
            return null;
        }
        Set hashSet = new HashSet();
        Enumeration oids = extensions.oids();
        while (oids.hasMoreElements()) {
            ASN1ObjectIdentifier aSN1ObjectIdentifier = (ASN1ObjectIdentifier) oids.nextElement();
            if (z == extensions.getExtension(aSN1ObjectIdentifier).isCritical()) {
                hashSet.add(aSN1ObjectIdentifier.getId());
            }
        }
        return hashSet;
    }

    private org.bouncycastle.asn1.x500.X500Name loadCertificateIssuer(boolean r4, org.bouncycastle.asn1.x500.X500Name r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = 0;
        if (r4 != 0) goto L_0x0004;
    L_0x0003:
        return r0;
    L_0x0004:
        r4 = org.bouncycastle.asn1.x509.Extension.certificateIssuer;
        r4 = r3.getExtension(r4);
        if (r4 != 0) goto L_0x000d;
    L_0x000c:
        return r5;
    L_0x000d:
        r4 = r4.getParsedValue();	 Catch:{ Exception -> 0x0034 }
        r4 = org.bouncycastle.asn1.x509.GeneralNames.getInstance(r4);	 Catch:{ Exception -> 0x0034 }
        r4 = r4.getNames();	 Catch:{ Exception -> 0x0034 }
        r5 = 0;	 Catch:{ Exception -> 0x0034 }
    L_0x001a:
        r1 = r4.length;	 Catch:{ Exception -> 0x0034 }
        if (r5 >= r1) goto L_0x0034;	 Catch:{ Exception -> 0x0034 }
    L_0x001d:
        r1 = r4[r5];	 Catch:{ Exception -> 0x0034 }
        r1 = r1.getTagNo();	 Catch:{ Exception -> 0x0034 }
        r2 = 4;	 Catch:{ Exception -> 0x0034 }
        if (r1 != r2) goto L_0x0031;	 Catch:{ Exception -> 0x0034 }
    L_0x0026:
        r4 = r4[r5];	 Catch:{ Exception -> 0x0034 }
        r4 = r4.getName();	 Catch:{ Exception -> 0x0034 }
        r4 = org.bouncycastle.asn1.x500.X500Name.getInstance(r4);	 Catch:{ Exception -> 0x0034 }
        return r4;
    L_0x0031:
        r5 = r5 + 1;
        goto L_0x001a;
    L_0x0034:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CRLEntryObject.loadCertificateIssuer(boolean, org.bouncycastle.asn1.x500.X500Name):org.bouncycastle.asn1.x500.X500Name");
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof X509CRLEntryObject)) {
            return super.equals(this);
        }
        X509CRLEntryObject x509CRLEntryObject = (X509CRLEntryObject) obj;
        return (this.hashValueSet && x509CRLEntryObject.hashValueSet && this.hashValue != x509CRLEntryObject.hashValue) ? false : this.c.equals(x509CRLEntryObject.c);
    }

    public javax.security.auth.x500.X500Principal getCertificateIssuer() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = r3.certificateIssuer;
        r1 = 0;
        if (r0 != 0) goto L_0x0006;
    L_0x0005:
        return r1;
    L_0x0006:
        r2 = new javax.security.auth.x500.X500Principal;	 Catch:{ IOException -> 0x0010 }
        r0 = r0.getEncoded();	 Catch:{ IOException -> 0x0010 }
        r2.<init>(r0);	 Catch:{ IOException -> 0x0010 }
        return r2;
    L_0x0010:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CRLEntryObject.getCertificateIssuer():javax.security.auth.x500.X500Principal");
    }

    public Set getCriticalExtensionOIDs() {
        return getExtensionOIDs(true);
    }

    public byte[] getEncoded() throws CRLException {
        try {
            return this.c.getEncoded(ASN1Encoding.DER);
        } catch (IOException e) {
            throw new CRLException(e.toString());
        }
    }

    public byte[] getExtensionValue(String str) {
        Extension extension = getExtension(new ASN1ObjectIdentifier(str));
        if (extension == null) {
            return null;
        }
        try {
            return extension.getExtnValue().getEncoded();
        } catch (Exception e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Exception encoding: ");
            stringBuilder.append(e.toString());
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public Set getNonCriticalExtensionOIDs() {
        return getExtensionOIDs(false);
    }

    public Date getRevocationDate() {
        return this.c.getRevocationDate().getDate();
    }

    public BigInteger getSerialNumber() {
        return this.c.getUserCertificate().getValue();
    }

    public boolean hasExtensions() {
        return this.c.getExtensions() != null;
    }

    public boolean hasUnsupportedCriticalExtension() {
        Set criticalExtensionOIDs = getCriticalExtensionOIDs();
        return (criticalExtensionOIDs == null || criticalExtensionOIDs.isEmpty()) ? false : true;
    }

    public int hashCode() {
        if (!this.hashValueSet) {
            this.hashValue = super.hashCode();
            this.hashValueSet = true;
        }
        return this.hashValue;
    }

    public java.lang.String toString() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r9 = this;
        r0 = " value = ";
        r1 = new java.lang.StringBuffer;
        r1.<init>();
        r2 = org.bouncycastle.util.Strings.lineSeparator();
        r3 = "      userCertificate: ";
        r1.append(r3);
        r3 = r9.getSerialNumber();
        r1.append(r3);
        r1.append(r2);
        r3 = "       revocationDate: ";
        r1.append(r3);
        r3 = r9.getRevocationDate();
        r1.append(r3);
        r1.append(r2);
        r3 = "       certificateIssuer: ";
        r1.append(r3);
        r3 = r9.getCertificateIssuer();
        r1.append(r3);
        r1.append(r2);
        r3 = r9.c;
        r3 = r3.getExtensions();
        if (r3 == 0) goto L_0x00db;
    L_0x0040:
        r4 = r3.oids();
        r5 = r4.hasMoreElements();
        if (r5 == 0) goto L_0x00db;
    L_0x004a:
        r5 = "   crlEntryExtensions:";
    L_0x004c:
        r1.append(r5);
    L_0x004f:
        r1.append(r2);
    L_0x0052:
        r5 = r4.hasMoreElements();
        if (r5 == 0) goto L_0x00db;
    L_0x0058:
        r5 = r4.nextElement();
        r5 = (org.bouncycastle.asn1.ASN1ObjectIdentifier) r5;
        r6 = r3.getExtension(r5);
        r7 = r6.getExtnValue();
        if (r7 == 0) goto L_0x004f;
    L_0x0068:
        r7 = r6.getExtnValue();
        r7 = r7.getOctets();
        r8 = new org.bouncycastle.asn1.ASN1InputStream;
        r8.<init>(r7);
        r7 = "                       critical(";
        r1.append(r7);
        r6 = r6.isCritical();
        r1.append(r6);
        r6 = ") ";
        r1.append(r6);
        r6 = org.bouncycastle.asn1.x509.Extension.reasonCode;	 Catch:{ Exception -> 0x00cd }
        r6 = r5.equals(r6);	 Catch:{ Exception -> 0x00cd }
        if (r6 == 0) goto L_0x00a1;	 Catch:{ Exception -> 0x00cd }
    L_0x008e:
        r6 = r8.readObject();	 Catch:{ Exception -> 0x00cd }
        r6 = org.bouncycastle.asn1.ASN1Enumerated.getInstance(r6);	 Catch:{ Exception -> 0x00cd }
        r6 = org.bouncycastle.asn1.x509.CRLReason.getInstance(r6);	 Catch:{ Exception -> 0x00cd }
    L_0x009a:
        r1.append(r6);	 Catch:{ Exception -> 0x00cd }
    L_0x009d:
        r1.append(r2);	 Catch:{ Exception -> 0x00cd }
        goto L_0x0052;	 Catch:{ Exception -> 0x00cd }
    L_0x00a1:
        r6 = org.bouncycastle.asn1.x509.Extension.certificateIssuer;	 Catch:{ Exception -> 0x00cd }
        r6 = r5.equals(r6);	 Catch:{ Exception -> 0x00cd }
        if (r6 == 0) goto L_0x00b7;	 Catch:{ Exception -> 0x00cd }
    L_0x00a9:
        r6 = "Certificate issuer: ";	 Catch:{ Exception -> 0x00cd }
        r1.append(r6);	 Catch:{ Exception -> 0x00cd }
        r6 = r8.readObject();	 Catch:{ Exception -> 0x00cd }
        r6 = org.bouncycastle.asn1.x509.GeneralNames.getInstance(r6);	 Catch:{ Exception -> 0x00cd }
        goto L_0x009a;	 Catch:{ Exception -> 0x00cd }
    L_0x00b7:
        r6 = r5.getId();	 Catch:{ Exception -> 0x00cd }
        r1.append(r6);	 Catch:{ Exception -> 0x00cd }
        r1.append(r0);	 Catch:{ Exception -> 0x00cd }
        r6 = r8.readObject();	 Catch:{ Exception -> 0x00cd }
        r6 = org.bouncycastle.asn1.util.ASN1Dump.dumpAsString(r6);	 Catch:{ Exception -> 0x00cd }
        r1.append(r6);	 Catch:{ Exception -> 0x00cd }
        goto L_0x009d;
    L_0x00cd:
        r5 = r5.getId();
        r1.append(r5);
        r1.append(r0);
        r5 = "*****";
        goto L_0x004c;
    L_0x00db:
        r0 = r1.toString();
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CRLEntryObject.toString():java.lang.String");
    }
}
