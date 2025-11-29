package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import com.google.android.exoplayer2.util.a;
import java.io.IOException;

/* compiled from: PriorityDataSource.java */
/* loaded from: classes.dex */
public final class t implements h {

    /* renamed from: b  reason: collision with root package name */
    private final h f5600b;

    /* renamed from: c  reason: collision with root package name */
    private final PriorityTaskManager f5601c;

    /* renamed from: d  reason: collision with root package name */
    private final int f5602d;

    public t(h hVar, PriorityTaskManager priorityTaskManager, int i) {
        this.f5600b = (h) a.a(hVar);
        this.f5601c = (PriorityTaskManager) a.a(priorityTaskManager);
        this.f5602d = i;
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public long a(DataSpec dataSpec) throws IOException {
        this.f5601c.d(this.f5602d);
        return this.f5600b.a(dataSpec);
    }

    @Override // com.google.android.exoplayer2.upstream.h
    @Nullable
    public Uri c() {
        return this.f5600b.c();
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public void close() throws IOException {
        this.f5600b.close();
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public int read(byte[] bArr, int i, int i2) throws IOException {
        this.f5601c.d(this.f5602d);
        return this.f5600b.read(bArr, i, i2);
    }
}
