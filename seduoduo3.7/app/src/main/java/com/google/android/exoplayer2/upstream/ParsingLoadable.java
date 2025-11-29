package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class ParsingLoadable<T> implements Loader.Loadable {

    /* renamed from: a */
    public final long f19248a;

    /* renamed from: b */
    public final DataSpec f19249b;

    /* renamed from: c */
    public final int f19250c;

    /* renamed from: d */
    public final StatsDataSource f19251d;

    /* renamed from: e */
    public final Parser<? extends T> f19252e;
    @Nullable

    /* renamed from: f */
    public volatile T f19253f;

    /* loaded from: classes.dex */
    public interface Parser<T> {
        /* renamed from: a */
        T mo12153a(Uri uri, InputStream inputStream) throws IOException;
    }

    public ParsingLoadable(DataSource dataSource, Uri uri, int i, Parser<? extends T> parser) {
        this(dataSource, new DataSpec.Builder().m26005a(uri).m26007a(1).m26008a(), i, parser);
    }

    /* renamed from: a */
    public static <T> T m25916a(DataSource dataSource, Parser<? extends T> parser, DataSpec dataSpec, int i) throws IOException {
        ParsingLoadable parsingLoadable = new ParsingLoadable(dataSource, dataSpec, i, parser);
        parsingLoadable.mo25426a();
        T t = (T) parsingLoadable.m25913e();
        Assertions.m25717a(t);
        return t;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
    /* renamed from: b */
    public final void mo25425b() {
    }

    /* renamed from: c */
    public long m25915c() {
        return this.f19251d.m25909e();
    }

    /* renamed from: d */
    public Map<String, List<String>> m25914d() {
        return this.f19251d.m25907g();
    }

    @Nullable
    /* renamed from: e */
    public final T m25913e() {
        return this.f19253f;
    }

    /* renamed from: f */
    public Uri m25912f() {
        return this.f19251d.m25908f();
    }

    public ParsingLoadable(DataSource dataSource, DataSpec dataSpec, int i, Parser<? extends T> parser) {
        this.f19251d = new StatsDataSource(dataSource);
        this.f19249b = dataSpec;
        this.f19250c = i;
        this.f19252e = parser;
        this.f19248a = LoadEventInfo.m28208a();
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
    /* renamed from: a */
    public final void mo25426a() throws IOException {
        this.f19251d.m25906h();
        DataSourceInputStream dataSourceInputStream = new DataSourceInputStream(this.f19251d, this.f19249b);
        try {
            dataSourceInputStream.open();
            Uri uri = this.f19251d.getUri();
            Assertions.m25717a(uri);
            this.f19253f = this.f19252e.mo12153a(uri, dataSourceInputStream);
        } finally {
            Util.m25338a((Closeable) dataSourceInputStream);
        }
    }
}
