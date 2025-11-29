package org.bouncycastle.asn1;

import java.io.IOException;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Strings;

public class DERT61String extends ASN1Primitive implements ASN1String {
    private byte[] string;

    public DERT61String(String str) {
        this.string = Strings.toByteArray(str);
    }

    public DERT61String(byte[] bArr) {
        this.string = Arrays.clone(bArr);
    }

    public static DERT61String getInstance(Object obj) {
        if (obj != null) {
            if (!(obj instanceof DERT61String)) {
                StringBuilder stringBuilder;
                if (obj instanceof byte[]) {
                    try {
                        return (DERT61String) ASN1Primitive.fromByteArray((byte[]) obj);
                    } catch (Exception e) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("encoding error in getInstance: ");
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
        return (DERT61String) obj;
    }

    public static DERT61String getInstance(ASN1TaggedObject aSN1TaggedObject, boolean z) {
        ASN1Primitive object = aSN1TaggedObject.getObject();
        if (!z) {
            if (!(object instanceof DERT61String)) {
                return new DERT61String(ASN1OctetString.getInstance(object).getOctets());
            }
        }
        return getInstance(object);
    }

    boolean asn1Equals(ASN1Primitive aSN1Primitive) {
        return !(aSN1Primitive instanceof DERT61String) ? false : Arrays.areEqual(this.string, ((DERT61String) aSN1Primitive).string);
    }

    void encode(ASN1OutputStream aSN1OutputStream, boolean z) throws IOException {
        aSN1OutputStream.writeEncoded(z, 20, this.string);
    }

    int encodedLength() {
        return (StreamUtil.calculateBodyLength(this.string.length) + 1) + this.string.length;
    }

    public byte[] getOctets() {
        return Arrays.clone(this.string);
    }

    public String getString() {
        return Strings.fromByteArray(this.string);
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
