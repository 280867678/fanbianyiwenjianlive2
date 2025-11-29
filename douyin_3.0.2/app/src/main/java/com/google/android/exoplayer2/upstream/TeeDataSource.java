package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.upstream.v */
/* loaded from: classes.dex */
public final class TeeDataSource implements DataSource {

    /* renamed from: a */
    private final DataSource f18302a;

    /* renamed from: b */
    private final DataSink f18303b;

    /* renamed from: c */
    private boolean f18304c;

    /* renamed from: d */
    private long f18305d;

    public TeeDataSource(DataSource hVar, DataSink gVar) {
        this.f18302a = (DataSource) Assertions.m20406a(hVar);
        this.f18303b = (DataSink) Assertions.m20406a(gVar);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo9037a(DataSpec dataSpec) throws IOException {
        DataSpec dataSpec2 = dataSpec;
        this.f18305d = this.f18302a.mo9037a(dataSpec2);
        if (this.f18305d == 0) {
            return 0L;
        }
        if (dataSpec2.f18006g == -1 && this.f18305d != -1) {
            dataSpec2 = new DataSpec(dataSpec2.f18002c, dataSpec2.f18004e, dataSpec2.f18005f, this.f18305d, dataSpec2.f18007h, dataSpec2.f18008i);
        }
        this.f18304c = true;
        this.f18303b.mo20480a(dataSpec2);
        return this.f18305d;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public int mo9034a(byte[] bArr, int i, int i2) throws IOException {
        if (this.f18305d == 0) {
            return -1;
        }
        int a = this.f18302a.mo9034a(bArr, i, i2);
        if (a > 0) {
            this.f18303b.mo20479a(bArr, i, a);
            long j = this.f18305d;
            if (j != -1) {
                this.f18305d = j - a;
            }
        }
        return a;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: b */
    public Uri mo9033b() {
        return this.f18302a.mo9033b();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public void mo9038a() throws IOException {
        try {
            this.f18302a.mo9038a();
        } finally {
            if (this.f18304c) {
                this.f18304c = false;
                this.f18303b.mo20481a();
            }
        }
    }
}
