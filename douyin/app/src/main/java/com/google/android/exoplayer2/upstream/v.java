package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import com.google.android.exoplayer2.util.a;
import java.io.IOException;

/* compiled from: TeeDataSource.java */
/* loaded from: classes.dex */
public final class v implements h {

    /* renamed from: b  reason: collision with root package name */
    private final h f5606b;

    /* renamed from: c  reason: collision with root package name */
    private final g f5607c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f5608d;
    private long e;

    public v(h hVar, g gVar) {
        this.f5606b = (h) a.a(hVar);
        this.f5607c = (g) a.a(gVar);
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public long a(DataSpec dataSpec) throws IOException {
        this.e = this.f5606b.a(dataSpec);
        long j = this.e;
        if (j == 0) {
            return 0L;
        }
        if (dataSpec.e == -1 && j != -1) {
            dataSpec = new DataSpec(dataSpec.f5500a, dataSpec.f5502c, dataSpec.f5503d, j, dataSpec.f, dataSpec.g);
        }
        this.f5608d = true;
        this.f5607c.a(dataSpec);
        return this.e;
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public Uri c() {
        return this.f5606b.c();
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public void close() throws IOException {
        try {
            this.f5606b.close();
        } finally {
            if (this.f5608d) {
                this.f5608d = false;
                this.f5607c.close();
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (this.e == 0) {
            return -1;
        }
        int read = this.f5606b.read(bArr, i, i2);
        if (read > 0) {
            this.f5607c.write(bArr, i, read);
            long j = this.e;
            if (j != -1) {
                this.e = j - read;
            }
        }
        return read;
    }
}
