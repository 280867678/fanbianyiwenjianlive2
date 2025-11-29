package org.bouncycastle.asn1;

import java.io.IOException;

public abstract class ASN1Null extends ASN1Primitive {
    ASN1Null() {
    }

    public static org.bouncycastle.asn1.ASN1Null getInstance(java.lang.Object r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = r3 instanceof org.bouncycastle.asn1.ASN1Null;
        if (r0 == 0) goto L_0x0007;
    L_0x0004:
        r3 = (org.bouncycastle.asn1.ASN1Null) r3;
        return r3;
    L_0x0007:
        if (r3 == 0) goto L_0x0050;
    L_0x0009:
        r0 = r3;	 Catch:{ IOException -> 0x0034, ClassCastException -> 0x0015 }
        r0 = (byte[]) r0;	 Catch:{ IOException -> 0x0034, ClassCastException -> 0x0015 }
        r0 = org.bouncycastle.asn1.ASN1Primitive.fromByteArray(r0);	 Catch:{ IOException -> 0x0034, ClassCastException -> 0x0015 }
        r3 = getInstance(r0);	 Catch:{ IOException -> 0x0034, ClassCastException -> 0x0015 }
        return r3;
    L_0x0015:
        r0 = new java.lang.IllegalArgumentException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "unknown object in getInstance(): ";
        r1.append(r2);
        r3 = r3.getClass();
        r3 = r3.getName();
        r1.append(r3);
        r3 = r1.toString();
        r0.<init>(r3);
        throw r0;
    L_0x0034:
        r3 = move-exception;
        r0 = new java.lang.IllegalArgumentException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "failed to construct NULL from byte[]: ";
        r1.append(r2);
        r3 = r3.getMessage();
        r1.append(r3);
        r3 = r1.toString();
        r0.<init>(r3);
        throw r0;
    L_0x0050:
        r3 = 0;
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.asn1.ASN1Null.getInstance(java.lang.Object):org.bouncycastle.asn1.ASN1Null");
    }

    boolean asn1Equals(ASN1Primitive aSN1Primitive) {
        return aSN1Primitive instanceof ASN1Null;
    }

    abstract void encode(ASN1OutputStream aSN1OutputStream, boolean z) throws IOException;

    public int hashCode() {
        return -1;
    }

    public String toString() {
        return "NULL";
    }
}
