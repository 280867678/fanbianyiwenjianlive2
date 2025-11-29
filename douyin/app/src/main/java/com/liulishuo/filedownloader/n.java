package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.a;
import com.liulishuo.filedownloader.b0;
import com.liulishuo.filedownloader.message.BlockCompleteMessage;
import com.liulishuo.filedownloader.message.MessageSnapshot;
import com.liulishuo.filedownloader.model.b;
import com.liulishuo.filedownloader.n0.e;
import com.liulishuo.filedownloader.n0.h;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;

/* compiled from: FileDownloadMessenger.java */
/* loaded from: classes2.dex */
class n implements x {

    /* renamed from: a  reason: collision with root package name */
    private a.b f7962a;

    /* renamed from: b  reason: collision with root package name */
    private a.d f7963b;

    /* renamed from: c  reason: collision with root package name */
    private Queue<MessageSnapshot> f7964c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f7965d = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public n(a.b bVar, a.d dVar) {
        b(bVar, dVar);
    }

    private void b(a.b bVar, a.d dVar) {
        this.f7962a = bVar;
        this.f7963b = dVar;
        this.f7964c = new LinkedBlockingQueue();
    }

    private void k(MessageSnapshot messageSnapshot) {
        a.b bVar = this.f7962a;
        if (bVar == null) {
            if (e.f7971a) {
                e.a(this, "occur this case, it would be the host task of this messenger has been over(paused/warn/completed/error) on the other thread before receiving the snapshot(id[%d], status[%d])", Integer.valueOf(messageSnapshot.a()), Byte.valueOf(messageSnapshot.U()));
            }
        } else if (this.f7965d || bVar.T().K() == null) {
            if ((o.b() || this.f7962a.V()) && messageSnapshot.U() == 4) {
                this.f7963b.n();
            }
            a(messageSnapshot.U());
        } else {
            this.f7964c.offer(messageSnapshot);
            m.a().a(this);
        }
    }

    @Override // com.liulishuo.filedownloader.x
    public void a(MessageSnapshot messageSnapshot) {
        if (e.f7971a) {
            e.a(this, "notify pending %s", this.f7962a);
        }
        this.f7963b.o();
        k(messageSnapshot);
    }

    @Override // com.liulishuo.filedownloader.x
    public void c(MessageSnapshot messageSnapshot) {
        if (e.f7971a) {
            a.b bVar = this.f7962a;
            e.a(this, "notify error %s %s", bVar, bVar.T().j());
        }
        this.f7963b.n();
        k(messageSnapshot);
    }

    @Override // com.liulishuo.filedownloader.x
    public void d(MessageSnapshot messageSnapshot) {
        if (e.f7971a) {
            e.a(this, "notify completed %s", this.f7962a);
        }
        this.f7963b.n();
        k(messageSnapshot);
    }

    @Override // com.liulishuo.filedownloader.x
    public void e(MessageSnapshot messageSnapshot) {
        if (e.f7971a) {
            a T = this.f7962a.T();
            e.a(this, "notify retry %s %d %d %s", this.f7962a, Integer.valueOf(T.D()), Integer.valueOf(T.b()), T.j());
        }
        this.f7963b.o();
        k(messageSnapshot);
    }

    @Override // com.liulishuo.filedownloader.x
    public void f(MessageSnapshot messageSnapshot) {
        a T = this.f7962a.T();
        if (e.f7971a) {
            e.a(this, "notify progress %s %d %d", T, Long.valueOf(T.x()), Long.valueOf(T.H()));
        }
        if (T.N() > 0) {
            this.f7963b.o();
            k(messageSnapshot);
        } else if (e.f7971a) {
            e.a(this, "notify progress but client not request notify %s", this.f7962a);
        }
    }

    @Override // com.liulishuo.filedownloader.x
    public void g(MessageSnapshot messageSnapshot) {
        if (e.f7971a) {
            e.a(this, "notify warn %s", this.f7962a);
        }
        this.f7963b.n();
        k(messageSnapshot);
    }

    @Override // com.liulishuo.filedownloader.x
    public void h(MessageSnapshot messageSnapshot) {
        if (e.f7971a) {
            e.a(this, "notify connected %s", this.f7962a);
        }
        this.f7963b.o();
        k(messageSnapshot);
    }

    @Override // com.liulishuo.filedownloader.x
    public void i(MessageSnapshot messageSnapshot) {
        if (e.f7971a) {
            e.a(this, "notify block completed %s %s", this.f7962a, Thread.currentThread().getName());
        }
        this.f7963b.o();
        k(messageSnapshot);
    }

