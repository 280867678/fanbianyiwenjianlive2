package com.tencent.smtt.utils;

import com.flurry.android.Constants;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes2.dex */
public class c implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    public final RandomAccessFile f7271a;

    /* renamed from: b  reason: collision with root package name */
    public final File f7272b;

    /* renamed from: c  reason: collision with root package name */
    public final byte[] f7273c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f7274d;

    public c(File file) throws FileNotFoundException {
        this.f7273c = new byte[8];
        this.f7272b = file;
        this.f7271a = new RandomAccessFile(this.f7272b, "r");
    }

    public c(String str) throws FileNotFoundException {
        this(new File(str));
    }

    public final int a(byte[] bArr) throws IOException {
        return this.f7271a.read(bArr);
    }

    public final int a(char[] cArr) throws IOException {
        byte[] bArr = new byte[cArr.length];
        int read = this.f7271a.read(bArr);
        for (int i2 = 0; i2 < cArr.length; i2++) {
            cArr[i2] = (char) bArr[i2];
        }
        return read;
    }

    public final short a() throws IOException {
        short readShort = this.f7271a.readShort();
        if (!this.f7274d) {
            return readShort;
        }
        return (short) (((readShort & 65280) >>> 8) | ((readShort & 255) << 8));
    }

    public void a(long j) throws IOException {
        this.f7271a.seek(j);
    }

    public void a(boolean z) {
        this.f7274d = z;
    }

    public final int b() throws IOException {
        int readInt = this.f7271a.readInt();
        if (!this.f7274d) {
            return readInt;
        }
        return ((readInt & (-16777216)) >>> 24) | ((readInt & 255) << 24) | ((65280 & readInt) << 8) | ((16711680 & readInt) >>> 8);
    }

    public final long c() throws IOException {
        if (!this.f7274d) {
            return this.f7271a.readLong();
        }
        this.f7271a.readFully(this.f7273c, 0, 8);
        byte[] bArr = this.f7273c;
        return ((bArr[1] & Constants.UNKNOWN) << 8) | (bArr[7] << 56) | ((bArr[6] & Constants.UNKNOWN) << 48) | ((bArr[5] & Constants.UNKNOWN) << 40) | ((bArr[4] & Constants.UNKNOWN) << 32) | ((bArr[3] & Constants.UNKNOWN) << 24) | ((bArr[2] & Constants.UNKNOWN) << 16) | (bArr[0] & Constants.UNKNOWN);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            this.f7271a.close();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }
}
