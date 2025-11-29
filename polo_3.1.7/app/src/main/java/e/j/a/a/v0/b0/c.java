package e.j.a.a.v0.b0;

import android.net.Uri;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.cache.Cache;
import e.j.a.a.v0.a0;
import e.j.a.a.v0.h;
import e.j.a.a.v0.j;
import e.j.a.a.v0.l;
import e.j.a.a.v0.z;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: CacheDataSource.java */
/* loaded from: classes.dex */
public final class c implements j {

    /* renamed from: a  reason: collision with root package name */
    public final Cache f10679a;

    /* renamed from: b  reason: collision with root package name */
    public final j f10680b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    public final j f10681c;

    /* renamed from: d  reason: collision with root package name */
    public final j f10682d;

    /* renamed from: e  reason: collision with root package name */
    public final f f10683e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    public final a f10684f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f10685g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f10686h;

    /* renamed from: i  reason: collision with root package name */
    public final boolean f10687i;
    @Nullable
    public j j;
    public boolean k;
    @Nullable
    public Uri l;
    @Nullable
    public Uri m;
    public int n;
    public int o;
    @Nullable
    public String p;
    public long q;
    public long r;
    @Nullable
    public g s;
    public boolean t;
    public boolean u;
    public long v;
    public long w;

    /* compiled from: CacheDataSource.java */
    /* loaded from: classes.dex */
    public interface a {
        void a(int i2);

        void a(long j, long j2);
    }

    public c(Cache cache, j jVar, j jVar2, h hVar, int i2, @Nullable a aVar) {
        this(cache, jVar, jVar2, hVar, i2, aVar, null);
    }

    @Override // e.j.a.a.v0.j
    public void a(a0 a0Var) {
        this.f10680b.a(a0Var);
        this.f10682d.a(a0Var);
    }

