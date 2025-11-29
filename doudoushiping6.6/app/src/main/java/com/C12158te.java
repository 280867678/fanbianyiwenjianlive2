package com;

import java.io.InputStream;

/* compiled from: ۖۢۢۖۖۢۖۖۢۖۢۖۖۢۖۖۖۢۖۖۢۢۢۢۢۖۢۖۖۢ */
/* renamed from: com.te */
/* loaded from: classes6.dex */
public class C12158te extends InputStream {

    /* renamed from: a */
    public final /* synthetic */ C13445tf f41243a;

    public C12158te(C13445tf tfVar) {
        this.f41243a = tfVar;
    }

    @Override // java.io.InputStream
    public int available() {
        return (int) Math.min(this.f41243a.f47023b, 2147483647L);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.InputStream
    public int read() {
        C13445tf tfVar = this.f41243a;
        if (tfVar.f47023b > 0) {
            return tfVar.readByte() & 255;
        }
        return -1;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        return this.f41243a.m26144a(bArr, i, i2);
    }

    public String toString() {
        return this.f41243a + ".inputStream()";
    }
}
