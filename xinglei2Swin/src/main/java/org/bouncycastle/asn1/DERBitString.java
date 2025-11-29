package org.bouncycastle.asn1;

import java.io.IOException;

public class DERBitString extends ASN1BitString {
    protected DERBitString(byte b, int i) {
        super(b, i);
    }

    public DERBitString(int i) {
        super(ASN1BitString.getBytes(i), ASN1BitString.getPadBits(i));
    }

    public DERBitString(ASN1Encodable aSN1Encodable) throws IOException {
        super(aSN1Encodable.toASN1Primitive().getEncoded(ASN1Encoding.DER), 0);
    }

    public DERBitString(byte[] bArr) {
        this(bArr, 0);
    }

    public DERBitString(byte[] bArr, int i) {
        super(bArr, i);
    }

    static DERBitString fromOctetString(byte[] bArr) {
        if (bArr.length >= 1) {
            int i = bArr[0];
            byte[] bArr2 = new byte[(bArr.length - 1)];
            if (bArr2.length != 0) {
                System.arraycopy(bArr, 1, bArr2, 0, bArr.length - 1);
            }
            return new DERBitString(bArr2, i);
        }
        throw new IllegalArgumentException("truncated BIT STRING detected");
    }

    public static DERBitString getInstance(Object obj) {
        StringBuilder stringBuilder;
        if (obj != null) {
            if (!(obj instanceof DERBitString)) {
                if (obj instanceof DLBitString) {
                    DLBitString dLBitString = (DLBitString) obj;
                    return new DERBitString(dLBitString.data, dLBitString.padBits);
                } else if (obj instanceof byte[]) {
                    try {
                        return (DERBitString) ASN1Primitive.fromByteArray((byte[]) obj);
                    } catch (Exception e) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("encoding error in getInstance: ");
                        stringBuilder.append(e.toString());
                        throw new IllegalArgumentException(stringBuilder.toString());
                    }
                } else {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("illegal object in getInstance: ");
                    stringBuilder.append(obj.getClass().getName());
                    throw new IllegalArgumentException(stringBuilder.toString());
                }
            }
        }
        return (DERBitString) obj;
    }

    public static DERBitString getInstance(ASN1TaggedObject aSN1TaggedObject, boolean z) {
        ASN1Primitive object = aSN1TaggedObject.getObject();
        if (!z) {
            if (!(object instanceof DERBitString)) {
                return fromOctetString(ASN1OctetString.getInstance(object).getOctets());
            }
        }
        return getInstance(object);
    }

    void encode(ASN1OutputStream aSN1OutputStream, boolean z) throws IOException {
        byte[] bArr = this.data;
        int length = bArr.length;
        if (length != 0) {
            int i = this.padBits;
            if (i != 0) {
                int i2 = length - 1;
                if (bArr[i2] != ((byte) (bArr[i2] & (255 << i)))) {
                    byte b = (byte) i;
                    aSN1OutputStream.writeEncoded(z, 3, b, bArr, 0, i2, (byte) (bArr[i2] & (255 << i)));
                    return;
                }
            }
        }
        aSN1OutputStream.writeEncoded(z, 3, (byte) this.padBits, this.data);
    }

    int encodedLength() {
        return ((StreamUtil.calculateBodyLength(this.data.length + 1) + 1) + this.data.length) + 1;
    }

    boolean isConstructed() {
        return false;
    }

    ASN1Primitive toDERObject() {
        return this;
    }

    ASN1Primitive toDLObject() {
        return this;
    }
}
