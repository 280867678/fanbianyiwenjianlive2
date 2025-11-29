package p448h.p449i0.p452e;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import p423f.C7118r;
import p423f.p437x.p439c.C7234l;
import p448h.p449i0.C7313b;

/* renamed from: h.i0.e.d */
/* loaded from: classes2.dex */
public final class C7338d {

    /* renamed from: a */
    private boolean f26807a;

    /* renamed from: b */
    private AbstractC7335a f26808b;

    /* renamed from: c */
    private final List<AbstractC7335a> f26809c = new ArrayList();

    /* renamed from: d */
    private boolean f26810d;

    /* renamed from: e */
    private final C7339e f26811e;

    /* renamed from: f */
    private final String f26812f;

    public C7338d(C7339e c7339e, String str) {
        C7234l.m30617e(c7339e, "taskRunner");
        C7234l.m30617e(str, "name");
        this.f26811e = c7339e;
        this.f26812f = str;
    }

    /* renamed from: j */
    public static /* synthetic */ void m31121j(C7338d c7338d, AbstractC7335a abstractC7335a, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        c7338d.mo25400i(abstractC7335a, j);
    }

    /* renamed from: a */
    public final void mo25392a() {
        if (!C7313b.f26711h || !Thread.holdsLock(this)) {
            synchronized (this.f26811e) {
                if (mo25393b()) {
                    this.f26811e.mo25409h(this);
                }
                C7118r c7118r = C7118r.f26294a;
            }
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread currentThread = Thread.currentThread();
        C7234l.m30616d(currentThread, "Thread.currentThread()");
        sb.append(currentThread.getName());
        sb.append(" MUST NOT hold lock on ");
        sb.append(this);
        throw new AssertionError(sb.toString());
    }

    /* renamed from: b */
    public final boolean mo25393b() {
        AbstractC7335a abstractC7335a = this.f26808b;
        if (abstractC7335a != null) {
            C7234l.m30615c(abstractC7335a);
            if (abstractC7335a.mo25385a()) {
                this.f26810d = true;
            }
        }
        boolean z = false;
        for (int size = this.f26809c.size() - 1; size >= 0; size--) {
            if (this.f26809c.get(size).mo25385a()) {
                AbstractC7335a abstractC7335a2 = this.f26809c.get(size);
                if (C7339e.f26815c.mo25415a().isLoggable(Level.FINE)) {
                    C7336b.m31119c(abstractC7335a2, this, "canceled");
                }
                this.f26809c.remove(size);
                z = true;
            }
        }
        return z;
    }

    /* renamed from: c */
    public final AbstractC7335a mo25394c() {
        return this.f26808b;
    }

    /* renamed from: d */
    public final boolean mo25395d() {
        return this.f26810d;
    }

    /* renamed from: e */
    public final List<AbstractC7335a> mo25396e() {
        return this.f26809c;
    }

    /* renamed from: f */
    public final String mo25397f() {
        return this.f26812f;
    }

    /* renamed from: g */
    public final boolean mo25398g() {
        return this.f26807a;
    }

    /* renamed from: h */
    public final C7339e mo25399h() {
        return this.f26811e;
    }

    /* renamed from: i */
    public final void mo25400i(AbstractC7335a abstractC7335a, long j) {
        C7234l.m30617e(abstractC7335a, "task");
        synchronized (this.f26811e) {
            if (!this.f26807a) {
                if (mo25401k(abstractC7335a, j, false)) {
                    this.f26811e.mo25409h(this);
                }
                C7118r c7118r = C7118r.f26294a;
            } else if (abstractC7335a.mo25385a()) {
                if (C7339e.f26815c.mo25415a().isLoggable(Level.FINE)) {
                    C7336b.m31119c(abstractC7335a, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                if (C7339e.f26815c.mo25415a().isLoggable(Level.FINE)) {
                    C7336b.m31119c(abstractC7335a, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    /* renamed from: k */
    public final boolean mo25401k(AbstractC7335a abstractC7335a, long j, boolean z) {
        StringBuilder sb;
        String str;
        C7234l.m30617e(abstractC7335a, "task");
        abstractC7335a.mo25389e(this);
        long mo25413c = this.f26811e.mo25408g().mo25413c();
        long j2 = mo25413c + j;
        int indexOf = this.f26809c.indexOf(abstractC7335a);
        if (indexOf != -1) {
            if (abstractC7335a.mo25387c() <= j2) {
                if (C7339e.f26815c.mo25415a().isLoggable(Level.FINE)) {
                    C7336b.m31119c(abstractC7335a, this, "already scheduled");
                }
                return false;
            }
            this.f26809c.remove(indexOf);
        }
        abstractC7335a.mo25390g(j2);
        if (C7339e.f26815c.mo25415a().isLoggable(Level.FINE)) {
            if (z) {
                sb = new StringBuilder();
                str = "run again after ";
            } else {
                sb = new StringBuilder();
                str = "scheduled after ";
            }
            sb.append(str);
            sb.append(C7336b.m31118b(j2 - mo25413c));
            C7336b.m31119c(abstractC7335a, this, sb.toString());
        }
        Iterator<AbstractC7335a> it = this.f26809c.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (it.next().mo25387c() - mo25413c > j) {
                break;
            }
            i++;
        }
        if (i == -1) {
            i = this.f26809c.size();
        }
        this.f26809c.add(i, abstractC7335a);
        return i == 0;
    }

    /* renamed from: l */
    public final void mo25402l(AbstractC7335a abstractC7335a) {
        this.f26808b = abstractC7335a;
    }

    /* renamed from: m */
    public final void mo25403m(boolean z) {
        this.f26810d = z;
    }

    /* renamed from: n */
    public final void mo25404n() {
        if (!C7313b.f26711h || !Thread.holdsLock(this)) {
            synchronized (this.f26811e) {
                this.f26807a = true;
                if (mo25393b()) {
                    this.f26811e.mo25409h(this);
                }
                C7118r c7118r = C7118r.f26294a;
            }
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread currentThread = Thread.currentThread();
        C7234l.m30616d(currentThread, "Thread.currentThread()");
        sb.append(currentThread.getName());
        sb.append(" MUST NOT hold lock on ");
        sb.append(this);
        throw new AssertionError(sb.toString());
    }

    public String toString() {
        return this.f26812f;
    }
}
