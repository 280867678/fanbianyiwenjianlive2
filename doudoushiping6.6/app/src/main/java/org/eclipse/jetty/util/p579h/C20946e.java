package org.eclipse.jetty.util.p579h;

import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.util.h.e */
/* loaded from: classes.dex */
public class C20946e {

    /* renamed from: a */
    private static final AbstractC20904e f65260a = C20902d.m3444a(C20946e.class);

    /* renamed from: b */
    private Object f65261b;

    /* renamed from: c */
    private long f65262c;

    /* renamed from: d */
    private volatile long f65263d;

    /* renamed from: e */
    private C20947a f65264e;

    public C20946e() {
        this.f65263d = System.currentTimeMillis();
        this.f65264e = new C20947a();
        this.f65261b = new Object();
        this.f65264e.f65267e = this;
    }

    public C20946e(Object obj) {
        this.f65263d = System.currentTimeMillis();
        this.f65264e = new C20947a();
        this.f65261b = obj;
        this.f65264e.f65267e = this;
    }

    /* renamed from: a */
    public long m3139a() {
        return this.f65262c;
    }

    /* renamed from: a */
    public void m3138a(long j) {
        this.f65262c = j;
    }

    /* renamed from: b */
    public long m3134b() {
        long currentTimeMillis = System.currentTimeMillis();
        this.f65263d = currentTimeMillis;
        return currentTimeMillis;
    }

    /* renamed from: c */
    public long m3131c() {
        return this.f65263d;
    }

    /* renamed from: b */
    public void m3133b(long j) {
        this.f65263d = j;
    }

    /* renamed from: d */
    public C20947a m3129d() {
        synchronized (this.f65261b) {
            long j = this.f65263d - this.f65262c;
            if (this.f65264e.f65265c == this.f65264e) {
                return null;
            }
            C20947a aVar = this.f65264e.f65265c;
            if (aVar.f65269g > j) {
                return null;
            }
            aVar.m3111i();
            aVar.f65270h = true;
            return aVar;
        }
    }

    /* renamed from: e */
    public void m3128e() {
        C20947a aVar;
        long j = this.f65263d - this.f65262c;
        while (true) {
            try {
                synchronized (this.f65261b) {
                    aVar = this.f65264e.f65265c;
                    if (aVar != this.f65264e && aVar.f65269g <= j) {
                        aVar.m3111i();
                        aVar.f65270h = true;
                        aVar.m3112h();
                    }
                    return;
                }
                aVar.mo3124a();
            } catch (Throwable th) {
                f65260a.mo3415a(C20902d.f65082a, th);
            }
        }
    }

    /* renamed from: c */
    public void m3130c(long j) {
        this.f65263d = j;
        m3128e();
    }

    /* renamed from: a */
    public void m3137a(C20947a aVar) {
        m3136a(aVar, 0L);
    }

    /* renamed from: a */
    public void m3136a(C20947a aVar, long j) {
        synchronized (this.f65261b) {
            if (aVar.f65269g != 0) {
                aVar.m3111i();
                aVar.f65269g = 0L;
            }
            aVar.f65267e = this;
            aVar.f65270h = false;
            aVar.f65268f = j;
            aVar.f65269g = this.f65263d + j;
            C20947a aVar2 = this.f65264e.f65266d;
            while (aVar2 != this.f65264e && aVar2.f65269g > aVar.f65269g) {
                aVar2 = aVar2.f65266d;
            }
            aVar2.m3118b(aVar);
        }
    }

    /* renamed from: f */
    public void m3127f() {
        synchronized (this.f65261b) {
            C20947a aVar = this.f65264e;
            C20947a aVar2 = this.f65264e;
            C20947a aVar3 = this.f65264e;
            aVar2.f65266d = aVar3;
            aVar.f65265c = aVar3;
        }
    }

    /* renamed from: g */
    public boolean m3126g() {
        boolean z;
        synchronized (this.f65261b) {
            z = this.f65264e.f65265c == this.f65264e;
        }
        return z;
    }

    /* renamed from: h */
    public long m3125h() {
        synchronized (this.f65261b) {
            if (this.f65264e.f65265c == this.f65264e) {
                return -1L;
            }
            long j = (this.f65262c + this.f65264e.f65265c.f65269g) - this.f65263d;
            if (j < 0) {
                j = 0;
            }
            return j;
        }
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(super.toString());
        for (C20947a aVar = this.f65264e.f65265c; aVar != this.f65264e; aVar = aVar.f65265c) {
            stringBuffer.append("-->");
            stringBuffer.append(aVar);
        }
        return stringBuffer.toString();
    }

    /* renamed from: org.eclipse.jetty.util.h.e$a */
    /* loaded from: classes.dex */
    public static class C20947a {

        /* renamed from: e */
        C20946e f65267e;

        /* renamed from: f */
        long f65268f;

        /* renamed from: g */
        long f65269g = 0;

        /* renamed from: h */
        boolean f65270h = false;

        /* renamed from: d */
        C20947a f65266d = this;

        /* renamed from: c */
        C20947a f65265c = this;

        /* renamed from: a */
        public void mo3124a() {
        }

        /* renamed from: h */
        protected void m3112h() {
        }

        /* renamed from: b */
        public long m3119b() {
            return this.f65269g;
        }

        /* renamed from: c */
        public long m3117c() {
            C20946e eVar = this.f65267e;
            if (eVar != null) {
                long j = eVar.f65263d;
                if (j != 0) {
                    long j2 = this.f65269g;
                    if (j2 != 0) {
                        return j - j2;
                    }
                }
            }
            return 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public void m3111i() {
            C20947a aVar = this.f65265c;
            aVar.f65266d = this.f65266d;
            this.f65266d.f65265c = aVar;
            this.f65266d = this;
            this.f65265c = this;
            this.f65270h = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void m3118b(C20947a aVar) {
            C20947a aVar2 = this.f65265c;
            aVar2.f65266d = aVar;
            this.f65265c = aVar;
            this.f65265c.f65265c = aVar2;
            this.f65265c.f65266d = this;
        }

        /* renamed from: a */
        public void m3121a(C20946e eVar) {
            eVar.m3137a(this);
        }

        /* renamed from: a */
        public void m3120a(C20946e eVar, long j) {
            eVar.m3136a(this, j);
        }

        /* renamed from: d */
        public void m3116d() {
            C20946e eVar = this.f65267e;
            if (eVar != null) {
                eVar.m3136a(this, this.f65268f);
            }
        }

        /* renamed from: e */
        public void m3115e() {
            C20946e eVar = this.f65267e;
            if (eVar != null) {
                synchronized (eVar.f65261b) {
                    m3111i();
                    this.f65269g = 0L;
                }
            }
        }

        /* renamed from: f */
        public boolean m3114f() {
            return this.f65270h;
        }

        /* renamed from: g */
        public boolean m3113g() {
            return this.f65265c != this;
        }
    }
}
