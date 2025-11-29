package org.bouncycastle.cert.selector;

import java.math.BigInteger;
import java.util.Collection;
import java.util.Date;
import org.bouncycastle.cert.AttributeCertificateHolder;
import org.bouncycastle.cert.AttributeCertificateIssuer;
import org.bouncycastle.cert.X509AttributeCertificateHolder;
import org.bouncycastle.util.Selector;

public class X509AttributeCertificateHolderSelector implements Selector {
    private final X509AttributeCertificateHolder attributeCert;
    private final Date attributeCertificateValid;
    private final AttributeCertificateHolder holder;
    private final AttributeCertificateIssuer issuer;
    private final BigInteger serialNumber;
    private final Collection targetGroups;
    private final Collection targetNames;

    X509AttributeCertificateHolderSelector(AttributeCertificateHolder attributeCertificateHolder, AttributeCertificateIssuer attributeCertificateIssuer, BigInteger bigInteger, Date date, X509AttributeCertificateHolder x509AttributeCertificateHolder, Collection collection, Collection collection2) {
        this.holder = attributeCertificateHolder;
        this.issuer = attributeCertificateIssuer;
        this.serialNumber = bigInteger;
        this.attributeCertificateValid = date;
        this.attributeCert = x509AttributeCertificateHolder;
        this.targetNames = collection;
        this.targetGroups = collection2;
    }

    public Object clone() {
        return new X509AttributeCertificateHolderSelector(this.holder, this.issuer, this.serialNumber, this.attributeCertificateValid, this.attributeCert, this.targetNames, this.targetGroups);
    }

    public X509AttributeCertificateHolder getAttributeCert() {
        return this.attributeCert;
    }

    public Date getAttributeCertificateValid() {
        Date date = this.attributeCertificateValid;
        return date != null ? new Date(date.getTime()) : null;
    }

    public AttributeCertificateHolder getHolder() {
        return this.holder;
    }

    public AttributeCertificateIssuer getIssuer() {
        return this.issuer;
    }

    public BigInteger getSerialNumber() {
        return this.serialNumber;
    }

    public Collection getTargetGroups() {
        return this.targetGroups;
    }

    public Collection getTargetNames() {
        return this.targetNames;
    }

    public boolean match(java.lang.Object r9) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r8 = this;
        r0 = r9 instanceof org.bouncycastle.cert.X509AttributeCertificateHolder;
        r1 = 0;
        if (r0 != 0) goto L_0x0006;
    L_0x0005:
        return r1;
    L_0x0006:
        r9 = (org.bouncycastle.cert.X509AttributeCertificateHolder) r9;
        r0 = r8.attributeCert;
        if (r0 == 0) goto L_0x0013;
    L_0x000c:
        r0 = r0.equals(r9);
        if (r0 != 0) goto L_0x0013;
    L_0x0012:
        return r1;
    L_0x0013:
        r0 = r8.serialNumber;
        if (r0 == 0) goto L_0x0024;
    L_0x0017:
        r0 = r9.getSerialNumber();
        r2 = r8.serialNumber;
        r0 = r0.equals(r2);
        if (r0 != 0) goto L_0x0024;
    L_0x0023:
        return r1;
    L_0x0024:
        r0 = r8.holder;
        if (r0 == 0) goto L_0x0035;
    L_0x0028:
        r0 = r9.getHolder();
        r2 = r8.holder;
        r0 = r0.equals(r2);
        if (r0 != 0) goto L_0x0035;
    L_0x0034:
        return r1;
    L_0x0035:
        r0 = r8.issuer;
        if (r0 == 0) goto L_0x0046;
    L_0x0039:
        r0 = r9.getIssuer();
        r2 = r8.issuer;
        r0 = r0.equals(r2);
        if (r0 != 0) goto L_0x0046;
    L_0x0045:
        return r1;
    L_0x0046:
        r0 = r8.attributeCertificateValid;
        if (r0 == 0) goto L_0x0051;
    L_0x004a:
        r0 = r9.isValidOn(r0);
        if (r0 != 0) goto L_0x0051;
    L_0x0050:
        return r1;
    L_0x0051:
        r0 = r8.targetNames;
        r0 = r0.isEmpty();
        r2 = 1;
        if (r0 == 0) goto L_0x0062;
    L_0x005a:
        r0 = r8.targetGroups;
        r0 = r0.isEmpty();
        if (r0 != 0) goto L_0x00de;
    L_0x0062:
        r0 = org.bouncycastle.asn1.x509.Extension.targetInformation;
        r9 = r9.getExtension(r0);
        if (r9 == 0) goto L_0x00de;
    L_0x006a:
        r9 = r9.getParsedValue();	 Catch:{ IllegalArgumentException -> 0x00dd }
        r9 = org.bouncycastle.asn1.x509.TargetInformation.getInstance(r9);	 Catch:{ IllegalArgumentException -> 0x00dd }
        r9 = r9.getTargetsObjects();
        r0 = r8.targetNames;
        r0 = r0.isEmpty();
        if (r0 != 0) goto L_0x00aa;
    L_0x007e:
        r0 = 0;
        r3 = 0;
    L_0x0080:
        r4 = r9.length;
        if (r0 >= r4) goto L_0x00a7;
    L_0x0083:
        r4 = r9[r0];
        r4 = r4.getTargets();
        r5 = 0;
    L_0x008a:
        r6 = r4.length;
        if (r5 >= r6) goto L_0x00a4;
    L_0x008d:
        r6 = r8.targetNames;
        r7 = r4[r5];
        r7 = r7.getTargetName();
        r7 = org.bouncycastle.asn1.x509.GeneralName.getInstance(r7);
        r6 = r6.contains(r7);
        if (r6 == 0) goto L_0x00a1;
    L_0x009f:
        r3 = 1;
        goto L_0x00a4;
    L_0x00a1:
        r5 = r5 + 1;
        goto L_0x008a;
    L_0x00a4:
        r0 = r0 + 1;
        goto L_0x0080;
    L_0x00a7:
        if (r3 != 0) goto L_0x00aa;
    L_0x00a9:
        return r1;
    L_0x00aa:
        r0 = r8.targetGroups;
        r0 = r0.isEmpty();
        if (r0 != 0) goto L_0x00de;
    L_0x00b2:
        r0 = 0;
        r3 = 0;
    L_0x00b4:
        r4 = r9.length;
        if (r0 >= r4) goto L_0x00db;
    L_0x00b7:
        r4 = r9[r0];
        r4 = r4.getTargets();
        r5 = 0;
    L_0x00be:
        r6 = r4.length;
        if (r5 >= r6) goto L_0x00d8;
    L_0x00c1:
        r6 = r8.targetGroups;
        r7 = r4[r5];
        r7 = r7.getTargetGroup();
        r7 = org.bouncycastle.asn1.x509.GeneralName.getInstance(r7);
        r6 = r6.contains(r7);
        if (r6 == 0) goto L_0x00d5;
    L_0x00d3:
        r3 = 1;
        goto L_0x00d8;
    L_0x00d5:
        r5 = r5 + 1;
        goto L_0x00be;
    L_0x00d8:
        r0 = r0 + 1;
        goto L_0x00b4;
    L_0x00db:
        if (r3 != 0) goto L_0x00de;
    L_0x00dd:
        return r1;
    L_0x00de:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cert.selector.X509AttributeCertificateHolderSelector.match(java.lang.Object):boolean");
    }
}
