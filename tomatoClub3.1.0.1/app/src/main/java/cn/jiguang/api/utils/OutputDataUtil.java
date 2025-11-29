package cn.jiguang.api.utils;

import java.math.BigInteger;

/* loaded from: classes.dex */
public class OutputDataUtil {
    private static final BigInteger d = BigInteger.ONE.shiftLeft(64);
    private byte[] a;
    private int b;
    private int c;

    public OutputDataUtil() {
        this(32);
    }

    public OutputDataUtil(int i) {
        this.a = new byte[i];
        this.b = 0;
        this.c = -1;
    }

    private void a(int i) {
        byte[] bArr = this.a;
        int length = bArr.length;
        int i2 = this.b;
        if (length - i2 < i) {
            int length2 = bArr.length * 2;
            if (length2 < i2 + i) {
                length2 = i2 + i;
            }
            byte[] bArr2 = new byte[length2];
            System.arraycopy(this.a, 0, bArr2, 0, this.b);
            this.a = bArr2;
        }
    }

    public static int encodeZigZag32(int i) {
        return (i >> 31) ^ (i << 1);
    }

    public static long encodeZigZag64(long j) {
        return (j >> 63) ^ (j << 1);
    }

    public int current() {
        return this.b;
    }

    public void jump(int i) {
        if (i <= this.b) {
            this.b = i;
            return;
        }
        throw new IllegalArgumentException("cannot jump past end of data");
    }

    public void restore() {
        int i = this.c;
        if (i >= 0) {
            this.b = i;
            this.c = -1;
            return;
        }
        throw new IllegalStateException("no previous state");
    }

    public void save() {
        this.c = this.b;
    }

    public byte[] toByteArray() {
        int i = this.b;
        byte[] bArr = new byte[i];
        System.arraycopy(this.a, 0, bArr, 0, i);
        return bArr;
    }

    public void writeByteArray(byte[] bArr) {
        writeByteArray(bArr, 0, bArr.length);
    }

    public void writeByteArray(byte[] bArr, int i, int i2) {
        a(i2);
        System.arraycopy(bArr, i, this.a, this.b, i2);
        this.b += i2;
    }

    public void writeByteArrayincludeLength(byte[] bArr) {
        writeU16(bArr.length);
        writeByteArray(bArr, 0, bArr.length);
    }

    public void writeCountedString(byte[] bArr) {
        if (bArr.length <= 255) {
            a(bArr.length + 1);
            byte[] bArr2 = this.a;
            int i = this.b;
            this.b = i + 1;
            bArr2[i] = (byte) (255 & bArr.length);
            writeByteArray(bArr, 0, bArr.length);
            return;
        }
        throw new IllegalArgumentException("Invalid counted string");
    }

    public void writeRawLittleEndian16(int i) {
        byte[] bArr = this.a;
        int i2 = this.b;
        this.b = i2 + 1;
        bArr[i2] = (byte) (i & 255);
        int i3 = this.b;
        this.b = i3 + 1;
        bArr[i3] = (byte) ((i >> 8) & 255);
    }

    public void writeRawLittleEndian32(int i) {
        byte[] bArr = this.a;
        int i2 = this.b;
        this.b = i2 + 1;
        bArr[i2] = (byte) (i & 255);
        int i3 = this.b;
        this.b = i3 + 1;
        bArr[i3] = (byte) ((i >> 8) & 255);
        int i4 = this.b;
        this.b = i4 + 1;
        bArr[i4] = (byte) ((i >> 16) & 255);
        int i5 = this.b;
        this.b = i5 + 1;
        bArr[i5] = (byte) ((i >> 24) & 255);
    }

    public void writeRawLittleEndian64(long j) {
        byte[] bArr = this.a;
        int i = this.b;
        this.b = i + 1;
        bArr[i] = (byte) (((int) j) & 255);
        int i2 = this.b;
        this.b = i2 + 1;
        bArr[i2] = (byte) (((int) (j >> 8)) & 255);
        int i3 = this.b;
        this.b = i3 + 1;
        bArr[i3] = (byte) (((int) (j >> 16)) & 255);
        int i4 = this.b;
        this.b = i4 + 1;
        bArr[i4] = (byte) (((int) (j >> 24)) & 255);
        int i5 = this.b;
        this.b = i5 + 1;
        bArr[i5] = (byte) (((int) (j >> 32)) & 255);
        int i6 = this.b;
        this.b = i6 + 1;
        bArr[i6] = (byte) (((int) (j >> 40)) & 255);
        int i7 = this.b;
        this.b = i7 + 1;
        bArr[i7] = (byte) (((int) (j >> 48)) & 255);
        int i8 = this.b;
        this.b = i8 + 1;
        bArr[i8] = (byte) (((int) (j >> 56)) & 255);
    }

