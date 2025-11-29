package com.niming.weipa.p295c;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.AbstractC2862s;
import com.google.android.exoplayer2.util.Assertions;
import com.lzy.okgo.model.HttpHeaders;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import okhttp3.AbstractC7499e;
import okhttp3.C7478ab;
import okhttp3.C7483ad;
import okhttp3.CacheControl;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/* renamed from: com.niming.weipa.c.g */
/* loaded from: classes2.dex */
public class OkHttpDataSource implements HttpDataSource {

    /* renamed from: a */
    private static final AtomicReference<byte[]> f29243a = new AtomicReference<>();
    @NonNull

    /* renamed from: b */
    private final AbstractC7499e.AbstractC7500a f29244b;
    @NonNull

    /* renamed from: d */
    private final HttpDataSource.C2835c f29245d;
    @Nullable

    /* renamed from: e */
    private final String f29246e;
    @Nullable

    /* renamed from: f */
    private final AbstractC2862s<String> f29247f;
    @Nullable

    /* renamed from: g */
    private final TransferListener<? super OkHttpDataSource> f29248g;
    @Nullable

    /* renamed from: h */
    private final CacheControl f29249h;
    @Nullable

    /* renamed from: i */
    private final HttpDataSource.C2835c f29250i;

    /* renamed from: j */
    private DataSpec f29251j;

    /* renamed from: k */
    private C7483ad f29252k;

    /* renamed from: l */
    private InputStream f29253l;

    /* renamed from: m */
    private boolean f29254m;

    /* renamed from: n */
    private long f29255n;

    /* renamed from: o */
    private long f29256o;

    /* renamed from: p */
    private long f29257p;

    /* renamed from: q */
    private long f29258q;

    static {
        ExoPlayerLibraryInfo.m25207a("goog.exo.okhttp");
    }

    public OkHttpDataSource(@NonNull AbstractC7499e.AbstractC7500a aVar, @Nullable String str, @Nullable AbstractC2862s<String> sVar) {
        this(aVar, str, sVar, null);
    }

    public OkHttpDataSource(@NonNull AbstractC7499e.AbstractC7500a aVar, @Nullable String str, @Nullable AbstractC2862s<String> sVar, @Nullable TransferListener<? super OkHttpDataSource> wVar) {
        this(aVar, str, sVar, wVar, null, null);
    }

