package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.a;
import com.liulishuo.filedownloader.b0;
import com.liulishuo.filedownloader.message.MessageSnapshot;
import com.liulishuo.filedownloader.message.d;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.model.b;
import com.liulishuo.filedownloader.n0.h;
import com.liulishuo.filedownloader.w;
import java.io.File;
import java.io.IOException;
import java.security.InvalidParameterException;
import java.util.ArrayList;

/* compiled from: DownloadTaskHunter.java */
/* loaded from: classes2.dex */
public class e implements b0, b0.b, b0.a, a.d {

    /* renamed from: a  reason: collision with root package name */
    private x f7831a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f7832b;

    /* renamed from: c  reason: collision with root package name */
    private final a f7833c;
    private final w.b f;
    private final w.a g;
    private long h;
    private long i;
    private int j;
    private boolean k;
    private boolean l;
    private String m;

    /* renamed from: d  reason: collision with root package name */
    private volatile byte f7834d = 0;
    private Throwable e = null;
    private boolean n = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DownloadTaskHunter.java */
    /* loaded from: classes2.dex */
    public interface a {
        a.b C();

        ArrayList<a.AbstractC0258a> G();

        FileDownloadHeader Q();

        void a(String str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(a aVar, Object obj) {
        this.f7832b = obj;
        this.f7833c = aVar;
        c cVar = new c();
        this.f = cVar;
        this.g = cVar;
        this.f7831a = new n(aVar.C(), this);
    }

    private void e(MessageSnapshot messageSnapshot) {
        com.liulishuo.filedownloader.a T = this.f7833c.C().T();
        byte U = messageSnapshot.U();
        this.f7834d = U;
        this.k = messageSnapshot.d();
        if (U == -4) {
            this.f.a();
            int a2 = k.d().a(T.a());
            if (a2 + ((a2 > 1 || !T.S()) ? 0 : k.d().a(h.c(T.w(), T.p()))) <= 1) {
                byte a3 = FileDownloadServiceProxy.c().a(T.a());
                com.liulishuo.filedownloader.n0.e.e(this, "warn, but no mListener to receive, switch to pending %d %d", Integer.valueOf(T.a()), Integer.valueOf(a3));
                if (b.a(a3)) {
                    this.f7834d = (byte) 1;
                    this.i = messageSnapshot.i();
                    this.h = messageSnapshot.h();
                    this.f.b(this.h);
                    this.f7831a.a(((MessageSnapshot.b) messageSnapshot).g());
                    return;
                }
            }
            k.d().a(this.f7833c.C(), messageSnapshot);
        } else if (U == -3) {
            this.n = messageSnapshot.j();
            this.h = messageSnapshot.i();
            this.i = messageSnapshot.i();
            k.d().a(this.f7833c.C(), messageSnapshot);
        } else if (U == -2) {
        } else {
            if (U == -1) {
                this.e = messageSnapshot.n();
                this.h = messageSnapshot.h();
                k.d().a(this.f7833c.C(), messageSnapshot);
            } else if (U == 1) {
                this.h = messageSnapshot.h();
                this.i = messageSnapshot.i();
                this.f7831a.a(messageSnapshot);
            } else if (U == 2) {
                this.i = messageSnapshot.i();
                this.l = messageSnapshot.c();
                this.m = messageSnapshot.e();
                String k = messageSnapshot.k();
                if (k != null) {
                    if (T.Y() != null) {
                        com.liulishuo.filedownloader.n0.e.e(this, "already has mFilename[%s], but assign mFilename[%s] again", T.Y(), k);
                    }
                    this.f7833c.a(k);
                }
                this.f.b(this.h);
                this.f7831a.h(messageSnapshot);
            } else if (U == 3) {
                this.h = messageSnapshot.h();
                this.f.c(messageSnapshot.h());
                this.f7831a.f(messageSnapshot);
            } else if (U == 5) {
                this.h = messageSnapshot.h();
                this.e = messageSnapshot.n();
                this.j = messageSnapshot.b();
                this.f.a();
                this.f7831a.e(messageSnapshot);
            } else if (U == 6) {
                this.f7831a.j(messageSnapshot);
            }
        }
    }

    private int q() {
        return this.f7833c.C().T().a();
    }

    private void r() throws IOException {
        File file;
        com.liulishuo.filedownloader.a T = this.f7833c.C().T();
        if (T.t() == null) {
            T.b(h.h(T.w()));
            if (com.liulishuo.filedownloader.n0.e.f7971a) {
                com.liulishuo.filedownloader.n0.e.a(this, "save Path is null to %s", T.t());
            }
        }
        if (T.S()) {
            file = new File(T.t());
        } else {
            String j = h.j(T.t());
            if (j != null) {
                file = new File(j);
            } else {
                throw new InvalidParameterException(h.a("the provided mPath[%s] is invalid, can't find its directory", T.t()));
            }
        }
        if (!file.exists() && !file.mkdirs() && !file.exists()) {
            throw new IOException(h.a("Create parent directory failed, please make sure you have permission to create file or directory on the path: %s", file.getAbsolutePath()));
        }
    }

    @Override // com.liulishuo.filedownloader.b0
    public byte U() {
        return this.f7834d;
    }

    @Override // com.liulishuo.filedownloader.b0.a
    public boolean a(MessageSnapshot messageSnapshot) {
        if (!this.f7833c.C().T().S() || messageSnapshot.U() != -4 || U() != 2) {
            return false;
        }
        e(messageSnapshot);
        return true;
    }

    @Override // com.liulishuo.filedownloader.b0.a
    public boolean b(MessageSnapshot messageSnapshot) {
        if (!b.a(U(), messageSnapshot.U())) {
            if (com.liulishuo.filedownloader.n0.e.f7971a) {
                com.liulishuo.filedownloader.n0.e.a(this, "can't update mStatus change by keep ahead, %d, but the current mStatus is %d, %d", Byte.valueOf(this.f7834d), Byte.valueOf(U()), Integer.valueOf(q()));
            }
            return false;
        }
        e(messageSnapshot);
        return true;
    }

    @Override // com.liulishuo.filedownloader.b0.a
    public boolean c(MessageSnapshot messageSnapshot) {
        if (!b.a(this.f7833c.C().T())) {
            return false;
        }
        e(messageSnapshot);
        return true;
    }

    @Override // com.liulishuo.filedownloader.b0.a
    public boolean d(MessageSnapshot messageSnapshot) {
        byte U = U();
        byte U2 = messageSnapshot.U();
        if (-2 == U && b.a(U2)) {
            if (com.liulishuo.filedownloader.n0.e.f7971a) {
                com.liulishuo.filedownloader.n0.e.a(this, "High concurrent cause, callback pending, but has already be paused %d", Integer.valueOf(q()));
            }
            return true;
        } else if (!b.b(U, U2)) {
            if (com.liulishuo.filedownloader.n0.e.f7971a) {
                com.liulishuo.filedownloader.n0.e.a(this, "can't update mStatus change by keep flow, %d, but the current mStatus is %d, %d", Byte.valueOf(this.f7834d), Byte.valueOf(U()), Integer.valueOf(q()));
            }
            return false;
        } else {
            e(messageSnapshot);
            return true;
        }
    }

    @Override // com.liulishuo.filedownloader.b0
    public void f() {
        if (com.liulishuo.filedownloader.n0.e.f7971a) {
            com.liulishuo.filedownloader.n0.e.a(this, "free the task %d, when the status is %d", Integer.valueOf(q()), Byte.valueOf(this.f7834d));
        }
        this.f7834d = (byte) 0;
    }

    @Override // com.liulishuo.filedownloader.w.a
    public int g() {
        return this.g.g();
    }

    @Override // com.liulishuo.filedownloader.b0
    public boolean h() {
        return this.n;
    }

    @Override // com.liulishuo.filedownloader.b0
    public long i() {
        return this.i;
    }

    @Override // com.liulishuo.filedownloader.b0
    public Throwable j() {
        return this.e;
    }

    @Override // com.liulishuo.filedownloader.b0
    public void k() {
        boolean z;
        synchronized (this.f7832b) {
            if (this.f7834d != 0) {
                com.liulishuo.filedownloader.n0.e.e(this, "High concurrent cause, this task %d will not input to launch pool, because of the status isn't idle : %d", Integer.valueOf(q()), Byte.valueOf(this.f7834d));
                return;
            }
            this.f7834d = (byte) 10;
            a.b C = this.f7833c.C();
            com.liulishuo.filedownloader.a T = C.T();
            if (o.b()) {
                o.a().a(T);
            }
            if (com.liulishuo.filedownloader.n0.e.f7971a) {
                com.liulishuo.filedownloader.n0.e.d(this, "call start Url[%s], Path[%s] Listener[%s], Tag[%s]", T.w(), T.t(), T.K(), T.getTag());
            }
            try {
                r();
                z = true;
            } catch (Throwable th) {
                k.d().a(C);
                k.d().a(C, a(th));
                z = false;
            }
            if (z) {
                u.b().b(this);
            }
            if (com.liulishuo.filedownloader.n0.e.f7971a) {
                com.liulishuo.filedownloader.n0.e.d(this, "the task[%d] has been into the launch pool.", Integer.valueOf(q()));
            }
        }
    }

    @Override // com.liulishuo.filedownloader.b0
    public long l() {
        return this.h;
    }

    @Override // com.liulishuo.filedownloader.b0.a
    public x m() {
        return this.f7831a;
    }

    @Override // com.liulishuo.filedownloader.a.d
    public void n() {
        com.liulishuo.filedownloader.a T = this.f7833c.C().T();
        if (o.b()) {
            o.a().b(T);
        }
        if (com.liulishuo.filedownloader.n0.e.f7971a) {
            com.liulishuo.filedownloader.n0.e.d(this, "filedownloader:lifecycle:over %s by %d ", toString(), Byte.valueOf(U()));
        }
        this.f.a(this.h);
        if (this.f7833c.G() != null) {
            ArrayList arrayList = (ArrayList) this.f7833c.G().clone();
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((a.AbstractC0258a) arrayList.get(i)).a(T);
            }
        }
        v.m().c().c(this.f7833c.C());
    }

