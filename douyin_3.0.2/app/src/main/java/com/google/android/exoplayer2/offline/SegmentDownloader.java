package com.google.android.exoplayer2.offline;

import android.net.Uri;
import androidx.annotation.NonNull;
import com.google.android.exoplayer2.offline.FilterableManifest;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.upstream.cache.CacheDataSource;
import com.google.android.exoplayer2.upstream.cache.CacheUtil;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.google.android.exoplayer2.offline.l */
/* loaded from: classes.dex */
public abstract class SegmentDownloader<M extends FilterableManifest<M, K>, K> implements Downloader {

    /* renamed from: a */
    private static final int f15657a = 131072;

    /* renamed from: b */
    private final Uri f15658b;

    /* renamed from: c */
    private final PriorityTaskManager f15659c;

    /* renamed from: d */
    private final Cache f15660d;

    /* renamed from: e */
    private final CacheDataSource f15661e;

    /* renamed from: f */
    private final CacheDataSource f15662f;

    /* renamed from: g */
    private final ArrayList<K> f15663g;

    /* renamed from: j */
    private volatile int f15666j;

    /* renamed from: k */
    private volatile long f15667k;

    /* renamed from: i */
    private volatile int f15665i = -1;

    /* renamed from: h */
    private final AtomicBoolean f15664h = new AtomicBoolean();

    /* renamed from: a */
    protected abstract M mo21528a(DataSource hVar, Uri uri) throws IOException;

    /* renamed from: a */
    protected abstract List<C2263a> mo21527a(DataSource hVar, M m, boolean z) throws InterruptedException, IOException;

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: SegmentDownloader.java */
    /* renamed from: com.google.android.exoplayer2.offline.l$a */
    /* loaded from: classes.dex */
    public static class C2263a implements Comparable<C2263a> {

        /* renamed from: a */
        public final long f15668a;

        /* renamed from: b */
        public final DataSpec f15669b;

        public C2263a(long j, DataSpec dataSpec) {
            this.f15668a = j;
            this.f15669b = dataSpec;
        }

        /* renamed from: a */
        public int compareTo(@NonNull C2263a aVar) {
            int i = ((this.f15668a - aVar.f15668a) > 0L ? 1 : ((this.f15668a - aVar.f15668a) == 0L ? 0 : -1));
            if (i == 0) {
                return 0;
            }
            return i < 0 ? -1 : 1;
        }
    }

    public SegmentDownloader(Uri uri, List<K> list, DownloaderConstructorHelper eVar) {
        this.f15658b = uri;
        this.f15663g = new ArrayList<>(list);
        this.f15660d = eVar.m22323a();
        this.f15661e = eVar.m22322a(false);
        this.f15662f = eVar.m22322a(true);
        this.f15659c = eVar.m22321b();
    }

    @Override // com.google.android.exoplayer2.offline.Downloader
    /* renamed from: a */
    public final void mo22313a() throws IOException, InterruptedException {
        this.f15659c.m20415a(-1000);
        try {
            List<C2263a> f = m22307f();
            Collections.sort(f);
            byte[] bArr = new byte[131072];
            CacheUtil.C2482a aVar = new CacheUtil.C2482a();
            for (int i = 0; i < f.size(); i++) {
                CacheUtil.m20597a(f.get(i).f15669b, this.f15660d, this.f15661e, bArr, this.f15659c, -1000, aVar, this.f15664h, true);
                this.f15666j++;
                this.f15667k += aVar.f18135b;
            }
        } finally {
            this.f15659c.m20411e(-1000);
        }
    }

    @Override // com.google.android.exoplayer2.offline.Downloader
    /* renamed from: b */
    public void mo22311b() {
        this.f15664h.set(true);
    }

    @Override // com.google.android.exoplayer2.offline.Downloader
    /* renamed from: c */
    public final long mo22310c() {
        return this.f15667k;
    }

    @Override // com.google.android.exoplayer2.offline.Downloader
    /* renamed from: d */
    public final float mo22309d() {
        int i = this.f15665i;
        int i2 = this.f15666j;
        if (i == -1 || i2 == -1) {
            return -1.0f;
        }
        if (i == 0) {
            return 100.0f;
        }
        return (i2 * 100.0f) / i;
    }

    @Override // com.google.android.exoplayer2.offline.Downloader
    /* renamed from: e */
    public final void mo22308e() throws InterruptedException {
        try {
            List<C2263a> a = mo21527a(this.f15662f, mo21528a(this.f15662f, this.f15658b), true);
            for (int i = 0; i < a.size(); i++) {
                m22312a(a.get(i).f15669b.f18002c);
            }
        } catch (IOException unused) {
        } catch (Throwable th) {
            m22312a(this.f15658b);
            throw th;
        }
        m22312a(this.f15658b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    private List<C2263a> m22307f() throws IOException, InterruptedException {
        FilterableManifest a = mo21528a(this.f15661e, this.f15658b);
        if (!this.f15663g.isEmpty()) {
            a = (FilterableManifest) a.mo21460a(this.f15663g);
        }
        List<C2263a> a2 = mo21527a(this.f15661e, a, false);
        CacheUtil.C2482a aVar = new CacheUtil.C2482a();
        this.f15665i = a2.size();
        this.f15666j = 0;
        this.f15667k = 0L;
        for (int size = a2.size() - 1; size >= 0; size--) {
            CacheUtil.m20596a(a2.get(size).f15669b, this.f15660d, aVar);
            this.f15667k += aVar.f18134a;
            if (aVar.f18134a == aVar.f18136c) {
                this.f15666j++;
                a2.remove(size);
            }
        }
        return a2;
    }

    /* renamed from: a */
    private void m22312a(Uri uri) {
        CacheUtil.m20594a(this.f15660d, CacheUtil.m20600a(uri));
    }
}