    public void writeU16(int i) {
        a(2);
        byte[] bArr = this.a;
        int i2 = this.b;
        this.b = i2 + 1;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        int i3 = this.b;
        this.b = i3 + 1;
        bArr[i3] = (byte) (i & 255);
    }

    public void writeU16At(int i, int i2) {
        if (i2 <= this.b - 2) {
            byte[] bArr = this.a;
            bArr[i2] = (byte) ((i >>> 8) & 255);
            bArr[i2 + 1] = (byte) (i & 255);
            return;
        }
        throw new IllegalArgumentException("cannot write past end of data");
    }

    public void writeU32(long j) {
        a(4);
        byte[] bArr = this.a;
        int i = this.b;
        this.b = i + 1;
        bArr[i] = (byte) ((j >>> 24) & 255);
        int i2 = this.b;
        this.b = i2 + 1;
        bArr[i2] = (byte) ((j >>> 16) & 255);
        int i3 = this.b;
        this.b = i3 + 1;
        bArr[i3] = (byte) ((j >>> 8) & 255);
        int i4 = this.b;
        this.b = i4 + 1;
        bArr[i4] = (byte) (j & 255);
    }

    public void writeU32At(long j, int i) {
        if (i <= this.b - 4) {
            byte[] bArr = this.a;
            int i2 = i + 1;
            bArr[i] = (byte) ((j >>> 24) & 255);
            int i3 = i2 + 1;
            bArr[i2] = (byte) ((j >>> 16) & 255);
            bArr[i3] = (byte) ((j >>> 8) & 255);
            bArr[i3 + 1] = (byte) (j & 255);
            return;
        }
        throw new IllegalArgumentException("cannot write past end of data");
    }

    public void writeU64(long j) {
        a(8);
        byte[] bArr = this.a;
        int i = this.b;
        this.b = i + 1;
        bArr[i] = (byte) ((j >>> 56) & 255);
        int i2 = this.b;
        this.b = i2 + 1;
        bArr[i2] = (byte) ((j >>> 48) & 255);
        int i3 = this.b;
        this.b = i3 + 1;
        bArr[i3] = (byte) ((j >>> 40) & 255);
        int i4 = this.b;
        this.b = i4 + 1;
        bArr[i4] = (byte) ((j >>> 32) & 255);
        int i5 = this.b;
        this.b = i5 + 1;
        bArr[i5] = (byte) ((j >>> 24) & 255);
        int i6 = this.b;
        this.b = i6 + 1;
        bArr[i6] = (byte) ((j >>> 16) & 255);
        int i7 = this.b;
        this.b = i7 + 1;
        bArr[i7] = (byte) ((j >>> 8) & 255);
        int i8 = this.b;
        this.b = i8 + 1;
        bArr[i8] = (byte) (j & 255);
    }

    public void writeU64At(long j, int i) {
        byte[] bArr = this.a;
        int i2 = i + 1;
        bArr[i] = (byte) ((j >>> 56) & 255);
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((j >>> 48) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((j >>> 40) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((j >>> 32) & 255);
        int i6 = i5 + 1;
        bArr[i5] = (byte) ((j >>> 24) & 255);
        int i7 = i6 + 1;
        bArr[i6] = (byte) ((j >>> 16) & 255);
        bArr[i7] = (byte) ((j >>> 8) & 255);
        bArr[i7 + 1] = (byte) (j & 255);
    }

    public void writeU8(int i) {
        a(1);
        byte[] bArr = this.a;
        int i2 = this.b;
        this.b = i2 + 1;
        bArr[i2] = (byte) (i & 255);
    }

    public void writeU8At(int i, int i2) {
        if (i2 <= this.b - 1) {
            this.a[i2] = (byte) (i & 255);
            return;
        }
        throw new IllegalArgumentException("cannot write past end of data");
    }
}
