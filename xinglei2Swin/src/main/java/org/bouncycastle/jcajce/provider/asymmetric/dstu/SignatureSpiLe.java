package org.bouncycastle.jcajce.provider.asymmetric.dstu;

import java.security.SignatureException;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.DEROctetString;

public class SignatureSpiLe extends SignatureSpi {
    protected byte[] engineSign() throws SignatureException {
        byte[] octets = ASN1OctetString.getInstance(super.engineSign()).getOctets();
        reverseBytes(octets);
        try {
            return new DEROctetString(octets).getEncoded();
        } catch (Exception e) {
            throw new SignatureException(e.toString());
        }
    }

    protected boolean engineVerify(byte[] r2) throws java.security.SignatureException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r2 = org.bouncycastle.asn1.ASN1Primitive.fromByteArray(r2);	 Catch:{ IOException -> 0x0028 }
        r2 = (org.bouncycastle.asn1.ASN1OctetString) r2;	 Catch:{ IOException -> 0x0028 }
        r2 = r2.getOctets();	 Catch:{ IOException -> 0x0028 }
        r1.reverseBytes(r2);
        r0 = new org.bouncycastle.asn1.DEROctetString;	 Catch:{ SignatureException -> 0x0026, Exception -> 0x001b }
        r0.<init>(r2);	 Catch:{ SignatureException -> 0x0026, Exception -> 0x001b }
        r2 = r0.getEncoded();	 Catch:{ SignatureException -> 0x0026, Exception -> 0x001b }
        r2 = super.engineVerify(r2);	 Catch:{ SignatureException -> 0x0026, Exception -> 0x001b }
        return r2;
    L_0x001b:
        r2 = move-exception;
        r0 = new java.security.SignatureException;
        r2 = r2.toString();
        r0.<init>(r2);
        throw r0;
    L_0x0026:
        r2 = move-exception;
        throw r2;
    L_0x0028:
        r2 = new java.security.SignatureException;
        r0 = "error decoding signature bytes.";
        r2.<init>(r0);
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.dstu.SignatureSpiLe.engineVerify(byte[]):boolean");
    }

    void reverseBytes(byte[] bArr) {
        for (int i = 0; i < bArr.length / 2; i++) {
            byte b = bArr[i];
            bArr[i] = bArr[(bArr.length - 1) - i];
            bArr[(bArr.length - 1) - i] = b;
        }
    }
}
