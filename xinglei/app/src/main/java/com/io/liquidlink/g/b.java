package com.io.liquidlink.g;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.util.Arrays;
import org.bouncycastle.asn1.cmc.BodyPartID;

/* loaded from: classes6.dex */
public class b {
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

    public static a a(FileChannel fileChannel) {
        g b = b(fileChannel);
        if (b == null) {
            return null;
        }
        long j = b.f;
        if (j < 32) {
            return new a(b);
        }
        byte[] bArr = new byte[24];
        a(fileChannel, j - bArr.length, bArr, 0, bArr.length);
        long c = c.c(bArr, bArr.length - 24, ByteOrder.LITTLE_ENDIAN);
        long c2 = c.c(bArr, bArr.length - 16, ByteOrder.LITTLE_ENDIAN);
        long c3 = c.c(bArr, bArr.length - 8, ByteOrder.LITTLE_ENDIAN);
        if (c2 != 2334950737559900225L || c3 != 3617552046287187010L) {
            return new a(b);
        }
        int i = (int) (8 + c);
        long j2 = i;
        long j3 = b.f - j2;
        if (i < 32 || j3 < 0) {
            return new a(b);
        }
        if (j2 > 20971520) {
            return new a(b);
        }
        ByteBuffer allocate = ByteBuffer.allocate(i - 24);
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        if (a(fileChannel, j3, allocate) != allocate.capacity() || ((ByteBuffer) allocate.flip()).getLong() != c) {
            return new a(b);
        }
        e eVar = new e(j3);
        while (allocate.hasRemaining()) {
            long j4 = allocate.getLong();
            int i2 = allocate.getInt();
            byte[] bArr2 = new byte[(int) (j4 - 4)];
            allocate.get(bArr2, 0, bArr2.length);
            eVar.a(i2, bArr2);
        }
        return new a(eVar, b);
    }

    private static void a(FileChannel fileChannel, FileChannel fileChannel2, long j, long j2) {
        while (j2 > 0) {
            long transferTo = fileChannel.transferTo(j, j2, fileChannel2);
            j += transferTo;
            j2 -= transferTo;
        }
    }

    public static void a(byte[] bArr, File file, File file2) {
        ByteBuffer[] e;
        FileInputStream fileInputStream = new FileInputStream(file);
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        try {
            FileChannel channel = fileInputStream.getChannel();
            FileChannel channel2 = fileOutputStream.getChannel();
            a a = a(channel);
            channel.position(0L);
            if (a == null) {
                a(channel, channel2, 0L, channel.size());
                return;
            }
            a.a(bArr);
            e b = a.b();
            g a2 = a.a();
            if (b != null) {
                a(channel, channel2, 0L, b.b());
                for (ByteBuffer byteBuffer : b.e()) {
                    while (byteBuffer.hasRemaining()) {
                        channel2.write(byteBuffer);
                    }
                }
                a(channel, channel2, a2.f, a2.h - a2.f);
            } else {
                a(channel, channel2, 0L, a2.h);
            }
            ByteBuffer a3 = a2.a(b != null ? b.a() : a2.f);
            while (a3.hasRemaining()) {
                channel2.write(a3);
            }
        } finally {
            fileInputStream.close();
            fileOutputStream.close();
        }
    }

    private static g b(FileChannel fileChannel) {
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
            if (length2 < j) {
                int i2 = (int) (-length2);
                Arrays.fill(bArr, 0, i2, (byte) 0);
                i = i2;
            } else {
                i = 0;
            }
            a(fileChannel, length2 < j ? j : length2, bArr, i, bArr.length - i);
            for (int length3 = bArr.length - 22; length3 >= 0; length3--) {
                if (bArr[length3 + 0] == 80 && bArr[length3 + 1] == 75 && bArr[length3 + 2] == 5 && bArr[length3 + 3] == 6) {
                    int b = c.b(bArr, length3 + 20, ByteOrder.LITTLE_ENDIAN) & 65535;
                    long j2 = length2 + length3;
                    if (j2 + 22 + b == size) {
                        g gVar = new g();
                        gVar.h = j2;
                        gVar.a = c.b(bArr, length3 + 4, ByteOrder.LITTLE_ENDIAN) & 65535;
                        gVar.b = c.b(bArr, length3 + 6, ByteOrder.LITTLE_ENDIAN) & 65535;
                        gVar.c = c.b(bArr, length3 + 8, ByteOrder.LITTLE_ENDIAN) & 65535;
                        gVar.d = 65535 & c.b(bArr, length3 + 10, ByteOrder.LITTLE_ENDIAN);
                        gVar.e = c.a(bArr, length3 + 12, ByteOrder.LITTLE_ENDIAN) & BodyPartID.bodyIdMax;
                        gVar.f = c.a(bArr, length3 + 16, ByteOrder.LITTLE_ENDIAN) & BodyPartID.bodyIdMax;
                        if (b > 0) {
                            gVar.g = new byte[b];
                            a(fileChannel, gVar.h + 22, gVar.g, 0, b);
                        }
                        return gVar;
                    }
                }
            }
            length2 -= bArr.length - 22;
            j = 0;
        }
        return null;
    }
}
