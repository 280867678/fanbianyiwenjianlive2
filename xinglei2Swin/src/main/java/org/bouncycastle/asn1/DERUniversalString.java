package org.bouncycastle.asn1;

import java.io.IOException;
import org.bouncycastle.util.Arrays;

public class DERUniversalString extends ASN1Primitive implements ASN1String {
    private static final char[] table = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private final byte[] string;

    public DERUniversalString(byte[] bArr) {
        this.string = Arrays.clone(bArr);
    }

    public static DERUniversalString getInstance(Object obj) {
        StringBuilder stringBuilder;
        if (obj != null) {
            if (!(obj instanceof DERUniversalString)) {
                if (obj instanceof byte[]) {
                    try {
                        return (DERUniversalString) ASN1Primitive.fromByteArray((byte[]) obj);
                    } catch (Exception e) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("encoding error getInstance: ");
                        stringBuilder.append(e.toString());
                        throw new IllegalArgumentException(stringBuilder.toString());
                    }
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("illegal object in getInstance: ");
                stringBuilder.append(obj.getClass().getName());
                throw new IllegalArgumentException(stringBuilder.toString());
            }
        }
        return (DERUniversalString) obj;
    }

    public static DERUniversalString getInstance(ASN1TaggedObject aSN1TaggedObject, boolean z) {
        ASN1Primitive object = aSN1TaggedObject.getObject();
        if (!z) {
            if (!(object instanceof DERUniversalString)) {
                return new DERUniversalString(ASN1OctetString.getInstance(object).getOctets());
            }
        }
        return getInstance(object);
    }

    boolean asn1Equals(ASN1Primitive aSN1Primitive) {
        return !(aSN1Primitive instanceof DERUniversalString) ? false : Arrays.areEqual(this.string, ((DERUniversalString) aSN1Primitive).string);
    }

    void encode(ASN1OutputStream aSN1OutputStream, boolean z) throws IOException {
        aSN1OutputStream.writeEncoded(z, 28, this.string);
    }

    int encodedLength() {
        return (StreamUtil.calculateBodyLength(this.string.length) + 1) + this.string.length;
    }

    public byte[] getOctets() {
        return Arrays.clone(this.string);
    }

    public java.lang.String getString() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
        r0 = new java.lang.StringBuffer;
        r1 = "#";
        r0.<init>(r1);
        r1 = r5.getEncoded();	 Catch:{ IOException -> 0x002f }
        r2 = 0;
    L_0x000c:
        r3 = r1.length;
        if (r2 == r3) goto L_0x002a;
    L_0x000f:
        r3 = table;
        r4 = r1[r2];
        r4 = r4 >>> 4;
        r4 = r4 & 15;
        r3 = r3[r4];
        r0.append(r3);
        r3 = table;
        r4 = r1[r2];
        r4 = r4 & 15;
        r3 = r3[r4];
        r0.append(r3);
        r2 = r2 + 1;
        goto L_0x000c;
    L_0x002a:
        r0 = r0.toString();
        return r0;
    L_0x002f:
        r0 = new org.bouncycastle.asn1.ASN1ParsingException;
        r1 = "internal error encoding UniversalString";
        r0.<init>(r1);
        goto L_0x0038;
    L_0x0037:
        throw r0;
    L_0x0038:
        goto L_0x0037;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.asn1.DERUniversalString.getString():java.lang.String");
    }

    public int hashCode() {
        return Arrays.hashCode(this.string);
    }

    boolean isConstructed() {
        return false;
    }

    public String toString() {
        return getString();
    }
}
