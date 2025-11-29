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
    private static final int f17683a = 131072;

    /* renamed from: b */
    private final Uri f17684b;

    /* renamed from: c */
    private final PriorityTaskManager f17685c;

    /* renamed from: d */
    private final Cache f17686d;

    /* renamed from: e */
    private final CacheDataSource f17687e;

    /* renamed from: f */
    private final CacheDataSource f17688f;

    /* renamed from: g */
    private final ArrayList<K> f17689g;

    /* renamed from: j */
    private volatile int f17692j;

    /* renamed from: k */
    private volatile long f17693k;

    /* renamed from: i */
    private volatile int f17691i = -1;

    /* renamed from: h */
    private final AtomicBoolean f17690h = new AtomicBoolean();

    /* renamed from: a */
    protected abstract M mo24113a(DataSource hVar, Uri uri) throws IOException;

    /* renamed from: a */
    protected abstract List<C2625a> mo24112a(DataSource hVar, M m, boolean z) throws InterruptedException, IOException;

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: SegmentDownloader.java */
    /* renamed from: com.google.android.exoplayer2.offline.l$a */
    /* loaded from: classes.dex */
    public static class C2625a implements Comparable<C2625a> {

        /* renamed from: a */
        public final long f17694a;

        /* renamed from: b */
        public final DataSpec f17695b;

        public C2625a(long j, DataSpec dataSpec) {
            this.f17694a = j;
            this.f17695b = dataSpec;
        }

        /* renamed from: a */
        public int compareTo(@NonNull C2625a aVar) {
            int i = ((this.f17694a - aVar.f17694a) > 0L ? 1 : ((this.f17694a - aVar.f17694a) == 0L ? 0 : -1));
            if (i == 0) {
                return 0;
            }
            return i < 0 ? -1 : 1;
        }
    }

    public SegmentDownloader(Uri uri, List<K> list, DownloaderConstructorHelper eVar) {
        this.f17684b = uri;
        this.f17689g = new ArrayList<>(list);
        this.f17686d = eVar.m24908a();
        this.f17687e = eVar.m24907a(false);
        this.f17688f = eVar.m24907a(true);
        this.f17685c = eVar.m24906b();
    }

    @Override // com.google.android.exoplayer2.offline.Downloader
    /* renamed from: a */
    public final void mo24898a() throws IOException, InterruptedException {
        this.f17685c.m23000a(-1000);
        try {
            List<C2625a> f = m24892f();
            Collections.sort(f);
            byte[] bArr = new byte[131072];
            CacheUtil.C2844a aVar = new CacheUtil.C2844a();
            for (int i = 0; i < f.size(); i++) {
                CacheUtil.m23182a(f.get(i).f17695b, this.f17686d, this.f17687e, bArr, this.f17685c, -1000, aVar, this.f17690h, true);
                this.f17692j++;
                this.f17693k += aVar.f20161b;
            }
        } finally {
            this.f17685c.m22996e(-1000);
        }
    }

    @Override // com.google.android.exoplayer2.offline.Downloader
    /* renamed from: b */
    public void mo24896b() {
        this.f17690h.set(true);
    }

    @Override // com.google.android.exoplayer2.offline.Downloader
    /* renamed from: c */
    public final long mo24895c() {
        return this.f17693k;
    }

    @Override // com.google.android.exoplayer2.offline.Downloader
    /* renamed from: d */
    public final float mo24894d() {
        int i = this.f17691i;
        int i2 = this.f17692j;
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
    public final void mo24893e() throws InterruptedException {
        try {
            List<C2625a> a = mo24112a(this.f17688f, mo24113a(this.f17688f, this.f17684b), true);
            for (int i = 0; i < a.size(); i++) {
                m24897a(a.get(i).f17695b.f20028c);
            }
        } catch (IOException unused) {
        } catch (Throwable th) {
            m24897a(this.f17684b);
            throw th;
        }
        m24897a(this.f17684b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    private List<C2625a> m24892f() throws IOException, InterruptedException {
        FilterableManifest a = mo24113a(this.f17687e, this.f17684b);
        if (!this.f17689g.isEmpty()) {
            a = (FilterableManifest) a.mo24045a(this.f17689g);
        }
        List<C2625a> a2 = mo24112a(this.f17687e, a, false);
        CacheUtil.C2844a aVar = new CacheUtil.C2844a();
        this.f17691i = a2.size();
        this.f17692j = 0;
        this.f17693k = 0L;
        for (int size = a2.size() - 1; size >= 0; size--) {
            CacheUtil.m23181a(a2.get(size).f17695b, this.f17686d, aVar);
            this.f17693k += aVar.f20160a;
            if (aVar.f20160a == aVar.f20162c) {
                this.f17692j++;
                a2.remove(size);
            }
        }
        return a2;
    }

    /* renamed from: a */
    private void m24897a(Uri uri) {
        CacheUtil.m23179a(this.f17686d, CacheUtil.m23185a(uri));
    }
}
