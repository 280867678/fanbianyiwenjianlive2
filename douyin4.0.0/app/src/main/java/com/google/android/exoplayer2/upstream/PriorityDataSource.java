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
    private final DataSource f20322a;

    /* renamed from: b */
    private final PriorityTaskManager f20323b;

    /* renamed from: c */
    private final int f20324c;

    public PriorityDataSource(DataSource hVar, PriorityTaskManager priorityTaskManager, int i) {
        this.f20322a = (DataSource) Assertions.m22991a(hVar);
        this.f20323b = (PriorityTaskManager) Assertions.m22991a(priorityTaskManager);
        this.f20324c = i;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo11334a(DataSpec dataSpec) throws IOException {
        this.f20323b.m22997d(this.f20324c);
        return this.f20322a.mo11334a(dataSpec);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public int mo11331a(byte[] bArr, int i, int i2) throws IOException {
        this.f20323b.m22997d(this.f20324c);
        return this.f20322a.mo11331a(bArr, i, i2);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    @Nullable
    /* renamed from: b */
    public Uri mo11330b() {
        return this.f20322a.mo11330b();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public void mo11335a() throws IOException {
        this.f20322a.mo11335a();
    }
}
