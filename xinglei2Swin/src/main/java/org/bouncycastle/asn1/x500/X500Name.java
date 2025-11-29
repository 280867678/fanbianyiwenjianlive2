package org.bouncycastle.asn1.x500;

import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.x500.style.BCStyle;

public class X500Name extends ASN1Object implements ASN1Choice {
    private static X500NameStyle defaultStyle = BCStyle.INSTANCE;
    private int hashCodeValue;
    private boolean isHashCodeCalculated;
    private DERSequence rdnSeq;
    private RDN[] rdns;
    private X500NameStyle style;

    public X500Name(String str) {
        this(defaultStyle, str);
    }

    private X500Name(ASN1Sequence aSN1Sequence) {
        this(defaultStyle, aSN1Sequence);
    }

    public X500Name(X500NameStyle x500NameStyle, String str) {
        this(x500NameStyle.fromString(str));
        this.style = x500NameStyle;
    }

    private X500Name(X500NameStyle x500NameStyle, ASN1Sequence aSN1Sequence) {
        this.style = x500NameStyle;
        this.rdns = new RDN[aSN1Sequence.size()];
        Enumeration objects = aSN1Sequence.getObjects();
        int i = 1;
        int i2 = 0;
        while (objects.hasMoreElements()) {
            RDN nextElement = objects.nextElement();
            RDN instance = RDN.getInstance(nextElement);
            i &= instance == nextElement ? 1 : 0;
            int i3 = i2 + 1;
            this.rdns[i2] = instance;
            i2 = i3;
        }
        this.rdnSeq = i != 0 ? DERSequence.convert(aSN1Sequence) : new DERSequence(this.rdns);
    }

    public X500Name(X500NameStyle x500NameStyle, X500Name x500Name) {
        this.style = x500NameStyle;
        this.rdns = x500Name.rdns;
        this.rdnSeq = x500Name.rdnSeq;
    }

    public X500Name(X500NameStyle x500NameStyle, RDN[] rdnArr) {
        this.style = x500NameStyle;
        this.rdns = (RDN[]) rdnArr.clone();
        this.rdnSeq = new DERSequence(this.rdns);
    }

    public X500Name(RDN[] rdnArr) {
        this(defaultStyle, rdnArr);
    }

    public static X500NameStyle getDefaultStyle() {
        return defaultStyle;
    }

    public static X500Name getInstance(Object obj) {
        return obj instanceof X500Name ? (X500Name) obj : obj != null ? new X500Name(ASN1Sequence.getInstance(obj)) : null;
    }

    public static X500Name getInstance(ASN1TaggedObject aSN1TaggedObject, boolean z) {
        return getInstance(ASN1Sequence.getInstance(aSN1TaggedObject, true));
    }

    public static X500Name getInstance(X500NameStyle x500NameStyle, Object obj) {
        return obj instanceof X500Name ? new X500Name(x500NameStyle, (X500Name) obj) : obj != null ? new X500Name(x500NameStyle, ASN1Sequence.getInstance(obj)) : null;
    }

    public static void setDefaultStyle(X500NameStyle x500NameStyle) {
        if (x500NameStyle != null) {
            defaultStyle = x500NameStyle;
            return;
        }
        throw new NullPointerException("cannot set style to null");
    }

    public boolean equals(java.lang.Object r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r0 = 1;
        if (r5 != r4) goto L_0x0004;
    L_0x0003:
        return r0;
    L_0x0004:
        r1 = r5 instanceof org.bouncycastle.asn1.x500.X500Name;
        r2 = 0;
        if (r1 != 0) goto L_0x000e;
    L_0x0009:
        r1 = r5 instanceof org.bouncycastle.asn1.ASN1Sequence;
        if (r1 != 0) goto L_0x000e;
    L_0x000d:
        return r2;
    L_0x000e:
        r1 = r5;
        r1 = (org.bouncycastle.asn1.ASN1Encodable) r1;
        r1 = r1.toASN1Primitive();
        r3 = r4.toASN1Primitive();
        r1 = r3.equals(r1);
        if (r1 == 0) goto L_0x0020;
    L_0x001f:
        return r0;
    L_0x0020:
        r0 = r4.style;	 Catch:{ Exception -> 0x0036 }
        r1 = new org.bouncycastle.asn1.x500.X500Name;	 Catch:{ Exception -> 0x0036 }
        r5 = (org.bouncycastle.asn1.ASN1Encodable) r5;	 Catch:{ Exception -> 0x0036 }
        r5 = r5.toASN1Primitive();	 Catch:{ Exception -> 0x0036 }
        r5 = org.bouncycastle.asn1.ASN1Sequence.getInstance(r5);	 Catch:{ Exception -> 0x0036 }
        r1.<init>(r5);	 Catch:{ Exception -> 0x0036 }
        r5 = r0.areEqual(r4, r1);	 Catch:{ Exception -> 0x0036 }
        return r5;
    L_0x0036:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.asn1.x500.X500Name.equals(java.lang.Object):boolean");
    }

    public ASN1ObjectIdentifier[] getAttributeTypes() {
        int i = 0;
        for (RDN size : this.rdns) {
            i += size.size();
        }
        ASN1ObjectIdentifier[] aSN1ObjectIdentifierArr = new ASN1ObjectIdentifier[i];
        i = 0;
        for (RDN size2 : this.rdns) {
            i += size2.collectAttributeTypes(aSN1ObjectIdentifierArr, i);
        }
        return aSN1ObjectIdentifierArr;
    }

    public RDN[] getRDNs() {
        return (RDN[]) this.rdns.clone();
    }

    public RDN[] getRDNs(ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        Object obj = new RDN[this.rdns.length];
        int i = 0;
        int i2 = 0;
        while (true) {
            RDN[] rdnArr = this.rdns;
            if (i == rdnArr.length) {
                break;
            }
            RDN rdn = rdnArr[i];
            if (rdn.containsAttributeType(aSN1ObjectIdentifier)) {
                int i3 = i2 + 1;
                obj[i2] = rdn;
                i2 = i3;
            }
            i++;
        }
        if (i2 >= obj.length) {
            return obj;
        }
        Object obj2 = new RDN[i2];
        System.arraycopy(obj, 0, obj2, 0, obj2.length);
        return obj2;
    }

    public int hashCode() {
        if (this.isHashCodeCalculated) {
            return this.hashCodeValue;
        }
        this.isHashCodeCalculated = true;
        this.hashCodeValue = this.style.calculateHashCode(this);
        return this.hashCodeValue;
    }

    public ASN1Primitive toASN1Primitive() {
        return this.rdnSeq;
    }

    public String toString() {
        return this.style.toString(this);
    }
}
