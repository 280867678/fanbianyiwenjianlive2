package com.google.android.exoplayer2.upstream.cache;

import android.net.Uri;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.upstream.AbstractC6780g;
import com.google.android.exoplayer2.upstream.AbstractC6782h;
import com.google.android.exoplayer2.upstream.C6785j;
import com.google.android.exoplayer2.upstream.C6804w;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.FileDataSource;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.util.C6808a;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* renamed from: com.google.android.exoplayer2.upstream.cache.b */
/* loaded from: classes4.dex */
public final class C6755b implements AbstractC6782h {

    /* renamed from: a */
    public static final long f22232a = 2097152;

    /* renamed from: b */
    public static final int f22233b = 1;

    /* renamed from: c */
    public static final int f22234c = 2;

    /* renamed from: d */
    public static final int f22235d = 4;

    /* renamed from: e */
    public static final int f22236e = 0;

    /* renamed from: f */
    public static final int f22237f = 1;

    /* renamed from: g */
    private static final int f22238g = -1;

    /* renamed from: h */
    private static final long f22239h = 102400;

    /* renamed from: A */
    private boolean f22240A;

    /* renamed from: B */
    private long f22241B;

    /* renamed from: C */
    private long f22242C;

    /* renamed from: i */
    private final Cache f22243i;

    /* renamed from: j */
    private final AbstractC6782h f22244j;

    /* renamed from: k */
    private final AbstractC6782h f22245k;

    /* renamed from: l */
    private final AbstractC6782h f22246l;
    @AbstractC0209ag

    /* renamed from: m */
    private final AbstractC6757b f22247m;

    /* renamed from: n */
    private final boolean f22248n;

    /* renamed from: o */
    private final boolean f22249o;

    /* renamed from: p */
    private final boolean f22250p;

    /* renamed from: q */
    private AbstractC6782h f22251q;

    /* renamed from: r */
    private boolean f22252r;

    /* renamed from: s */
    private Uri f22253s;

    /* renamed from: t */
    private Uri f22254t;

    /* renamed from: u */
    private int f22255u;

    /* renamed from: v */
    private String f22256v;

    /* renamed from: w */
    private long f22257w;

    /* renamed from: x */
    private long f22258x;

    /* renamed from: y */
    private C6761e f22259y;

    /* renamed from: z */
    private boolean f22260z;

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.upstream.cache.b$a */
    /* loaded from: classes3.dex */
    public @interface AbstractC6756a {
    }

    /* renamed from: com.google.android.exoplayer2.upstream.cache.b$b */
    /* loaded from: classes4.dex */
    public interface AbstractC6757b {
        /* renamed from: a */
        void m48037a(int i);

        /* renamed from: a */
        void m48036a(long j, long j2);
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.upstream.cache.b$c */
    /* loaded from: classes3.dex */
    public @interface AbstractC6758c {
    }

    public C6755b(Cache cache, AbstractC6782h hVar) {
        this(cache, hVar, 0, 2097152L);
    }

    public C6755b(Cache cache, AbstractC6782h hVar, int i) {
        this(cache, hVar, i, 2097152L);
    }

    public C6755b(Cache cache, AbstractC6782h hVar, int i, long j) {
        this(cache, hVar, new FileDataSource(), new CacheDataSink(cache, j), i, null);
    }

