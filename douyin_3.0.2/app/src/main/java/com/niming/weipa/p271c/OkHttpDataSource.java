package com.niming.weipa.p271c;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Predicate;
import com.lzy.okgo.model.HttpHeaders;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import okhttp3.AbstractC6431e;
import okhttp3.C6410ab;
import okhttp3.C6415ad;
import okhttp3.CacheControl;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/* renamed from: com.niming.weipa.c.g */
/* loaded from: classes2.dex */
public class OkHttpDataSource implements HttpDataSource {

    /* renamed from: a */
    private static final AtomicReference<byte[]> f26987a = new AtomicReference<>();
    @NonNull

    /* renamed from: b */
    private final AbstractC6431e.AbstractC6432a f26988b;
    @NonNull

    /* renamed from: d */
    private final HttpDataSource.C2473c f26989d;
    @Nullable

    /* renamed from: e */
    private final String f26990e;
    @Nullable

    /* renamed from: f */
    private final Predicate<String> f26991f;
    @Nullable

    /* renamed from: g */
    private final TransferListener<? super OkHttpDataSource> f26992g;
    @Nullable

    /* renamed from: h */
    private final CacheControl f26993h;
    @Nullable

    /* renamed from: i */
    private final HttpDataSource.C2473c f26994i;

    /* renamed from: j */
    private DataSpec f26995j;

    /* renamed from: k */
    private C6415ad f26996k;

    /* renamed from: l */
    private InputStream f26997l;

    /* renamed from: m */
    private boolean f26998m;

    /* renamed from: n */
    private long f26999n;

    /* renamed from: o */
    private long f27000o;

    /* renamed from: p */
    private long f27001p;

    /* renamed from: q */
    private long f27002q;

    static {
        ExoPlayerLibraryInfo.m22622a("goog.exo.okhttp");
    }

    public OkHttpDataSource(@NonNull AbstractC6431e.AbstractC6432a aVar, @Nullable String str, @Nullable Predicate<String> sVar) {
        this(aVar, str, sVar, null);
    }

    public OkHttpDataSource(@NonNull AbstractC6431e.AbstractC6432a aVar, @Nullable String str, @Nullable Predicate<String> sVar, @Nullable TransferListener<? super OkHttpDataSource> wVar) {
        this(aVar, str, sVar, wVar, null, null);
    }

