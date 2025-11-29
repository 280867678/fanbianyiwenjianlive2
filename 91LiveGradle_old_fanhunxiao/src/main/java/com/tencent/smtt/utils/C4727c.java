package com.tencent.smtt.utils;

import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* renamed from: com.tencent.smtt.utils.c */
public class C4727c implements Closeable {

    /* renamed from: a */
    private final RandomAccessFile f2747a;

    /* renamed from: b */
    private final File f2748b;

    /* renamed from: c */
    private final byte[] f2749c;

    /* renamed from: d */
    private boolean f2750d;

    public C4727c(File file) throws FileNotFoundException {
        this.f2749c = new byte[8];
        this.f2748b = file;
        this.f2747a = new RandomAccessFile(this.f2748b, "r");
    }

    public C4727c(String str) throws FileNotFoundException {
        this(new File(str));
    }

    /* renamed from: a */
    public final int mo52595a(byte[] bArr) throws IOException {
        return this.f2747a.read(bArr);
    }

    /* renamed from: a */
    public final int mo52596a(char[] cArr) throws IOException {
        byte[] bArr = new byte[cArr.length];
        int read = this.f2747a.read(bArr);
        for (int i = 0; i < cArr.length; i++) {
            cArr[i] = (char) bArr[i];
        }
        return read;
    }

    /* renamed from: a */
    public final short mo52597a() throws IOException {
        short readShort = this.f2747a.readShort();
        if (!this.f2750d) {
            return readShort;
        }
        return (short) (((readShort & 65280) >>> 8) | ((readShort & 255) << 8));
    }

    /* renamed from: a */
    public void mo52598a(long j) throws IOException {
        this.f2747a.seek(j);
    }

    /* renamed from: a */
    public void mo52599a(boolean z) {
        this.f2750d = z;
    }

    /* renamed from: b */
    public final int mo52600b() throws IOException {
        int readInt = this.f2747a.readInt();
        if (!this.f2750d) {
            return readInt;
        }
        return ((readInt & -16777216) >>> 24) | ((readInt & 255) << 24) | ((65280 & readInt) << 8) | ((16711680 & readInt) >>> 8);
    }

    /* renamed from: c */
    public final long mo52601c() throws IOException {
        if (!this.f2750d) {
            return this.f2747a.readLong();
        }
        this.f2747a.readFully(this.f2749c, 0, 8);
        byte[] bArr = this.f2749c;
        return (((long) (bArr[1] & 255)) << 8) | (((long) bArr[7]) << 56) | (((long) (bArr[6] & 255)) << 48) | (((long) (bArr[5] & 255)) << 40) | (((long) (bArr[4] & 255)) << 32) | (((long) (bArr[3] & 255)) << 24) | (((long) (bArr[2] & 255)) << 16) | ((long) (bArr[0] & 255));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            this.f2747a.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
