package e.j.a.a.v0;

import android.net.Uri;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.upstream.Loader;
import e.j.a.a.w0.e;
import e.j.a.a.w0.i0;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

/* compiled from: ParsingLoadable.java */
/* loaded from: classes.dex */
public final class x<T> implements Loader.e {

    /* renamed from: a  reason: collision with root package name */
    public final l f10805a;

    /* renamed from: b  reason: collision with root package name */
    public final int f10806b;

    /* renamed from: c  reason: collision with root package name */
    public final y f10807c;

    /* renamed from: d  reason: collision with root package name */
    public final a<? extends T> f10808d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    public volatile T f10809e;

    /* compiled from: ParsingLoadable.java */
    /* loaded from: classes.dex */
    public interface a<T> {
        T a(Uri uri, InputStream inputStream) throws IOException;
    }

    public x(j jVar, Uri uri, int i2, a<? extends T> aVar) {
        this(jVar, new l(uri, 3), i2, aVar);
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public final void a() throws IOException {
        this.f10807c.f();
        k kVar = new k(this.f10807c, this.f10805a);
        try {
            kVar.b();
            Uri b2 = this.f10807c.b();
            e.a(b2);
            this.f10809e = (T) this.f10808d.a(b2, kVar);
        } finally {
            i0.a((Closeable) kVar);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public final void b() {
    }

    public long c() {
        return this.f10807c.c();
    }

    public Map<String, List<String>> d() {
        return this.f10807c.e();
    }

    @Nullable
    public final T e() {
        return this.f10809e;
    }

    public Uri f() {
        return this.f10807c.d();
    }

    public x(j jVar, l lVar, int i2, a<? extends T> aVar) {
        this.f10807c = new y(jVar);
        this.f10805a = lVar;
        this.f10806b = i2;
        this.f10808d = aVar;
    }
}
