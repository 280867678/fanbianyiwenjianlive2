package org.bouncycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;
import okhttp3.HttpUrl;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Iterable;

public abstract class ASN1Set extends ASN1Primitive implements Iterable<ASN1Encodable> {
    protected final ASN1Encodable[] elements;
    protected final boolean isSorted;

    protected ASN1Set() {
        this.elements = ASN1EncodableVector.EMPTY_ELEMENTS;
        this.isSorted = true;
    }

    protected ASN1Set(ASN1Encodable aSN1Encodable) {
        if (aSN1Encodable != null) {
            this.elements = new ASN1Encodable[]{aSN1Encodable};
            this.isSorted = true;
            return;
        }
        throw new NullPointerException("'element' cannot be null");
    }

    protected ASN1Set(ASN1EncodableVector aSN1EncodableVector, boolean z) {
        if (aSN1EncodableVector != null) {
            ASN1Encodable[] takeElements;
            boolean z2;
            if (!z || aSN1EncodableVector.size() < 2) {
                takeElements = aSN1EncodableVector.takeElements();
            } else {
                takeElements = aSN1EncodableVector.copyElements();
                sort(takeElements);
            }
            this.elements = takeElements;
            if (!z) {
                if (takeElements.length >= 2) {
                    z2 = false;
                    this.isSorted = z2;
                    return;
                }
            }
            z2 = true;
            this.isSorted = z2;
            return;
        }
        throw new NullPointerException("'elementVector' cannot be null");
    }

    ASN1Set(boolean z, ASN1Encodable[] aSN1EncodableArr) {
        this.elements = aSN1EncodableArr;
        if (!z) {
            if (aSN1EncodableArr.length >= 2) {
                z = false;
                this.isSorted = z;
            }
        }
        z = true;
        this.isSorted = z;
    }

    protected ASN1Set(ASN1Encodable[] aSN1EncodableArr, boolean z) {
        if (Arrays.isNullOrContainsNull(aSN1EncodableArr)) {
            throw new NullPointerException("'elements' cannot be null, or contain null");
        }
        boolean z2;
        aSN1EncodableArr = ASN1EncodableVector.cloneElements(aSN1EncodableArr);
        if (z && aSN1EncodableArr.length >= 2) {
            sort(aSN1EncodableArr);
        }
        this.elements = aSN1EncodableArr;
        if (!z) {
            if (aSN1EncodableArr.length >= 2) {
                z2 = false;
                this.isSorted = z2;
            }
        }
        z2 = true;
        this.isSorted = z2;
    }

    private static byte[] getDEREncoded(org.bouncycastle.asn1.ASN1Encodable r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = r1.toASN1Primitive();	 Catch:{ IOException -> 0x000b }
        r0 = "DER";	 Catch:{ IOException -> 0x000b }
        r1 = r1.getEncoded(r0);	 Catch:{ IOException -> 0x000b }
        return r1;
    L_0x000b:
        r1 = new java.lang.IllegalArgumentException;
        r0 = "cannot encode object added to SET";
        r1.<init>(r0);
        throw r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.asn1.ASN1Set.getDEREncoded(org.bouncycastle.asn1.ASN1Encodable):byte[]");
    }

    public static ASN1Set getInstance(Object obj) {
        StringBuilder stringBuilder;
        if (obj != null) {
            if (!(obj instanceof ASN1Set)) {
                if (obj instanceof ASN1SetParser) {
                    return getInstance(((ASN1SetParser) obj).toASN1Primitive());
                }
                if (obj instanceof byte[]) {
                    try {
                        return getInstance(ASN1Primitive.fromByteArray((byte[]) obj));
                    } catch (IOException e) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("failed to construct set from byte[]: ");
                        stringBuilder.append(e.getMessage());
                        throw new IllegalArgumentException(stringBuilder.toString());
                    }
                }
                if (obj instanceof ASN1Encodable) {
                    ASN1Primitive toASN1Primitive = ((ASN1Encodable) obj).toASN1Primitive();
                    if (toASN1Primitive instanceof ASN1Set) {
                        return (ASN1Set) toASN1Primitive;
                    }
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("unknown object in getInstance: ");
                stringBuilder.append(obj.getClass().getName());
                throw new IllegalArgumentException(stringBuilder.toString());
            }
        }
        return (ASN1Set) obj;
    }

    public static ASN1Set getInstance(ASN1TaggedObject aSN1TaggedObject, boolean z) {
        if (!z) {
            ASN1Encodable object = aSN1TaggedObject.getObject();
            if (aSN1TaggedObject.isExplicit()) {
                return aSN1TaggedObject instanceof BERTaggedObject ? new BERSet(object) : new DLSet(object);
            } else {
                if (object instanceof ASN1Set) {
                    ASN1Set aSN1Set = (ASN1Set) object;
                    return aSN1TaggedObject instanceof BERTaggedObject ? aSN1Set : (ASN1Set) aSN1Set.toDLObject();
                } else if (object instanceof ASN1Sequence) {
                    ASN1Encodable[] toArrayInternal = ((ASN1Sequence) object).toArrayInternal();
                    return aSN1TaggedObject instanceof BERTaggedObject ? new BERSet(false, toArrayInternal) : new DLSet(false, toArrayInternal);
                } else {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("unknown object in getInstance: ");
                    stringBuilder.append(aSN1TaggedObject.getClass().getName());
                    throw new IllegalArgumentException(stringBuilder.toString());
                }
            }
        } else if (aSN1TaggedObject.isExplicit()) {
            return getInstance(aSN1TaggedObject.getObject());
        } else {
            throw new IllegalArgumentException("object implicit - explicit expected.");
        }
    }

