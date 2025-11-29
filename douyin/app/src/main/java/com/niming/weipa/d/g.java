package com.niming.weipa.d;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.k;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.w;
import com.google.android.exoplayer2.util.a;
import com.google.android.exoplayer2.util.s;
import com.lzy.okgo.model.HttpHeaders;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import okhttp3.b0;
import okhttp3.c0;
import okhttp3.d;
import okhttp3.d0;
import okhttp3.e;
import okhttp3.v;
import okhttp3.x;

/* compiled from: OkHttpDataSource.java */
/* loaded from: classes2.dex */
public class g implements HttpDataSource {
    private static final AtomicReference<byte[]> q = new AtomicReference<>();
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final e.a f8415b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final HttpDataSource.d f8416c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final String f8417d;
    @Nullable
    private final s<String> e;
    @Nullable
    private final w<? super g> f;
    @Nullable
    private final d g;
    @Nullable
    private final HttpDataSource.d h;
    private DataSpec i;
    private d0 j;
    private InputStream k;
    private boolean l;
    private long m;
    private long n;
    private long o;
    private long p;

    static {
        k.a("goog.exo.okhttp");
    }

    public g(@NonNull e.a aVar, @Nullable String str, @Nullable s<String> sVar) {
        this(aVar, str, sVar, null);
    }

    private void g() {
        this.j.Q().close();
        this.j = null;
        this.k = null;
    }

