package org.bouncycastle.its.asn1;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.DERNull;

public class SspRange extends ASN1Object {
    private final BitmapSspRange bitmapSspRange;
    private final boolean isAll;
    private final SequenceOfOctetString opaque;

    private SspRange() {
        this.isAll = true;
        this.opaque = null;
        this.bitmapSspRange = null;
    }

    public SspRange(BitmapSspRange bitmapSspRange) {
        this.isAll = false;
        this.bitmapSspRange = bitmapSspRange;
        this.opaque = null;
    }

    private SspRange(org.bouncycastle.its.asn1.SequenceOfOctetString r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r3.<init>();
        r0 = 0;
        r3.isAll = r0;
        r0 = r4.size();
        r1 = 0;
        r2 = 2;
        if (r0 == r2) goto L_0x0013;
    L_0x000e:
        r3.opaque = r4;
    L_0x0010:
        r3.bitmapSspRange = r1;
        goto L_0x001e;
    L_0x0013:
        r0 = org.bouncycastle.its.asn1.SequenceOfOctetString.getInstance(r4);
        r3.opaque = r0;
        r1 = org.bouncycastle.its.asn1.BitmapSspRange.getInstance(r4);	 Catch:{ IllegalArgumentException -> 0x0010 }
        goto L_0x0010;
    L_0x001e:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.its.asn1.SspRange.<init>(org.bouncycastle.its.asn1.SequenceOfOctetString):void");
    }

    public static org.bouncycastle.its.asn1.SspRange getInstance(java.lang.Object r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        if (r3 != 0) goto L_0x0004;
    L_0x0002:
        r3 = 0;
        return r3;
    L_0x0004:
        r0 = r3 instanceof org.bouncycastle.its.asn1.SspRange;
        if (r0 == 0) goto L_0x000b;
    L_0x0008:
        r3 = (org.bouncycastle.its.asn1.SspRange) r3;
        return r3;
    L_0x000b:
        r0 = r3 instanceof org.bouncycastle.asn1.ASN1Null;
        if (r0 == 0) goto L_0x0015;
    L_0x000f:
        r3 = new org.bouncycastle.its.asn1.SspRange;
        r3.<init>();
        return r3;
    L_0x0015:
        r0 = r3 instanceof org.bouncycastle.asn1.ASN1Sequence;
        if (r0 == 0) goto L_0x0023;
    L_0x0019:
        r0 = new org.bouncycastle.its.asn1.SspRange;
        r3 = org.bouncycastle.its.asn1.SequenceOfOctetString.getInstance(r3);
        r0.<init>(r3);
        return r0;
    L_0x0023:
        r0 = r3 instanceof byte[];
        if (r0 == 0) goto L_0x003a;
    L_0x0027:
        r3 = (byte[]) r3;	 Catch:{ IOException -> 0x0032 }
        r3 = org.bouncycastle.asn1.ASN1Primitive.fromByteArray(r3);	 Catch:{ IOException -> 0x0032 }
        r3 = getInstance(r3);	 Catch:{ IOException -> 0x0032 }
        return r3;
    L_0x0032:
        r3 = new java.lang.IllegalArgumentException;
        r0 = "unable to parse encoded general name";
        r3.<init>(r0);
        throw r3;
    L_0x003a:
        r0 = new java.lang.IllegalArgumentException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "unknown object in getInstance: ";
        r1.append(r2);
        r3 = r3.getClass();
        r3 = r3.getName();
        r1.append(r3);
        r3 = r1.toString();
        r0.<init>(r3);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.its.asn1.SspRange.getInstance(java.lang.Object):org.bouncycastle.its.asn1.SspRange");
    }

    public BitmapSspRange getBitmapSspRange() {
        return this.bitmapSspRange;
    }

    public SequenceOfOctetString getOpaque() {
        return this.opaque;
    }

    public boolean isAll() {
        return this.isAll;
    }

    public boolean maybeOpaque() {
        return this.opaque != null;
    }

    public ASN1Primitive toASN1Primitive() {
        if (this.isAll) {
            return DERNull.INSTANCE;
        }
        BitmapSspRange bitmapSspRange = this.bitmapSspRange;
        return bitmapSspRange != null ? bitmapSspRange.toASN1Primitive() : this.opaque.toASN1Primitive();
    }
}
