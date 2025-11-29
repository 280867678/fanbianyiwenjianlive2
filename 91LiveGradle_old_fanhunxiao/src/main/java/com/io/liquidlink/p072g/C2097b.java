package com.io.liquidlink.p072g;

import com.tencent.smtt.export.external.interfaces.ISelectionInterface;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.util.Arrays;

/* renamed from: com.io.liquidlink.g.b */
public class C2097b {
    /* renamed from: a */
    private static int m1891a(FileChannel fileChannel, long j, ByteBuffer byteBuffer) {
        int read;
        int i = 0;
        while (byteBuffer.hasRemaining() && (read = fileChannel.read(byteBuffer, j)) != -1) {
            j += (long) read;
            i += read;
        }
        return i;
    }

    /* renamed from: a */
    private static int m1892a(FileChannel fileChannel, long j, byte[] bArr, int i, int i2) {
        ByteBuffer wrap = ByteBuffer.wrap(bArr, i, i2);
        int i3 = 0;
        while (i3 < i2) {
            int read = fileChannel.read(wrap, ((long) i3) + j);
            if (read == -1) {
                break;
            }
            i3 += read;
        }
        return i3;
    }

    /* renamed from: a */
    public static C2096a m1893a(FileChannel fileChannel) {
        C2102g b = m1896b(fileChannel);
        if (b == null) {
            return null;
        }
        long j = b.f1530f;
        if (j < 32) {
            return new C2096a(b);
        }
        byte[] bArr = new byte[24];
        m1892a(fileChannel, j - ((long) bArr.length), bArr, 0, bArr.length);
        long c = C2098c.m1902c(bArr, bArr.length - 24, ByteOrder.LITTLE_ENDIAN);
        long c2 = C2098c.m1902c(bArr, bArr.length - 16, ByteOrder.LITTLE_ENDIAN);
        long c3 = C2098c.m1902c(bArr, bArr.length - 8, ByteOrder.LITTLE_ENDIAN);
        if (c2 != 2334950737559900225L || c3 != 3617552046287187010L) {
            return new C2096a(b);
        }
        int i = (int) (8 + c);
        long j2 = (long) i;
        long j3 = b.f1530f - j2;
        if (i < 32 || j3 < 0) {
            return new C2096a(b);
        }
        if (j2 > 20971520) {
            return new C2096a(b);
        }
        ByteBuffer allocate = ByteBuffer.allocate(i - 24);
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        if (m1891a(fileChannel, j3, allocate) != allocate.capacity() || ((ByteBuffer) allocate.flip()).getLong() != c) {
            return new C2096a(b);
        }
        C2100e eVar = new C2100e(j3);
        while (allocate.hasRemaining()) {
            long j4 = allocate.getLong();
            int i2 = allocate.getInt();
            byte[] bArr2 = new byte[((int) (j4 - 4))];
            allocate.get(bArr2, 0, bArr2.length);
            eVar.mo33478a(i2, bArr2);
        }
        return new C2096a(eVar, b);
    }

    /* renamed from: a */
    private static void m1894a(FileChannel fileChannel, FileChannel fileChannel2, long j, long j2) {
        while (j2 > 0) {
            long transferTo = fileChannel.transferTo(j, j2, fileChannel2);
            j += transferTo;
            j2 -= transferTo;
        }
    }

    /* renamed from: a */
    public static void m1895a(byte[] bArr, File file, File file2) {
        FileInputStream fileInputStream = new FileInputStream(file);
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        try {
            FileChannel channel = fileInputStream.getChannel();
            FileChannel channel2 = fileOutputStream.getChannel();
            C2096a a = m1893a(channel);
            channel.position(0L);
            if (a == null) {
                m1894a(channel, channel2, 0, channel.size());
                return;
            }
            a.mo33472a(bArr);
            C2100e b = a.mo33473b();
            C2102g a2 = a.mo33471a();
            if (b != null) {
                m1894a(channel, channel2, 0, b.mo33480b());
                ByteBuffer[] e = b.mo33484e();
                for (ByteBuffer byteBuffer : e) {
                    while (byteBuffer.hasRemaining()) {
                        channel2.write(byteBuffer);
                    }
                }
                m1894a(channel, channel2, a2.f1530f, a2.f1532h - a2.f1530f);
            } else {
                m1894a(channel, channel2, 0, a2.f1532h);
            }
            ByteBuffer a3 = a2.mo33488a(b != null ? b.mo33477a() : a2.f1530f);
            while (a3.hasRemaining()) {
                channel2.write(a3);
            }
            fileInputStream.close();
            fileOutputStream.close();
        } finally {
            fileInputStream.close();
            fileOutputStream.close();
        }
    }

    /* renamed from: b */
    private static C2102g m1896b(FileChannel fileChannel) {
        int i;
        byte[] bArr = new byte[128];
        long size = fileChannel.size();
        if (size < 22) {
            return null;
        }
        long j = 0;
        long length = (size > 65557 ? size - 65557 : 0) - ((long) (bArr.length - 22));
        long length2 = size - ((long) bArr.length);
        while (length2 >= length) {
            int i2 = (length2 > j ? 1 : (length2 == j ? 0 : -1));
            if (i2 < 0) {
                int i3 = (int) (-length2);
                Arrays.fill(bArr, 0, i3, (byte) 0);
                i = i3;
            } else {
                i = 0;
            }
            m1892a(fileChannel, i2 < 0 ? j : length2, bArr, i, bArr.length - i);
            for (int length3 = bArr.length - 22; length3 >= 0; length3--) {
                if (bArr[length3 + 0] == 80 && bArr[length3 + 1] == 75 && bArr[length3 + 2] == 5 && bArr[length3 + 3] == 6) {
                    int b = C2098c.m1901b(bArr, length3 + 20, ByteOrder.LITTLE_ENDIAN) & ISelectionInterface.HELD_NOTHING;
                    long j2 = length2 + ((long) length3);
                    if (j2 + 22 + ((long) b) == size) {
                        C2102g gVar = new C2102g();
                        gVar.f1532h = j2;
                        gVar.f1525a = C2098c.m1901b(bArr, length3 + 4, ByteOrder.LITTLE_ENDIAN) & ISelectionInterface.HELD_NOTHING;
                        gVar.f1526b = C2098c.m1901b(bArr, length3 + 6, ByteOrder.LITTLE_ENDIAN) & ISelectionInterface.HELD_NOTHING;
                        gVar.f1527c = C2098c.m1901b(bArr, length3 + 8, ByteOrder.LITTLE_ENDIAN) & ISelectionInterface.HELD_NOTHING;
                        gVar.f1528d = 65535 & C2098c.m1901b(bArr, length3 + 10, ByteOrder.LITTLE_ENDIAN);
                        gVar.f1529e = ((long) C2098c.m1898a(bArr, length3 + 12, ByteOrder.LITTLE_ENDIAN)) & 4294967295L;
                        gVar.f1530f = ((long) C2098c.m1898a(bArr, length3 + 16, ByteOrder.LITTLE_ENDIAN)) & 4294967295L;
                        if (b > 0) {
                            gVar.f1531g = new byte[b];
                            m1892a(fileChannel, gVar.f1532h + 22, gVar.f1531g, 0, b);
                        }
                        return gVar;
                    }
                }
            }
            length2 -= (long) (bArr.length - 22);
            j = 0;
        }
        return null;
    }
}
