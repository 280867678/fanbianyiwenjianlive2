package org.eclipse.jetty.server;

import com.tomatolive.library.utils.ConstantUtils;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Comparator;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.eclipse.jetty.http.AbstractC20535f;
import org.eclipse.jetty.http.C20538h;
import org.eclipse.jetty.http.C20560r;
import org.eclipse.jetty.p561io.AbstractC20592e;
import org.eclipse.jetty.p561io.C20599j;
import org.eclipse.jetty.p561io.C20613t;
import org.eclipse.jetty.p561io.p562a.C20565c;
import org.eclipse.jetty.p561io.p562a.C20566d;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;
import org.eclipse.jetty.util.p576e.AbstractC20925e;
import org.eclipse.jetty.util.p576e.AbstractC20927g;

/* renamed from: org.eclipse.jetty.server.u */
/* loaded from: classes.dex */
public class C20805u {

    /* renamed from: a */
    private static final AbstractC20904e f64772a = C20902d.m3444a(C20805u.class);

    /* renamed from: e */
    private final AbstractC20927g f64776e;

    /* renamed from: f */
    private final C20805u f64777f;

    /* renamed from: g */
    private final C20560r f64778g;

    /* renamed from: h */
    private final boolean f64779h;

    /* renamed from: i */
    private boolean f64780i;

    /* renamed from: j */
    private int f64781j = 4194304;

    /* renamed from: k */
    private int f64782k = 2048;

    /* renamed from: l */
    private int f64783l = 33554432;

    /* renamed from: b */
    private final ConcurrentMap<String, C20807a> f64773b = new ConcurrentHashMap();

    /* renamed from: c */
    private final AtomicInteger f64774c = new AtomicInteger();

    /* renamed from: d */
    private final AtomicInteger f64775d = new AtomicInteger();

    public C20805u(C20805u uVar, AbstractC20927g gVar, C20560r rVar, boolean z, boolean z2) {
        this.f64780i = true;
        this.f64776e = gVar;
        this.f64778g = rVar;
        this.f64777f = uVar;
        this.f64779h = z2;
        this.f64780i = z;
    }

    /* renamed from: a */
    public int m4094a() {
        return this.f64774c.get();
    }

    /* renamed from: b */
    public int m4087b() {
        return this.f64775d.get();
    }

    /* renamed from: c */
    public int m4083c() {
        return this.f64781j;
    }

    /* renamed from: a */
    public void m4093a(int i) {
        this.f64781j = i;
        m4072i();
    }

    /* renamed from: d */
    public int m4079d() {
        return this.f64783l;
    }

    /* renamed from: b */
    public void m4086b(int i) {
        this.f64783l = i;
        m4072i();
    }

    /* renamed from: e */
    public int m4077e() {
        return this.f64782k;
    }

    /* renamed from: c */
    public void m4082c(int i) {
        this.f64782k = i;
        m4072i();
    }

    /* renamed from: f */
    public boolean m4075f() {
        return this.f64780i;
    }

    /* renamed from: a */
    public void m4088a(boolean z) {
        this.f64780i = z;
    }

    /* renamed from: g */
    public void m4074g() {
        if (this.f64773b == null) {
            return;
        }
        while (this.f64773b.size() > 0) {
            for (String str : this.f64773b.keySet()) {
                C20807a remove = this.f64773b.remove(str);
                if (remove != null) {
                    remove.m4057n();
                }
            }
        }
    }

    /* renamed from: a */
    public AbstractC20535f m4092a(String str) throws IOException {
        AbstractC20535f a;
        C20807a aVar = this.f64773b.get(str);
        if (aVar != null && aVar.m4058m()) {
            return aVar;
        }
        AbstractC20535f a2 = m4091a(str, this.f64776e.getResource(str));
        if (a2 != null) {
            return a2;
        }
        C20805u uVar = this.f64777f;
        if (uVar == null || (a = uVar.m4092a(str)) == null) {
            return null;
        }
        return a;
    }

    /* renamed from: a */
    protected boolean m4089a(AbstractC20925e eVar) {
        long d = eVar.mo3324d();
        return d > 0 && d < ((long) this.f64781j) && d < ((long) this.f64783l);
    }

