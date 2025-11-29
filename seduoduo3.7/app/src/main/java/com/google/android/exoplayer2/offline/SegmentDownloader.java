package com.google.android.exoplayer2.offline;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.offline.Downloader;
import com.google.android.exoplayer2.offline.FilterableManifest;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.upstream.cache.CacheDataSource;
import com.google.android.exoplayer2.upstream.cache.CacheKeyFactory;
import com.google.android.exoplayer2.upstream.cache.CacheWriter;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import com.google.android.exoplayer2.util.RunnableFutureTask;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public abstract class SegmentDownloader<M extends FilterableManifest<M>> implements Downloader {

    /* renamed from: a */
    public final DataSpec f16457a;

    /* renamed from: b */
    public final ParsingLoadable.Parser<M> f16458b;

    /* renamed from: c */
    public final ArrayList<StreamKey> f16459c;

    /* renamed from: d */
    public final CacheDataSource.Factory f16460d;

    /* renamed from: e */
    public final Cache f16461e;

    /* renamed from: f */
    public final CacheKeyFactory f16462f;
    @Nullable

    /* renamed from: g */
    public final PriorityTaskManager f16463g;

    /* renamed from: h */
    public final Executor f16464h;

    /* renamed from: i */
    public final ArrayList<RunnableFutureTask<?, ?>> f16465i = new ArrayList<>();

    /* renamed from: j */
    public volatile boolean f16466j;

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static class Segment implements Comparable<Segment> {

        /* renamed from: a */
        public final long f16474a;

        /* renamed from: b */
        public final DataSpec f16475b;

        public Segment(long j, DataSpec dataSpec) {
            this.f16474a = j;
            this.f16475b = dataSpec;
        }

        /* renamed from: a */
        public int compareTo(Segment segment) {
            return Util.m25303b(this.f16474a, segment.f16474a);
        }
    }

    /* loaded from: classes.dex */
    private static final class SegmentDownloadRunnable extends RunnableFutureTask<Void, IOException> {

        /* renamed from: h */
        public final Segment f16476h;

        /* renamed from: i */
        public final CacheDataSource f16477i;
        @Nullable

        /* renamed from: j */
        public final ProgressNotifier f16478j;

        /* renamed from: k */
        public final byte[] f16479k;

        /* renamed from: l */
        public final CacheWriter f16480l;

        public SegmentDownloadRunnable(Segment segment, CacheDataSource cacheDataSource, @Nullable ProgressNotifier progressNotifier, byte[] bArr) {
            this.f16476h = segment;
            this.f16477i = cacheDataSource;
            this.f16478j = progressNotifier;
            this.f16479k = bArr;
            this.f16480l = new CacheWriter(cacheDataSource, segment.f16475b, bArr, progressNotifier);
        }

        @Override // com.google.android.exoplayer2.util.RunnableFutureTask
        /* renamed from: c */
        public void mo25456c() {
            this.f16480l.m25855b();
        }

        @Override // com.google.android.exoplayer2.util.RunnableFutureTask
        /* renamed from: d  reason: avoid collision after fix types in other method */
        public Void mo25455d() throws IOException {
            this.f16480l.m25858a();
            ProgressNotifier progressNotifier = this.f16478j;
            if (progressNotifier == null) {
                return null;
            }
            progressNotifier.m28315b();
            return null;
        }
    }

    public SegmentDownloader(MediaItem mediaItem, ParsingLoadable.Parser<M> parser, CacheDataSource.Factory factory, Executor executor) {
        Assertions.m25717a(mediaItem.f13987c);
        this.f16457a = m28325a(mediaItem.f13987c.f14042a);
        this.f16458b = parser;
        this.f16459c = new ArrayList<>(mediaItem.f13987c.f14046e);
        this.f16460d = factory;
        this.f16464h = executor;
        Cache c = factory.m25873c();
        Assertions.m25717a(c);
        this.f16461e = c;
        this.f16462f = factory.m25872d();
        this.f16463g = factory.m25871e();
    }

    /* renamed from: a */
    public abstract List<Segment> mo26979a(DataSource dataSource, M m, boolean z) throws IOException, InterruptedException;

    /* renamed from: b */
    public final void m28317b(RunnableFutureTask<?, ?> runnableFutureTask) {
        synchronized (this.f16465i) {
            this.f16465i.remove(runnableFutureTask);
        }
    }

    @Override // com.google.android.exoplayer2.offline.Downloader
    public void cancel() {
        synchronized (this.f16465i) {
            this.f16466j = true;
            for (int i = 0; i < this.f16465i.size(); i++) {
                this.f16465i.get(i).cancel(true);
            }
        }
    }

    @Override // com.google.android.exoplayer2.offline.Downloader
    public final void remove() {
        CacheDataSource b = this.f16460d.m25875b();
        try {
            try {
                List<Segment> a = mo26979a((DataSource) b, (CacheDataSource) m28322a((DataSource) b, this.f16457a, true), true);
                for (int i = 0; i < a.size(); i++) {
                    this.f16461e.mo25748b(this.f16462f.mo25862a(a.get(i).f16475b));
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (Exception unused2) {
            }
        } finally {
            this.f16461e.mo25748b(this.f16462f.mo25862a(this.f16457a));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class ProgressNotifier implements CacheWriter.ProgressListener {

        /* renamed from: a */
        public final Downloader.ProgressListener f16469a;

        /* renamed from: b */
        public final long f16470b;

        /* renamed from: c */
        public final int f16471c;

        /* renamed from: d */
        public long f16472d;

        /* renamed from: e */
        public int f16473e;

        public ProgressNotifier(Downloader.ProgressListener progressListener, long j, int i, long j2, int i2) {
            this.f16469a = progressListener;
            this.f16470b = j;
            this.f16471c = i;
            this.f16472d = j2;
            this.f16473e = i2;
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CacheWriter.ProgressListener
        /* renamed from: a */
        public void mo25851a(long j, long j2, long j3) {
            this.f16472d += j3;
            this.f16469a.mo28330a(this.f16470b, this.f16472d, m28316a());
        }

        /* renamed from: b */
        public void m28315b() {
            this.f16473e++;
            this.f16469a.mo28330a(this.f16470b, this.f16472d, m28316a());
        }

        /* renamed from: a */
        public final float m28316a() {
            long j = this.f16470b;
            if (j != -1 && j != 0) {
                return (((float) this.f16472d) * 100.0f) / ((float) j);
            }
            int i = this.f16471c;
            if (i != 0) {
                return (this.f16473e * 100.0f) / i;
            }
            return -1.0f;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x01ab A[LOOP:4: B:82:0x01a3->B:84:0x01ab, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01c4 A[LOOP:5: B:86:0x01c2->B:87:0x01c4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01d9  */
    @Override // com.google.android.exoplayer2.offline.Downloader
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mo28324a(@androidx.annotation.Nullable com.google.android.exoplayer2.offline.Downloader.ProgressListener r26) throws java.io.IOException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 479
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.offline.SegmentDownloader.mo28324a(com.google.android.exoplayer2.offline.Downloader$ProgressListener):void");
    }

    /* renamed from: a */
    public final M m28322a(final DataSource dataSource, final DataSpec dataSpec, boolean z) throws InterruptedException, IOException {
        return (M) m28319a(new RunnableFutureTask<M, IOException>() { // from class: com.google.android.exoplayer2.offline.SegmentDownloader.1
            @Override // com.google.android.exoplayer2.util.RunnableFutureTask
            /* renamed from: d */
            public M mo25455d() throws IOException {
                return (M) ParsingLoadable.m25916a(dataSource, SegmentDownloader.this.f16458b, dataSpec, 4);
            }
        }, z);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(4:24|38|25|(1:27)(3:44|28|(2:30|31)(2:32|33))) */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0040, code lost:
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0042, code lost:
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0043, code lost:
        r1 = r5.getCause();
        com.google.android.exoplayer2.util.Assertions.m25717a(r1);
        r1 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004e, code lost:
        if ((r1 instanceof com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException) != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0059, code lost:
        if ((r1 instanceof java.io.IOException) != false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005d, code lost:
        throw ((java.io.IOException) r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005e, code lost:
        com.google.android.exoplayer2.util.Util.m25327a((java.lang.Throwable) r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0061, code lost:
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0062, code lost:
        r4.m25458a();
        m28317b(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0068, code lost:
        throw r5;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final <T> T m28319a(com.google.android.exoplayer2.util.RunnableFutureTask<T, ?> r4, boolean r5) throws java.lang.InterruptedException, java.io.IOException {
        /*
            r3 = this;
            r0 = 0
            if (r5 == 0) goto L20
            r4.run()
            java.lang.Object r4 = r4.get()     // Catch: java.util.concurrent.ExecutionException -> Lb
            return r4
        Lb:
            r4 = move-exception
            java.lang.Throwable r5 = r4.getCause()
            com.google.android.exoplayer2.util.Assertions.m25717a(r5)
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            boolean r1 = r5 instanceof java.io.IOException
            if (r1 == 0) goto L1c
            java.io.IOException r5 = (java.io.IOException) r5
            throw r5
        L1c:
            com.google.android.exoplayer2.util.Util.m25327a(r4)
            throw r0
        L20:
            boolean r5 = r3.f16466j
            if (r5 != 0) goto L69
            com.google.android.exoplayer2.util.PriorityTaskManager r5 = r3.f16463g
            if (r5 == 0) goto L2d
            r1 = -1000(0xfffffffffffffc18, float:NaN)
            r5.m25464b(r1)
        L2d:
            r3.m28320a(r4)
            java.util.concurrent.Executor r5 = r3.f16464h
            r5.execute(r4)
            java.lang.Object r5 = r4.get()     // Catch: java.lang.Throwable -> L40 java.util.concurrent.ExecutionException -> L42
            r4.m25458a()
            r3.m28317b(r4)
            return r5
        L40:
            r5 = move-exception
            goto L62
        L42:
            r5 = move-exception
            java.lang.Throwable r1 = r5.getCause()     // Catch: java.lang.Throwable -> L40
            com.google.android.exoplayer2.util.Assertions.m25717a(r1)     // Catch: java.lang.Throwable -> L40
            java.lang.Throwable r1 = (java.lang.Throwable) r1     // Catch: java.lang.Throwable -> L40
            boolean r2 = r1 instanceof com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException     // Catch: java.lang.Throwable -> L40
            if (r2 == 0) goto L57
            r4.m25458a()
            r3.m28317b(r4)
            goto L20
        L57:
            boolean r2 = r1 instanceof java.io.IOException     // Catch: java.lang.Throwable -> L40
            if (r2 == 0) goto L5e
            java.io.IOException r1 = (java.io.IOException) r1     // Catch: java.lang.Throwable -> L40
            throw r1     // Catch: java.lang.Throwable -> L40
        L5e:
            com.google.android.exoplayer2.util.Util.m25327a(r5)     // Catch: java.lang.Throwable -> L40
            throw r0
        L62:
            r4.m25458a()
            r3.m28317b(r4)
            throw r5
        L69:
            java.lang.InterruptedException r4 = new java.lang.InterruptedException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.offline.SegmentDownloader.m28319a(com.google.android.exoplayer2.util.RunnableFutureTask, boolean):java.lang.Object");
    }

    /* renamed from: a */
    public static DataSpec m28325a(Uri uri) {
        return new DataSpec.Builder().m26005a(uri).m26007a(1).m26008a();
    }

    /* renamed from: a */
    public final <T> void m28320a(RunnableFutureTask<T, ?> runnableFutureTask) throws InterruptedException {
        synchronized (this.f16465i) {
            if (!this.f16466j) {
                this.f16465i.add(runnableFutureTask);
            } else {
                throw new InterruptedException();
            }
        }
    }

    /* renamed from: a */
    public final void m28326a(int i) {
        synchronized (this.f16465i) {
            this.f16465i.remove(i);
        }
    }

    /* renamed from: a */
    public static void m28318a(List<Segment> list, CacheKeyFactory cacheKeyFactory) {
        HashMap hashMap = new HashMap();
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            Segment segment = list.get(i2);
            String a = cacheKeyFactory.mo25862a(segment.f16475b);
            Integer num = (Integer) hashMap.get(a);
            Segment segment2 = num == null ? null : list.get(num.intValue());
            if (segment2 == null || segment.f16474a > segment2.f16474a + 20000000 || !m28321a(segment2.f16475b, segment.f16475b)) {
                hashMap.put(a, Integer.valueOf(i));
                list.set(i, segment);
                i++;
            } else {
                long j = segment.f16475b.f19113h;
                long j2 = -1;
                if (j != -1) {
                    j2 = segment2.f16475b.f19113h + j;
                }
                DataSpec a2 = segment2.f16475b.m26011a(0L, j2);
                Assertions.m25717a(num);
                list.set(num.intValue(), new Segment(segment2.f16474a, a2));
            }
        }
        Util.m25325a(list, i, list.size());
    }

    /* renamed from: a */
    public static boolean m28321a(DataSpec dataSpec, DataSpec dataSpec2) {
        if (dataSpec.f19106a.equals(dataSpec2.f19106a)) {
            long j = dataSpec.f19113h;
            if (j != -1 && dataSpec.f19112g + j == dataSpec2.f19112g && Util.m25334a((Object) dataSpec.f19114i, (Object) dataSpec2.f19114i) && dataSpec.f19115j == dataSpec2.f19115j && dataSpec.f19108c == dataSpec2.f19108c && dataSpec.f19110e.equals(dataSpec2.f19110e)) {
                return true;
            }
        }
        return false;
    }
}
