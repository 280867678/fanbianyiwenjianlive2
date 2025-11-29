package com.kwai.filedownloader;

import com.kwai.filedownloader.a;
import com.kwai.filedownloader.message.MessageSnapshot;
import com.kwai.filedownloader.x;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes6.dex */
final class k implements t {

    /* renamed from: a  reason: collision with root package name */
    private a.AbstractC0326a f3905a;

    /* renamed from: b  reason: collision with root package name */
    private a.c f3906b;
    private Queue<MessageSnapshot> c;
    private boolean d = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(a.AbstractC0326a abstractC0326a, a.c cVar) {
        b(abstractC0326a, cVar);
    }

    private void a(int i) {
        if (com.kwai.filedownloader.c.d.a(i)) {
            if (!this.c.isEmpty()) {
                MessageSnapshot peek = this.c.peek();
                com.kwai.filedownloader.e.d.d(this, "the messenger[%s](with id[%d]) has already accomplished all his job, but there still are some messages in parcel queue[%d] queue-top-status[%d]", this, Integer.valueOf(peek.m()), Integer.valueOf(this.c.size()), Byte.valueOf(peek.b()));
            }
            this.f3905a = null;
        }
    }

    private void b(a.AbstractC0326a abstractC0326a, a.c cVar) {
        this.f3905a = abstractC0326a;
        this.f3906b = cVar;
        this.c = new LinkedBlockingQueue();
    }

    private void j(MessageSnapshot messageSnapshot) {
        if (com.kwai.filedownloader.e.d.f3885a) {
            com.kwai.filedownloader.e.d.c(this, "notify completed %s", this.f3905a);
        }
        this.f3906b.n_();
        k(messageSnapshot);
    }

    private void k(MessageSnapshot messageSnapshot) {
        a.AbstractC0326a abstractC0326a = this.f3905a;
        if (abstractC0326a == null) {
            if (!com.kwai.filedownloader.e.d.f3885a) {
                return;
            }
            com.kwai.filedownloader.e.d.c(this, "occur this case, it would be the host task of this messenger has been over(paused/warn/completed/error) on the other thread before receiving the snapshot(id[%d], status[%d])", Integer.valueOf(messageSnapshot.m()), Byte.valueOf(messageSnapshot.b()));
        } else if (!this.d && abstractC0326a.F().p() != null) {
            this.c.offer(messageSnapshot);
            j.a().a(this);
        } else {
            if ((l.b() || this.f3905a.O()) && messageSnapshot.b() == 4) {
                this.f3906b.n_();
            }
            a(messageSnapshot.b());
        }
    }

    @Override // com.kwai.filedownloader.t
    public final void a(a.AbstractC0326a abstractC0326a, a.c cVar) {
        if (this.f3905a == null) {
            b(abstractC0326a, cVar);
            return;
        }
        throw new IllegalStateException(com.kwai.filedownloader.e.f.a("the messenger is working, can't re-appointment for %s", abstractC0326a));
    }

    @Override // com.kwai.filedownloader.t
    public final void a(MessageSnapshot messageSnapshot) {
        if (com.kwai.filedownloader.e.d.f3885a) {
            com.kwai.filedownloader.e.d.c(this, "notify pending %s", this.f3905a);
        }
        k(messageSnapshot);
    }

    @Override // com.kwai.filedownloader.t
    public final boolean a() {
        if (com.kwai.filedownloader.e.d.f3885a) {
            com.kwai.filedownloader.e.d.c(this, "notify begin %s", this.f3905a);
        }
        if (this.f3905a == null) {
            com.kwai.filedownloader.e.d.d(this, "can't begin the task, the holder fo the messenger is nil, %d", Integer.valueOf(this.c.size()));
            return false;
        }
        this.f3906b.a();
        return true;
    }

    @Override // com.kwai.filedownloader.t
    public final void b() {
        if (this.d) {
            return;
        }
        MessageSnapshot poll = this.c.poll();
        byte b2 = poll.b();
        a.AbstractC0326a abstractC0326a = this.f3905a;
        if (abstractC0326a == null) {
            return;
        }
        a F = abstractC0326a.F();
        i p = F.p();
        x.a G = abstractC0326a.G();
        a(b2);
        if (p == null) {
            return;
        }
        if (b2 == 4) {
            try {
                p.b(F);
                j(((com.kwai.filedownloader.message.a) poll).o_());
                return;
            } catch (Throwable th) {
                h(G.a(th));
                return;
            }
        }
        g gVar = null;
        if (p instanceof g) {
            gVar = (g) p;
        }
        if (b2 == -4) {
            p.d(F);
        } else if (b2 == -3) {
            p.c(F);
        } else if (b2 == -2) {
            if (gVar == null) {
                p.c(F, poll.a(), poll.c());
                return;
            }
            poll.i();
            poll.d();
        } else if (b2 == -1) {
            p.a(F, poll.j());
        } else if (b2 == 1) {
            if (gVar == null) {
                p.a(F, poll.a(), poll.c());
                return;
            }
            poll.i();
            poll.d();
        } else if (b2 == 2) {
            if (gVar == null) {
                p.a(F, poll.h(), poll.g(), F.q(), poll.c());
                return;
            }
            poll.h();
            poll.g();
            poll.d();
        } else if (b2 == 3) {
            if (gVar != null) {
                poll.i();
            } else {
                p.b(F, poll.a(), F.s());
            }
        } else if (b2 != 5) {
            if (b2 != 6) {
                return;
            }
            p.a(F);
        } else {
            poll.j();
            poll.k();
            if (gVar != null) {
                poll.i();
            } else {
                poll.a();
            }
        }
    }