    public OkHttpDataSource(@NonNull AbstractC7499e.AbstractC7500a aVar, @Nullable String str, @Nullable AbstractC2862s<String> sVar, @Nullable TransferListener<? super OkHttpDataSource> wVar, @Nullable CacheControl dVar, @Nullable HttpDataSource.C2835c cVar) {
        this.f29244b = (AbstractC7499e.AbstractC7500a) Assertions.m22991a(aVar);
        this.f29246e = str;
        this.f29247f = sVar;
        this.f29248g = wVar;
        this.f29249h = dVar;
        this.f29250i = cVar;
        this.f29245d = new HttpDataSource.C2835c();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: b */
    public Uri mo11330b() {
        C7483ad adVar = this.f29252k;
        if (adVar == null) {
            return null;
        }
        return Uri.parse(adVar.m1857a().m1892a().toString());
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource
    /* renamed from: c */
    public Map<String, List<String>> mo11327c() {
        C7483ad adVar = this.f29252k;
        if (adVar == null) {
            return null;
        }
        return adVar.m1847g().m1051e();
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource
    /* renamed from: a */
    public void mo11332a(String str, String str2) {
        Assertions.m22991a(str);
        Assertions.m22991a(str2);
        this.f29245d.m23236a(str, str2);
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource
    /* renamed from: a */
    public void mo11333a(String str) {
        Assertions.m22991a(str);
        this.f29245d.m23237a(str);
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource
    /* renamed from: d */
    public void mo11326d() {
        this.f29245d.m23238a();
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource, com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo11334a(DataSpec dataSpec) throws HttpDataSource.HttpDataSourceException {
        this.f29251j = dataSpec;
        long j = 0;
        this.f29258q = 0L;
        this.f29257p = 0L;
        try {
            this.f29252k = this.f29244b.mo908a(m11329b(dataSpec)).mo1744b();
            this.f29253l = this.f29252k.m1846h().m1813e();
            int c = this.f29252k.m1851c();
            if (!this.f29252k.m1850d()) {
                Map<String, List<String>> e = this.f29252k.m1847g().m1051e();
                m11321i();
                HttpDataSource.InvalidResponseCodeException invalidResponseCodeException = new HttpDataSource.InvalidResponseCodeException(c, e, dataSpec);
                if (c == 416) {
                    invalidResponseCodeException.initCause(new DataSourceException(0));
                }
                throw invalidResponseCodeException;
            }
            MediaType a = this.f29252k.m1846h().mo1571a();
            String xVar = a != null ? a.toString() : null;
            AbstractC2862s<String> sVar = this.f29247f;
            if (sVar == null || sVar.mo22736a(xVar)) {
                if (c == 200 && dataSpec.f20031f != 0) {
                    j = dataSpec.f20031f;
                }
                this.f29255n = j;
                long j2 = -1;
                if (dataSpec.f20032g != -1) {
                    this.f29256o = dataSpec.f20032g;
                } else {
                    long b = this.f29252k.m1846h().mo1570b();
                    if (b != -1) {
                        j2 = b - this.f29255n;
                    }
                    this.f29256o = j2;
                }
                this.f29254m = true;
                TransferListener<? super OkHttpDataSource> wVar = this.f29248g;
                if (wVar != null) {
                    wVar.mo23011a((TransferListener<? super OkHttpDataSource>) this, dataSpec);
                }
                return this.f29256o;
            }
            m11321i();
            throw new HttpDataSource.InvalidContentTypeException(xVar, dataSpec);
        } catch (IOException e2) {
            throw new HttpDataSource.HttpDataSourceException("Unable to connect to " + dataSpec.f20028c.toString(), e2, dataSpec, 1);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource, com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public int mo11331a(byte[] bArr, int i, int i2) throws HttpDataSource.HttpDataSourceException {
        try {
            m11322h();
            return m11328b(bArr, i, i2);
        } catch (IOException e) {
            throw new HttpDataSource.HttpDataSourceException(e, this.f29251j, 2);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource, com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public void mo11335a() throws HttpDataSource.HttpDataSourceException {
        if (this.f29254m) {
            this.f29254m = false;
            TransferListener<? super OkHttpDataSource> wVar = this.f29248g;
            if (wVar != null) {
                wVar.mo23013a(this);
            }
            m11321i();
        }
    }

    /* renamed from: e */
    protected final long m11325e() {
        return this.f29257p;
    }

    /* renamed from: f */
    protected final long m11324f() {
        return this.f29258q;
    }

    /* renamed from: g */
    protected final long m11323g() {
        long j = this.f29256o;
        return j == -1 ? j : j - this.f29258q;
    }

    /* renamed from: b */
    private C7478ab m11329b(DataSpec dataSpec) {
        long j = dataSpec.f20031f;
        long j2 = dataSpec.f20032g;
        boolean a = dataSpec.m23248a(1);
        C7478ab.C7479a a2 = new C7478ab.C7479a().m1871a(HttpUrl.m1010g(dataSpec.f20028c.toString()));
        CacheControl dVar = this.f29249h;
        if (dVar != null) {
            a2.m1873a(dVar);
        }
        HttpDataSource.C2835c cVar = this.f29250i;
        if (cVar != null) {
            for (Map.Entry<String, String> entry : cVar.m23234b().entrySet()) {
                a2.m1877a(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry<String, String> entry2 : this.f29245d.m23234b().entrySet()) {
            a2.m1877a(entry2.getKey(), entry2.getValue());
        }
        if (!(j == 0 && j2 == -1)) {
            String str = "bytes=" + j + "-";
            if (j2 != -1) {
                str = str + ((j + j2) - 1);
            }
            a2.m1868b(HttpHeaders.HEAD_KEY_RANGE, str);
        }
        String str2 = this.f29246e;
        if (str2 != null) {
            a2.m1868b(HttpHeaders.HEAD_KEY_USER_AGENT, str2);
        }
        if (!a) {
            a2.m1868b(HttpHeaders.HEAD_KEY_ACCEPT_ENCODING, "identity");
        }
        if (dataSpec.f20029d != null) {
            a2.m1874a(RequestBody.m1859a((MediaType) null, dataSpec.f20029d));
        }
        return a2.m1864d();
    }

    /* renamed from: h */
    private void m11322h() throws IOException {
        if (this.f29257p != this.f29255n) {
            byte[] andSet = f29243a.getAndSet(null);
            if (andSet == null) {
                andSet = new byte[4096];
            }
            while (true) {
                long j = this.f29257p;
                long j2 = this.f29255n;
                if (j != j2) {
                    int read = this.f29253l.read(andSet, 0, (int) Math.min(j2 - j, andSet.length));
                    if (Thread.currentThread().isInterrupted()) {
                        throw new InterruptedIOException();
                    } else if (read != -1) {
                        this.f29257p += read;
                        TransferListener<? super OkHttpDataSource> wVar = this.f29248g;
                        if (wVar != null) {
                            wVar.mo23012a((TransferListener<? super OkHttpDataSource>) this, read);
                        }
                    } else {
                        throw new EOFException();
                    }
                } else {
                    f29243a.set(andSet);
                    return;
                }
            }
        }
    }

    /* renamed from: b */
    private int m11328b(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f29256o;
        if (j != -1) {
            long j2 = j - this.f29258q;
            if (j2 == 0) {
                return -1;
            }
            i2 = (int) Math.min(i2, j2);
        }
        int read = this.f29253l.read(bArr, i, i2);
        if (read != -1) {
            this.f29258q += read;
            TransferListener<? super OkHttpDataSource> wVar = this.f29248g;
            if (wVar != null) {
                wVar.mo23012a((TransferListener<? super OkHttpDataSource>) this, read);
            }
            return read;
        } else if (this.f29256o == -1) {
            return -1;
        } else {
            throw new EOFException();
        }
    }

    /* renamed from: i */
    private void m11321i() {
        this.f29252k.m1846h().close();
        this.f29252k = null;
        this.f29253l = null;
    }
}
