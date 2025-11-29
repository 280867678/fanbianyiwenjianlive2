package com.tencent.smtt.utils;

import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import kotlin.UByte;

/* renamed from: com.tencent.smtt.utils.c */
/* loaded from: classes9.dex */
public class C8628c implements Closeable {

    /* renamed from: a */
    private final RandomAccessFile f3997a;

    /* renamed from: b */
    private final File f3998b;

    /* renamed from: c */
    private final byte[] f3999c;

    /* renamed from: d */
    private boolean f4000d;

    public C8628c(File file) throws FileNotFoundException {
        this.f3999c = new byte[8];
        this.f3998b = file;
        this.f3997a = new RandomAccessFile(this.f3998b, "r");
    }

    public C8628c(String str) throws FileNotFoundException {
        this(new File(str));
    }

    /* renamed from: a */
    public final int m350a(byte[] bArr) throws IOException {
        return this.f3997a.read(bArr);
    }

    /* renamed from: a */
    public final int m349a(char[] cArr) throws IOException {
        byte[] bArr = new byte[cArr.length];
        int read = this.f3997a.read(bArr);
        for (int i = 0; i < cArr.length; i++) {
            cArr[i] = (char) bArr[i];
        }
        return read;
    }

    /* renamed from: a */
    public final short m353a() throws IOException {
        short readShort = this.f3997a.readShort();
        if (!this.f4000d) {
            return readShort;
        }
        return (short) (((readShort & 65280) >>> 8) | ((readShort & 255) << 8));
    }

    /* renamed from: a */
    public void m352a(long j) throws IOException {
        this.f3997a.seek(j);
    }

    /* renamed from: a */
    public void m351a(boolean z) {
        this.f4000d = z;
    }

    /* renamed from: b */
    public final int m348b() throws IOException {
        int readInt = this.f3997a.readInt();
        if (!this.f4000d) {
            return readInt;
        }
        return ((readInt & (-16777216)) >>> 24) | ((readInt & 255) << 24) | ((65280 & readInt) << 8) | ((16711680 & readInt) >>> 8);
    }

    /* renamed from: c */
    public final long m347c() throws IOException {
        if (!this.f4000d) {
            return this.f3997a.readLong();
        }
        this.f3997a.readFully(this.f3999c, 0, 8);
        byte[] bArr = this.f3999c;
        return ((bArr[1] & UByte.MAX_VALUE) << 8) | (bArr[7] << 56) | ((bArr[6] & UByte.MAX_VALUE) << 48) | ((bArr[5] & UByte.MAX_VALUE) << 40) | ((bArr[4] & UByte.MAX_VALUE) << 32) | ((bArr[3] & UByte.MAX_VALUE) << 24) | ((bArr[2] & UByte.MAX_VALUE) << 16) | (bArr[0] & UByte.MAX_VALUE);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            this.f3997a.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
