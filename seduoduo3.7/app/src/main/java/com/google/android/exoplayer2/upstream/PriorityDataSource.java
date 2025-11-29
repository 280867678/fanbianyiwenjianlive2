package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class PriorityDataSource implements DataSource {

    /* renamed from: a */
    public final DataSource f19254a;

    /* renamed from: b */
    public final PriorityTaskManager f19255b;

    /* renamed from: c */
    public final int f19256c;

    public PriorityDataSource(DataSource dataSource, PriorityTaskManager priorityTaskManager, int i) {
        Assertions.m25717a(dataSource);
        this.f19254a = dataSource;
        Assertions.m25717a(priorityTaskManager);
        this.f19255b = priorityTaskManager;
        this.f19256c = i;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public void mo25724a(TransferListener transferListener) {
        Assertions.m25717a(transferListener);
        this.f19254a.mo25724a(transferListener);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() throws IOException {
        this.f19254a.close();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    @Nullable
    public Uri getUri() {
        return this.f19254a.getUri();
    }

    @Override // com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i, int i2) throws IOException {
        this.f19255b.m25463c(this.f19256c);
        return this.f19254a.read(bArr, i, i2);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo12514a(DataSpec dataSpec) throws IOException {
        this.f19255b.m25463c(this.f19256c);
        return this.f19254a.mo12514a(dataSpec);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public Map<String, List<String>> mo12515a() {
        return this.f19254a.mo12515a();
    }
}
