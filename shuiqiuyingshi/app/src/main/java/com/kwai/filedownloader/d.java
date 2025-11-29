package com.kwai.filedownloader;

import com.kwai.filedownloader.a;
import com.kwai.filedownloader.message.MessageSnapshot;
import com.kwai.filedownloader.s;
import com.kwai.filedownloader.x;
import java.io.File;
import java.io.IOException;
import java.security.InvalidParameterException;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class d implements a.c, x, x.a, x.b {

    /* renamed from: a  reason: collision with root package name */
    private t f3852a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f3853b;
    private final a c;
    private volatile long e;
    private final s.b g;
    private final s.a h;
    private long i;
    private long j;
    private int k;
    private boolean l;
    private boolean m;
    private String n;
    private volatile byte d = 0;
    private Throwable f = null;
    private boolean o = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public interface a {
        com.kwai.filedownloader.c.b P();

        a.AbstractC0326a Q();

        ArrayList<Object> R();

        void c(String str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(a aVar, Object obj) {
        this.f3853b = obj;
        this.c = aVar;
        b bVar = new b();
        this.g = bVar;
        this.h = bVar;
        this.f3852a = new k(aVar.Q(), this);
    }

    private void a(byte b2) {
        this.d = b2;
        this.e = System.currentTimeMillis();
    }

    private void e(MessageSnapshot messageSnapshot) {
        com.kwai.filedownloader.a F = this.c.Q().F();
        byte b2 = messageSnapshot.b();
        a(b2);
        this.l = messageSnapshot.n();
        if (b2 == -4) {
            this.g.a();
            int a2 = h.a().a(F.h());
            if (a2 + ((a2 > 1 || !F.m()) ? 0 : h.a().a(com.kwai.filedownloader.e.f.a(F.i(), F.o()))) <= 1) {
                byte b3 = n.a().b(F.h());
                com.kwai.filedownloader.e.d.d(this, "warn, but no mListener to receive, switch to pending %d %d", Integer.valueOf(F.h()), Integer.valueOf(b3));
                if (com.kwai.filedownloader.c.d.b(b3)) {
                    a((byte) 1);
                    this.j = messageSnapshot.d();
                    long i = messageSnapshot.i();
                    this.i = i;
                    this.g.a(i);
                    this.f3852a.a(((MessageSnapshot.a) messageSnapshot).l());
                    return;
                }
            }
            h.a().a(this.c.Q(), messageSnapshot);
        } else if (b2 == -3) {
            this.o = messageSnapshot.e();
            this.i = messageSnapshot.d();
            this.j = messageSnapshot.d();
            h.a().a(this.c.Q(), messageSnapshot);
        } else if (b2 == -1) {
            this.f = messageSnapshot.j();
            this.i = messageSnapshot.i();
            h.a().a(this.c.Q(), messageSnapshot);
        } else if (b2 == 1) {
            this.i = messageSnapshot.i();
            this.j = messageSnapshot.d();
            this.f3852a.a(messageSnapshot);
        } else if (b2 == 2) {
            this.j = messageSnapshot.d();
            this.m = messageSnapshot.g();
            this.n = messageSnapshot.h();
            String f = messageSnapshot.f();
            if (f != null) {
                if (F.n() != null) {
                    com.kwai.filedownloader.e.d.d(this, "already has mFilename[%s], but assign mFilename[%s] again", F.n(), f);
                }
                this.c.c(f);
            }
            this.g.a(this.i);
            this.f3852a.c(messageSnapshot);
        } else if (b2 == 3) {
            this.i = messageSnapshot.i();
            this.g.c(messageSnapshot.i());
            this.f3852a.d(messageSnapshot);
        } else if (b2 != 5) {
            if (b2 != 6) {
                return;
            }
            this.f3852a.b(messageSnapshot);
        } else {
            this.i = messageSnapshot.i();
            this.f = messageSnapshot.j();
            this.k = messageSnapshot.k();
            this.g.a();
            this.f3852a.f(messageSnapshot);
        }
    }

    private void p() {
        File file;
        com.kwai.filedownloader.a F = this.c.Q().F();
        if (F.l() == null) {
            F.a(com.kwai.filedownloader.e.f.a(F.i()));
            if (com.kwai.filedownloader.e.d.f3885a) {
                com.kwai.filedownloader.e.d.c(this, "save Path is null to %s", F.l());
            }
        }
        if (F.m()) {
            file = new File(F.l());
        } else {
            String e = com.kwai.filedownloader.e.f.e(F.l());
            if (e == null) {
                throw new InvalidParameterException(com.kwai.filedownloader.e.f.a("the provided mPath[%s] is invalid, can't find its directory", F.l()));
            }
            file = new File(e);
        }
        if (file.exists() || file.mkdirs() || file.exists()) {
            return;
        }
        throw new IOException(com.kwai.filedownloader.e.f.a("Create parent directory failed, please make sure you have permission to create file or directory on the path: %s", file.getAbsolutePath()));
    }

    private int q() {
        return this.c.Q().F().h();
    }

    @Override // com.kwai.filedownloader.x.a
    public final MessageSnapshot a(Throwable th) {
        a((byte) -1);
        this.f = th;
        return com.kwai.filedownloader.message.f.a(q(), i(), th);
    }

    @Override // com.kwai.filedownloader.a.c
    public final void a() {
        if (com.kwai.filedownloader.e.d.f3885a) {
            com.kwai.filedownloader.e.d.e(this, "filedownloader:lifecycle:start %s by %d ", toString(), Byte.valueOf(f()));
        }
    }

    @Override // com.kwai.filedownloader.x.a
    public final boolean a(MessageSnapshot messageSnapshot) {
        if (com.kwai.filedownloader.c.d.a(f(), messageSnapshot.b())) {
            e(messageSnapshot);
            return true;
        }
        if (com.kwai.filedownloader.e.d.f3885a) {
            com.kwai.filedownloader.e.d.c(this, "can't update mStatus change by keep ahead, %d, but the current mStatus is %d, %d", Byte.valueOf(this.d), Byte.valueOf(f()), Integer.valueOf(q()));
        }
        return false;
    }

    @Override // com.kwai.filedownloader.s.a
    public final int b() {
        return this.h.b();
    }

    @Override // com.kwai.filedownloader.x.a
    public final boolean b(MessageSnapshot messageSnapshot) {
        byte f = f();
        byte b2 = messageSnapshot.b();
        if (-2 == f && com.kwai.filedownloader.c.d.b(b2)) {
            if (com.kwai.filedownloader.e.d.f3885a) {
                com.kwai.filedownloader.e.d.c(this, "High concurrent cause, callback pending, but has already be paused %d", Integer.valueOf(q()));
            }
            return true;
        } else if (com.kwai.filedownloader.c.d.b(f, b2)) {
            e(messageSnapshot);
            return true;
        } else {
            if (com.kwai.filedownloader.e.d.f3885a) {
                com.kwai.filedownloader.e.d.c(this, "can't update mStatus change by keep flow, %d, but the current mStatus is %d, %d", Byte.valueOf(this.d), Byte.valueOf(f()), Integer.valueOf(q()));
            }
            return false;
        }
    }

    @Override // com.kwai.filedownloader.x.a
    public final t c() {
        return this.f3852a;
    }

    @Override // com.kwai.filedownloader.x.a
    public final boolean c(MessageSnapshot messageSnapshot) {
        if (!com.kwai.filedownloader.c.d.a(this.c.Q().F())) {
            return false;
        }
        e(messageSnapshot);
        return true;
    }

    @Override // com.kwai.filedownloader.x
    public final void d() {
        boolean z;
        synchronized (this.f3853b) {
            if (this.d != 0) {
                com.kwai.filedownloader.e.d.d(this, "High concurrent cause, this task %d will not input to launch pool, because of the status isn't idle : %d", Integer.valueOf(q()), Byte.valueOf(this.d));
                return;
            }
            a((byte) 10);
            a.AbstractC0326a Q = this.c.Q();
            com.kwai.filedownloader.a F = Q.F();
            if (com.kwai.filedownloader.e.d.f3885a) {
                com.kwai.filedownloader.e.d.e(this, "call start Url[%s], Path[%s] Listener[%s], Tag[%s]", F.i(), F.l(), F.p(), F.z());
            }
            try {
                p();
                z = true;
            } catch (Throwable th) {
                h.a().b(Q);
                h.a().a(Q, a(th));
                z = false;
            }
            if (z) {
                q.a().a(this);
            }
            if (!com.kwai.filedownloader.e.d.f3885a) {
                return;
            }
            com.kwai.filedownloader.e.d.e(this, "the task[%d] has been into the launch pool.", Integer.valueOf(q()));
        }
    }

    @Override // com.kwai.filedownloader.x.a
    public final boolean d(MessageSnapshot messageSnapshot) {
        if (this.c.Q().F().m() && messageSnapshot.b() == -4 && f() == 2) {
            e(messageSnapshot);
            return true;
        }
        return false;
    }

    @Override // com.kwai.filedownloader.x
    public final boolean e() {
        if (com.kwai.filedownloader.c.d.a(f())) {
            if (com.kwai.filedownloader.e.d.f3885a) {
                com.kwai.filedownloader.e.d.c(this, "High concurrent cause, Already is over, can't pause again, %d %d", Byte.valueOf(f()), Integer.valueOf(this.c.Q().F().h()));
            }
            return false;
        }
        a((byte) -2);
        a.AbstractC0326a Q = this.c.Q();
        com.kwai.filedownloader.a F = Q.F();
        q.a().b(this);
        if (com.kwai.filedownloader.e.d.f3885a) {
            com.kwai.filedownloader.e.d.e(this, "the task[%d] has been expired from the launch pool.", Integer.valueOf(q()));
        }
        r.a();
        if (r.c()) {
            n.a().a(F.h());
        } else if (com.kwai.filedownloader.e.d.f3885a) {
            com.kwai.filedownloader.e.d.c(this, "request pause the task[%d] to the download service, but the download service isn't connected yet.", Integer.valueOf(F.h()));
        }
        h.a().b(Q);
        h.a().a(Q, com.kwai.filedownloader.message.f.a(F));
        r.a().e().b(Q);
        return true;
    }

    @Override // com.kwai.filedownloader.x
    public final byte f() {
        return this.d;
    }

    @Override // com.kwai.filedownloader.x
    public final long g() {
        return this.e;
    }

    @Override // com.kwai.filedownloader.x
    public final void h() {
        this.f = null;
        this.n = null;
        this.m = false;
        this.k = 0;
        this.o = false;
        this.l = false;
        this.i = 0L;
        this.j = 0L;
        this.g.a();
        if (com.kwai.filedownloader.c.d.a(this.d)) {
            this.f3852a.e();
            this.f3852a = new k(this.c.Q(), this);
        } else {
            this.f3852a.a(this.c.Q(), this);
        }
        a((byte) 0);
    }

    @Override // com.kwai.filedownloader.x
    public final long i() {
        return this.i;
    }

    @Override // com.kwai.filedownloader.x
    public final long j() {
        return this.j;
    }

    @Override // com.kwai.filedownloader.x
    public final Throwable k() {
        return this.f;
    }

    @Override // com.kwai.filedownloader.x
    public final int l() {
        return this.k;
    }

    @Override // com.kwai.filedownloader.x
    public final boolean m() {
        return this.l;
    }

    @Override // com.kwai.filedownloader.x
    public final void n() {
        if (com.kwai.filedownloader.e.d.f3885a) {
            com.kwai.filedownloader.e.d.c(this, "free the task %d, when the status is %d", Integer.valueOf(q()), Byte.valueOf(this.d));
        }
        a((byte) 0);
    }

    @Override // com.kwai.filedownloader.a.c
    public final void n_() {
        if (com.kwai.filedownloader.e.d.f3885a) {
            com.kwai.filedownloader.e.d.e(this, "filedownloader:lifecycle:over %s by %d ", toString(), Byte.valueOf(f()));
        }
        this.g.b(this.i);
        if (this.c.R() != null) {
            ArrayList arrayList = (ArrayList) this.c.R().clone();
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                arrayList.get(i);
            }
        }
        r.a().e().b(this.c.Q());
    }

    @Override // com.kwai.filedownloader.x.b
    public final void o() {
        if (this.d != 10) {
            com.kwai.filedownloader.e.d.d(this, "High concurrent cause, this task %d will not start, because the of status isn't toLaunchPool: %d", Integer.valueOf(q()), Byte.valueOf(this.d));
            return;
        }
        a.AbstractC0326a Q = this.c.Q();
        com.kwai.filedownloader.a F = Q.F();
        v e = r.a().e();
        try {
            if (e.c(Q)) {
                return;
            }
            synchronized (this.f3853b) {
                if (this.d != 10) {
                    com.kwai.filedownloader.e.d.d(this, "High concurrent cause, this task %d will not start, the status can't assign to toFileDownloadService, because the status isn't toLaunchPool: %d", Integer.valueOf(q()), Byte.valueOf(this.d));
                    return;
                }
                a((byte) 11);
                h.a().b(Q);
                if (com.kwai.filedownloader.e.c.a(F.h(), F.o(), F.x(), true)) {
                    return;
                }
                boolean a2 = n.a().a(F.i(), F.l(), F.m(), F.j(), F.k(), F.A(), F.x(), this.c.P(), F.E());
                if (this.d == -2) {
                    com.kwai.filedownloader.e.d.d(this, "High concurrent cause, this task %d will be paused,because of the status is paused, so the pause action must be applied", Integer.valueOf(q()));
                    if (!a2) {
                        return;
                    }
                    n.a().a(q());
                } else if (a2) {
                    e.b(Q);
                } else if (e.c(Q)) {
                } else {
                    MessageSnapshot a3 = a(new RuntimeException("Occur Unknown Error, when request to start maybe some problem in binder, maybe the process was killed in unexpected."));
                    if (h.a().a(Q)) {
                        e.b(Q);
                        h.a().b(Q);
                    }
                    h.a().a(Q, a3);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
            h.a().a(Q, a(th));
        }
    }
}
