package com.danikula.videocache.p155g;

import android.text.TextUtils;
import com.alipay.sdk.util.C2794j;
import com.danikula.videocache.AbstractC4480s;
import com.danikula.videocache.C4475o;
import com.danikula.videocache.C4479q;
import com.danikula.videocache.C4481t;
import com.danikula.videocache.InterruptedProxyCacheException;
import com.danikula.videocache.ProxyCacheException;
import com.danikula.videocache.p152d.AbstractC4441b;
import com.danikula.videocache.p154f.C4446a;
import com.danikula.videocache.p156h.AbstractC4460c;
import com.danikula.videocache.p156h.C4461d;
import com.google.android.exoplayer2.upstream.cache.CacheDataSink;
import com.google.android.exoplayer2.util.C6828n;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import okhttp3.AbstractC19999e;
import okhttp3.C19977ad;
import p026c.p027a.C1002b;

/* renamed from: com.danikula.videocache.g.d */
/* loaded from: classes2.dex */
public class C4454d implements AbstractC4480s {

    /* renamed from: b */
    private static final String f12987b = "d";

    /* renamed from: a */
    public final AbstractC4460c f12988a;

    /* renamed from: c */
    private AbstractC4441b f12989c;

    /* renamed from: d */
    private C4481t f12990d;

    /* renamed from: e */
    private AbstractC19999e f12991e;

    /* renamed from: f */
    private InputStream f12992f;

    /* renamed from: g */
    private boolean f12993g;

    public C4454d(String str) {
        this(str, C4461d.m55687a());
    }

    public C4454d(String str, AbstractC4460c cVar) {
        this.f12991e = null;
        this.f12988a = (AbstractC4460c) C4475o.m55617a(cVar);
        C4481t a = cVar.mo55691a(str);
        this.f12990d = a == null ? new C4481t(str, -2147483648L, System.currentTimeMillis(), C4479q.m55595a(str)) : a;
    }

    public C4454d(String str, AbstractC4460c cVar, AbstractC4441b bVar) {
        this.f12991e = null;
        this.f12988a = (AbstractC4460c) C4475o.m55617a(cVar);
        this.f12989c = (AbstractC4441b) C4475o.m55617a(bVar);
        C4481t a = cVar.mo55691a(str);
        this.f12990d = a == null ? new C4481t(str, -2147483648L, System.currentTimeMillis(), C4479q.m55595a(str)) : a;
    }

    public C4454d(C4454d dVar) {
        this.f12991e = null;
        this.f12990d = dVar.f12990d;
        this.f12988a = dVar.f12988a;
    }

    @Override // com.danikula.videocache.AbstractC4480s
    /* renamed from: a */
    public synchronized long mo55588a() throws ProxyCacheException {
        if (this.f12990d.f13088b == -2147483648L) {
            m55716f();
        }
        return this.f12990d.f13088b;
    }

    @Override // com.danikula.videocache.AbstractC4480s
    /* renamed from: a */
    public void mo55587a(long j) throws ProxyCacheException {
        try {
            C1002b.AbstractC1005b a = C1002b.m70391a("TTT");
            a.mo70352c("offset:" + j + " url:" + m55718d(), new Object[0]);
            C19977ad a2 = m55723a(j, -1);
            String b = a2.m8537b("Content-Type");
            this.f12992f = new BufferedInputStream(a2.m8531h().m8499d(), CacheDataSink.f22217a);
            this.f12990d = new C4481t(this.f12990d.f13087a, m55721a(a2, j, a2.m8536c()), System.currentTimeMillis(), b);
            this.f12988a.mo55690a(this.f12990d.f13087a, this.f12990d);
        } catch (IOException e) {
            e.printStackTrace();
            throw new ProxyCacheException("Error opening okHttpClient for " + this.f12990d.f13087a + " with offset " + j, e);
        }
    }

    /* renamed from: a */
    private long m55721a(C19977ad adVar, long j, int i) throws IOException {
        long a = m55722a(adVar);
        return i == 200 ? a : i == 206 ? a + j : this.f12990d.f13088b;
    }

    /* renamed from: a */
    private long m55722a(C19977ad adVar) {
        String b = adVar.m8537b("Content-Length");
        adVar.m8537b("Content-Encoding");
        if (b == null) {
            this.f12993g = true;
        }
        if (b == null) {
            return -1L;
        }
        return Long.parseLong(b);
    }

