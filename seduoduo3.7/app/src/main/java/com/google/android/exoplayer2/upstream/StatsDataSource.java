package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class StatsDataSource implements DataSource {

    /* renamed from: a */
    public final DataSource f19272a;

    /* renamed from: b */
    public long f19273b;

    /* renamed from: c */
    public Uri f19274c = Uri.EMPTY;

    /* renamed from: d */
    public Map<String, List<String>> f19275d = Collections.emptyMap();

    public StatsDataSource(DataSource dataSource) {
        Assertions.m25717a(dataSource);
        this.f19272a = dataSource;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public void mo25724a(TransferListener transferListener) {
        Assertions.m25717a(transferListener);
        this.f19272a.mo25724a(transferListener);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() throws IOException {
        this.f19272a.close();
    }

    /* renamed from: e */
    public long m25909e() {
        return this.f19273b;
    }

    /* renamed from: f */
    public Uri m25908f() {
        return this.f19274c;
    }

    /* renamed from: g */
    public Map<String, List<String>> m25907g() {
        return this.f19275d;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    @Nullable
    public Uri getUri() {
        return this.f19272a.getUri();
    }

    /* renamed from: h */
    public void m25906h() {
        this.f19273b = 0L;
    }

    @Override // com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int read = this.f19272a.read(bArr, i, i2);
        if (read != -1) {
            this.f19273b += read;
        }
        return read;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo12514a(DataSpec dataSpec) throws IOException {
        this.f19274c = dataSpec.f19106a;
        this.f19275d = Collections.emptyMap();
        long a = this.f19272a.mo12514a(dataSpec);
        Uri uri = getUri();
        Assertions.m25717a(uri);
        this.f19274c = uri;
        this.f19275d = mo12515a();
        return a;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public Map<String, List<String>> mo12515a() {
        return this.f19272a.mo12515a();
    }
}
