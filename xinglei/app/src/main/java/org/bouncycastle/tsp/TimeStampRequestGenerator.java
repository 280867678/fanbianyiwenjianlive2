package org.bouncycastle.tsp;

import java.io.IOException;
import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Boolean;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.x509.ExtensionsGenerator;

/* loaded from: classes3.dex */
public class TimeStampRequestGenerator {
    private ASN1Boolean certReq;
    private ExtensionsGenerator extGenerator = new ExtensionsGenerator();
    private ASN1ObjectIdentifier reqPolicy;

    public void addExtension(String str, boolean z, ASN1Encodable aSN1Encodable) throws IOException {
        addExtension(str, z, aSN1Encodable.toASN1Primitive().getEncoded());
    }

    public void addExtension(String str, boolean z, byte[] bArr) {
        this.extGenerator.addExtension(new ASN1ObjectIdentifier(str), z, bArr);
    }

    public void addExtension(ASN1ObjectIdentifier aSN1ObjectIdentifier, boolean z, ASN1Encodable aSN1Encodable) throws TSPIOException {
        TSPUtil.addExtension(this.extGenerator, aSN1ObjectIdentifier, z, aSN1Encodable);
    }

    public void addExtension(ASN1ObjectIdentifier aSN1ObjectIdentifier, boolean z, byte[] bArr) {
        this.extGenerator.addExtension(aSN1ObjectIdentifier, z, bArr);
    }

    public TimeStampRequest generate(String str, byte[] bArr) {
        return generate(str, bArr, (BigInteger) null);
    }

    /* JADX WARN: Type inference failed for: r9v4, types: [org.bouncycastle.tsp.TimeStampRequest, org.bouncycastle.asn1.x509.Extensions] */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.bouncycastle.tsp.TimeStampRequest generate(java.lang.String r9, byte[] r10, java.math.BigInteger r11) {
        /*
            r8 = this;
            if (r9 == 0) goto L_0x0045
            org.bouncycastle.asn1.ASN1ObjectIdentifier r0 = new org.bouncycastle.asn1.ASN1ObjectIdentifier
            r0.<init>(r9)
            org.bouncycastle.asn1.x509.AlgorithmIdentifier r9 = new org.bouncycastle.asn1.x509.AlgorithmIdentifier
            org.bouncycastle.asn1.DERNull r1 = org.bouncycastle.asn1.DERNull.INSTANCE
            r9.<init>(r0, r1)
            org.bouncycastle.asn1.tsp.MessageImprint r3 = new org.bouncycastle.asn1.tsp.MessageImprint
            r3.<init>(r9, r10)
            r9 = 0
            org.bouncycastle.asn1.x509.ExtensionsGenerator r10 = r8.extGenerator
            boolean r10 = r10.isEmpty()
            if (r10 != 0) goto L_0x0022
            org.bouncycastle.asn1.x509.ExtensionsGenerator r9 = r8.extGenerator
            org.bouncycastle.asn1.x509.Extensions r9 = r9.generate()
        L_0x0022:
            r7 = r9
            org.bouncycastle.tsp.TimeStampRequest r9 = new org.bouncycastle.tsp.TimeStampRequest
            org.bouncycastle.asn1.tsp.TimeStampReq r10 = new org.bouncycastle.asn1.tsp.TimeStampReq
            org.bouncycastle.asn1.ASN1ObjectIdentifier r4 = r8.reqPolicy
            if (r11 == 0) goto L_0x003a
            org.bouncycastle.asn1.ASN1Integer r5 = new org.bouncycastle.asn1.ASN1Integer
            r5.<init>(r11)
            org.bouncycastle.asn1.ASN1Boolean r6 = r8.certReq
            r2 = r10
            r2.<init>(r3, r4, r5, r6, r7)
            r9.<init>(r10)
            return r9
        L_0x003a:
            r5 = 0
            org.bouncycastle.asn1.ASN1Boolean r6 = r8.certReq
            r2 = r10
            r2.<init>(r3, r4, r5, r6, r7)
            r9.<init>(r10)
            return r9
        L_0x0045:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r10 = "No digest algorithm specified"
            r9.<init>(r10)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.tsp.TimeStampRequestGenerator.generate(java.lang.String, byte[], java.math.BigInteger):org.bouncycastle.tsp.TimeStampRequest");
    }

    public TimeStampRequest generate(ASN1ObjectIdentifier aSN1ObjectIdentifier, byte[] bArr) {
        return generate(aSN1ObjectIdentifier.getId(), bArr);
    }

    public TimeStampRequest generate(ASN1ObjectIdentifier aSN1ObjectIdentifier, byte[] bArr, BigInteger bigInteger) {
        return generate(aSN1ObjectIdentifier.getId(), bArr, bigInteger);
    }

    public void setCertReq(boolean z) {
        this.certReq = ASN1Boolean.getInstance(z);
    }

    public void setReqPolicy(String str) {
        this.reqPolicy = new ASN1ObjectIdentifier(str);
    }

    public void setReqPolicy(ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        this.reqPolicy = aSN1ObjectIdentifier;
    }
}
