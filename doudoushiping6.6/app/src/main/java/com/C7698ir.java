package com;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: ۖۢۢۢۖۖۢۢۖۢۖۖۖۢۢۖۖۢۖۖۖۢۖۢۖۢۖۖۢۖ */
/* renamed from: com.ir */
/* loaded from: classes6.dex */
public class C7698ir extends InputStream {

    /* renamed from: a */
    public final /* synthetic */ C7699is f25630a;

    public C7698ir(C7699is isVar) {
        this.f25630a = isVar;
    }

    @Override // java.io.InputStream
    public int available() {
        C7699is isVar = this.f25630a;
        if (!isVar.f25633c) {
            return (int) Math.min(isVar.f25631a.f47023b, 2147483647L);
        }
        throw new IOException("closed");
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f25630a.close();
    }

    @Override // java.io.InputStream
    public int read() {
        C7699is isVar = this.f25630a;
        if (!isVar.f25633c) {
            C13445tf tfVar = isVar.f25631a;
            if (tfVar.f47023b == 0 && isVar.f25632b.mo26140b(tfVar, 8192L) == -1) {
                return -1;
            }
            return this.f25630a.f25631a.readByte() & 255;
        }
        throw new IOException("closed");
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        if (!this.f25630a.f25633c) {
            C8514nA.m42203a(bArr.length, i, i2);
            C7699is isVar = this.f25630a;
            C13445tf tfVar = isVar.f25631a;
            if (tfVar.f47023b == 0 && isVar.f25632b.mo26140b(tfVar, 8192L) == -1) {
                return -1;
            }
            return this.f25630a.f25631a.m26144a(bArr, i, i2);
        }
        throw new IOException("closed");
    }

    public String toString() {
        return this.f25630a + ".inputStream()";
    }
}
