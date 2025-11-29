package p006b.p056o;

import java.io.File;
import java.io.RandomAccessFile;
import java.util.zip.CRC32;
import java.util.zip.ZipException;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: b.o.c */
/* loaded from: classes.dex */
final class C1270c {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.o.c$a */
    /* loaded from: classes.dex */
    public static class C1271a {

        /* renamed from: a */
        long f6095a;

        /* renamed from: b */
        long f6096b;

        C1271a() {
        }
    }

    /* renamed from: a */
    static long m22163a(RandomAccessFile randomAccessFile, C1271a c1271a) {
        CRC32 crc32 = new CRC32();
        long j = c1271a.f6096b;
        randomAccessFile.seek(c1271a.f6095a);
        int min = (int) Math.min((long) IjkMediaMeta.AV_CH_TOP_FRONT_RIGHT, j);
        byte[] bArr = new byte[16384];
        while (true) {
            int read = randomAccessFile.read(bArr, 0, min);
            if (read == -1) {
                break;
            }
            crc32.update(bArr, 0, read);
            j -= read;
            if (j == 0) {
                break;
            }
            min = (int) Math.min((long) IjkMediaMeta.AV_CH_TOP_FRONT_RIGHT, j);
        }
        return crc32.getValue();
    }

    /* renamed from: b */
    static C1271a m22162b(RandomAccessFile randomAccessFile) {
        long length = randomAccessFile.length() - 22;
        long j = 0;
        if (length < 0) {
            throw new ZipException("File too short to be a zip file: " + randomAccessFile.length());
        }
        long j2 = length - IjkMediaMeta.AV_CH_TOP_BACK_CENTER;
        if (j2 >= 0) {
            j = j2;
        }
        int reverseBytes = Integer.reverseBytes(101010256);
        do {
            randomAccessFile.seek(length);
            if (randomAccessFile.readInt() == reverseBytes) {
                randomAccessFile.skipBytes(2);
                randomAccessFile.skipBytes(2);
                randomAccessFile.skipBytes(2);
                randomAccessFile.skipBytes(2);
                C1271a c1271a = new C1271a();
                c1271a.f6096b = Integer.reverseBytes(randomAccessFile.readInt()) & 4294967295L;
                c1271a.f6095a = Integer.reverseBytes(randomAccessFile.readInt()) & 4294967295L;
                return c1271a;
            }
            length--;
        } while (length >= j);
        throw new ZipException("End Of Central Directory signature not found");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static long m22161c(File file) {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        try {
            return m22163a(randomAccessFile, m22162b(randomAccessFile));
        } finally {
            randomAccessFile.close();
        }
    }
}
