package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.util.Arrays;

/* renamed from: h7  reason: default package */
/* loaded from: classes.dex */
public class h7 {
    private static int a(FileChannel fileChannel, long j, ByteBuffer byteBuffer) {
        int read;
        int i = 0;
        while (byteBuffer.hasRemaining() && (read = fileChannel.read(byteBuffer, j)) != -1) {
            j += read;
            i += read;
        }
        return i;
    }

    private static int a(FileChannel fileChannel, long j, byte[] bArr, int i, int i2) {
        ByteBuffer wrap = ByteBuffer.wrap(bArr, i, i2);
        int i3 = 0;
        while (i3 < i2) {
            int read = fileChannel.read(wrap, i3 + j);
            if (read == -1) {
                break;
            }
            i3 += read;
        }
        return i3;
    }

    public static g7 a(FileChannel fileChannel) {
        m7 b = b(fileChannel);
        if (b == null) {
            return null;
        }
        long j = b.f;
        if (j < 32) {
            return new g7(b);
        }
        byte[] bArr = new byte[24];
        a(fileChannel, j - bArr.length, bArr, 0, bArr.length);
        long c = i7.c(bArr, bArr.length - 24, ByteOrder.LITTLE_ENDIAN);
        long c2 = i7.c(bArr, bArr.length - 16, ByteOrder.LITTLE_ENDIAN);
        long c3 = i7.c(bArr, bArr.length - 8, ByteOrder.LITTLE_ENDIAN);
        if (c2 != 2334950737559900225L || c3 != 3617552046287187010L) {
            return new g7(b);
        }
        int i = (int) (8 + c);
        long j2 = i;
        long j3 = b.f - j2;
        if (i < 32 || j3 < 0) {
            return new g7(b);
        }
        if (j2 > 20971520) {
            return new g7(b);
        }
        ByteBuffer allocate = ByteBuffer.allocate(i - 24);
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        if (a(fileChannel, j3, allocate) != allocate.capacity() || ((ByteBuffer) allocate.flip()).getLong() != c) {
            return new g7(b);
        }
        k7 k7Var = new k7(j3);
        while (allocate.hasRemaining()) {
            long j4 = allocate.getLong();
            int i2 = allocate.getInt();
            byte[] bArr2 = new byte[(int) (j4 - 4)];
            allocate.get(bArr2, 0, bArr2.length);
            k7Var.a(i2, bArr2);
        }
        return new g7(k7Var, b);
    }

    private static m7 b(FileChannel fileChannel) {
        int i;
        byte[] bArr = new byte[128];
        long size = fileChannel.size();
        if (size < 22) {
            return null;
        }
        long j = 0;
        long length = (size > 65557 ? size - 65557 : 0L) - (bArr.length - 22);
        long length2 = size - bArr.length;
        while (length2 >= length) {
            int i2 = (length2 > j ? 1 : (length2 == j ? 0 : -1));
            if (i2 < 0) {
                int i3 = (int) (-length2);
                Arrays.fill(bArr, 0, i3, (byte) 0);
                i = i3;
            } else {
                i = 0;
            }
            long j2 = length2;
            a(fileChannel, i2 < 0 ? j : length2, bArr, i, bArr.length - i);
            for (int length3 = bArr.length - 22; length3 >= 0; length3--) {
                if (bArr[length3 + 0] == 80 && bArr[length3 + 1] == 75 && bArr[length3 + 2] == 5 && bArr[length3 + 3] == 6) {
                    int b = i7.b(bArr, length3 + 20, ByteOrder.LITTLE_ENDIAN) & 65535;
                    long j3 = j2 + length3;
                    if (j3 + 22 + b == size) {
                        m7 m7Var = new m7();
                        m7Var.h = j3;
                        m7Var.a = i7.b(bArr, length3 + 4, ByteOrder.LITTLE_ENDIAN) & 65535;
                        m7Var.b = i7.b(bArr, length3 + 6, ByteOrder.LITTLE_ENDIAN) & 65535;
                        m7Var.c = i7.b(bArr, length3 + 8, ByteOrder.LITTLE_ENDIAN) & 65535;
                        m7Var.d = 65535 & i7.b(bArr, length3 + 10, ByteOrder.LITTLE_ENDIAN);
                        m7Var.e = i7.a(bArr, length3 + 12, ByteOrder.LITTLE_ENDIAN) & 4294967295L;
                        m7Var.f = i7.a(bArr, length3 + 16, ByteOrder.LITTLE_ENDIAN) & 4294967295L;
                        if (b > 0) {
                            m7Var.g = new byte[b];
                            a(fileChannel, m7Var.h + 22, m7Var.g, 0, b);
                        }
                        return m7Var;
                    }
                }
            }
            length2 = j2 - (bArr.length - 22);
            j = 0;
        }
        return null;
    }
}
