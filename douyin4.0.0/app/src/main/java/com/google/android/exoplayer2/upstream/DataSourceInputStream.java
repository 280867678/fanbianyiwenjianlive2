package com.google.android.exoplayer2.upstream;

import androidx.annotation.NonNull;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.google.android.exoplayer2.upstream.i */
/* loaded from: classes.dex */
public final class DataSourceInputStream extends InputStream {

    /* renamed from: a */
    private final DataSource f20229a;

    /* renamed from: b */
    private final DataSpec f20230b;

    /* renamed from: f */
    private long f20234f;

    /* renamed from: d */
    private boolean f20232d = false;

    /* renamed from: e */
    private boolean f20233e = false;

    /* renamed from: c */
    private final byte[] f20231c = new byte[1];

    public DataSourceInputStream(DataSource hVar, DataSpec dataSpec) {
        this.f20229a = hVar;
        this.f20230b = dataSpec;
    }

    /* renamed from: a */
    public long m23062a() {
        return this.f20234f;
    }

    /* renamed from: b */
    public void m23061b() throws IOException {
        m23060c();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (read(this.f20231c) == -1) {
            return -1;
        }
        return this.f20231c[0] & 255;
    }

    @Override // java.io.InputStream
    public int read(@NonNull byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(@NonNull byte[] bArr, int i, int i2) throws IOException {
        Assertions.m22985b(!this.f20233e);
        m23060c();
        int a = this.f20229a.mo11331a(bArr, i, i2);
        if (a == -1) {
            return -1;
        }
        this.f20234f += a;
        return a;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f20233e) {
            this.f20229a.mo11335a();
            this.f20233e = true;
        }
    }

    /* renamed from: c */
    private void m23060c() throws IOException {
        if (!this.f20232d) {
            this.f20229a.mo11334a(this.f20230b);
            this.f20232d = true;
        }
    }
}
