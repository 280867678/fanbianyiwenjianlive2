package p006b.p056o;

import java.io.File;
import java.io.RandomAccessFile;
import java.util.zip.CRC32;
import java.util.zip.ZipException;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: b.o.c */
/* loaded from: classes.dex */
final class C1244c {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b.o.c$a */
    /* loaded from: classes.dex */
    public static class C1245a {

        /* renamed from: a */
        long f6104a;

        /* renamed from: b */
        long f6105b;

        C1245a() {
        }
    }

    /* renamed from: a */
    static long m6819a(RandomAccessFile randomAccessFile, C1245a c1245a) {
        CRC32 crc32 = new CRC32();
        long j = c1245a.f6105b;
        randomAccessFile.seek(c1245a.f6104a);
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
    static C1245a m6820b(RandomAccessFile randomAccessFile) {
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
                C1245a c1245a = new C1245a();
                c1245a.f6105b = Integer.reverseBytes(randomAccessFile.readInt()) & 4294967295L;
                c1245a.f6104a = Integer.reverseBytes(randomAccessFile.readInt()) & 4294967295L;
                return c1245a;
            }
            length--;
        } while (length >= j);
        throw new ZipException("End Of Central Directory signature not found");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static long m6821c(File file) {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        try {
            return m6819a(randomAccessFile, m6820b(randomAccessFile));
        } finally {
            randomAccessFile.close();
        }
    }
}
