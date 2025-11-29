package org.bouncycastle.asn1.bc;

import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERTaggedObject;

public class ObjectStoreIntegrityCheck extends ASN1Object implements ASN1Choice {
    public static final int PBKD_MAC_CHECK = 0;
    public static final int SIG_CHECK = 1;
    private final ASN1Object integrityCheck;
    private final int type;

    private ObjectStoreIntegrityCheck(ASN1Encodable aSN1Encodable) {
        ASN1Object instance;
        if (!(aSN1Encodable instanceof ASN1Sequence)) {
            if (!(aSN1Encodable instanceof PbkdMacIntegrityCheck)) {
                if (aSN1Encodable instanceof ASN1TaggedObject) {
                    this.type = 1;
                    instance = SignatureCheck.getInstance(((ASN1TaggedObject) aSN1Encodable).getObject());
                    this.integrityCheck = instance;
                }
                throw new IllegalArgumentException("Unknown check object in integrity check.");
            }
        }
        this.type = 0;
        instance = PbkdMacIntegrityCheck.getInstance(aSN1Encodable);
        this.integrityCheck = instance;
    }

    public ObjectStoreIntegrityCheck(PbkdMacIntegrityCheck pbkdMacIntegrityCheck) {
        this((ASN1Encodable) pbkdMacIntegrityCheck);
    }

    public ObjectStoreIntegrityCheck(SignatureCheck signatureCheck) {
        this(new DERTaggedObject(0, signatureCheck));
    }

    public static org.bouncycastle.asn1.bc.ObjectStoreIntegrityCheck getInstance(java.lang.Object r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = r1 instanceof org.bouncycastle.asn1.bc.ObjectStoreIntegrityCheck;
        if (r0 == 0) goto L_0x0007;
    L_0x0004:
        r1 = (org.bouncycastle.asn1.bc.ObjectStoreIntegrityCheck) r1;
        return r1;
    L_0x0007:
        r0 = r1 instanceof byte[];
        if (r0 == 0) goto L_0x001f;
    L_0x000b:
        r0 = new org.bouncycastle.asn1.bc.ObjectStoreIntegrityCheck;	 Catch:{ IOException -> 0x0017 }
        r1 = (byte[]) r1;	 Catch:{ IOException -> 0x0017 }
        r1 = org.bouncycastle.asn1.ASN1Primitive.fromByteArray(r1);	 Catch:{ IOException -> 0x0017 }
        r0.<init>(r1);	 Catch:{ IOException -> 0x0017 }
        return r0;
    L_0x0017:
        r1 = new java.lang.IllegalArgumentException;
        r0 = "Unable to parse integrity check details.";
        r1.<init>(r0);
        throw r1;
    L_0x001f:
        if (r1 == 0) goto L_0x0029;
    L_0x0021:
        r0 = new org.bouncycastle.asn1.bc.ObjectStoreIntegrityCheck;
        r1 = (org.bouncycastle.asn1.ASN1Encodable) r1;
        r0.<init>(r1);
        return r0;
    L_0x0029:
        r1 = 0;
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.asn1.bc.ObjectStoreIntegrityCheck.getInstance(java.lang.Object):org.bouncycastle.asn1.bc.ObjectStoreIntegrityCheck");
    }

    public ASN1Object getIntegrityCheck() {
        return this.integrityCheck;
    }

    public int getType() {
        return this.type;
    }

    public ASN1Primitive toASN1Primitive() {
        Object obj = this.integrityCheck;
        return obj instanceof SignatureCheck ? new DERTaggedObject(0, obj) : obj.toASN1Primitive();
    }
}
