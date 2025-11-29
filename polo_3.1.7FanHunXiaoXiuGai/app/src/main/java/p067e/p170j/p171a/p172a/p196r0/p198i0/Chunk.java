package p067e.p170j.p171a.p172a.p196r0.p198i0;

import android.net.Uri;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.upstream.Loader;
import java.util.List;
import java.util.Map;
import p067e.p170j.p171a.p172a.p217v0.AbstractC4625j;
import p067e.p170j.p171a.p172a.p217v0.DataSpec;
import p067e.p170j.p171a.p172a.p217v0.StatsDataSource;
import p067e.p170j.p171a.p172a.p219w0.Assertions;

/* renamed from: e.j.a.a.r0.i0.d */
/* loaded from: classes.dex */
public abstract class Chunk implements Loader.AbstractC1513e {

    /* renamed from: a */
    public final DataSpec f14980a;

    /* renamed from: b */
    public final int f14981b;

    /* renamed from: c */
    public final Format f14982c;

    /* renamed from: d */
    public final int f14983d;
    @Nullable

    /* renamed from: e */
    public final Object f14984e;

    /* renamed from: f */
    public final long f14985f;

    /* renamed from: g */
    public final long f14986g;

    /* renamed from: h */
    public final StatsDataSource f14987h;

    public Chunk(AbstractC4625j jVar, DataSpec lVar, int i, Format format, int i2, @Nullable Object obj, long j, long j2) {
        this.f14987h = new StatsDataSource(jVar);
        Assertions.m6345a(lVar);
        this.f14980a = lVar;
        this.f14981b = i;
        this.f14982c = format;
        this.f14983d = i2;
        this.f14984e = obj;
        this.f14985f = j;
        this.f14986g = j2;
    }

    /* renamed from: c */
    public final long m7565c() {
        return this.f14987h.m6404c();
    }

    /* renamed from: d */
    public final long m7564d() {
        return this.f14986g - this.f14985f;
    }

    /* renamed from: e */
    public final Map<String, List<String>> m7563e() {
        return this.f14987h.m6402e();
    }

    /* renamed from: f */
    public final Uri m7562f() {
        return this.f14987h.m6403d();
    }
}