    @Override // com.danikula.videocache.AbstractC4480s
    /* renamed from: b */
    public void mo55585b() throws ProxyCacheException {
        AbstractC19999e eVar = this.f12991e;
        if (eVar != null) {
            try {
                eVar.mo8428c();
            } catch (Exception e) {
                e.printStackTrace();
                C4446a.m55760b("OkHttpUrlSource close requestCall.cancel", e);
            }
        }
        InputStream inputStream = this.f12992f;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e2) {
                e2.printStackTrace();
                C4446a.m55760b("OkHttpUrlSource close inputStream.close()", e2);
            }
        }
    }

    @Override // com.danikula.videocache.AbstractC4480s
    /* renamed from: a */
    public int mo55586a(byte[] bArr) throws ProxyCacheException {
        InputStream inputStream = this.f12992f;
        if (inputStream != null) {
            try {
                return inputStream.read(bArr, 0, bArr.length);
            } catch (InterruptedIOException e) {
                throw new InterruptedProxyCacheException("Reading source " + this.f12990d.f13087a + " is interrupted", e);
            } catch (IOException e2) {
                throw new ProxyCacheException("Error reading data from " + this.f12990d.f13087a, e2);
            }
        } else {
            throw new ProxyCacheException("Error reading data from " + this.f12990d.f13087a + ": okHttpClient is absent!");
        }
    }

    /* renamed from: f */
    private void m55716f() throws ProxyCacheException {
        Throwable th;
        AbstractC19999e eVar;
        AbstractC19999e eVar2;
        IOException e;
        C19977ad adVar;
        try {
            try {
                C1002b.m70391a("TTT").mo70352c("fetchContentInfo: url:" + m55718d(), new Object[0]);
                adVar = m55724a(20000);
            } catch (Throwable th2) {
                th = th2;
                C4479q.m55596a((Closeable) null);
                if (!(0 == 0 || (eVar = this.f12991e) == null)) {
                    eVar.mo8428c();
                }
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
            adVar = null;
        } catch (Throwable th3) {
            th = th3;
            C4479q.m55596a((Closeable) null);
            if (0 == 0) {
                eVar.mo8428c();
            }
            throw th;
        }
        if (adVar != null) {
            try {
            } catch (IOException e3) {
                e = e3;
                e.printStackTrace();
                C4479q.m55596a((Closeable) null);
                if (adVar == null || (eVar2 = this.f12991e) == null) {
                    return;
                }
                eVar2.mo8428c();
                return;
            }
            if (adVar.m8535d()) {
                long a = m55722a(adVar);
                String a2 = adVar.m8539a("Content-Type", C6828n.f22550Q);
                InputStream d = adVar.m8531h().m8499d();
                this.f12990d = new C4481t(this.f12990d.f13087a, a, System.currentTimeMillis(), a2);
                this.f12988a.mo55690a(this.f12990d.f13087a, this.f12990d);
                C4479q.m55596a(d);
                if (adVar == null || (eVar2 = this.f12991e) == null) {
                    return;
                }
                eVar2.mo8428c();
                return;
            }
        }
        throw new ProxyCacheException("Fail to fetchContentInfo: " + this.f12990d.f13087a);
    }

    /* renamed from: a */
    private C19977ad m55724a(int i) throws IOException, ProxyCacheException {
        return C4451c.m55734a().m55726b(this.f12990d.f13087a);
    }

    /* renamed from: a */
    private C19977ad m55723a(long j, int i) throws IOException, ProxyCacheException {
        this.f12991e = C4451c.m55734a().m55732a(this.f12990d.f13087a, j);
        return this.f12991e.mo8429b();
    }

    /* renamed from: c */
    public synchronized String m55719c() throws ProxyCacheException {
        if (TextUtils.isEmpty(this.f12990d.f13090d)) {
            m55716f();
        }
        return this.f12990d.f13090d;
    }

    /* renamed from: d */
    public String m55718d() {
        return this.f12990d.f13087a;
    }

    public String toString() {
        return "OkHttpUrlSource{sourceInfo='" + this.f12990d + C2794j.f5766d;
    }

    /* renamed from: e */
    public boolean m55717e() {
        return this.f12993g;
    }

    /* renamed from: a */
    public void m55720a(boolean z) {
        this.f12993g = z;
    }
}
