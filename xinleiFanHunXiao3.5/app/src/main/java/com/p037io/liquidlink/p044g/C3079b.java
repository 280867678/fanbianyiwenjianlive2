package com.p037io.liquidlink.p044g;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.util.Arrays;

/* renamed from: com.io.liquidlink.g.b */
/* loaded from: classes7.dex */
public class C3079b {
    /* renamed from: a */
    private static int m1360a(FileChannel fileChannel, long j, ByteBuffer byteBuffer) {
        int read;
        int i = 0;
        while (byteBuffer.hasRemaining() && (read = fileChannel.read(byteBuffer, j)) != -1) {
            j += read;
            i += read;
        }
        return i;
    }

    /* renamed from: a */
    private static int m1359a(FileChannel fileChannel, long j, byte[] bArr, int i, int i2) {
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

    /* renamed from: a */
    public static C3078a m1361a(FileChannel fileChannel) {
        C3084g b = m1356b(fileChannel);
        if (b == null) {
            return null;
        }
        long j = b.f1368f;
        if (j < 32) {
            return new C3078a(b);
        }
        byte[] bArr = new byte[24];
        m1359a(fileChannel, j - bArr.length, bArr, 0, bArr.length);
        long c = C3080c.m1350c(bArr, bArr.length - 24, ByteOrder.LITTLE_ENDIAN);
        long c2 = C3080c.m1350c(bArr, bArr.length - 16, ByteOrder.LITTLE_ENDIAN);
        long c3 = C3080c.m1350c(bArr, bArr.length - 8, ByteOrder.LITTLE_ENDIAN);
        if (c2 != 2334950737559900225L || c3 != 3617552046287187010L) {
            return new C3078a(b);
        }
        int i = (int) (8 + c);
        long j2 = i;
        long j3 = b.f1368f - j2;
        if (i < 32 || j3 < 0) {
            return new C3078a(b);
        }
        if (j2 > 20971520) {
            return new C3078a(b);
        }
        ByteBuffer allocate = ByteBuffer.allocate(i - 24);
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        if (m1360a(fileChannel, j3, allocate) != allocate.capacity() || ((ByteBuffer) allocate.flip()).getLong() != c) {
            return new C3078a(b);
        }
        C3082e eVar = new C3082e(j3);
        while (allocate.hasRemaining()) {
            long j4 = allocate.getLong();
            int i2 = allocate.getInt();
            byte[] bArr2 = new byte[(int) (j4 - 4)];
            allocate.get(bArr2, 0, bArr2.length);
            eVar.m1347a(i2, bArr2);
        }
        return new C3078a(eVar, b);
    }

    /* renamed from: a */
    private static void m1358a(FileChannel fileChannel, FileChannel fileChannel2, long j, long j2) {
        while (j2 > 0) {
            long transferTo = fileChannel.transferTo(j, j2, fileChannel2);
            j += transferTo;
            j2 -= transferTo;
        }
    }

    /* renamed from: a */
    public static void m1357a(byte[] bArr, File file, File file2) {
        ByteBuffer[] e;
        FileInputStream fileInputStream = new FileInputStream(file);
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        try {
            FileChannel channel = fileInputStream.getChannel();
            FileChannel channel2 = fileOutputStream.getChannel();
            C3078a a = m1361a(channel);
            channel.position(0L);
            if (a == null) {
                m1358a(channel, channel2, 0L, channel.size());
                return;
            }
            a.m1365a(bArr);
            C3082e b = a.m1364b();
            C3084g a2 = a.m1366a();
            if (b != null) {
                m1358a(channel, channel2, 0L, b.m1345b());
                for (ByteBuffer byteBuffer : b.m1341e()) {
                    while (byteBuffer.hasRemaining()) {
                        channel2.write(byteBuffer);
                    }
                }
                m1358a(channel, channel2, a2.f1368f, a2.f1370h - a2.f1368f);
            } else {
                m1358a(channel, channel2, 0L, a2.f1370h);
            }
            ByteBuffer a3 = a2.m1337a(b != null ? b.m1349a() : a2.f1368f);
            while (a3.hasRemaining()) {
                channel2.write(a3);
            }
        } finally {
            fileInputStream.close();
            fileOutputStream.close();
        }
    }

    /* renamed from: b */
    private static C3084g m1356b(FileChannel fileChannel) {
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
            m1359a(fileChannel, length2 < j ? j : length2, bArr, i, bArr.length - i);
            for (int length3 = bArr.length - 22; length3 >= 0; length3--) {
                if (bArr[length3 + 0] == 80 && bArr[length3 + 1] == 75 && bArr[length3 + 2] == 5 && bArr[length3 + 3] == 6) {
                    int b = C3080c.m1351b(bArr, length3 + 20, ByteOrder.LITTLE_ENDIAN) & 65535;
                    long j2 = length2 + length3;
                    if (j2 + 22 + b == size) {
                        C3084g gVar = new C3084g();
                        gVar.f1370h = j2;
                        gVar.f1363a = C3080c.m1351b(bArr, length3 + 4, ByteOrder.LITTLE_ENDIAN) & 65535;
                        gVar.f1364b = C3080c.m1351b(bArr, length3 + 6, ByteOrder.LITTLE_ENDIAN) & 65535;
                        gVar.f1365c = C3080c.m1351b(bArr, length3 + 8, ByteOrder.LITTLE_ENDIAN) & 65535;
                        gVar.f1366d = 65535 & C3080c.m1351b(bArr, length3 + 10, ByteOrder.LITTLE_ENDIAN);
                        gVar.f1367e = C3080c.m1352a(bArr, length3 + 12, ByteOrder.LITTLE_ENDIAN) & 4294967295L;
                        gVar.f1368f = C3080c.m1352a(bArr, length3 + 16, ByteOrder.LITTLE_ENDIAN) & 4294967295L;
                        if (b > 0) {
                            gVar.f1369g = new byte[b];
                            m1359a(fileChannel, gVar.f1370h + 22, gVar.f1369g, 0, b);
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
