package com.bumptech.glide.load.p135a;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.engine.p139a.ArrayPool;
import java.io.IOException;
import java.io.OutputStream;

/* renamed from: com.bumptech.glide.load.a.c */
/* loaded from: classes.dex */
public final class BufferedOutputStream extends OutputStream {
    @NonNull

    /* renamed from: a */
    private final OutputStream f11475a;

    /* renamed from: b */
    private byte[] f11476b;

    /* renamed from: c */
    private ArrayPool f11477c;

    /* renamed from: d */
    private int f11478d;

    public BufferedOutputStream(@NonNull OutputStream outputStream, @NonNull ArrayPool bVar) {
        this(outputStream, bVar, 65536);
    }

    @VisibleForTesting
    BufferedOutputStream(@NonNull OutputStream outputStream, ArrayPool bVar, int i) {
        this.f11475a = outputStream;
        this.f11477c = bVar;
        this.f11476b = (byte[]) bVar.mo25093a(i, byte[].class);
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        byte[] bArr = this.f11476b;
        int i2 = this.f11478d;
        this.f11478d = i2 + 1;
        bArr[i2] = (byte) i;
        m25304b();
    }

    @Override // java.io.OutputStream
    public void write(@NonNull byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(@NonNull byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        do {
            int i4 = i2 - i3;
            int i5 = i + i3;
            if (this.f11478d != 0 || i4 < this.f11476b.length) {
                int min = Math.min(i4, this.f11476b.length - this.f11478d);
                System.arraycopy(bArr, i5, this.f11476b, this.f11478d, min);
                this.f11478d += min;
                i3 += min;
                m25304b();
            } else {
                this.f11475a.write(bArr, i5, i4);
                return;
            }
        } while (i3 < i2);
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        m25305a();
        this.f11475a.flush();
    }

    /* renamed from: a */
    private void m25305a() throws IOException {
        int i = this.f11478d;
        if (i > 0) {
            this.f11475a.write(this.f11476b, 0, i);
            this.f11478d = 0;
        }
    }

    /* renamed from: b */
    private void m25304b() throws IOException {
        if (this.f11478d == this.f11476b.length) {
            m25305a();
        }
    }

    /* JADX WARN: Finally extract failed */
    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            flush();
            this.f11475a.close();
            m25303c();
        } catch (Throwable th) {
            this.f11475a.close();
            throw th;
        }
    }

    /* renamed from: c */
    private void m25303c() {
        byte[] bArr = this.f11476b;
        if (bArr != null) {
            this.f11477c.mo25088a((ArrayPool) bArr);
            this.f11476b = null;
        }
    }
}
