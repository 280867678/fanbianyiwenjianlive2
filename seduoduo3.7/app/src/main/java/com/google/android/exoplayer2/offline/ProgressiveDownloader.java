package com.google.android.exoplayer2.offline;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.offline.Downloader;
import com.google.android.exoplayer2.offline.ProgressiveDownloader;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.cache.CacheDataSource;
import com.google.android.exoplayer2.upstream.cache.CacheWriter;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import com.google.android.exoplayer2.util.RunnableFutureTask;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class ProgressiveDownloader implements Downloader {

    /* renamed from: a */
    public final Executor f16449a;

    /* renamed from: b */
    public final DataSpec f16450b;

    /* renamed from: c */
    public final CacheDataSource f16451c;

    /* renamed from: d */
    public final CacheWriter f16452d;
    @Nullable

    /* renamed from: e */
    public final PriorityTaskManager f16453e;
    @Nullable

    /* renamed from: f */
    public Downloader.ProgressListener f16454f;

    /* renamed from: g */
    public volatile RunnableFutureTask<Void, IOException> f16455g;

    /* renamed from: h */
    public volatile boolean f16456h;

    public ProgressiveDownloader(MediaItem mediaItem, CacheDataSource.Factory factory, Executor executor) {
        Assertions.m25717a(executor);
        this.f16449a = executor;
        Assertions.m25717a(mediaItem.f13987c);
        this.f16450b = new DataSpec.Builder().m26005a(mediaItem.f13987c.f14042a).m26004a(mediaItem.f13987c.f14047f).m26007a(4).m26008a();
        this.f16451c = factory.m25880a();
        this.f16452d = new CacheWriter(this.f16451c, this.f16450b, null, new CacheWriter.ProgressListener() { // from class: c.b.a.a.h.d
            @Override // com.google.android.exoplayer2.upstream.cache.CacheWriter.ProgressListener
            /* renamed from: a */
            public final void mo25851a(long j, long j2, long j3) {
                ProgressiveDownloader.this.m28328a(j, j2, j3);
            }
        });
        this.f16453e = factory.m25871e();
    }

    @Override // com.google.android.exoplayer2.offline.Downloader
    public void cancel() {
        this.f16456h = true;
        RunnableFutureTask<Void, IOException> runnableFutureTask = this.f16455g;
        if (runnableFutureTask != null) {
            runnableFutureTask.cancel(true);
        }
    }

    @Override // com.google.android.exoplayer2.offline.Downloader
    public void remove() {
        this.f16451c.m25889f().mo25748b(this.f16451c.m25888g().mo25862a(this.f16450b));
    }

    @Override // com.google.android.exoplayer2.offline.Downloader
    /* renamed from: a */
    public void mo28324a(@Nullable Downloader.ProgressListener progressListener) throws IOException, InterruptedException {
        this.f16454f = progressListener;
        this.f16455g = new RunnableFutureTask<Void, IOException>() { // from class: com.google.android.exoplayer2.offline.ProgressiveDownloader.1
            @Override // com.google.android.exoplayer2.util.RunnableFutureTask
            /* renamed from: c */
            public void mo25456c() {
                ProgressiveDownloader.this.f16452d.m25855b();
            }

            @Override // com.google.android.exoplayer2.util.RunnableFutureTask
            /* renamed from: d  reason: avoid collision after fix types in other method */
            public Void mo25455d() throws IOException {
                ProgressiveDownloader.this.f16452d.m25858a();
                return null;
            }
        };
        PriorityTaskManager priorityTaskManager = this.f16453e;
        if (priorityTaskManager != null) {
            priorityTaskManager.m25465a(-1000);
        }
        boolean z = false;
        while (!z) {
            try {
                if (this.f16456h) {
                    break;
                }
                if (this.f16453e != null) {
                    this.f16453e.m25464b(-1000);
                }
                this.f16449a.execute(this.f16455g);
                try {
                    this.f16455g.get();
                    z = true;
                } catch (ExecutionException e) {
                    Throwable cause = e.getCause();
                    Assertions.m25717a(cause);
                    Throwable th = cause;
                    if (!(th instanceof PriorityTaskManager.PriorityTooLowException)) {
                        if (th instanceof IOException) {
                            throw ((IOException) th);
                        }
                        Util.m25327a(th);
                        throw null;
                    }
                }
            } finally {
                this.f16455g.m25458a();
                PriorityTaskManager priorityTaskManager2 = this.f16453e;
                if (priorityTaskManager2 != null) {
                    priorityTaskManager2.m25462d(-1000);
                }
            }
        }
    }

    /* renamed from: a */
    public final void m28328a(long j, long j2, long j3) {
        if (this.f16454f != null) {
            this.f16454f.mo28330a(j, j2, (j == -1 || j == 0) ? -1.0f : (((float) j2) * 100.0f) / ((float) j));
        }
    }
}
