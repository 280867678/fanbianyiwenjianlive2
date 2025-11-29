package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.upstream.t */
/* loaded from: classes.dex */
public final class PriorityDataSource implements DataSource {

    /* renamed from: a */
    private final DataSource f18296a;

    /* renamed from: b */
    private final PriorityTaskManager f18297b;

    /* renamed from: c */
    private final int f18298c;

    public PriorityDataSource(DataSource hVar, PriorityTaskManager priorityTaskManager, int i) {
        this.f18296a = (DataSource) Assertions.m20406a(hVar);
        this.f18297b = (PriorityTaskManager) Assertions.m20406a(priorityTaskManager);
        this.f18298c = i;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo9037a(DataSpec dataSpec) throws IOException {
        this.f18297b.m20412d(this.f18298c);
        return this.f18296a.mo9037a(dataSpec);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public int mo9034a(byte[] bArr, int i, int i2) throws IOException {
        this.f18297b.m20412d(this.f18298c);
        return this.f18296a.mo9034a(bArr, i, i2);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    @Nullable
    /* renamed from: b */
    public Uri mo9033b() {
        return this.f18296a.mo9033b();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public void mo9038a() throws IOException {
        this.f18296a.mo9038a();
    }
}