    @Override // com.liulishuo.filedownloader.a.d
    public void o() {
        if (o.b() && U() == 6) {
            o.a().d(this.f7833c.C().T());
        }
    }

    @Override // com.liulishuo.filedownloader.a.d
    public void p() {
        if (o.b()) {
            o.a().c(this.f7833c.C().T());
        }
        if (com.liulishuo.filedownloader.n0.e.f7971a) {
            com.liulishuo.filedownloader.n0.e.d(this, "filedownloader:lifecycle:start %s by %d ", toString(), Byte.valueOf(U()));
        }
    }

    @Override // com.liulishuo.filedownloader.b0
    public boolean pause() {
        if (b.b(U())) {
            if (com.liulishuo.filedownloader.n0.e.f7971a) {
                com.liulishuo.filedownloader.n0.e.a(this, "High concurrent cause, Already is over, can't pause again, %d %d", Byte.valueOf(U()), Integer.valueOf(this.f7833c.C().T().a()));
            }
            return false;
        }
        this.f7834d = (byte) -2;
        a.b C = this.f7833c.C();
        com.liulishuo.filedownloader.a T = C.T();
        u.b().a(this);
        if (com.liulishuo.filedownloader.n0.e.f7971a) {
            com.liulishuo.filedownloader.n0.e.d(this, "the task[%d] has been expired from the launch pool.", Integer.valueOf(q()));
        }
        if (v.m().g()) {
            FileDownloadServiceProxy.c().b(T.a());
        } else if (com.liulishuo.filedownloader.n0.e.f7971a) {
            com.liulishuo.filedownloader.n0.e.a(this, "request pause the task[%d] to the download service, but the download service isn't connected yet.", Integer.valueOf(T.a()));
        }
        k.d().a(C);
        k.d().a(C, d.a(T));
        v.m().c().c(C);
        return true;
    }

