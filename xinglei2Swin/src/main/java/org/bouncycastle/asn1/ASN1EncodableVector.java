package org.bouncycastle.asn1;

public class ASN1EncodableVector {
    private static final int DEFAULT_CAPACITY = 10;
    static final ASN1Encodable[] EMPTY_ELEMENTS = new ASN1Encodable[0];
    private boolean copyOnWrite;
    private int elementCount;
    private ASN1Encodable[] elements;

    public ASN1EncodableVector() {
        this(10);
    }

    public ASN1EncodableVector(int i) {
        if (i >= 0) {
            this.elements = i == 0 ? EMPTY_ELEMENTS : new ASN1Encodable[i];
            this.elementCount = 0;
            this.copyOnWrite = false;
            return;
        }
        throw new IllegalArgumentException("'initialCapacity' must not be negative");
    }

    static ASN1Encodable[] cloneElements(ASN1Encodable[] aSN1EncodableArr) {
        return aSN1EncodableArr.length < 1 ? EMPTY_ELEMENTS : (ASN1Encodable[]) aSN1EncodableArr.clone();
    }

    private void reallocate(int i) {
        Object obj = new ASN1Encodable[Math.max(this.elements.length, i + (i >> 1))];
        System.arraycopy(this.elements, 0, obj, 0, this.elementCount);
        this.elements = obj;
        this.copyOnWrite = false;
    }

    public void add(ASN1Encodable aSN1Encodable) {
        if (aSN1Encodable != null) {
            int i = 1;
            int i2 = this.elementCount + 1;
            if (i2 <= this.elements.length) {
                i = 0;
            }
            if ((this.copyOnWrite | i) != 0) {
                reallocate(i2);
            }
            this.elements[this.elementCount] = aSN1Encodable;
            this.elementCount = i2;
            return;
        }
        throw new NullPointerException("'element' cannot be null");
    }

    public void addAll(ASN1EncodableVector aSN1EncodableVector) {
        if (aSN1EncodableVector != null) {
            int size = aSN1EncodableVector.size();
            int i = 1;
            if (size >= 1) {
                int i2 = this.elementCount + size;
                int i3 = 0;
                if (i2 <= this.elements.length) {
                    i = 0;
                }
                if ((i | this.copyOnWrite) != 0) {
                    reallocate(i2);
                }
                do {
                    ASN1Encodable aSN1Encodable = aSN1EncodableVector.get(i3);
                    if (aSN1Encodable != null) {
                        this.elements[this.elementCount + i3] = aSN1Encodable;
                        i3++;
                    } else {
                        throw new NullPointerException("'other' elements cannot be null");
                    }
                } while (i3 < size);
                this.elementCount = i2;
                return;
            }
            return;
        }
        throw new NullPointerException("'other' cannot be null");
    }

    ASN1Encodable[] copyElements() {
        int i = this.elementCount;
        if (i == 0) {
            return EMPTY_ELEMENTS;
        }
        Object obj = new ASN1Encodable[i];
        System.arraycopy(this.elements, 0, obj, 0, i);
        return obj;
    }

    public ASN1Encodable get(int i) {
        if (i < this.elementCount) {
            return this.elements[i];
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(i);
        stringBuilder.append(" >= ");
        stringBuilder.append(this.elementCount);
        throw new ArrayIndexOutOfBoundsException(stringBuilder.toString());
    }

    public int size() {
        return this.elementCount;
    }

    ASN1Encodable[] takeElements() {
        int i = this.elementCount;
        if (i == 0) {
            return EMPTY_ELEMENTS;
        }
        Object obj = this.elements;
        if (obj.length == i) {
            this.copyOnWrite = true;
            return obj;
        }
        Object obj2 = new ASN1Encodable[i];
        System.arraycopy(obj, 0, obj2, 0, i);
        return obj2;
    }
}
