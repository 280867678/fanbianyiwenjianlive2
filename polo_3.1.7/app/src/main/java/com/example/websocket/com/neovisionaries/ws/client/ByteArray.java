package com.example.websocket.com.neovisionaries.ws.client;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public class ByteArray {
    public static final int ADDITIONAL_BUFFER_SIZE = 1024;
    public ByteBuffer mBuffer;
    public int mLength;

    public ByteArray(int i2) {
        this.mBuffer = ByteBuffer.allocate(i2);
        this.mLength = 0;
    }

    private void expandBuffer(int i2) {
        ByteBuffer allocate = ByteBuffer.allocate(i2);
        int position = this.mBuffer.position();
        this.mBuffer.position(0);
        allocate.put(this.mBuffer);
        allocate.position(position);
        this.mBuffer = allocate;
    }

    public void clear() {
        this.mBuffer.clear();
        this.mBuffer.position(0);
        this.mLength = 0;
    }

    public void clearBit(int i2) {
        setBit(i2, false);
    }

    public byte get(int i2) throws IndexOutOfBoundsException {
        if (i2 >= 0 && this.mLength > i2) {
            return this.mBuffer.get(i2);
        }
        throw new IndexOutOfBoundsException(String.format("Bad index: index=%d, length=%d", Integer.valueOf(i2), Integer.valueOf(this.mLength)));
    }

    public boolean getBit(int i2) {
        return ((1 << (i2 % 8)) & get(i2 / 8)) != 0;
    }

    public int getBits(int i2, int i3) {
        int i4 = 0;
        int i5 = 0;
        int i6 = 1;
        while (i4 < i3) {
            if (getBit(i2 + i4)) {
                i5 += i6;
            }
            i4++;
            i6 *= 2;
        }
        return i5;
    }

    public int getHuffmanBits(int i2, int i3) {
        int i4 = 1;
        int i5 = i3 - 1;
        int i6 = 0;
        while (i5 >= 0) {
            if (getBit(i2 + i5)) {
                i6 += i4;
            }
            i5--;
            i4 *= 2;
        }
        return i6;
    }

    public int length() {
        return this.mLength;
    }

    public void put(int i2) {
        int capacity = this.mBuffer.capacity();
        int i3 = this.mLength;
        if (capacity < i3 + 1) {
            expandBuffer(i3 + 1024);
        }
        this.mBuffer.put((byte) i2);
        this.mLength++;
    }

    public boolean readBit(int[] iArr) {
        boolean bit = getBit(iArr[0]);
        iArr[0] = iArr[0] + 1;
        return bit;
    }

    public int readBits(int[] iArr, int i2) {
        int bits = getBits(iArr[0], i2);
        iArr[0] = iArr[0] + i2;
        return bits;
    }

    public void setBit(int i2, boolean z) {
        int i3 = i2 / 8;
        int i4 = i2 % 8;
        byte b2 = get(i3);
        this.mBuffer.put(i3, (byte) (z ? (1 << i4) | b2 : ((1 << i4) ^ (-1)) & b2));
    }

    public void shrink(int i2) {
        if (this.mBuffer.capacity() > i2) {
            int i3 = this.mLength;
            byte[] bytes = toBytes(i3 - i2, i3);
            this.mBuffer = ByteBuffer.wrap(bytes);
            this.mBuffer.position(bytes.length);
            this.mLength = bytes.length;
        }
    }

    public byte[] toBytes() {
        return toBytes(0);
    }

    public byte[] toBytes(int i2) {
        return toBytes(i2, length());
    }

    public byte[] toBytes(int i2, int i3) {
        int i4 = i3 - i2;
        if (i4 < 0 || i2 < 0 || this.mLength < i3) {
            throw new IllegalArgumentException(String.format("Bad range: beginIndex=%d, endIndex=%d, length=%d", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(this.mLength)));
        }
        byte[] bArr = new byte[i4];
        if (i4 != 0) {
            System.arraycopy(this.mBuffer.array(), i2, bArr, 0, i4);
        }
        return bArr;
    }

    public ByteArray(byte[] bArr) {
        this.mBuffer = ByteBuffer.wrap(bArr);
        this.mLength = bArr.length;
    }

    public void put(byte[] bArr) {
        int capacity = this.mBuffer.capacity();
        int i2 = this.mLength;
        if (capacity < bArr.length + i2) {
            expandBuffer(i2 + bArr.length + 1024);
        }
        this.mBuffer.put(bArr);
        this.mLength += bArr.length;
    }

    public void put(byte[] bArr, int i2, int i3) {
        int capacity = this.mBuffer.capacity();
        int i4 = this.mLength;
        if (capacity < i4 + i3) {
            expandBuffer(i4 + i3 + 1024);
        }
        this.mBuffer.put(bArr, i2, i3);
        this.mLength += i3;
    }

    public void put(ByteArray byteArray, int i2, int i3) {
        put(byteArray.mBuffer.array(), i2, i3);
    }
}
