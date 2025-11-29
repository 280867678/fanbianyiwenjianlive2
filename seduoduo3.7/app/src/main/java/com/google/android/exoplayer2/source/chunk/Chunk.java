package com.google.android.exoplayer2.source.chunk;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.StatsDataSource;
import com.google.android.exoplayer2.util.Assertions;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class Chunk implements Loader.Loadable {

    /* renamed from: a */
    public final long f16948a = LoadEventInfo.m28208a();

    /* renamed from: b */
    public final DataSpec f16949b;

    /* renamed from: c */
    public final int f16950c;

    /* renamed from: d */
    public final Format f16951d;

    /* renamed from: e */
    public final int f16952e;
    @Nullable

    /* renamed from: f */
    public final Object f16953f;

    /* renamed from: g */
    public final long f16954g;

    /* renamed from: h */
    public final long f16955h;

    /* renamed from: i */
    public final StatsDataSource f16956i;

    public Chunk(DataSource dataSource, DataSpec dataSpec, int i, Format format, int i2, @Nullable Object obj, long j, long j2) {
        this.f16956i = new StatsDataSource(dataSource);
        Assertions.m25717a(dataSpec);
        this.f16949b = dataSpec;
        this.f16950c = i;
        this.f16951d = format;
        this.f16952e = i2;
        this.f16953f = obj;
        this.f16954g = j;
        this.f16955h = j2;
    }

    /* renamed from: c */
    public final long m27904c() {
        return this.f16956i.m25909e();
    }

    /* renamed from: d */
    public final long m27903d() {
        return this.f16955h - this.f16954g;
    }

    /* renamed from: e */
    public final Map<String, List<String>> m27902e() {
        return this.f16956i.m25907g();
    }

    /* renamed from: f */
    public final Uri m27901f() {
        return this.f16956i.m25908f();
    }
}