    /* renamed from: a */
    private AbstractC20535f m4091a(String str, AbstractC20925e eVar) throws IOException {
        if (eVar == null || !eVar.mo3330a()) {
            return null;
        }
        if (eVar.mo3326c() || !m4089a(eVar)) {
            return new AbstractC20535f.C20536a(eVar, this.f64778g.m5604a(eVar.toString()), m4083c(), this.f64779h);
        }
        C20807a aVar = new C20807a(str, eVar);
        m4072i();
        C20807a putIfAbsent = this.f64773b.putIfAbsent(str, aVar);
        if (putIfAbsent == null) {
            return aVar;
        }
        aVar.m4057n();
        return putIfAbsent;
    }

    /* renamed from: i */
    private void m4072i() {
        while (this.f64773b.size() > 0) {
            if (this.f64775d.get() > this.f64782k || this.f64774c.get() > this.f64783l) {
                TreeSet<C20807a> treeSet = new TreeSet(new Comparator<C20807a>() { // from class: org.eclipse.jetty.server.u.1
                    /* renamed from: a */
                    public int compare(C20807a aVar, C20807a aVar2) {
                        if (aVar.f64792h < aVar2.f64792h) {
                            return -1;
                        }
                        if (aVar.f64792h > aVar2.f64792h) {
                            return 1;
                        }
                        if (aVar.f64786b < aVar2.f64786b) {
                            return -1;
                        }
                        return aVar.f64787c.compareTo(aVar2.f64787c);
                    }
                });
                for (C20807a aVar : this.f64773b.values()) {
                    treeSet.add(aVar);
                }
                for (C20807a aVar2 : treeSet) {
                    if (this.f64775d.get() > this.f64782k || this.f64774c.get() > this.f64783l) {
                        if (aVar2 == this.f64773b.remove(aVar2.m4061j())) {
                            aVar2.m4057n();
                        }
                    }
                }
            } else {
                return;
            }
        }
    }

    /* renamed from: b */
    protected AbstractC20592e m4084b(AbstractC20925e eVar) {
        try {
            int d = (int) eVar.mo3324d();
            if (d < 0) {
                AbstractC20904e eVar2 = f64772a;
                eVar2.mo3414a("invalid resource: " + String.valueOf(eVar) + ConstantUtils.PLACEHOLDER_STR_ONE + d, new Object[0]);
                return null;
            }
            C20566d dVar = new C20566d(d);
            InputStream f = eVar.mo3322f();
            dVar.mo5407a(f, d);
            f.close();
            return dVar;
        } catch (IOException e) {
            f64772a.mo3407a(e);
            return null;
        }
    }

    /* renamed from: c */
    protected AbstractC20592e m4080c(AbstractC20925e eVar) {
        try {
            if (this.f64780i && eVar.mo3323e() != null) {
                return new C20565c(eVar.mo3323e());
            }
            int d = (int) eVar.mo3324d();
            if (d < 0) {
                AbstractC20904e eVar2 = f64772a;
                eVar2.mo3414a("invalid resource: " + String.valueOf(eVar) + ConstantUtils.PLACEHOLDER_STR_ONE + d, new Object[0]);
                return null;
            }
            C20565c cVar = new C20565c(d);
            InputStream f = eVar.mo3322f();
            cVar.mo5407a(f, d);
            f.close();
            return cVar;
        } catch (IOException e) {
            f64772a.mo3407a(e);
            return null;
        }
    }

    public String toString() {
        return "ResourceCache[" + this.f64777f + C16737c.f52602r + this.f64776e + "]@" + hashCode();
    }

    /* renamed from: org.eclipse.jetty.server.u$a */
    /* loaded from: classes.dex */
    public class C20807a implements AbstractC20535f {

        /* renamed from: a */
        final AbstractC20925e f64785a;

        /* renamed from: b */
        final int f64786b;

        /* renamed from: c */
        final String f64787c;

        /* renamed from: d */
        final long f64788d;

        /* renamed from: e */
        final AbstractC20592e f64789e;

        /* renamed from: f */
        final AbstractC20592e f64790f;

        /* renamed from: g */
        final AbstractC20592e f64791g;

        /* renamed from: h */
        volatile long f64792h;

        /* renamed from: i */
        AtomicReference<AbstractC20592e> f64793i = new AtomicReference<>();

        /* renamed from: j */
        AtomicReference<AbstractC20592e> f64794j = new AtomicReference<>();

        @Override // org.eclipse.jetty.http.AbstractC20535f
        /* renamed from: i */
        public void mo4062i() {
        }

        /* renamed from: l */
        public boolean m4059l() {
            return false;
        }

