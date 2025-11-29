package com.google.android.exoplayer2.offline;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.upstream.cache.CacheDataSource;
import com.google.android.exoplayer2.upstream.cache.CacheUtil;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.google.android.exoplayer2.offline.j */
/* loaded from: classes.dex */
public final class ProgressiveDownloader implements Downloader {

    /* renamed from: a */
    private static final int f17675a = 131072;

    /* renamed from: b */
    private final DataSpec f17676b;

    /* renamed from: c */
    private final Cache f17677c;

    /* renamed from: d */
    private final CacheDataSource f17678d;

    /* renamed from: e */
    private final PriorityTaskManager f17679e;

    /* renamed from: f */
    private final CacheUtil.C2844a f17680f = new CacheUtil.C2844a();

    /* renamed from: g */
    private final AtomicBoolean f17681g = new AtomicBoolean();

    public ProgressiveDownloader(Uri uri, String str, DownloaderConstructorHelper eVar) {
        this.f17676b = new DataSpec(uri, 0L, -1L, str, 0);
        this.f17677c = eVar.m24908a();
        this.f17678d = eVar.m24907a(false);
        this.f17679e = eVar.m24906b();
    }

    @Override // com.google.android.exoplayer2.offline.Downloader
    /* renamed from: a */
    public void mo24898a() throws InterruptedException, IOException {
        this.f17679e.m23000a(-1000);
        try {
            CacheUtil.m23182a(this.f17676b, this.f17677c, this.f17678d, new byte[131072], this.f17679e, -1000, this.f17680f, this.f17681g, true);
        } finally {
            this.f17679e.m22996e(-1000);
        }
    }

    @Override // com.google.android.exoplayer2.offline.Downloader
    /* renamed from: b */
    public void mo24896b() {
        this.f17681g.set(true);
    }

    @Override // com.google.android.exoplayer2.offline.Downloader
    /* renamed from: c */
    public long mo24895c() {
        return this.f17680f.m23178a();
    }

    @Override // com.google.android.exoplayer2.offline.Downloader
    /* renamed from: d */
    public float mo24894d() {
        long j = this.f17680f.f20162c;
        if (j == -1) {
            return -1.0f;
        }
        return (((float) this.f17680f.m23178a()) * 100.0f) / ((float) j);
    }

    @Override // com.google.android.exoplayer2.offline.Downloader
    /* renamed from: e */
    public void mo24893e() {
        CacheUtil.m23179a(this.f17677c, CacheUtil.m23184a(this.f17676b));
    }
}
