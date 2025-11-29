package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.util.C2855ab;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.google.android.exoplayer2.upstream.s */
/* loaded from: classes.dex */
public final class ParsingLoadable<T> implements Loader.AbstractC2838c {

    /* renamed from: a */
    public final DataSpec f20316a;

    /* renamed from: b */
    public final int f20317b;

    /* renamed from: c */
    private final DataSource f20318c;

    /* renamed from: d */
    private final AbstractC2853a<? extends T> f20319d;

    /* renamed from: e */
    private volatile T f20320e;

    /* renamed from: f */
    private volatile long f20321f;

    /* compiled from: ParsingLoadable.java */
    /* renamed from: com.google.android.exoplayer2.upstream.s$a */
    /* loaded from: classes.dex */
    public interface AbstractC2853a<T> {
        /* renamed from: b */
        T mo23016b(Uri uri, InputStream inputStream) throws IOException;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC2838c
    /* renamed from: a */
    public final void mo23021a() {
    }

    /* renamed from: a */
    public static <T> T m23020a(DataSource hVar, AbstractC2853a<? extends T> aVar, Uri uri) throws IOException {
        ParsingLoadable sVar = new ParsingLoadable(hVar, uri, 0, aVar);
        sVar.mo23019b();
        return (T) sVar.m23018c();
    }

    public ParsingLoadable(DataSource hVar, Uri uri, int i, AbstractC2853a<? extends T> aVar) {
        this(hVar, new DataSpec(uri, 3), i, aVar);
    }

    public ParsingLoadable(DataSource hVar, DataSpec dataSpec, int i, AbstractC2853a<? extends T> aVar) {
        this.f20318c = hVar;
        this.f20316a = dataSpec;
        this.f20317b = i;
        this.f20319d = aVar;
    }

    /* renamed from: c */
    public final T m23018c() {
        return this.f20320e;
    }

    /* renamed from: d */
    public long m23017d() {
        return this.f20321f;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC2838c
    /* renamed from: b */
    public final void mo23019b() throws IOException {
        DataSourceInputStream iVar = new DataSourceInputStream(this.f20318c, this.f20316a);
        try {
            iVar.m23061b();
            this.f20320e = (T) this.f20319d.mo23016b(this.f20318c.mo11330b(), iVar);
        } finally {
            this.f20321f = iVar.m23062a();
            C2855ab.m22958a((Closeable) iVar);
        }
    }
}
