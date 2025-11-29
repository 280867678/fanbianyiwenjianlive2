package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.util.b0;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: ParsingLoadable.java */
/* loaded from: classes.dex */
public final class s<T> implements Loader.c {

    /* renamed from: a  reason: collision with root package name */
    public final DataSpec f5596a;

    /* renamed from: b  reason: collision with root package name */
    public final int f5597b;

    /* renamed from: c  reason: collision with root package name */
    private final h f5598c;

    /* renamed from: d  reason: collision with root package name */
    private final a<? extends T> f5599d;
    private volatile T e;
    private volatile long f;

    /* compiled from: ParsingLoadable.java */
    /* loaded from: classes.dex */
    public interface a<T> {
        T a(Uri uri, InputStream inputStream) throws IOException;
    }

    public s(h hVar, Uri uri, int i, a<? extends T> aVar) {
        this(hVar, new DataSpec(uri, 3), i, aVar);
    }

    public static <T> T a(h hVar, a<? extends T> aVar, Uri uri) throws IOException {
        s sVar = new s(hVar, uri, 0, aVar);
        sVar.a();
        return (T) sVar.d();
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.c
    public final void b() {
    }

    public long c() {
        return this.f;
    }

    public final T d() {
        return this.e;
    }

    public s(h hVar, DataSpec dataSpec, int i, a<? extends T> aVar) {
        this.f5598c = hVar;
        this.f5596a = dataSpec;
        this.f5597b = i;
        this.f5599d = aVar;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.c
    public final void a() throws IOException {
        i iVar = new i(this.f5598c, this.f5596a);
        try {
            iVar.R();
            this.e = (T) this.f5599d.a(this.f5598c.c(), iVar);
        } finally {
            this.f = iVar.Q();
            b0.a((Closeable) iVar);
        }
    }
}
