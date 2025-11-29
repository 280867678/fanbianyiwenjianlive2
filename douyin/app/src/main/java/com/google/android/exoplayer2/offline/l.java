package com.google.android.exoplayer2.offline;

import android.net.Uri;
import androidx.annotation.NonNull;
import com.google.android.exoplayer2.offline.f;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.upstream.cache.CacheDataSource;
import com.google.android.exoplayer2.upstream.cache.e;
import com.google.android.exoplayer2.upstream.h;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: SegmentDownloader.java */
/* loaded from: classes.dex */
public abstract class l<M extends f<M, K>, K> implements d {
    private static final int k = 131072;

    /* renamed from: a  reason: collision with root package name */
    private final Uri f5026a;

    /* renamed from: b  reason: collision with root package name */
    private final PriorityTaskManager f5027b;

    /* renamed from: c  reason: collision with root package name */
    private final Cache f5028c;

    /* renamed from: d  reason: collision with root package name */
    private final CacheDataSource f5029d;
    private final CacheDataSource e;
    private final ArrayList<K> f;
    private volatile int i;
    private volatile long j;
    private volatile int h = -1;
    private final AtomicBoolean g = new AtomicBoolean();

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: SegmentDownloader.java */
    /* loaded from: classes.dex */
    public static class a implements Comparable<a> {
        public final long o0;
        public final DataSpec p0;

        public a(long j, DataSpec dataSpec) {
            this.o0 = j;
            this.p0 = dataSpec;
        }

        /* renamed from: a */
        public int compareTo(@NonNull a aVar) {
            int i = ((this.o0 - aVar.o0) > 0L ? 1 : ((this.o0 - aVar.o0) == 0L ? 0 : -1));
            if (i == 0) {
                return 0;
            }
            return i < 0 ? -1 : 1;
        }
    }

    public l(Uri uri, List<K> list, e eVar) {
        this.f5026a = uri;
        this.f = new ArrayList<>(list);
        this.f5028c = eVar.a();
        this.f5029d = eVar.a(false);
        this.e = eVar.a(true);
        this.f5027b = eVar.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private List<a> d() throws IOException, InterruptedException {
        f a2 = a(this.f5029d, this.f5026a);
        if (!this.f.isEmpty()) {
            a2 = (f) a2.a(this.f);
        }
        List<a> a3 = a(this.f5029d, a2, false);
        e.a aVar = new e.a();
        this.h = a3.size();
        this.i = 0;
        this.j = 0L;
        for (int size = a3.size() - 1; size >= 0; size--) {
            e.a(a3.get(size).p0, this.f5028c, aVar);
            this.j += aVar.f5538a;
            if (aVar.f5538a == aVar.f5540c) {
                this.i++;
                a3.remove(size);
            }
        }
        return a3;
    }

    @Override // com.google.android.exoplayer2.offline.d
    public final float a() {
        int i = this.h;
        int i2 = this.i;
        if (i == -1 || i2 == -1) {
            return -1.0f;
        }
        if (i == 0) {
            return 100.0f;
        }
        return (i2 * 100.0f) / i;
    }

    protected abstract M a(h hVar, Uri uri) throws IOException;

    protected abstract List<a> a(h hVar, M m, boolean z) throws InterruptedException, IOException;

    @Override // com.google.android.exoplayer2.offline.d
    public final long b() {
        return this.j;
    }

    @Override // com.google.android.exoplayer2.offline.d
    public final void c() throws IOException, InterruptedException {
        this.f5027b.a(-1000);
        try {
            List<a> d2 = d();
            Collections.sort(d2);
            byte[] bArr = new byte[131072];
            e.a aVar = new e.a();
            for (int i = 0; i < d2.size(); i++) {
                e.a(d2.get(i).p0, this.f5028c, this.f5029d, bArr, this.f5027b, -1000, aVar, this.g, true);
                this.i++;
                this.j += aVar.f5539b;
            }
        } finally {
            this.f5027b.e(-1000);
        }
    }

    @Override // com.google.android.exoplayer2.offline.d
    public void cancel() {
        this.g.set(true);
    }

    @Override // com.google.android.exoplayer2.offline.d
    public final void remove() throws InterruptedException {
        try {
            List<a> a2 = a(this.e, a(this.e, this.f5026a), true);
            for (int i = 0; i < a2.size(); i++) {
                a(a2.get(i).p0.f5500a);
            }
        } catch (IOException unused) {
        } catch (Throwable th) {
            a(this.f5026a);
            throw th;
        }
        a(this.f5026a);
    }

    private void a(Uri uri) {
        e.a(this.f5028c, e.a(uri));
    }
}
