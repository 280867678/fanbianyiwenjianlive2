package com.tencent.smtt.utils;

import com.tencent.smtt.sdk.WebView;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* renamed from: com.tencent.smtt.utils.c */
/* loaded from: classes2.dex */
public class C4877c implements Closeable {

    /* renamed from: a */
    public final RandomAccessFile f33764a;

    /* renamed from: b */
    public final File f33765b;

    /* renamed from: c */
    public final byte[] f33766c;

    /* renamed from: d */
    public boolean f33767d;

    public C4877c(File file) throws FileNotFoundException {
        this.f33766c = new byte[8];
        this.f33765b = file;
        this.f33764a = new RandomAccessFile(this.f33765b, "r");
    }

    public C4877c(String str) throws FileNotFoundException {
        this(new File(str));
    }

    /* renamed from: a */
    public final int m7571a(byte[] bArr) throws IOException {
        return this.f33764a.read(bArr);
    }

    /* renamed from: a */
    public final int m7570a(char[] cArr) throws IOException {
        byte[] bArr = new byte[cArr.length];
        int read = this.f33764a.read(bArr);
        for (int i = 0; i < cArr.length; i++) {
            cArr[i] = (char) bArr[i];
        }
        return read;
    }

    /* renamed from: a */
    public final short m7574a() throws IOException {
        short readShort = this.f33764a.readShort();
        if (!this.f33767d) {
            return readShort;
        }
        return (short) (((readShort & 65280) >>> 8) | ((readShort & 255) << 8));
    }

    /* renamed from: a */
    public void m7573a(long j) throws IOException {
        this.f33764a.seek(j);
    }

    /* renamed from: a */
    public void m7572a(boolean z) {
        this.f33767d = z;
    }

    /* renamed from: b */
    public final int m7569b() throws IOException {
        int readInt = this.f33764a.readInt();
        if (!this.f33767d) {
            return readInt;
        }
        return ((readInt & WebView.NIGHT_MODE_COLOR) >>> 24) | ((readInt & 255) << 24) | ((65280 & readInt) << 8) | ((16711680 & readInt) >>> 8);
    }

    /* renamed from: c */
    public final long m7568c() throws IOException {
        if (!this.f33767d) {
            return this.f33764a.readLong();
        }
        this.f33764a.readFully(this.f33766c, 0, 8);
        byte[] bArr = this.f33766c;
        return ((bArr[1] & 255) << 8) | (bArr[7] << 56) | ((bArr[6] & 255) << 48) | ((bArr[5] & 255) << 40) | ((bArr[4] & 255) << 32) | ((bArr[3] & 255) << 24) | ((bArr[2] & 255) << 16) | (bArr[0] & 255);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            this.f33764a.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
