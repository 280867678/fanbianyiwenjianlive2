package org.bouncycastle.asn1;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.encoders.Hex;

public abstract class ASN1OctetString extends ASN1Primitive implements ASN1OctetStringParser {
    byte[] string;

    public ASN1OctetString(byte[] bArr) {
        if (bArr != null) {
            this.string = bArr;
            return;
        }
        throw new NullPointerException("'string' cannot be null");
    }

    public static ASN1OctetString getInstance(Object obj) {
        StringBuilder stringBuilder;
        if (obj != null) {
            if (!(obj instanceof ASN1OctetString)) {
                if (obj instanceof byte[]) {
                    try {
                        return getInstance(ASN1Primitive.fromByteArray((byte[]) obj));
                    } catch (IOException e) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("failed to construct OCTET STRING from byte[]: ");
                        stringBuilder.append(e.getMessage());
                        throw new IllegalArgumentException(stringBuilder.toString());
                    }
                }
                if (obj instanceof ASN1Encodable) {
                    ASN1Primitive toASN1Primitive = ((ASN1Encodable) obj).toASN1Primitive();
                    if (toASN1Primitive instanceof ASN1OctetString) {
                        return (ASN1OctetString) toASN1Primitive;
                    }
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("illegal object in getInstance: ");
                stringBuilder.append(obj.getClass().getName());
                throw new IllegalArgumentException(stringBuilder.toString());
            }
        }
        return (ASN1OctetString) obj;
    }

    public static ASN1OctetString getInstance(ASN1TaggedObject aSN1TaggedObject, boolean z) {
        if (!z) {
            ASN1Primitive object = aSN1TaggedObject.getObject();
            ASN1OctetString instance;
            if (aSN1TaggedObject.isExplicit()) {
                instance = getInstance(object);
                if (aSN1TaggedObject instanceof BERTaggedObject) {
                    return new BEROctetString(new ASN1OctetString[]{instance});
                }
                return (ASN1OctetString) new BEROctetString(new ASN1OctetString[]{instance}).toDLObject();
            } else if (object instanceof ASN1OctetString) {
                instance = (ASN1OctetString) object;
                return aSN1TaggedObject instanceof BERTaggedObject ? instance : (ASN1OctetString) instance.toDLObject();
            } else if (object instanceof ASN1Sequence) {
                ASN1Sequence aSN1Sequence = (ASN1Sequence) object;
                return aSN1TaggedObject instanceof BERTaggedObject ? BEROctetString.fromSequence(aSN1Sequence) : (ASN1OctetString) BEROctetString.fromSequence(aSN1Sequence).toDLObject();
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("unknown object in getInstance: ");
                stringBuilder.append(aSN1TaggedObject.getClass().getName());
                throw new IllegalArgumentException(stringBuilder.toString());
            }
        } else if (aSN1TaggedObject.isExplicit()) {
            return getInstance(aSN1TaggedObject.getObject());
        } else {
            throw new IllegalArgumentException("object implicit - explicit expected.");
        }
    }

    boolean asn1Equals(ASN1Primitive aSN1Primitive) {
        if (!(aSN1Primitive instanceof ASN1OctetString)) {
            return false;
        }
        return Arrays.areEqual(this.string, ((ASN1OctetString) aSN1Primitive).string);
    }

    abstract void encode(ASN1OutputStream aSN1OutputStream, boolean z) throws IOException;

    public ASN1Primitive getLoadedObject() {
        return toASN1Primitive();
    }

    public InputStream getOctetStream() {
        return new ByteArrayInputStream(this.string);
    }

    public byte[] getOctets() {
        return this.string;
    }

    public int hashCode() {
        return Arrays.hashCode(getOctets());
    }

    public ASN1OctetStringParser parser() {
        return this;
    }

    ASN1Primitive toDERObject() {
        return new DEROctetString(this.string);
    }

    ASN1Primitive toDLObject() {
        return new DEROctetString(this.string);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("#");
        stringBuilder.append(Strings.fromByteArray(Hex.encode(this.string)));
        return stringBuilder.toString();
    }
}
