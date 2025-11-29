package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.util.C6812ad;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.google.android.exoplayer2.upstream.t */
/* loaded from: classes4.dex */
public final class C6800t<T> implements Loader.AbstractC6741c {

    /* renamed from: a */
    public final C6785j f22439a;

    /* renamed from: b */
    public final int f22440b;

    /* renamed from: c */
    private final AbstractC6782h f22441c;

    /* renamed from: d */
    private final AbstractC6801a<? extends T> f22442d;

    /* renamed from: e */
    private volatile T f22443e;

    /* renamed from: f */
    private volatile long f22444f;

    /* renamed from: com.google.android.exoplayer2.upstream.t$a */
    /* loaded from: classes4.dex */
    public interface AbstractC6801a<T> {
        /* renamed from: b */
        T mo47853b(Uri uri, InputStream inputStream) throws IOException;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC6741c
    /* renamed from: a */
    public final void mo47858a() {
    }

    /* renamed from: a */
    public static <T> T m47857a(AbstractC6782h hVar, AbstractC6801a<? extends T> aVar, Uri uri) throws IOException {
        C6800t tVar = new C6800t(hVar, uri, 0, aVar);
        tVar.mo47856b();
        return (T) tVar.m47855c();
    }

    public C6800t(AbstractC6782h hVar, Uri uri, int i, AbstractC6801a<? extends T> aVar) {
        this(hVar, new C6785j(uri, 3), i, aVar);
    }

    public C6800t(AbstractC6782h hVar, C6785j jVar, int i, AbstractC6801a<? extends T> aVar) {
        this.f22441c = hVar;
        this.f22439a = jVar;
        this.f22440b = i;
        this.f22442d = aVar;
    }

    /* renamed from: c */
    public final T m47855c() {
        return this.f22443e;
    }

    /* renamed from: d */
    public long m47854d() {
        return this.f22444f;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC6741c
    /* renamed from: b */
    public final void mo47856b() throws IOException {
        C6784i iVar = new C6784i(this.f22441c, this.f22439a);
        try {
            iVar.m47907b();
            this.f22443e = this.f22442d.mo47853b(this.f22441c.mo47847b(), iVar);
        } finally {
            this.f22444f = iVar.m47908a();
            C6812ad.m47781a((Closeable) iVar);
        }
    }
}