        C20807a(String str, AbstractC20925e eVar) {
            this.f64787c = str;
            this.f64785a = eVar;
            this.f64790f = C20805u.this.f64778g.m5604a(this.f64785a.toString());
            boolean a = eVar.mo3330a();
            this.f64788d = a ? eVar.mo3327b() : -1L;
            long j = this.f64788d;
            C20599j jVar = null;
            this.f64789e = j < 0 ? null : new C20599j(C20538h.m5733a(j));
            this.f64786b = a ? (int) eVar.mo3324d() : 0;
            C20805u.this.f64774c.addAndGet(this.f64786b);
            C20805u.this.f64775d.incrementAndGet();
            this.f64792h = System.currentTimeMillis();
            this.f64791g = C20805u.this.f64779h ? new C20599j(eVar.m3336s()) : jVar;
        }

        /* renamed from: j */
        public String m4061j() {
            return this.f64787c;
        }

        /* renamed from: k */
        public boolean m4060k() {
            return this.f64787c != null;
        }

        @Override // org.eclipse.jetty.http.AbstractC20535f
        /* renamed from: f */
        public AbstractC20925e mo4065f() {
            return this.f64785a;
        }

        @Override // org.eclipse.jetty.http.AbstractC20535f
        /* renamed from: e */
        public AbstractC20592e mo4066e() {
            return this.f64791g;
        }

        /* renamed from: m */
        boolean m4058m() {
            if (this.f64788d == this.f64785a.mo3327b() && this.f64786b == this.f64785a.mo3324d()) {
                this.f64792h = System.currentTimeMillis();
                return true;
            } else if (this != C20805u.this.f64773b.remove(this.f64787c)) {
                return false;
            } else {
                m4057n();
                return false;
            }
        }

        /* renamed from: n */
        protected void m4057n() {
            C20805u.this.f64774c.addAndGet(-this.f64786b);
            C20805u.this.f64775d.decrementAndGet();
            this.f64785a.aq_();
        }

        @Override // org.eclipse.jetty.http.AbstractC20535f
        /* renamed from: b */
        public AbstractC20592e mo4069b() {
            return this.f64789e;
        }

        @Override // org.eclipse.jetty.http.AbstractC20535f
        /* renamed from: a */
        public AbstractC20592e mo4070a() {
            return this.f64790f;
        }

        @Override // org.eclipse.jetty.http.AbstractC20535f
        /* renamed from: c */
        public AbstractC20592e mo4068c() {
            AbstractC20592e eVar = this.f64793i.get();
            if (eVar == null) {
                AbstractC20592e b = C20805u.this.m4084b(this.f64785a);
                if (b == null) {
                    AbstractC20904e eVar2 = C20805u.f64772a;
                    eVar2.mo3414a("Could not load " + this, new Object[0]);
                } else {
                    eVar = this.f64793i.compareAndSet(null, b) ? b : this.f64793i.get();
                }
            }
            if (eVar == null) {
                return null;
            }
            return new C20613t(eVar);
        }

        @Override // org.eclipse.jetty.http.AbstractC20535f
        /* renamed from: d */
        public AbstractC20592e mo4067d() {
            AbstractC20592e eVar = this.f64794j.get();
            if (eVar == null) {
                AbstractC20592e c = C20805u.this.m4080c(this.f64785a);
                if (c == null) {
                    AbstractC20904e eVar2 = C20805u.f64772a;
                    eVar2.mo3414a("Could not load " + this, new Object[0]);
                } else {
                    eVar = this.f64794j.compareAndSet(null, c) ? c : this.f64794j.get();
                }
            }
            if (eVar == null) {
                return null;
            }
            return new C20613t(eVar);
        }

        @Override // org.eclipse.jetty.http.AbstractC20535f
        /* renamed from: g */
        public long mo4064g() {
            return this.f64786b;
        }

        @Override // org.eclipse.jetty.http.AbstractC20535f
        /* renamed from: h */
        public InputStream mo4063h() throws IOException {
            AbstractC20592e c = mo4068c();
            if (c == null || c.mo5365A() == null) {
                return this.f64785a.mo3322f();
            }
            return new ByteArrayInputStream(c.mo5365A(), c.mo5444j(), c.mo5441o());
        }

        public String toString() {
            AbstractC20925e eVar = this.f64785a;
            return String.format("%s %s %d %s %s", eVar, Boolean.valueOf(eVar.mo3330a()), Long.valueOf(this.f64785a.mo3327b()), this.f64790f, this.f64789e);
        }
    }
}