    @Override // com.kwai.filedownloader.t
    public final void b(MessageSnapshot messageSnapshot) {
        if (com.kwai.filedownloader.e.d.f3885a) {
            com.kwai.filedownloader.e.d.c(this, "notify started %s", this.f3905a);
        }
        k(messageSnapshot);
    }

    @Override // com.kwai.filedownloader.t
    public final void c(MessageSnapshot messageSnapshot) {
        if (com.kwai.filedownloader.e.d.f3885a) {
            com.kwai.filedownloader.e.d.c(this, "notify connected %s", this.f3905a);
        }
        k(messageSnapshot);
    }

    @Override // com.kwai.filedownloader.t
    public final boolean c() {
        return this.f3905a.F().C();
    }

    @Override // com.kwai.filedownloader.t
    public final void d(MessageSnapshot messageSnapshot) {
        a F = this.f3905a.F();
        if (com.kwai.filedownloader.e.d.f3885a) {
            com.kwai.filedownloader.e.d.c(this, "notify progress %s %d %d", F, Long.valueOf(F.r()), Long.valueOf(F.t()));
        }
        if (F.j() > 0) {
            k(messageSnapshot);
        } else if (!com.kwai.filedownloader.e.d.f3885a) {
        } else {
            com.kwai.filedownloader.e.d.c(this, "notify progress but client not request notify %s", this.f3905a);
        }
    }

    @Override // com.kwai.filedownloader.t
    public final boolean d() {
        return this.c.peek().b() == 4;
    }

    @Override // com.kwai.filedownloader.t
    public final void e() {
        this.d = true;
    }

    @Override // com.kwai.filedownloader.t
    public final void e(MessageSnapshot messageSnapshot) {
        if (com.kwai.filedownloader.e.d.f3885a) {
            com.kwai.filedownloader.e.d.c(this, "notify block completed %s %s", this.f3905a, Thread.currentThread().getName());
        }
        k(messageSnapshot);
    }

    @Override // com.kwai.filedownloader.t
    public final void f(MessageSnapshot messageSnapshot) {
        if (com.kwai.filedownloader.e.d.f3885a) {
            a F = this.f3905a.F();
            com.kwai.filedownloader.e.d.c(this, "notify retry %s %d %d %s", this.f3905a, Integer.valueOf(F.A()), Integer.valueOf(F.B()), F.y());
        }
        k(messageSnapshot);
    }

    @Override // com.kwai.filedownloader.t
    public final void g(MessageSnapshot messageSnapshot) {
        if (com.kwai.filedownloader.e.d.f3885a) {
            com.kwai.filedownloader.e.d.c(this, "notify warn %s", this.f3905a);
        }
        this.f3906b.n_();
        k(messageSnapshot);
    }

    @Override // com.kwai.filedownloader.t
    public final void h(MessageSnapshot messageSnapshot) {
        if (com.kwai.filedownloader.e.d.f3885a) {
            a.AbstractC0326a abstractC0326a = this.f3905a;
            com.kwai.filedownloader.e.d.c(this, "notify error %s %s", abstractC0326a, abstractC0326a.F().y());
        }
        this.f3906b.n_();
        k(messageSnapshot);
    }

    @Override // com.kwai.filedownloader.t
    public final void i(MessageSnapshot messageSnapshot) {
        if (com.kwai.filedownloader.e.d.f3885a) {
            com.kwai.filedownloader.e.d.c(this, "notify paused %s", this.f3905a);
        }
        this.f3906b.n_();
        k(messageSnapshot);
    }

    public final String toString() {
        Object[] objArr = new Object[2];
        a.AbstractC0326a abstractC0326a = this.f3905a;
        objArr[0] = Integer.valueOf(abstractC0326a == null ? -1 : abstractC0326a.F().h());
        objArr[1] = super.toString();
        return com.kwai.filedownloader.e.f.a("%d:%s", objArr);
    }
}
