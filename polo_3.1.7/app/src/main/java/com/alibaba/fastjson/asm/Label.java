package com.alibaba.fastjson.asm;

/* loaded from: classes.dex */
public class Label {
    public static final int FORWARD_REFERENCE_HANDLE_MASK = 268435455;
    public static final int FORWARD_REFERENCE_TYPE_MASK = -268435456;
    public static final int FORWARD_REFERENCE_TYPE_SHORT = 268435456;
    public static final int FORWARD_REFERENCE_TYPE_WIDE = 536870912;
    public int inputStackTop;
    public Label next;
    public int outputStackMax;
    public int position;
    public int referenceCount;
    public int[] srcAndRefPositions;
    public int status;
    public Label successor;

    private void addReference(int i2, int i3, int i4) {
        if (this.srcAndRefPositions == null) {
            this.srcAndRefPositions = new int[6];
        }
        int i5 = this.referenceCount;
        int[] iArr = this.srcAndRefPositions;
        if (i5 >= iArr.length) {
            int[] iArr2 = new int[iArr.length + 6];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            this.srcAndRefPositions = iArr2;
        }
        int[] iArr3 = this.srcAndRefPositions;
        int i6 = this.referenceCount;
        this.referenceCount = i6 + 1;
        iArr3[i6] = i2;
        int i7 = this.referenceCount;
        this.referenceCount = i7 + 1;
        iArr3[i7] = i3 | i4;
    }

    public void put(MethodWriter methodWriter, ByteVector byteVector, int i2, boolean z) {
        if ((this.status & 2) == 0) {
            if (z) {
                addReference(i2, byteVector.length, FORWARD_REFERENCE_TYPE_WIDE);
                byteVector.putInt(-1);
                return;
            }
            addReference(i2, byteVector.length, FORWARD_REFERENCE_TYPE_SHORT);
            byteVector.putShort(-1);
        } else if (z) {
            byteVector.putInt(this.position - i2);
        } else {
            byteVector.putShort(this.position - i2);
        }
    }

    public void resolve(MethodWriter methodWriter, int i2, byte[] bArr) {
        this.status |= 2;
        this.position = i2;
        int i3 = 0;
        while (i3 < this.referenceCount) {
            int[] iArr = this.srcAndRefPositions;
            int i4 = i3 + 1;
            int i5 = iArr[i3];
            i3 = i4 + 1;
            int i6 = iArr[i4];
            int i7 = 268435455 & i6;
            int i8 = i2 - i5;
            if ((i6 & FORWARD_REFERENCE_TYPE_MASK) == 268435456) {
                bArr[i7] = (byte) (i8 >>> 8);
                bArr[i7 + 1] = (byte) i8;
            } else {
                int i9 = i7 + 1;
                bArr[i7] = (byte) (i8 >>> 24);
                int i10 = i9 + 1;
                bArr[i9] = (byte) (i8 >>> 16);
                bArr[i10] = (byte) (i8 >>> 8);
                bArr[i10 + 1] = (byte) i8;
            }
        }
    }
}
