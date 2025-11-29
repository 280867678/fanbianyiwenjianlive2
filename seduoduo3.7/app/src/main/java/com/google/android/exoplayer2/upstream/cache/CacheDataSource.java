package com.google.android.exoplayer2.upstream.cache;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.DataSink;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.DummyDataSource;
import com.google.android.exoplayer2.upstream.FileDataSource;
import com.google.android.exoplayer2.upstream.PriorityDataSource;
import com.google.android.exoplayer2.upstream.TeeDataSource;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.upstream.cache.CacheDataSink;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import com.google.android.exoplayer2.util.Util;
import java.io.File;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p013c.p017b.p018a.p019a.p054o.p055a.ContentMetadata;

/* loaded from: classes.dex */
public final class CacheDataSource implements DataSource {

    /* renamed from: a */
    public final Cache f19306a;

    /* renamed from: b */
    public final DataSource f19307b;
    @Nullable

    /* renamed from: c */
    public final DataSource f19308c;

    /* renamed from: d */
    public final DataSource f19309d;

    /* renamed from: e */
    public final CacheKeyFactory f19310e;
    @Nullable

    /* renamed from: f */
    public final EventListener f19311f;

    /* renamed from: g */
    public final boolean f19312g;

    /* renamed from: h */
    public final boolean f19313h;

    /* renamed from: i */
    public final boolean f19314i;
    @Nullable

    /* renamed from: j */
    public Uri f19315j;
    @Nullable

    /* renamed from: k */
    public DataSpec f19316k;
    @Nullable

    /* renamed from: l */
    public DataSpec f19317l;
    @Nullable

    /* renamed from: m */
    public DataSource f19318m;

    /* renamed from: n */
    public long f19319n;

    /* renamed from: o */
    public long f19320o;

    /* renamed from: p */
    public long f19321p;
    @Nullable

    /* renamed from: q */
    public CacheSpan f19322q;

    /* renamed from: r */
    public boolean f19323r;

    /* renamed from: s */
    public boolean f19324s;

    /* renamed from: t */
    public long f19325t;

    /* renamed from: u */
    public long f19326u;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface CacheIgnoredReason {
    }

    /* loaded from: classes.dex */
    public interface EventListener {
        /* renamed from: a */
        void m25882a(int i);

        /* renamed from: a */
        void m25881a(long j, long j2);
    }

    /* loaded from: classes.dex */
    public static final class Factory implements DataSource.Factory {

        /* renamed from: a */
        public Cache f19327a;
        @Nullable

        /* renamed from: c */
        public DataSink.Factory f19329c;

        /* renamed from: e */
        public boolean f19331e;
        @Nullable

        /* renamed from: f */
        public DataSource.Factory f19332f;
        @Nullable

        /* renamed from: g */
        public PriorityTaskManager f19333g;

        /* renamed from: h */
        public int f19334h;

        /* renamed from: i */
        public int f19335i;
        @Nullable

        /* renamed from: j */
        public EventListener f19336j;

        /* renamed from: b */
        public DataSource.Factory f19328b = new FileDataSource.Factory();

        /* renamed from: d */
        public CacheKeyFactory f19330d = CacheKeyFactory.f19349a;

        /* renamed from: a */
        public Factory m25876a(Cache cache) {
            this.f19327a = cache;
            return this;
        }

        /* renamed from: b */
        public Factory m25874b(@Nullable DataSource.Factory factory) {
            this.f19332f = factory;
            return this;
        }

        @Nullable
        /* renamed from: c */
        public Cache m25873c() {
            return this.f19327a;
        }

        /* renamed from: d */
        public CacheKeyFactory m25872d() {
            return this.f19330d;
        }

        @Nullable
        /* renamed from: e */
        public PriorityTaskManager m25871e() {
            return this.f19333g;
        }

        /* renamed from: a */
        public Factory m25878a(DataSource.Factory factory) {
            this.f19328b = factory;
            return this;
        }

        /* renamed from: b */
        public CacheDataSource m25875b() {
            return m25877a(null, this.f19335i | 1, -1000);
        }

        @Override // com.google.android.exoplayer2.upstream.DataSource.Factory
        public CacheDataSource createDataSource() {
            DataSource.Factory factory = this.f19332f;
            return m25877a(factory != null ? factory.createDataSource() : null, this.f19335i, this.f19334h);
        }