    public C6755b(Cache cache, AbstractC6782h hVar, AbstractC6782h hVar2, AbstractC6780g gVar, int i, @AbstractC0209ag AbstractC6757b bVar) {
        this.f22243i = cache;
        this.f22244j = hVar2;
        boolean z = false;
        this.f22248n = (i & 1) != 0;
        this.f22249o = (i & 2) != 0;
        this.f22250p = (i & 4) != 0 ? true : z;
        this.f22246l = hVar;
        if (gVar != null) {
            this.f22245k = new C6804w(hVar, gVar);
        } else {
            this.f22245k = null;
        }
        this.f22247m = bVar;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public long mo47849a(C6785j jVar) throws IOException {
        try {
            this.f22256v = C6762f.m48029a(jVar);
            this.f22253s = jVar.f22351c;
            this.f22254t = m48049a(this.f22243i, this.f22256v, this.f22253s);
            this.f22255u = jVar.f22357i;
            this.f22257w = jVar.f22354f;
            int b = m48046b(jVar);
            this.f22240A = b != -1;
            if (this.f22240A) {
                m48050a(b);
            }
            if (jVar.f22355g == -1 && !this.f22240A) {
                this.f22258x = this.f22243i.mo47937b(this.f22256v);
                if (this.f22258x != -1) {
                    this.f22258x -= jVar.f22354f;
                    if (this.f22258x <= 0) {
                        throw new DataSourceException(0);
                    }
                }
                m48047a(false);
                return this.f22258x;
            }
            this.f22258x = jVar.f22355g;
            m48047a(false);
            return this.f22258x;
        } catch (IOException e) {
            m48045b(e);
            throw e;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public int mo47848a(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        if (this.f22258x == 0) {
            return -1;
        }
        try {
            if (this.f22257w >= this.f22242C) {
                m48047a(true);
            }
            int a = this.f22251q.mo47848a(bArr, i, i2);
            if (a != -1) {
                if (m48041f()) {
                    this.f22241B += a;
                }
                long j = a;
                this.f22257w += j;
                if (this.f22258x != -1) {
                    this.f22258x -= j;
                }
            } else if (this.f22252r) {
                m48044c();
            } else {
                if (this.f22258x <= 0) {
                    if (this.f22258x == -1) {
                    }
                }
                m48039h();
                m48047a(false);
                return mo47848a(bArr, i, i2);
            }
            return a;
        } catch (IOException e) {
            if (!this.f22252r || !m48048a(e)) {
                m48045b(e);
                throw e;
            }
            m48044c();
            return -1;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: b */
    public Uri mo47847b() {
        return this.f22254t;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public void mo47850a() throws IOException {
        this.f22253s = null;
        this.f22254t = null;
        m48038i();
        try {
            m48039h();
        } catch (IOException e) {
            m48045b(e);
            throw e;
        }
    }

    /* renamed from: a */
    private void m48047a(boolean z) throws IOException {
        C6761e eVar;
        AbstractC6782h hVar;
        C6785j jVar;
        long j;
        if (this.f22240A) {
            eVar = null;
        } else if (this.f22248n) {
            try {
                eVar = this.f22243i.mo47946a(this.f22256v, this.f22257w);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException();
            }
        } else {
            eVar = this.f22243i.mo47936b(this.f22256v, this.f22257w);
        }
        if (eVar == null) {
            AbstractC6782h hVar2 = this.f22246l;
            jVar = new C6785j(this.f22253s, this.f22257w, this.f22258x, this.f22256v, this.f22255u);
            hVar = hVar2;
        } else if (eVar.f22270d) {
            Uri fromFile = Uri.fromFile(eVar.f22271e);
            long j2 = this.f22257w - eVar.f22268b;
            long j3 = eVar.f22269c - j2;
            long j4 = this.f22258x;
            if (j4 != -1) {
                j3 = Math.min(j3, j4);
            }
            C6785j jVar2 = new C6785j(fromFile, this.f22257w, j2, j3, this.f22256v, this.f22255u);
            hVar = this.f22244j;
            jVar = jVar2;
        } else {
            if (eVar.m48034a()) {
                j = this.f22258x;
            } else {
                j = eVar.f22269c;
                long j5 = this.f22258x;
                if (j5 != -1) {
                    j = Math.min(j, j5);
                }
            }
            jVar = new C6785j(this.f22253s, this.f22257w, j, this.f22256v, this.f22255u);
            hVar = this.f22245k;
            if (hVar == null) {
                hVar = this.f22246l;
                this.f22243i.mo47953a(eVar);
                eVar = null;
            }
        }
        this.f22242C = (this.f22240A || hVar != this.f22246l) ? Long.MAX_VALUE : this.f22257w + f22239h;
        if (z) {
            C6808a.m47822b(m48042e());
            if (hVar != this.f22246l) {
                try {
                    m48039h();
                } catch (Throwable th) {
                    if (eVar.m48032b()) {
                        this.f22243i.mo47953a(eVar);
                    }
                    throw th;
                }
            } else {
                return;
            }
        }
        if (eVar != null && eVar.m48032b()) {
            this.f22259y = eVar;
        }
        this.f22251q = hVar;
        this.f22252r = jVar.f22355g == -1;
        long a = hVar.mo47849a(jVar);
        C6770l lVar = new C6770l();
        if (this.f22252r && a != -1) {
            this.f22258x = a;
            C6769k.m47984a(lVar, this.f22257w + this.f22258x);
        }
        if (m48043d()) {
            this.f22254t = this.f22251q.mo47847b();
            if (true ^ this.f22253s.equals(this.f22254t)) {
                C6769k.m47983a(lVar, this.f22254t);
            } else {
                C6769k.m47981b(lVar);
            }
        }
        if (m48040g()) {
            this.f22243i.mo47943a(this.f22256v, lVar);
        }
    }

    /* renamed from: c */
    private void m48044c() throws IOException {
        this.f22258x = 0L;
        if (m48040g()) {
            this.f22243i.mo47929c(this.f22256v, this.f22257w);
        }
    }

    /* renamed from: a */
    private static Uri m48049a(Cache cache, String str, Uri uri) {
        Uri b = C6769k.m47982b(cache.mo47930c(str));
        return b == null ? uri : b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
        r1 = r1;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean m48048a(java.io.IOException r1) {
        /*
        L0:
            if (r1 == 0) goto L14
            boolean r0 = r1 instanceof com.google.android.exoplayer2.upstream.DataSourceException
            if (r0 == 0) goto Lf
            r0 = r1
            com.google.android.exoplayer2.upstream.DataSourceException r0 = (com.google.android.exoplayer2.upstream.DataSourceException) r0
            int r0 = r0.reason
            if (r0 != 0) goto Lf
            r1 = 1
            return r1
        Lf:
            java.lang.Throwable r1 = r1.getCause()
            goto L0
        L14:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.upstream.cache.C6755b.m48048a(java.io.IOException):boolean");
    }

    /* renamed from: d */
    private boolean m48043d() {
        return !m48041f();
    }

    /* renamed from: e */
    private boolean m48042e() {
        return this.f22251q == this.f22246l;
    }

    /* renamed from: f */
    private boolean m48041f() {
        return this.f22251q == this.f22244j;
    }

    /* renamed from: g */
    private boolean m48040g() {
        return this.f22251q == this.f22245k;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [com.google.android.exoplayer2.upstream.cache.e, com.google.android.exoplayer2.upstream.h] */
    /* renamed from: h */
    private void m48039h() throws IOException {
        AbstractC6782h hVar = this.f22251q;
        if (hVar != null) {
            try {
                hVar.mo47850a();
            } finally {
                this.f22251q = null;
                this.f22252r = false;
                C6761e eVar = this.f22259y;
                if (eVar != null) {
                    this.f22243i.mo47953a(eVar);
                    this.f22259y = null;
                }
            }
        }
    }

    /* renamed from: b */
    private void m48045b(IOException iOException) {
        if (m48041f() || (iOException instanceof Cache.CacheException)) {
            this.f22260z = true;
        }
    }

    /* renamed from: b */
    private int m48046b(C6785j jVar) {
        if (!this.f22249o || !this.f22260z) {
            return (!this.f22250p || jVar.f22355g != -1) ? -1 : 1;
        }
        return 0;
    }

    /* renamed from: a */
    private void m48050a(int i) {
        AbstractC6757b bVar = this.f22247m;
        if (bVar != null) {
            bVar.m48037a(i);
        }
    }

    /* renamed from: i */
    private void m48038i() {
        AbstractC6757b bVar = this.f22247m;
        if (bVar != null && this.f22241B > 0) {
            bVar.m48036a(this.f22243i.mo47933c(), this.f22241B);
            this.f22241B = 0L;
        }
    }
}
