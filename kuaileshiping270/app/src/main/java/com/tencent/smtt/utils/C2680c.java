package com.tencent.smtt.utils;

import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* renamed from: com.tencent.smtt.utils.c */
/* loaded from: classes4.dex */
public class C2680c implements Closeable {

    /* renamed from: a */
    public final RandomAccessFile f1992a;

    /* renamed from: b */
    public final File f1993b;

    /* renamed from: c */
    public final byte[] f1994c;

    /* renamed from: d */
    public boolean f1995d;

    public C2680c(File file) throws FileNotFoundException {
        this.f1994c = new byte[8];
        this.f1993b = file;
        this.f1992a = new RandomAccessFile(this.f1993b, SsManifestParser.StreamIndexParser.KEY_FRAGMENT_REPEAT_COUNT);
    }

    public C2680c(String str) throws FileNotFoundException {
        this(new File(str));
    }

    /* renamed from: a */
    public final int m164a(byte[] bArr) throws IOException {
        return this.f1992a.read(bArr);
    }

    /* renamed from: a */
    public final int m163a(char[] cArr) throws IOException {
        byte[] bArr = new byte[cArr.length];
        int read = this.f1992a.read(bArr);
        for (int i = 0; i < cArr.length; i++) {
            cArr[i] = (char) bArr[i];
        }
        return read;
    }

    /* renamed from: a */
    public final short m167a() throws IOException {
        short readShort = this.f1992a.readShort();
        if (!this.f1995d) {
            return readShort;
        }
        return (short) (((readShort & 65280) >>> 8) | ((readShort & 255) << 8));
    }

    /* renamed from: a */
    public void m166a(long j) throws IOException {
        this.f1992a.seek(j);
    }

    /* renamed from: a */
    public void m165a(boolean z) {
        this.f1995d = z;
    }

    /* renamed from: b */
    public final int m162b() throws IOException {
        int readInt = this.f1992a.readInt();
        if (!this.f1995d) {
            return readInt;
        }
        return ((readInt & (-16777216)) >>> 24) | ((readInt & 255) << 24) | ((65280 & readInt) << 8) | ((16711680 & readInt) >>> 8);
    }

    /* renamed from: c */
    public final long m161c() throws IOException {
        if (!this.f1995d) {
            return this.f1992a.readLong();
        }
        this.f1992a.readFully(this.f1994c, 0, 8);
        byte[] bArr = this.f1994c;
        return (bArr[0] & 255) | (bArr[7] << 56) | ((bArr[6] & 255) << 48) | ((bArr[5] & 255) << 40) | ((bArr[4] & 255) << 32) | ((bArr[3] & 255) << 24) | ((bArr[2] & 255) << 16) | ((bArr[1] & 255) << 8);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            this.f1992a.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