    public OkHttpDataSource(@NonNull AbstractC6431e.AbstractC6432a aVar, @Nullable String str, @Nullable Predicate<String> sVar, @Nullable TransferListener<? super OkHttpDataSource> wVar, @Nullable CacheControl dVar, @Nullable HttpDataSource.C2473c cVar) {
        this.f26988b = (AbstractC6431e.AbstractC6432a) Assertions.m20406a(aVar);
        this.f26990e = str;
        this.f26991f = sVar;
        this.f26992g = wVar;
        this.f26993h = dVar;
        this.f26994i = cVar;
        this.f26989d = new HttpDataSource.C2473c();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: b */
    public Uri mo9033b() {
        C6415ad adVar = this.f26996k;
        if (adVar == null) {
            return null;
        }
        return Uri.parse(adVar.m1857a().m1892a().toString());
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource
    /* renamed from: c */
    public Map<String, List<String>> mo9030c() {
        C6415ad adVar = this.f26996k;
        if (adVar == null) {
            return null;
        }
        return adVar.m1847g().m1051e();
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource
    /* renamed from: a */
    public void mo9035a(String str, String str2) {
        Assertions.m20406a(str);
        Assertions.m20406a(str2);
        this.f26989d.m20651a(str, str2);
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource
    /* renamed from: a */
    public void mo9036a(String str) {
        Assertions.m20406a(str);
        this.f26989d.m20652a(str);
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource
    /* renamed from: d */
    public void mo9029d() {
        this.f26989d.m20653a();
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource, com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo9037a(DataSpec dataSpec) throws HttpDataSource.HttpDataSourceException {
        this.f26995j = dataSpec;
        long j = 0;
        this.f27002q = 0L;
        this.f27001p = 0L;
        try {
            this.f26996k = this.f26988b.mo908a(m9032b(dataSpec)).mo1744b();
            this.f26997l = this.f26996k.m1846h().m1813e();
            int c = this.f26996k.m1851c();
            if (!this.f26996k.m1850d()) {
                Map<String, List<String>> e = this.f26996k.m1847g().m1051e();
                m9024i();
                HttpDataSource.InvalidResponseCodeException invalidResponseCodeException = new HttpDataSource.InvalidResponseCodeException(c, e, dataSpec);
                if (c == 416) {
                    invalidResponseCodeException.initCause(new DataSourceException(0));
                }
                throw invalidResponseCodeException;
            }
            MediaType a = this.f26996k.m1846h().mo1571a();
            String xVar = a != null ? a.toString() : null;
            Predicate<String> sVar = this.f26991f;
            if (sVar == null || sVar.mo20151a(xVar)) {
                if (c == 200 && dataSpec.f18005f != 0) {
                    j = dataSpec.f18005f;
                }
                this.f26999n = j;
                long j2 = -1;
                if (dataSpec.f18006g != -1) {
                    this.f27000o = dataSpec.f18006g;
                } else {
                    long b = this.f26996k.m1846h().mo1570b();
                    if (b != -1) {
                        j2 = b - this.f26999n;
                    }
                    this.f27000o = j2;
                }
                this.f26998m = true;
                TransferListener<? super OkHttpDataSource> wVar = this.f26992g;
                if (wVar != null) {
                    wVar.mo20426a((TransferListener<? super OkHttpDataSource>) this, dataSpec);
                }
                return this.f27000o;
            }
            m9024i();
            throw new HttpDataSource.InvalidContentTypeException(xVar, dataSpec);
        } catch (IOException e2) {
            throw new HttpDataSource.HttpDataSourceException("Unable to connect to " + dataSpec.f18002c.toString(), e2, dataSpec, 1);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource, com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public int mo9034a(byte[] bArr, int i, int i2) throws HttpDataSource.HttpDataSourceException {
        try {
            m9025h();
            return m9031b(bArr, i, i2);
        } catch (IOException e) {
            throw new HttpDataSource.HttpDataSourceException(e, this.f26995j, 2);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource, com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public void mo9038a() throws HttpDataSource.HttpDataSourceException {
        if (this.f26998m) {
            this.f26998m = false;
            TransferListener<? super OkHttpDataSource> wVar = this.f26992g;
            if (wVar != null) {
                wVar.mo20428a(this);
            }
            m9024i();
        }
    }

    /* renamed from: e */
    protected final long m9028e() {
        return this.f27001p;
    }

    /* renamed from: f */
    protected final long m9027f() {
        return this.f27002q;
    }

    /* renamed from: g */
    protected final long m9026g() {
        long j = this.f27000o;
        return j == -1 ? j : j - this.f27002q;
    }

    /* renamed from: b */
    private C6410ab m9032b(DataSpec dataSpec) {
        long j = dataSpec.f18005f;
        long j2 = dataSpec.f18006g;
        boolean a = dataSpec.m20663a(1);
        C6410ab.C6411a a2 = new C6410ab.C6411a().m1871a(HttpUrl.m1010g(dataSpec.f18002c.toString()));
        CacheControl dVar = this.f26993h;
        if (dVar != null) {
            a2.m1873a(dVar);
        }
        HttpDataSource.C2473c cVar = this.f26994i;
        if (cVar != null) {
            for (Map.Entry<String, String> entry : cVar.m20649b().entrySet()) {
                a2.m1877a(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry<String, String> entry2 : this.f26989d.m20649b().entrySet()) {
            a2.m1877a(entry2.getKey(), entry2.getValue());
        }
        if (!(j == 0 && j2 == -1)) {
            String str = "bytes=" + j + "-";
            if (j2 != -1) {
                str = str + ((j + j2) - 1);
            }
            a2.m1868b(HttpHeaders.HEAD_KEY_RANGE, str);
        }
        String str2 = this.f26990e;
        if (str2 != null) {
            a2.m1868b(HttpHeaders.HEAD_KEY_USER_AGENT, str2);
        }
        if (!a) {
            a2.m1868b(HttpHeaders.HEAD_KEY_ACCEPT_ENCODING, "identity");
        }
        if (dataSpec.f18003d != null) {
            a2.m1874a(RequestBody.m1859a((MediaType) null, dataSpec.f18003d));
        }
        return a2.m1864d();
    }

    /* renamed from: h */
    private void m9025h() throws IOException {
        if (this.f27001p != this.f26999n) {
            byte[] andSet = f26987a.getAndSet(null);
            if (andSet == null) {
                andSet = new byte[4096];
            }
            while (true) {
                long j = this.f27001p;
                long j2 = this.f26999n;
                if (j != j2) {
                    int read = this.f26997l.read(andSet, 0, (int) Math.min(j2 - j, andSet.length));
                    if (Thread.currentThread().isInterrupted()) {
                        throw new InterruptedIOException();
                    } else if (read != -1) {
                        this.f27001p += read;
                        TransferListener<? super OkHttpDataSource> wVar = this.f26992g;
                        if (wVar != null) {
                            wVar.mo20427a((TransferListener<? super OkHttpDataSource>) this, read);
                        }
                    } else {
                        throw new EOFException();
                    }
                } else {
                    f26987a.set(andSet);
                    return;
                }
            }
        }
    }

    /* renamed from: b */
    private int m9031b(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f27000o;
        if (j != -1) {
            long j2 = j - this.f27002q;
            if (j2 == 0) {
                return -1;
            }
            i2 = (int) Math.min(i2, j2);
        }
        int read = this.f26997l.read(bArr, i, i2);
        if (read != -1) {
            this.f27002q += read;
            TransferListener<? super OkHttpDataSource> wVar = this.f26992g;
            if (wVar != null) {
                wVar.mo20427a((TransferListener<? super OkHttpDataSource>) this, read);
            }
            return read;
        } else if (this.f27000o == -1) {
            return -1;
        } else {
            throw new EOFException();
        }
    }

    /* renamed from: i */
    private void m9024i() {
        this.f26996k.m1846h().close();
        this.f26996k = null;
        this.f26997l = null;
    }
}