    private void h() throws IOException {
        if (this.o != this.m) {
            byte[] andSet = q.getAndSet(null);
            if (andSet == null) {
                andSet = new byte[4096];
            }
            while (true) {
                long j = this.o;
                long j2 = this.m;
                if (j != j2) {
                    int read = this.k.read(andSet, 0, (int) Math.min(j2 - j, andSet.length));
                    if (Thread.currentThread().isInterrupted()) {
                        throw new InterruptedIOException();
                    } else if (read != -1) {
                        this.o += read;
                        w<? super g> wVar = this.f;
                        if (wVar != null) {
                            wVar.a((w<? super g>) this, read);
                        }
                    } else {
                        throw new EOFException();
                    }
                } else {
                    q.set(andSet);
                    return;
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource
    public Map<String, List<String>> a() {
        d0 d0Var = this.j;
        if (d0Var == null) {
            return null;
        }
        return d0Var.W().e();
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource
    public void b() {
        this.f8416c.a();
    }

    @Override // com.google.android.exoplayer2.upstream.h
    public Uri c() {
        d0 d0Var = this.j;
        if (d0Var == null) {
            return null;
        }
        return Uri.parse(d0Var.f0().h().toString());
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource, com.google.android.exoplayer2.upstream.h
    public void close() throws HttpDataSource.HttpDataSourceException {
        if (this.l) {
            this.l = false;
            w<? super g> wVar = this.f;
            if (wVar != null) {
                wVar.a(this);
            }
            g();
        }
    }

    protected final long d() {
        return this.p;
    }

    protected final long e() {
        long j = this.n;
        return j == -1 ? j : j - this.p;
    }

    protected final long f() {
        return this.o;
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource, com.google.android.exoplayer2.upstream.h
    public int read(byte[] bArr, int i, int i2) throws HttpDataSource.HttpDataSourceException {
        try {
            h();
            return a(bArr, i, i2);
        } catch (IOException e) {
            throw new HttpDataSource.HttpDataSourceException(e, this.i, 2);
        }
    }

    public g(@NonNull e.a aVar, @Nullable String str, @Nullable s<String> sVar, @Nullable w<? super g> wVar) {
        this(aVar, str, sVar, wVar, null, null);
    }

    private b0 b(DataSpec dataSpec) {
        long j = dataSpec.f5503d;
        long j2 = dataSpec.e;
        boolean a2 = dataSpec.a(1);
        b0.a a3 = new b0.a().a(v.g(dataSpec.f5500a.toString()));
        d dVar = this.g;
        if (dVar != null) {
            a3.a(dVar);
        }
        HttpDataSource.d dVar2 = this.h;
        if (dVar2 != null) {
            for (Map.Entry<String, String> entry : dVar2.b().entrySet()) {
                a3.b(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry<String, String> entry2 : this.f8416c.b().entrySet()) {
            a3.b(entry2.getKey(), entry2.getValue());
        }
        if (!(j == 0 && j2 == -1)) {
            String str = "bytes=" + j + "-";
            if (j2 != -1) {
                str = str + ((j + j2) - 1);
            }
            a3.a(HttpHeaders.HEAD_KEY_RANGE, str);
        }
        String str2 = this.f8417d;
        if (str2 != null) {
            a3.a(HttpHeaders.HEAD_KEY_USER_AGENT, str2);
        }
        if (!a2) {
            a3.a(HttpHeaders.HEAD_KEY_ACCEPT_ENCODING, "identity");
        }
        byte[] bArr = dataSpec.f5501b;
        if (bArr != null) {
            a3.c(c0.a((x) null, bArr));
        }
        return a3.a();
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource
    public void a(String str, String str2) {
        a.a(str);
        a.a(str2);
        this.f8416c.a(str, str2);
    }

    public g(@NonNull e.a aVar, @Nullable String str, @Nullable s<String> sVar, @Nullable w<? super g> wVar, @Nullable d dVar, @Nullable HttpDataSource.d dVar2) {
        this.f8415b = (e.a) a.a(aVar);
        this.f8417d = str;
        this.e = sVar;
        this.f = wVar;
        this.g = dVar;
        this.h = dVar2;
        this.f8416c = new HttpDataSource.d();
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource
    public void a(String str) {
        a.a(str);
        this.f8416c.a(str);
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource, com.google.android.exoplayer2.upstream.h
    public long a(DataSpec dataSpec) throws HttpDataSource.HttpDataSourceException {
        this.i = dataSpec;
        long j = 0;
        this.p = 0L;
        this.o = 0L;
        try {
            this.j = this.f8415b.a(b(dataSpec)).b();
            this.k = this.j.Q().Q();
            int U = this.j.U();
            if (!this.j.Y()) {
                Map<String, List<String>> e = this.j.W().e();
                g();
                HttpDataSource.InvalidResponseCodeException invalidResponseCodeException = new HttpDataSource.InvalidResponseCodeException(U, e, dataSpec);
                if (U == 416) {
                    invalidResponseCodeException.initCause(new DataSourceException(0));
                }
                throw invalidResponseCodeException;
            }
            x U2 = this.j.Q().U();
            String xVar = U2 != null ? U2.toString() : null;
            s<String> sVar = this.e;
            if (sVar == null || sVar.a(xVar)) {
                if (U == 200) {
                    long j2 = dataSpec.f5503d;
                    if (j2 != 0) {
                        j = j2;
                    }
                }
                this.m = j;
                long j3 = dataSpec.e;
                long j4 = -1;
                if (j3 != -1) {
                    this.n = j3;
                } else {
                    long T = this.j.Q().T();
                    if (T != -1) {
                        j4 = T - this.m;
                    }
                    this.n = j4;
                }
                this.l = true;
                w<? super g> wVar = this.f;
                if (wVar != null) {
                    wVar.a((w<? super g>) this, dataSpec);
                }
                return this.n;
            }
            g();
            throw new HttpDataSource.InvalidContentTypeException(xVar, dataSpec);
        } catch (IOException e2) {
            throw new HttpDataSource.HttpDataSourceException("Unable to connect to " + dataSpec.f5500a.toString(), e2, dataSpec, 1);
        }
    }

    private int a(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.n;
        if (j != -1) {
            long j2 = j - this.p;
            if (j2 == 0) {
                return -1;
            }
            i2 = (int) Math.min(i2, j2);
        }
        int read = this.k.read(bArr, i, i2);
        if (read != -1) {
            this.p += read;
            w<? super g> wVar = this.f;
            if (wVar != null) {
                wVar.a((w<? super g>) this, read);
            }
            return read;
        } else if (this.n == -1) {
            return -1;
        } else {
            throw new EOFException();
        }
    }
}