        /* renamed from: a */
        public Factory m25879a(int i) {
            this.f19335i = i;
            return this;
        }

        /* renamed from: a */
        public CacheDataSource m25880a() {
            DataSource.Factory factory = this.f19332f;
            return m25877a(factory != null ? factory.createDataSource() : null, this.f19335i | 1, -1000);
        }

        /* renamed from: a */
        public final CacheDataSource m25877a(@Nullable DataSource dataSource, int i, int i2) {
            DataSink dataSink;
            Cache cache = this.f19327a;
            Assertions.m25717a(cache);
            Cache cache2 = cache;
            if (this.f19331e || dataSource == null) {
                dataSink = null;
            } else {
                DataSink.Factory factory = this.f19329c;
                if (factory != null) {
                    dataSink = factory.mo25897a();
                } else {
                    dataSink = new CacheDataSink.Factory().m25898a(cache2).mo25897a();
                }
            }
            return new CacheDataSource(cache2, dataSource, this.f19328b.createDataSource(), dataSink, this.f19330d, i, this.f19333g, i2, this.f19336j);
        }
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Flags {
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public void mo25724a(TransferListener transferListener) {
        Assertions.m25717a(transferListener);
        this.f19307b.mo25724a(transferListener);
        this.f19309d.mo25724a(transferListener);
    }

    /* renamed from: b */
    public final int m25891b(DataSpec dataSpec) {
        if (!this.f19313h || !this.f19323r) {
            return (!this.f19314i || dataSpec.f19113h != -1) ? -1 : 1;
        }
        return 0;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() throws IOException {
        this.f19316k = null;
        this.f19315j = null;
        this.f19320o = 0L;
        m25883l();
        try {
            m25890e();
        } catch (Throwable th) {
            m25892a(th);
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.google.android.exoplayer2.upstream.cache.CacheSpan, com.google.android.exoplayer2.upstream.DataSpec, com.google.android.exoplayer2.upstream.DataSource] */
    /* renamed from: e */
    public final void m25890e() throws IOException {
        DataSource dataSource = this.f19318m;
        if (dataSource != null) {
            try {
                dataSource.close();
            } finally {
                this.f19317l = null;
                this.f19318m = null;
                CacheSpan cacheSpan = this.f19322q;
                if (cacheSpan != null) {
                    this.f19306a.mo25765a(cacheSpan);
                    this.f19322q = null;
                }
            }
        }
    }

    /* renamed from: f */
    public Cache m25889f() {
        return this.f19306a;
    }

    /* renamed from: g */
    public CacheKeyFactory m25888g() {
        return this.f19310e;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    @Nullable
    public Uri getUri() {
        return this.f19315j;
    }

    /* renamed from: h */
    public final boolean m25887h() {
        return this.f19318m == this.f19309d;
    }

    /* renamed from: i */
    public final boolean m25886i() {
        return this.f19318m == this.f19307b;
    }

    /* renamed from: j */
    public final boolean m25885j() {
        return !m25886i();
    }

    /* renamed from: k */
    public final boolean m25884k() {
        return this.f19318m == this.f19308c;
    }

    /* renamed from: l */
    public final void m25883l() {
        EventListener eventListener = this.f19311f;
        if (eventListener != null && this.f19325t > 0) {
            eventListener.m25881a(this.f19306a.mo25753b(), this.f19325t);
            this.f19325t = 0L;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i, int i2) throws IOException {
        DataSpec dataSpec = this.f19316k;
        Assertions.m25717a(dataSpec);
        DataSpec dataSpec2 = dataSpec;
        DataSpec dataSpec3 = this.f19317l;
        Assertions.m25717a(dataSpec3);
        DataSpec dataSpec4 = dataSpec3;
        if (i2 == 0) {
            return 0;
        }
        if (this.f19321p == 0) {
            return -1;
        }
        try {
            if (this.f19320o >= this.f19326u) {
                m25895a(dataSpec2, true);
            }
            DataSource dataSource = this.f19318m;
            Assertions.m25717a(dataSource);
            int read = dataSource.read(bArr, i, i2);
            if (read != -1) {
                if (m25886i()) {
                    this.f19325t += read;
                }
                long j = read;
                this.f19320o += j;
                this.f19319n += j;
                if (this.f19321p != -1) {
                    this.f19321p -= j;
                }
            } else if (!m25885j() || (dataSpec4.f19113h != -1 && this.f19319n >= dataSpec4.f19113h)) {
                if (this.f19321p <= 0) {
                    if (this.f19321p == -1) {
                    }
                }
                m25890e();
                m25895a(dataSpec2, false);
                return read(bArr, i, i2);
            } else {
                String str = dataSpec2.f19114i;
                Util.m25335a(str);
                m25893a(str);
            }
            return read;
        } catch (Throwable th) {
            m25892a(th);
            throw th;
        }
    }

    public CacheDataSource(Cache cache, @Nullable DataSource dataSource, DataSource dataSource2, @Nullable DataSink dataSink, int i, @Nullable EventListener eventListener, @Nullable CacheKeyFactory cacheKeyFactory) {
        this(cache, dataSource, dataSource2, dataSink, cacheKeyFactory, i, null, 0, eventListener);
    }

    public CacheDataSource(Cache cache, @Nullable DataSource dataSource, DataSource dataSource2, @Nullable DataSink dataSink, @Nullable CacheKeyFactory cacheKeyFactory, int i, @Nullable PriorityTaskManager priorityTaskManager, int i2, @Nullable EventListener eventListener) {
        this.f19306a = cache;
        this.f19307b = dataSource2;
        this.f19310e = cacheKeyFactory == null ? CacheKeyFactory.f19349a : cacheKeyFactory;
        boolean z = false;
        this.f19312g = (i & 1) != 0;
        this.f19313h = (i & 2) != 0;
        this.f19314i = (i & 4) != 0 ? true : z;
        TeeDataSource teeDataSource = null;
        if (dataSource != null) {
            dataSource = priorityTaskManager != null ? new PriorityDataSource(dataSource, priorityTaskManager, i2) : dataSource;
            this.f19309d = dataSource;
            this.f19308c = dataSink != null ? new TeeDataSource(dataSource, dataSink) : teeDataSource;
        } else {
            this.f19309d = DummyDataSource.f19204a;
            this.f19308c = null;
        }
        this.f19311f = eventListener;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo12514a(DataSpec dataSpec) throws IOException {
        long j;
        try {
            String a = this.f19310e.mo25862a(dataSpec);
            DataSpec a2 = dataSpec.m26014a().m26004a(a).m26008a();
            this.f19316k = a2;
            this.f19315j = m25894a(this.f19306a, a, a2.f19106a);
            this.f19320o = dataSpec.f19112g;
            int b = m25891b(dataSpec);
            this.f19324s = b != -1;
            if (this.f19324s) {
                m25896a(b);
            }
            if (this.f19324s) {
                this.f19321p = -1L;
            } else {
                this.f19321p = ContentMetadata.m35932a(this.f19306a.mo25758a(a));
                if (this.f19321p != -1) {
                    this.f19321p -= dataSpec.f19112g;
                    if (this.f19321p < 0) {
                        throw new DataSourceException(0);
                    }
                }
            }
            if (dataSpec.f19113h != -1) {
                if (this.f19321p == -1) {
                    j = dataSpec.f19113h;
                } else {
                    j = Math.min(this.f19321p, dataSpec.f19113h);
                }
                this.f19321p = j;
            }
            if (this.f19321p > 0 || this.f19321p == -1) {
                m25895a(a2, false);
            }
            return dataSpec.f19113h != -1 ? dataSpec.f19113h : this.f19321p;
        } catch (Throwable th) {
            m25892a(th);
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public Map<String, List<String>> mo12515a() {
        if (m25885j()) {
            return this.f19309d.mo12515a();
        }
        return Collections.emptyMap();
    }

    /* renamed from: a */
    public final void m25895a(DataSpec dataSpec, boolean z) throws IOException {
        CacheSpan cacheSpan;
        DataSpec dataSpec2;
        DataSource dataSource;
        long j;
        String str = dataSpec.f19114i;
        Util.m25335a(str);
        String str2 = str;
        Uri uri = null;
        if (this.f19324s) {
            cacheSpan = null;
        } else if (this.f19312g) {
            try {
                cacheSpan = this.f19306a.mo25734e(str2, this.f19320o, this.f19321p);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException();
            }
        } else {
            cacheSpan = this.f19306a.mo25742c(str2, this.f19320o, this.f19321p);
        }
        if (cacheSpan == null) {
            dataSource = this.f19309d;
            dataSpec2 = dataSpec.m26014a().m26000b(this.f19320o).m26006a(this.f19321p).m26008a();
        } else if (cacheSpan.f19353d) {
            File file = cacheSpan.f19354e;
            Util.m25335a(file);
            Uri fromFile = Uri.fromFile(file);
            long j2 = cacheSpan.f19351b;
            long j3 = this.f19320o - j2;
            long j4 = cacheSpan.f19352c - j3;
            long j5 = this.f19321p;
            if (j5 != -1) {
                j4 = Math.min(j4, j5);
            }
            dataSpec2 = dataSpec.m26014a().m26005a(fromFile).m25998c(j2).m26000b(j3).m26006a(j4).m26008a();
            dataSource = this.f19307b;
        } else {
            if (cacheSpan.m25859c()) {
                j = this.f19321p;
            } else {
                j = cacheSpan.f19352c;
                long j6 = this.f19321p;
                if (j6 != -1) {
                    j = Math.min(j, j6);
                }
            }
            dataSpec2 = dataSpec.m26014a().m26000b(this.f19320o).m26006a(j).m26008a();
            dataSource = this.f19308c;
            if (dataSource == null) {
                dataSource = this.f19309d;
                this.f19306a.mo25765a(cacheSpan);
                cacheSpan = null;
            }
        }
        this.f19326u = (this.f19324s || dataSource != this.f19309d) ? Long.MAX_VALUE : this.f19320o + 102400;
        if (z) {
            Assertions.m25710b(m25887h());
            if (dataSource != this.f19309d) {
                try {
                    m25890e();
                } catch (Throwable th) {
                    Util.m25335a(cacheSpan);
                    if (cacheSpan.m25861a()) {
                        this.f19306a.mo25765a(cacheSpan);
                    }
                    throw th;
                }
            } else {
                return;
            }
        }
        if (cacheSpan != null && cacheSpan.m25861a()) {
            this.f19322q = cacheSpan;
        }
        this.f19318m = dataSource;
        this.f19317l = dataSpec2;
        this.f19319n = 0L;
        long a = dataSource.mo12514a(dataSpec2);
        ContentMetadataMutations contentMetadataMutations = new ContentMetadataMutations();
        if (dataSpec2.f19113h == -1 && a != -1) {
            this.f19321p = a;
            ContentMetadataMutations.m25790a(contentMetadataMutations, this.f19320o + this.f19321p);
        }
        if (m25885j()) {
            this.f19315j = dataSource.getUri();
            if (!dataSpec.f19106a.equals(this.f19315j)) {
                uri = this.f19315j;
            }
            ContentMetadataMutations.m25789a(contentMetadataMutations, uri);
        }
        if (m25884k()) {
            this.f19306a.mo25756a(str2, contentMetadataMutations);
        }
    }

    /* renamed from: a */
    public final void m25893a(String str) throws IOException {
        this.f19321p = 0L;
        if (m25884k()) {
            ContentMetadataMutations contentMetadataMutations = new ContentMetadataMutations();
            ContentMetadataMutations.m25790a(contentMetadataMutations, this.f19320o);
            this.f19306a.mo25756a(str, contentMetadataMutations);
        }
    }

    /* renamed from: a */
    public static Uri m25894a(Cache cache, String str, Uri uri) {
        Uri b = ContentMetadata.m35931b(cache.mo25758a(str));
        return b != null ? b : uri;
    }

    /* renamed from: a */
    public final void m25892a(Throwable th) {
        if (m25886i() || (th instanceof Cache.CacheException)) {
            this.f19323r = true;
        }
    }

    /* renamed from: a */
    public final void m25896a(int i) {
        EventListener eventListener = this.f19311f;
        if (eventListener != null) {
            eventListener.m25882a(i);
        }
    }
}
