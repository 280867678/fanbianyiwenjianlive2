package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.util.C2493ab;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.google.android.exoplayer2.upstream.s */
/* loaded from: classes.dex */
public final class ParsingLoadable<T> implements Loader.AbstractC2476c {

    /* renamed from: a */
    public final DataSpec f18290a;

    /* renamed from: b */
    public final int f18291b;

    /* renamed from: c */
    private final DataSource f18292c;

    /* renamed from: d */
    private final AbstractC2491a<? extends T> f18293d;

    /* renamed from: e */
    private volatile T f18294e;

    /* renamed from: f */
    private volatile long f18295f;

    /* compiled from: ParsingLoadable.java */
    /* renamed from: com.google.android.exoplayer2.upstream.s$a */
    /* loaded from: classes.dex */
    public interface AbstractC2491a<T> {
        /* renamed from: b */
        T mo20431b(Uri uri, InputStream inputStream) throws IOException;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC2476c
    /* renamed from: a */
    public final void mo20436a() {
    }

    /* renamed from: a */
    public static <T> T m20435a(DataSource hVar, AbstractC2491a<? extends T> aVar, Uri uri) throws IOException {
        ParsingLoadable sVar = new ParsingLoadable(hVar, uri, 0, aVar);
        sVar.mo20434b();
        return (T) sVar.m20433c();
    }

    public ParsingLoadable(DataSource hVar, Uri uri, int i, AbstractC2491a<? extends T> aVar) {
        this(hVar, new DataSpec(uri, 3), i, aVar);
    }

    public ParsingLoadable(DataSource hVar, DataSpec dataSpec, int i, AbstractC2491a<? extends T> aVar) {
        this.f18292c = hVar;
        this.f18290a = dataSpec;
        this.f18291b = i;
        this.f18293d = aVar;
    }

    /* renamed from: c */
    public final T m20433c() {
        return this.f18294e;
    }

    /* renamed from: d */
    public long m20432d() {
        return this.f18295f;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC2476c
    /* renamed from: b */
    public final void mo20434b() throws IOException {
        DataSourceInputStream iVar = new DataSourceInputStream(this.f18292c, this.f18290a);
        try {
            iVar.m20476b();
            this.f18294e = (T) this.f18293d.mo20431b(this.f18292c.mo9033b(), iVar);
        } finally {
            this.f18295f = iVar.m20477a();
            C2493ab.m20373a((Closeable) iVar);
        }
    }
}