    @Override // e.j.a.a.v0.j
    @Nullable
    public Uri b() {
        return this.m;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [e.j.a.a.v0.j, e.j.a.a.v0.b0.g] */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c() throws java.io.IOException {
        /*
            r4 = this;
            e.j.a.a.v0.j r0 = r4.j
            if (r0 != 0) goto L_0x0005
            return
        L_0x0005:
            r1 = 0
            r2 = 0
            r0.close()     // Catch: all -> 0x001a
            r4.j = r2
            r4.k = r1
            e.j.a.a.v0.b0.g r0 = r4.s
            if (r0 == 0) goto L_0x0019
            com.google.android.exoplayer2.upstream.cache.Cache r1 = r4.f10679a
            r1.b(r0)
            r4.s = r2
        L_0x0019:
            return
        L_0x001a:
            r0 = move-exception
            r4.j = r2
            r4.k = r1
            e.j.a.a.v0.b0.g r1 = r4.s
            if (r1 == 0) goto L_0x002a
            com.google.android.exoplayer2.upstream.cache.Cache r3 = r4.f10679a
            r3.b(r1)
            r4.s = r2
        L_0x002a:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j.a.a.v0.b0.c.c():void");
    }

    @Override // e.j.a.a.v0.j
    public void close() throws IOException {
        this.l = null;
        this.m = null;
        this.n = 1;
        h();
        try {
            c();
        } catch (IOException e2) {
            a(e2);
            throw e2;
        }
    }

    public final boolean d() {
        return this.j == this.f10682d;
    }

    public final boolean e() {
        return this.j == this.f10680b;
    }

    public final boolean f() {
        return !e();
    }

    public final boolean g() {
        return this.j == this.f10681c;
    }

    public final void h() {
        a aVar = this.f10684f;
        if (aVar != null && this.v > 0) {
            aVar.a(this.f10679a.b(), this.v);
            this.v = 0L;
        }
    }

    public final void i() throws IOException {
        this.r = 0L;
        if (g()) {
            this.f10679a.a(this.p, this.q);
        }
    }

    @Override // e.j.a.a.v0.j
    public int read(byte[] bArr, int i2, int i3) throws IOException {
        if (i3 == 0) {
            return 0;
        }
        if (this.r == 0) {
            return -1;
        }
        try {
            if (this.q >= this.w) {
                a(true);
            }
            int read = this.j.read(bArr, i2, i3);
            if (read != -1) {
                if (e()) {
                    this.v += read;
                }
                long j = read;
                this.q += j;
                if (this.r != -1) {
                    this.r -= j;
                }
            } else if (this.k) {
                i();
            } else {
                if (this.r <= 0) {
                    if (this.r == -1) {
                    }
                }
                c();
                a(false);
                return read(bArr, i2, i3);
            }
            return read;
        } catch (IOException e2) {
            if (!this.k || !b(e2)) {
                a(e2);
                throw e2;
            }
            i();
            return -1;
        }
    }

    public c(Cache cache, j jVar, j jVar2, h hVar, int i2, @Nullable a aVar, @Nullable f fVar) {
        this.f10679a = cache;
        this.f10680b = jVar2;
        this.f10683e = fVar == null ? h.f10700a : fVar;
        boolean z = false;
        this.f10685g = (i2 & 1) != 0;
        this.f10686h = (i2 & 2) != 0;
        this.f10687i = (i2 & 4) != 0 ? true : z;
        this.f10682d = jVar;
        if (hVar != null) {
            this.f10681c = new z(jVar, hVar);
        } else {
            this.f10681c = null;
        }
        this.f10684f = aVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
        r1 = r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean b(java.io.IOException r1) {
        /*
        L_0x0000:
            if (r1 == 0) goto L_0x0014
            boolean r0 = r1 instanceof com.google.android.exoplayer2.upstream.DataSourceException
            if (r0 == 0) goto L_0x000f
            r0 = r1
            com.google.android.exoplayer2.upstream.DataSourceException r0 = (com.google.android.exoplayer2.upstream.DataSourceException) r0
            int r0 = r0.reason
            if (r0 != 0) goto L_0x000f
            r1 = 1
            return r1
        L_0x000f:
            java.lang.Throwable r1 = r1.getCause()
            goto L_0x0000
        L_0x0014:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j.a.a.v0.b0.c.b(java.io.IOException):boolean");
    }

    @Override // e.j.a.a.v0.j
    public long a(l lVar) throws IOException {
        try {
            this.p = this.f10683e.a(lVar);
            this.l = lVar.f10750a;
            this.m = a(this.f10679a, this.p, this.l);
            this.n = lVar.f10751b;
            this.o = lVar.f10757h;
            this.q = lVar.f10754e;
            int b2 = b(lVar);
            this.u = b2 != -1;
            if (this.u) {
                a(b2);
            }
            if (lVar.f10755f == -1 && !this.u) {
                this.r = this.f10679a.b(this.p);
                if (this.r != -1) {
                    this.r -= lVar.f10754e;
                    if (this.r <= 0) {
                        throw new DataSourceException(0);
                    }
                }
                a(false);
                return this.r;
            }
            this.r = lVar.f10755f;
            a(false);
            return this.r;
        } catch (IOException e2) {
            a(e2);
            throw e2;
        }
    }

    public final int b(l lVar) {
        if (!this.f10686h || !this.t) {
            return (!this.f10687i || lVar.f10755f != -1) ? -1 : 1;
        }
        return 0;
    }

    @Override // e.j.a.a.v0.j
    public Map<String, List<String>> a() {
        if (f()) {
            return this.f10682d.a();
        }
        return Collections.emptyMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(boolean r20) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 336
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j.a.a.v0.b0.c.a(boolean):void");
    }

    public static Uri a(Cache cache, String str, Uri uri) {
        Uri b2 = l.b(cache.a(str));
        return b2 == null ? uri : b2;
    }

    public final void a(IOException iOException) {
        if (e() || (iOException instanceof Cache.CacheException)) {
            this.t = true;
        }
    }

    public final void a(int i2) {
        a aVar = this.f10684f;
        if (aVar != null) {
            aVar.a(i2);
        }
    }
}
