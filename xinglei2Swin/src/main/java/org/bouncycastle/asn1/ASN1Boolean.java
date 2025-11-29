package org.bouncycastle.asn1;

import java.io.IOException;

public class ASN1Boolean extends ASN1Primitive {
    public static final ASN1Boolean FALSE = new ASN1Boolean((byte) 0);
    private static final byte FALSE_VALUE = (byte) 0;
    public static final ASN1Boolean TRUE = new ASN1Boolean((byte) -1);
    private static final byte TRUE_VALUE = (byte) -1;
    private final byte value;

    private ASN1Boolean(byte b) {
        this.value = b;
    }

    static ASN1Boolean fromOctetString(byte[] bArr) {
        if (bArr.length == 1) {
            byte b = bArr[0];
            return b != (byte) -1 ? b != (byte) 0 ? new ASN1Boolean(b) : FALSE : TRUE;
        } else {
            throw new IllegalArgumentException("BOOLEAN value should have 1 byte in it");
        }
    }

    public static ASN1Boolean getInstance(int i) {
        return i != 0 ? TRUE : FALSE;
    }

    public static ASN1Boolean getInstance(Object obj) {
        StringBuilder stringBuilder;
        if (obj != null) {
            if (!(obj instanceof ASN1Boolean)) {
                if (obj instanceof byte[]) {
                    try {
                        return (ASN1Boolean) ASN1Primitive.fromByteArray((byte[]) obj);
                    } catch (IOException e) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("failed to construct boolean from byte[]: ");
                        stringBuilder.append(e.getMessage());
                        throw new IllegalArgumentException(stringBuilder.toString());
                    }
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("illegal object in getInstance: ");
                stringBuilder.append(obj.getClass().getName());
                throw new IllegalArgumentException(stringBuilder.toString());
            }
        }
        return (ASN1Boolean) obj;
    }

    public static ASN1Boolean getInstance(ASN1TaggedObject aSN1TaggedObject, boolean z) {
        Object object = aSN1TaggedObject.getObject();
        if (!z) {
            if (!(object instanceof ASN1Boolean)) {
                return fromOctetString(ASN1OctetString.getInstance(object).getOctets());
            }
        }
        return getInstance(object);
    }

    public static ASN1Boolean getInstance(boolean z) {
        return z ? TRUE : FALSE;
    }

    boolean asn1Equals(ASN1Primitive aSN1Primitive) {
        boolean z = false;
        if (!(aSN1Primitive instanceof ASN1Boolean)) {
            return false;
        }
        if (isTrue() == ((ASN1Boolean) aSN1Primitive).isTrue()) {
            z = true;
        }
        return z;
    }

    void encode(ASN1OutputStream aSN1OutputStream, boolean z) throws IOException {
        aSN1OutputStream.writeEncoded(z, 1, this.value);
    }

    int encodedLength() {
        return 3;
    }

    public int hashCode() {
        return isTrue();
    }

    boolean isConstructed() {
        return false;
    }

    public boolean isTrue() {
        return this.value != (byte) 0;
    }

    ASN1Primitive toDERObject() {
        return isTrue() ? TRUE : FALSE;
    }

    public String toString() {
        return isTrue() ? "TRUE" : "FALSE";
    }
}
