package com.google.android.exoplayer2.offline;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.upstream.cache.CacheDataSource;
import com.google.android.exoplayer2.upstream.cache.e;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: ProgressiveDownloader.java */
/* loaded from: classes.dex */
public final class j implements d {
    private static final int g = 131072;

    /* renamed from: a  reason: collision with root package name */
    private final DataSpec f5022a;

    /* renamed from: b  reason: collision with root package name */
    private final Cache f5023b;

    /* renamed from: c  reason: collision with root package name */
    private final CacheDataSource f5024c;

    /* renamed from: d  reason: collision with root package name */
    private final PriorityTaskManager f5025d;
    private final e.a e = new e.a();
    private final AtomicBoolean f = new AtomicBoolean();

    public j(Uri uri, String str, e eVar) {
        this.f5022a = new DataSpec(uri, 0L, -1L, str, 0);
        this.f5023b = eVar.a();
        this.f5024c = eVar.a(false);
        this.f5025d = eVar.b();
    }

    @Override // com.google.android.exoplayer2.offline.d
    public float a() {
        long j = this.e.f5540c;
        if (j == -1) {
            return -1.0f;
        }
        return (((float) this.e.a()) * 100.0f) / ((float) j);
    }

    @Override // com.google.android.exoplayer2.offline.d
    public long b() {
        return this.e.a();
    }

    @Override // com.google.android.exoplayer2.offline.d
    public void c() throws InterruptedException, IOException {
        this.f5025d.a(-1000);
        try {
            e.a(this.f5022a, this.f5023b, this.f5024c, new byte[131072], this.f5025d, -1000, this.e, this.f, true);
        } finally {
            this.f5025d.e(-1000);
        }
    }

    @Override // com.google.android.exoplayer2.offline.d
    public void cancel() {
        this.f.set(true);
    }

    @Override // com.google.android.exoplayer2.offline.d
    public void remove() {
        e.a(this.f5023b, e.a(this.f5022a));
    }
}
