package com.google.android.exoplayer2.upstream;

import androidx.annotation.NonNull;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.google.android.exoplayer2.upstream.i */
/* loaded from: classes.dex */
public final class DataSourceInputStream extends InputStream {

    /* renamed from: a */
    private final DataSource f18203a;

    /* renamed from: b */
    private final DataSpec f18204b;

    /* renamed from: f */
    private long f18208f;

    /* renamed from: d */
    private boolean f18206d = false;

    /* renamed from: e */
    private boolean f18207e = false;

    /* renamed from: c */
    private final byte[] f18205c = new byte[1];

    public DataSourceInputStream(DataSource hVar, DataSpec dataSpec) {
        this.f18203a = hVar;
        this.f18204b = dataSpec;
    }

    /* renamed from: a */
    public long m20477a() {
        return this.f18208f;
    }

    /* renamed from: b */
    public void m20476b() throws IOException {
        m20475c();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (read(this.f18205c) == -1) {
            return -1;
        }
        return this.f18205c[0] & 255;
    }

    @Override // java.io.InputStream
    public int read(@NonNull byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(@NonNull byte[] bArr, int i, int i2) throws IOException {
        Assertions.m20400b(!this.f18207e);
        m20475c();
        int a = this.f18203a.mo9034a(bArr, i, i2);
        if (a == -1) {
            return -1;
        }
        this.f18208f += a;
        return a;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f18207e) {
            this.f18203a.mo9038a();
            this.f18207e = true;
        }
    }

    /* renamed from: c */
    private void m20475c() throws IOException {
        if (!this.f18206d) {
            this.f18203a.mo9037a(this.f18204b);
            this.f18206d = true;
        }
    }
}
