package org.bouncycastle.asn1;

import java.io.IOException;

public abstract class ASN1TaggedObject extends ASN1Primitive implements ASN1TaggedObjectParser {
    final boolean explicit;
    final ASN1Encodable obj;
    final int tagNo;

    public ASN1TaggedObject(boolean z, int i, ASN1Encodable aSN1Encodable) {
        if (aSN1Encodable != null) {
            this.tagNo = i;
            if (!z) {
                if (!(aSN1Encodable instanceof ASN1Choice)) {
                    z = false;
                    this.explicit = z;
                    this.obj = aSN1Encodable;
                    return;
                }
            }
            z = true;
            this.explicit = z;
            this.obj = aSN1Encodable;
            return;
        }
        throw new NullPointerException("'obj' cannot be null");
    }

    public static ASN1TaggedObject getInstance(Object obj) {
        if (obj != null) {
            if (!(obj instanceof ASN1TaggedObject)) {
                StringBuilder stringBuilder;
                if (obj instanceof byte[]) {
                    try {
                        return getInstance(ASN1Primitive.fromByteArray((byte[]) obj));
                    } catch (IOException e) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("failed to construct tagged object from byte[]: ");
                        stringBuilder.append(e.getMessage());
                        throw new IllegalArgumentException(stringBuilder.toString());
                    }
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("unknown object in getInstance: ");
                stringBuilder.append(obj.getClass().getName());
                throw new IllegalArgumentException(stringBuilder.toString());
            }
        }
        return (ASN1TaggedObject) obj;
    }

    public static ASN1TaggedObject getInstance(ASN1TaggedObject aSN1TaggedObject, boolean z) {
        if (z) {
            return getInstance(aSN1TaggedObject.getObject());
        }
        throw new IllegalArgumentException("implicitly tagged tagged object");
    }

    boolean asn1Equals(ASN1Primitive aSN1Primitive) {
        boolean z = false;
        if (!(aSN1Primitive instanceof ASN1TaggedObject)) {
            return false;
        }
        ASN1TaggedObject aSN1TaggedObject = (ASN1TaggedObject) aSN1Primitive;
        if (this.tagNo == aSN1TaggedObject.tagNo) {
            if (this.explicit == aSN1TaggedObject.explicit) {
                ASN1Primitive toASN1Primitive = this.obj.toASN1Primitive();
                aSN1Primitive = aSN1TaggedObject.obj.toASN1Primitive();
                if (toASN1Primitive == aSN1Primitive || toASN1Primitive.asn1Equals(aSN1Primitive)) {
                    z = true;
                }
            }
        }
        return z;
    }

    abstract void encode(ASN1OutputStream aSN1OutputStream, boolean z) throws IOException;

    public ASN1Primitive getLoadedObject() {
        return toASN1Primitive();
    }

    public ASN1Primitive getObject() {
        return this.obj.toASN1Primitive();
    }

    public ASN1Encodable getObjectParser(int i, boolean z) throws IOException {
        if (i == 4) {
            return ASN1OctetString.getInstance(this, z).parser();
        }
        if (i == 16) {
            return ASN1Sequence.getInstance(this, z).parser();
        }
        if (i == 17) {
            return ASN1Set.getInstance(this, z).parser();
        }
        if (z) {
            return getObject();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("implicit tagging not implemented for tag: ");
        stringBuilder.append(i);
        throw new ASN1Exception(stringBuilder.toString());
    }

    public int getTagNo() {
        return this.tagNo;
    }

    public int hashCode() {
        return (this.tagNo ^ (this.explicit ? 15 : 240)) ^ this.obj.toASN1Primitive().hashCode();
    }

    public boolean isExplicit() {
        return this.explicit;
    }

    ASN1Primitive toDERObject() {
        return new DERTaggedObject(this.explicit, this.tagNo, this.obj);
    }

    ASN1Primitive toDLObject() {
        return new DLTaggedObject(this.explicit, this.tagNo, this.obj);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[");
        stringBuilder.append(this.tagNo);
        stringBuilder.append("]");
        stringBuilder.append(this.obj);
        return stringBuilder.toString();
    }
}
