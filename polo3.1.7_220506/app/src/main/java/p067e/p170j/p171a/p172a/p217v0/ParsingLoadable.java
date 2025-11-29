package p067e.p170j.p171a.p172a.p217v0;

import android.net.Uri;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.upstream.Loader;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.v0.x */
/* loaded from: classes.dex */
public final class ParsingLoadable<T> implements Loader.AbstractC1513e {

    /* renamed from: a */
    public final DataSpec f16368a;

    /* renamed from: b */
    public final int f16369b;

    /* renamed from: c */
    public final StatsDataSource f16370c;

    /* renamed from: d */
    public final AbstractC4630a<? extends T> f16371d;
    @Nullable

    /* renamed from: e */
    public volatile T f16372e;

    /* compiled from: ParsingLoadable.java */
    /* renamed from: e.j.a.a.v0.x$a */
    /* loaded from: classes.dex */
    public interface AbstractC4630a<T> {
        /* renamed from: a */
        T mo6405a(Uri uri, InputStream inputStream) throws IOException;
    }

    public ParsingLoadable(AbstractC4625j jVar, Uri uri, int i, AbstractC4630a<? extends T> aVar) {
        this(jVar, new DataSpec(uri, 3), i, aVar);
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC1513e
    /* renamed from: a */
    public final void mo6411a() throws IOException {
        this.f16370c.m6401f();
        DataSourceInputStream kVar = new DataSourceInputStream(this.f16370c, this.f16368a);
        try {
            kVar.m6463b();
            Uri b = this.f16370c.mo6397b();
            Assertions.m6345a(b);
            this.f16372e = (T) this.f16371d.mo6405a(b, kVar);
        } finally {
            C4643i0.m6266a((Closeable) kVar);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC1513e
    /* renamed from: b */
    public final void mo6410b() {
    }

    /* renamed from: c */
    public long m6409c() {
        return this.f16370c.m6404c();
    }

    /* renamed from: d */
    public Map<String, List<String>> m6408d() {
        return this.f16370c.m6402e();
    }

    @Nullable
    /* renamed from: e */
    public final T m6407e() {
        return this.f16372e;
    }

    /* renamed from: f */
    public Uri m6406f() {
        return this.f16370c.m6403d();
    }

    public ParsingLoadable(AbstractC4625j jVar, DataSpec lVar, int i, AbstractC4630a<? extends T> aVar) {
        this.f16370c = new StatsDataSource(jVar);
        this.f16368a = lVar;
        this.f16369b = i;
        this.f16371d = aVar;
    }
}
