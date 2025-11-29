package com.tencent.smtt.utils;

import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import kotlin.UByte;

/* renamed from: com.tencent.smtt.utils.c */
/* loaded from: classes12.dex */
public class C8622c implements Closeable {

    /* renamed from: a */
    private final RandomAccessFile f3999a;

    /* renamed from: b */
    private final File f4000b;

    /* renamed from: c */
    private final byte[] f4001c;

    /* renamed from: d */
    private boolean f4002d;

    public C8622c(File file) throws FileNotFoundException {
        this.f4001c = new byte[8];
        this.f4000b = file;
        this.f3999a = new RandomAccessFile(this.f4000b, "r");
    }

    public C8622c(String str) throws FileNotFoundException {
        this(new File(str));
    }

    /* renamed from: a */
    public final int m477a(byte[] bArr) throws IOException {
        return this.f3999a.read(bArr);
    }

    /* renamed from: a */
    public final int m476a(char[] cArr) throws IOException {
        byte[] bArr = new byte[cArr.length];
        int read = this.f3999a.read(bArr);
        for (int i = 0; i < cArr.length; i++) {
            cArr[i] = (char) bArr[i];
        }
        return read;
    }

    /* renamed from: a */
    public final short m480a() throws IOException {
        short readShort = this.f3999a.readShort();
        if (!this.f4002d) {
            return readShort;
        }
        return (short) (((readShort & 65280) >>> 8) | ((readShort & 255) << 8));
    }

    /* renamed from: a */
    public void m479a(long j) throws IOException {
        this.f3999a.seek(j);
    }

    /* renamed from: a */
    public void m478a(boolean z) {
        this.f4002d = z;
    }

    /* renamed from: b */
    public final int m475b() throws IOException {
        int readInt = this.f3999a.readInt();
        if (!this.f4002d) {
            return readInt;
        }
        return ((readInt & (-16777216)) >>> 24) | ((readInt & 255) << 24) | ((65280 & readInt) << 8) | ((16711680 & readInt) >>> 8);
    }

    /* renamed from: c */
    public final long m474c() throws IOException {
        if (!this.f4002d) {
            return this.f3999a.readLong();
        }
        this.f3999a.readFully(this.f4001c, 0, 8);
        byte[] bArr = this.f4001c;
        return ((bArr[1] & UByte.MAX_VALUE) << 8) | (bArr[7] << 56) | ((bArr[6] & UByte.MAX_VALUE) << 48) | ((bArr[5] & UByte.MAX_VALUE) << 40) | ((bArr[4] & UByte.MAX_VALUE) << 32) | ((bArr[3] & UByte.MAX_VALUE) << 24) | ((bArr[2] & UByte.MAX_VALUE) << 16) | (bArr[0] & UByte.MAX_VALUE);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            this.f3999a.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
