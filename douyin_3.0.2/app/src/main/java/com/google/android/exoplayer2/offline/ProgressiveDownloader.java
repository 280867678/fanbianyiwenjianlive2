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
    private static final int f15649a = 131072;

    /* renamed from: b */
    private final DataSpec f15650b;

    /* renamed from: c */
    private final Cache f15651c;

    /* renamed from: d */
    private final CacheDataSource f15652d;

    /* renamed from: e */
    private final PriorityTaskManager f15653e;

    /* renamed from: f */
    private final CacheUtil.C2482a f15654f = new CacheUtil.C2482a();

    /* renamed from: g */
    private final AtomicBoolean f15655g = new AtomicBoolean();

    public ProgressiveDownloader(Uri uri, String str, DownloaderConstructorHelper eVar) {
        this.f15650b = new DataSpec(uri, 0L, -1L, str, 0);
        this.f15651c = eVar.m22323a();
        this.f15652d = eVar.m22322a(false);
        this.f15653e = eVar.m22321b();
    }

    @Override // com.google.android.exoplayer2.offline.Downloader
    /* renamed from: a */
    public void mo22313a() throws InterruptedException, IOException {
        this.f15653e.m20415a(-1000);
        try {
            CacheUtil.m20597a(this.f15650b, this.f15651c, this.f15652d, new byte[131072], this.f15653e, -1000, this.f15654f, this.f15655g, true);
        } finally {
            this.f15653e.m20411e(-1000);
        }
    }

    @Override // com.google.android.exoplayer2.offline.Downloader
    /* renamed from: b */
    public void mo22311b() {
        this.f15655g.set(true);
    }

    @Override // com.google.android.exoplayer2.offline.Downloader
    /* renamed from: c */
    public long mo22310c() {
        return this.f15654f.m20593a();
    }

    @Override // com.google.android.exoplayer2.offline.Downloader
    /* renamed from: d */
    public float mo22309d() {
        long j = this.f15654f.f18136c;
        if (j == -1) {
            return -1.0f;
        }
        return (((float) this.f15654f.m20593a()) * 100.0f) / ((float) j);
    }

    @Override // com.google.android.exoplayer2.offline.Downloader
    /* renamed from: e */
    public void mo22308e() {
        CacheUtil.m20594a(this.f15651c, CacheUtil.m20599a(this.f15650b));
    }
}
