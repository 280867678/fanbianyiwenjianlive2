package com.tencent.smtt.utils;

import com.flurry.android.Constants;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* renamed from: com.tencent.smtt.utils.c */
/* loaded from: classes2.dex */
public class C3790c implements Closeable {

    /* renamed from: a */
    public final RandomAccessFile f11402a;

    /* renamed from: b */
    public final File f11403b;

    /* renamed from: c */
    public final byte[] f11404c;

    /* renamed from: d */
    public boolean f11405d;

    public C3790c(File file) throws FileNotFoundException {
        this.f11404c = new byte[8];
        this.f11403b = file;
        this.f11402a = new RandomAccessFile(this.f11403b, "r");
    }

    public C3790c(String str) throws FileNotFoundException {
        this(new File(str));
    }

    /* renamed from: a */
    public final int m11290a(byte[] bArr) throws IOException {
        return this.f11402a.read(bArr);
    }

    /* renamed from: a */
    public final int m11289a(char[] cArr) throws IOException {
        byte[] bArr = new byte[cArr.length];
        int read = this.f11402a.read(bArr);
        for (int i = 0; i < cArr.length; i++) {
            cArr[i] = (char) bArr[i];
        }
        return read;
    }

    /* renamed from: a */
    public final short m11293a() throws IOException {
        short readShort = this.f11402a.readShort();
        if (!this.f11405d) {
            return readShort;
        }
        return (short) (((readShort & 65280) >>> 8) | ((readShort & 255) << 8));
    }

    /* renamed from: a */
    public void m11292a(long j) throws IOException {
        this.f11402a.seek(j);
    }

    /* renamed from: a */
    public void m11291a(boolean z) {
        this.f11405d = z;
    }

    /* renamed from: b */
    public final int m11288b() throws IOException {
        int readInt = this.f11402a.readInt();
        if (!this.f11405d) {
            return readInt;
        }
        return ((readInt & (-16777216)) >>> 24) | ((readInt & 255) << 24) | ((65280 & readInt) << 8) | ((16711680 & readInt) >>> 8);
    }

    /* renamed from: c */
    public final long m11287c() throws IOException {
        if (!this.f11405d) {
            return this.f11402a.readLong();
        }
        this.f11402a.readFully(this.f11404c, 0, 8);
        byte[] bArr = this.f11404c;
        return ((bArr[1] & Constants.UNKNOWN) << 8) | (bArr[7] << 56) | ((bArr[6] & Constants.UNKNOWN) << 48) | ((bArr[5] & Constants.UNKNOWN) << 40) | ((bArr[4] & Constants.UNKNOWN) << 32) | ((bArr[3] & Constants.UNKNOWN) << 24) | ((bArr[2] & Constants.UNKNOWN) << 16) | (bArr[0] & Constants.UNKNOWN);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            this.f11402a.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