    @Override // com.liulishuo.filedownloader.b0.b
    public void start() {
        if (this.f7834d != 10) {
            com.liulishuo.filedownloader.n0.e.e(this, "High concurrent cause, this task %d will not start, because the of status isn't toLaunchPool: %d", Integer.valueOf(q()), Byte.valueOf(this.f7834d));
            return;
        }
        a.b C = this.f7833c.C();
        com.liulishuo.filedownloader.a T = C.T();
        z c2 = v.m().c();
        try {
            if (!c2.b(C)) {
                synchronized (this.f7832b) {
                    if (this.f7834d != 10) {
                        com.liulishuo.filedownloader.n0.e.e(this, "High concurrent cause, this task %d will not start, the status can't assign to toFileDownloadService, because the status isn't toLaunchPool: %d", Integer.valueOf(q()), Byte.valueOf(this.f7834d));
                        return;
                    }
                    this.f7834d = b.f7959b;
                    k.d().a(C);
                    if (!com.liulishuo.filedownloader.n0.d.a(T.a(), T.p(), T.P(), true)) {
                        boolean a2 = FileDownloadServiceProxy.c().a(T.w(), T.t(), T.S(), T.N(), T.z(), T.D(), T.P(), this.f7833c.Q(), T.B());
                        if (this.f7834d == -2) {
                            com.liulishuo.filedownloader.n0.e.e(this, "High concurrent cause, this task %d will be paused,because of the status is paused, so the pause action must be applied", Integer.valueOf(q()));
                            if (a2) {
                                FileDownloadServiceProxy.c().b(q());
                            }
                        } else if (a2) {
                            c2.c(C);
                        } else if (!c2.b(C)) {
                            MessageSnapshot a3 = a(new RuntimeException("Occur Unknown Error, when request to start maybe some problem in binder, maybe the process was killed in unexpected."));
                            if (k.d().c(C)) {
                                c2.c(C);
                                k.d().a(C);
                            }
                            k.d().a(C, a3);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
            k.d().a(C, a(th));
        }
    }

    @Override // com.liulishuo.filedownloader.b0
    public boolean c() {
        return this.l;
    }

    @Override // com.liulishuo.filedownloader.b0.a
    public MessageSnapshot a(Throwable th) {
        this.f7834d = (byte) -1;
        this.e = th;
        return d.a(q(), l(), th);
    }

    @Override // com.liulishuo.filedownloader.b0
    public int b() {
        return this.j;
    }

    @Override // com.liulishuo.filedownloader.b0
    public void a() {
        this.e = null;
        this.m = null;
        this.l = false;
        this.j = 0;
        this.n = false;
        this.k = false;
        this.h = 0L;
        this.i = 0L;
        this.f.a();
        if (b.b(this.f7834d)) {
            this.f7831a.d();
            this.f7831a = new n(this.f7833c.C(), this);
        } else {
            this.f7831a.a(this.f7833c.C(), this);
        }
        this.f7834d = (byte) 0;
    }

    @Override // com.liulishuo.filedownloader.b0
    public boolean d() {
        return this.k;
    }

    @Override // com.liulishuo.filedownloader.w.a
    public void a(int i) {
        this.g.a(i);
    }

    @Override // com.liulishuo.filedownloader.b0.b
    public boolean a(l lVar) {
        return this.f7833c.C().T().K() == lVar;
    }

    @Override // com.liulishuo.filedownloader.b0
    public String e() {
        return this.m;
    }
}
