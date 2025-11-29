package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class TeeDataSource implements DataSource {

    /* renamed from: a */
    public final DataSource f19276a;

    /* renamed from: b */
    public final DataSink f19277b;

    /* renamed from: c */
    public boolean f19278c;

    /* renamed from: d */
    public long f19279d;

    public TeeDataSource(DataSource dataSource, DataSink dataSink) {
        Assertions.m25717a(dataSource);
        this.f19276a = dataSource;
        Assertions.m25717a(dataSink);
        this.f19277b = dataSink;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public void mo25724a(TransferListener transferListener) {
        Assertions.m25717a(transferListener);
        this.f19276a.mo25724a(transferListener);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() throws IOException {
        try {
            this.f19276a.close();
        } finally {
            if (this.f19278c) {
                this.f19278c = false;
                this.f19277b.close();
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    @Nullable
    public Uri getUri() {
        return this.f19276a.getUri();
    }

    @Override // com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (this.f19279d == 0) {
            return -1;
        }
        int read = this.f19276a.read(bArr, i, i2);
        if (read > 0) {
            this.f19277b.write(bArr, i, read);
            long j = this.f19279d;
            if (j != -1) {
                this.f19279d = j - read;
            }
        }
        return read;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo12514a(DataSpec dataSpec) throws IOException {
        this.f19279d = this.f19276a.mo12514a(dataSpec);
        long j = this.f19279d;
        if (j == 0) {
            return 0L;
        }
        if (dataSpec.f19113h == -1 && j != -1) {
            dataSpec = dataSpec.m26011a(0L, j);
        }
        this.f19278c = true;
        this.f19277b.mo25725a(dataSpec);
        return this.f19279d;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public Map<String, List<String>> mo12515a() {
        return this.f19276a.mo12515a();
    }
}
