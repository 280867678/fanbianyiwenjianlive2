package org.bouncycastle.asn1.est;

import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.pkcs.Attribute;

public class AttrOrOID extends ASN1Object implements ASN1Choice {
    private final Attribute attribute;
    private final ASN1ObjectIdentifier oid;

    public AttrOrOID(ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        this.oid = aSN1ObjectIdentifier;
        this.attribute = null;
    }

    public AttrOrOID(Attribute attribute) {
        this.oid = null;
        this.attribute = attribute;
    }

    public static org.bouncycastle.asn1.est.AttrOrOID getInstance(java.lang.Object r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = r3 instanceof org.bouncycastle.asn1.est.AttrOrOID;
        if (r0 == 0) goto L_0x0007;
    L_0x0004:
        r3 = (org.bouncycastle.asn1.est.AttrOrOID) r3;
        return r3;
    L_0x0007:
        if (r3 == 0) goto L_0x0066;
    L_0x0009:
        r0 = r3 instanceof org.bouncycastle.asn1.ASN1Encodable;
        if (r0 == 0) goto L_0x0030;
    L_0x000d:
        r0 = r3;
        r0 = (org.bouncycastle.asn1.ASN1Encodable) r0;
        r0 = r0.toASN1Primitive();
        r1 = r0 instanceof org.bouncycastle.asn1.ASN1ObjectIdentifier;
        if (r1 == 0) goto L_0x0022;
    L_0x0018:
        r3 = new org.bouncycastle.asn1.est.AttrOrOID;
        r0 = org.bouncycastle.asn1.ASN1ObjectIdentifier.getInstance(r0);
        r3.<init>(r0);
        return r3;
    L_0x0022:
        r1 = r0 instanceof org.bouncycastle.asn1.ASN1Sequence;
        if (r1 == 0) goto L_0x0030;
    L_0x0026:
        r3 = new org.bouncycastle.asn1.est.AttrOrOID;
        r0 = org.bouncycastle.asn1.pkcs.Attribute.getInstance(r0);
        r3.<init>(r0);
        return r3;
    L_0x0030:
        r0 = r3 instanceof byte[];
        if (r0 == 0) goto L_0x0047;
    L_0x0034:
        r3 = (byte[]) r3;	 Catch:{ IOException -> 0x003f }
        r3 = org.bouncycastle.asn1.ASN1Primitive.fromByteArray(r3);	 Catch:{ IOException -> 0x003f }
        r3 = getInstance(r3);	 Catch:{ IOException -> 0x003f }
        return r3;
    L_0x003f:
        r3 = new java.lang.IllegalArgumentException;
        r0 = "unknown encoding in getInstance()";
        r3.<init>(r0);
        throw r3;
    L_0x0047:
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
    L_0x0066:
        r3 = 0;
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.asn1.est.AttrOrOID.getInstance(java.lang.Object):org.bouncycastle.asn1.est.AttrOrOID");
    }

    public Attribute getAttribute() {
        return this.attribute;
    }

    public ASN1ObjectIdentifier getOid() {
        return this.oid;
    }

    public boolean isOid() {
        return this.oid != null;
    }

    public ASN1Primitive toASN1Primitive() {
        ASN1Primitive aSN1Primitive = this.oid;
        return aSN1Primitive != null ? aSN1Primitive : this.attribute.toASN1Primitive();
    }
}
