package com.io.liquidlink.g;

import com.tencent.smtt.export.external.interfaces.ISelectionInterface;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.util.Arrays;

/* loaded from: classes3.dex */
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
        g b2 = b(fileChannel);
        if (b2 == null) {
            return null;
        }
        long j = b2.f;
        if (j < 32) {
            return new a(b2);
        }
        byte[] bArr = new byte[24];
        a(fileChannel, j - bArr.length, bArr, 0, bArr.length);
        long c = c.c(bArr, bArr.length - 24, ByteOrder.LITTLE_ENDIAN);
        long c2 = c.c(bArr, bArr.length - 16, ByteOrder.LITTLE_ENDIAN);
        long c3 = c.c(bArr, bArr.length - 8, ByteOrder.LITTLE_ENDIAN);
        if (c2 != 2334950737559900225L || c3 != 3617552046287187010L) {
            return new a(b2);
        }
        int i = (int) (8 + c);
        long j2 = i;
        long j3 = b2.f - j2;
        if (i < 32 || j3 < 0) {
            return new a(b2);
        }
        if (j2 > 20971520) {
            return new a(b2);
        }
        ByteBuffer allocate = ByteBuffer.allocate(i - 24);
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        if (a(fileChannel, j3, allocate) != allocate.capacity() || ((ByteBuffer) allocate.flip()).getLong() != c) {
            return new a(b2);
        }
        e eVar = new e(j3);
        while (allocate.hasRemaining()) {
            long j4 = allocate.getLong();
            int i2 = allocate.getInt();
            byte[] bArr2 = new byte[(int) (j4 - 4)];
            allocate.get(bArr2, 0, bArr2.length);
            eVar.a(i2, bArr2);
        }
        return new a(eVar, b2);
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
            a a2 = a(channel);
            channel.position(0L);
            if (a2 == null) {
                a(channel, channel2, 0L, channel.size());
                return;
            }
            a2.a(bArr);
            e b2 = a2.b();
            g a3 = a2.a();
            if (b2 != null) {
                a(channel, channel2, 0L, b2.b());
                for (ByteBuffer byteBuffer : b2.e()) {
                    while (byteBuffer.hasRemaining()) {
                        channel2.write(byteBuffer);
                    }
                }
                a(channel, channel2, a3.f, a3.h - a3.f);
            } else {
                a(channel, channel2, 0L, a3.h);
            }
            ByteBuffer a4 = a3.a(b2 != null ? b2.a() : a3.f);
            while (a4.hasRemaining()) {
                channel2.write(a4);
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
                    int b2 = c.b(bArr, length3 + 20, ByteOrder.LITTLE_ENDIAN) & ISelectionInterface.HELD_NOTHING;
                    long j3 = j2 + length3;
                    if (j3 + 22 + b2 == size) {
                        g gVar = new g();
                        gVar.h = j3;
                        gVar.f532a = c.b(bArr, length3 + 4, ByteOrder.LITTLE_ENDIAN) & ISelectionInterface.HELD_NOTHING;
                        gVar.f533b = c.b(bArr, length3 + 6, ByteOrder.LITTLE_ENDIAN) & ISelectionInterface.HELD_NOTHING;
                        gVar.c = c.b(bArr, length3 + 8, ByteOrder.LITTLE_ENDIAN) & ISelectionInterface.HELD_NOTHING;
                        gVar.d = 65535 & c.b(bArr, length3 + 10, ByteOrder.LITTLE_ENDIAN);
                        gVar.e = c.a(bArr, length3 + 12, ByteOrder.LITTLE_ENDIAN) & 4294967295L;
                        gVar.f = c.a(bArr, length3 + 16, ByteOrder.LITTLE_ENDIAN) & 4294967295L;
                        if (b2 > 0) {
                            gVar.g = new byte[b2];
                            a(fileChannel, gVar.h + 22, gVar.g, 0, b2);
                        }
                        return gVar;
                    }
                }
            }
            length2 = j2 - (bArr.length - 22);
            j = 0;
        }
        return null;
    }
}
