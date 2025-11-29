package com.tencent.smtt.utils;

import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* renamed from: com.tencent.smtt.utils.c */
/* loaded from: classes2.dex */
public class C13266c implements Closeable {

    /* renamed from: a */
    private final RandomAccessFile f46454a;

    /* renamed from: b */
    private final File f46455b;

    /* renamed from: c */
    private final byte[] f46456c;

    /* renamed from: d */
    private boolean f46457d;

    public C13266c(File file) throws FileNotFoundException {
        this.f46456c = new byte[8];
        this.f46455b = file;
        this.f46454a = new RandomAccessFile(this.f46455b, "r");
    }

    public C13266c(String str) throws FileNotFoundException {
        this(new File(str));
    }

    /* renamed from: a */
    public final int m26551a(byte[] bArr) throws IOException {
        return this.f46454a.read(bArr);
    }

    /* renamed from: a */
    public final int m26550a(char[] cArr) throws IOException {
        byte[] bArr = new byte[cArr.length];
        int read = this.f46454a.read(bArr);
        for (int i = 0; i < cArr.length; i++) {
            cArr[i] = (char) bArr[i];
        }
        return read;
    }

    /* renamed from: a */
    public final short m26554a() throws IOException {
        short readShort = this.f46454a.readShort();
        if (!this.f46457d) {
            return readShort;
        }
        return (short) (((readShort & 65280) >>> 8) | ((readShort & 255) << 8));
    }

    /* renamed from: a */
    public void m26553a(long j) throws IOException {
        this.f46454a.seek(j);
    }

    /* renamed from: a */
    public void m26552a(boolean z) {
        this.f46457d = z;
    }

    /* renamed from: b */
    public final int m26549b() throws IOException {
        int readInt = this.f46454a.readInt();
        if (!this.f46457d) {
            return readInt;
        }
        return ((readInt & (-16777216)) >>> 24) | ((readInt & 255) << 24) | ((65280 & readInt) << 8) | ((16711680 & readInt) >>> 8);
    }

    /* renamed from: c */
    public final long m26548c() throws IOException {
        if (!this.f46457d) {
            return this.f46454a.readLong();
        }
        this.f46454a.readFully(this.f46456c, 0, 8);
        byte[] bArr = this.f46456c;
        return ((bArr[1] & 255) << 8) | (bArr[7] << 56) | ((bArr[6] & 255) << 48) | ((bArr[5] & 255) << 40) | ((bArr[4] & 255) << 32) | ((bArr[3] & 255) << 24) | ((bArr[2] & 255) << 16) | (bArr[0] & 255);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            this.f46454a.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