    @Override // com.liulishuo.filedownloader.x
    public void j(MessageSnapshot messageSnapshot) {
        if (e.f7971a) {
            e.a(this, "notify started %s", this.f7962a);
        }
        this.f7963b.o();
        k(messageSnapshot);
    }

    public String toString() {
        Object[] objArr = new Object[2];
        a.b bVar = this.f7962a;
        objArr[0] = Integer.valueOf(bVar == null ? -1 : bVar.T().a());
        objArr[1] = super.toString();
        return h.a("%d:%s", objArr);
    }

    @Override // com.liulishuo.filedownloader.x
    public boolean b() {
        if (e.f7971a) {
            e.a(this, "notify begin %s", this.f7962a);
        }
        if (this.f7962a == null) {
            e.e(this, "can't begin the task, the holder fo the messenger is nil, %d", Integer.valueOf(this.f7964c.size()));
            return false;
        }
        this.f7963b.p();
        return true;
    }

    private void a(int i) {
        if (b.b(i)) {
            if (!this.f7964c.isEmpty()) {
                MessageSnapshot peek = this.f7964c.peek();
                e.e(this, "the messenger[%s](with id[%d]) has already accomplished all his job, but there still are some messages in parcel queue[%d] queue-top-status[%d]", this, Integer.valueOf(peek.a()), Integer.valueOf(this.f7964c.size()), Byte.valueOf(peek.U()));
            }
            this.f7962a = null;
        }
    }

    @Override // com.liulishuo.filedownloader.x
    public boolean c() {
        return this.f7964c.peek().U() == 4;
    }

    @Override // com.liulishuo.filedownloader.x
    public void d() {
        this.f7965d = true;
    }

    @Override // com.liulishuo.filedownloader.x
    public void e() {
        if (!this.f7965d) {
            MessageSnapshot poll = this.f7964c.poll();
            byte U = poll.U();
            a.b bVar = this.f7962a;
            if (bVar != null) {
                a T = bVar.T();
                l K = T.K();
                b0.a v = bVar.v();
                a(U);
                if (K != null && !K.a()) {
                    if (U == 4) {
                        try {
                            K.a(T);
                            d(((BlockCompleteMessage) poll).m());
                        } catch (Throwable th) {
                            c(v.a(th));
                        }
                    } else {
                        h hVar = null;
                        if (K instanceof h) {
                            hVar = (h) K;
                        }
                        if (U == -4) {
                            K.d(T);
                        } else if (U == -3) {
                            K.b(T);
                        } else if (U != -2) {
                            if (U == -1) {
                                K.a(T, poll.n());
                            } else if (U != 1) {
                                if (U != 2) {
                                    if (U != 3) {
                                        if (U != 5) {
                                            if (U == 6) {
                                                K.c(T);
                                            }
                                        } else if (hVar != null) {
                                            hVar.a(T, poll.n(), poll.b(), poll.h());
                                        } else {
                                            K.a(T, poll.n(), poll.b(), poll.l());
                                        }
                                    } else if (hVar != null) {
                                        hVar.c(T, poll.h(), T.H());
                                    } else {
                                        K.c(T, poll.l(), T.k());
                                    }
                                } else if (hVar != null) {
                                    hVar.a(T, poll.e(), poll.c(), T.x(), poll.i());
                                } else {
                                    K.a(T, poll.e(), poll.c(), T.F(), poll.f());
                                }
                            } else if (hVar != null) {
                                hVar.b(T, poll.h(), poll.i());
                            } else {
                                K.b(T, poll.l(), poll.f());
                            }
                        } else if (hVar != null) {
                            hVar.a(T, poll.h(), poll.i());
                        } else {
                            K.a(T, poll.l(), poll.f());
                        }
                    }
                }
            } else {
                throw new IllegalArgumentException(h.a("can't handover the message, no master to receive this message(status[%d]) size[%d]", Integer.valueOf(U), Integer.valueOf(this.f7964c.size())));
            }
        }
    }

    @Override // com.liulishuo.filedownloader.x
    public boolean a() {
        return this.f7962a.T().X();
    }

    @Override // com.liulishuo.filedownloader.x
    public void b(MessageSnapshot messageSnapshot) {
        if (e.f7971a) {
            e.a(this, "notify paused %s", this.f7962a);
        }
        this.f7963b.n();
        k(messageSnapshot);
    }

    @Override // com.liulishuo.filedownloader.x
    public void a(a.b bVar, a.d dVar) {
        if (this.f7962a == null) {
            b(bVar, dVar);
            return;
        }
        throw new IllegalStateException(h.a("the messenger is working, can't re-appointment for %s", bVar));
    }
}