    private static boolean lessThanOrEqual(byte[] bArr, byte[] bArr2) {
        boolean z = false;
        int i = bArr[0] & -33;
        int i2 = bArr2[0] & -33;
        if (i != i2) {
            if (i < i2) {
                z = true;
            }
            return z;
        }
        i = Math.min(bArr.length, bArr2.length) - 1;
        for (i2 = 1; i2 < i; i2++) {
            if (bArr[i2] != bArr2[i2]) {
                if ((bArr[i2] & 255) < (bArr2[i2] & 255)) {
                    z = true;
                }
                return z;
            }
        }
        if ((bArr[i] & 255) <= (bArr2[i] & 255)) {
            z = true;
        }
        return z;
    }

    private static void sort(ASN1Encodable[] aSN1EncodableArr) {
        int length = aSN1EncodableArr.length;
        int i = 2;
        if (length >= 2) {
            ASN1Encodable aSN1Encodable = aSN1EncodableArr[0];
            ASN1Encodable aSN1Encodable2 = aSN1EncodableArr[1];
            byte[] dEREncoded = getDEREncoded(aSN1Encodable);
            byte[] dEREncoded2 = getDEREncoded(aSN1Encodable2);
            if (lessThanOrEqual(dEREncoded2, dEREncoded)) {
                ASN1Encodable aSN1Encodable3 = aSN1Encodable2;
                aSN1Encodable2 = aSN1Encodable;
                aSN1Encodable = aSN1Encodable3;
                byte[] bArr = dEREncoded2;
                dEREncoded2 = dEREncoded;
                dEREncoded = bArr;
            }
            while (i < length) {
                ASN1Encodable aSN1Encodable4 = aSN1EncodableArr[i];
                byte[] dEREncoded3 = getDEREncoded(aSN1Encodable4);
                if (lessThanOrEqual(dEREncoded2, dEREncoded3)) {
                    aSN1EncodableArr[i - 2] = aSN1Encodable;
                    aSN1Encodable = aSN1Encodable2;
                    dEREncoded = dEREncoded2;
                    aSN1Encodable2 = aSN1Encodable4;
                    dEREncoded2 = dEREncoded3;
                } else if (lessThanOrEqual(dEREncoded, dEREncoded3)) {
                    aSN1EncodableArr[i - 2] = aSN1Encodable;
                    aSN1Encodable = aSN1Encodable4;
                    dEREncoded = dEREncoded3;
                } else {
                    int i2 = i - 1;
                    while (true) {
                        i2--;
                        if (i2 <= 0) {
                            break;
                        }
                        ASN1Encodable aSN1Encodable5 = aSN1EncodableArr[i2 - 1];
                        if (lessThanOrEqual(getDEREncoded(aSN1Encodable5), dEREncoded3)) {
                            break;
                        }
                        aSN1EncodableArr[i2] = aSN1Encodable5;
                    }
                    aSN1EncodableArr[i2] = aSN1Encodable4;
                }
                i++;
            }
            aSN1EncodableArr[length - 2] = aSN1Encodable;
            aSN1EncodableArr[length - 1] = aSN1Encodable2;
        }
    }

    boolean asn1Equals(ASN1Primitive aSN1Primitive) {
        if (!(aSN1Primitive instanceof ASN1Set)) {
            return false;
        }
        ASN1Set aSN1Set = (ASN1Set) aSN1Primitive;
        int size = size();
        if (aSN1Set.size() != size) {
            return false;
        }
        DERSet dERSet = (DERSet) toDERObject();
        DERSet dERSet2 = (DERSet) aSN1Set.toDERObject();
        for (int i = 0; i < size; i++) {
            ASN1Primitive toASN1Primitive = dERSet.elements[i].toASN1Primitive();
            ASN1Primitive toASN1Primitive2 = dERSet2.elements[i].toASN1Primitive();
            if (toASN1Primitive != toASN1Primitive2 && !toASN1Primitive.asn1Equals(toASN1Primitive2)) {
                return false;
            }
        }
        return true;
    }

    abstract void encode(ASN1OutputStream aSN1OutputStream, boolean z) throws IOException;

    public ASN1Encodable getObjectAt(int i) {
        return this.elements[i];
    }

    public Enumeration getObjects() {
        return new ASN1Set$1(this);
    }

    public int hashCode() {
        int length = this.elements.length;
        int i = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i;
            }
            i += this.elements[length].toASN1Primitive().hashCode();
        }
    }

    boolean isConstructed() {
        return true;
    }

    public Iterator<ASN1Encodable> iterator() {
        return new Arrays.Iterator(toArray());
    }

    public ASN1SetParser parser() {
        return new ASN1Set$2(this, size());
    }

    public int size() {
        return this.elements.length;
    }

    public ASN1Encodable[] toArray() {
        return ASN1EncodableVector.cloneElements(this.elements);
    }

    ASN1Primitive toDERObject() {
        ASN1Encodable[] aSN1EncodableArr;
        if (this.isSorted) {
            aSN1EncodableArr = this.elements;
        } else {
            aSN1EncodableArr = (ASN1Encodable[]) this.elements.clone();
            sort(aSN1EncodableArr);
        }
        return new DERSet(true, aSN1EncodableArr);
    }

    ASN1Primitive toDLObject() {
        return new DLSet(this.isSorted, this.elements);
    }

    public String toString() {
        int size = size();
        if (size == 0) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append('[');
        int i = 0;
        while (true) {
            stringBuffer.append(this.elements[i]);
            i++;
            if (i >= size) {
                stringBuffer.append(']');
                return stringBuffer.toString();
            }
            stringBuffer.append(", ");
        }
    }
}
