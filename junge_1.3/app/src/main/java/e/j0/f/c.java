package e.j0.f;

import b.b.a.a.a;
import d.j.b.d;
import e.j0.f.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public boolean f3055a;

    /* renamed from: b  reason: collision with root package name */
    public a f3056b;

    /* renamed from: c  reason: collision with root package name */
    public final List<a> f3057c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    public boolean f3058d;

    /* renamed from: e  reason: collision with root package name */
    public final d f3059e;

    /* renamed from: f  reason: collision with root package name */
    public final String f3060f;

    public c(d dVar, String str) {
        d.d(dVar, "taskRunner");
        d.d(str, "name");
        this.f3059e = dVar;
        this.f3060f = str;
    }

    public final void a() {
        byte[] bArr = e.j0.c.f3038a;
        synchronized (this.f3059e) {
            if (b()) {
                this.f3059e.e(this);
            }
        }
    }

    public final boolean b() {
        a aVar = this.f3056b;
        if (aVar != null) {
            d.b(aVar);
            if (aVar.f3053d) {
                this.f3058d = true;
            }
        }
        boolean z = false;
        for (int size = this.f3057c.size() - 1; size >= 0; size--) {
            if (this.f3057c.get(size).f3053d) {
                a aVar2 = this.f3057c.get(size);
                d.j.getClass();
                if (d.i.isLoggable(Level.FINE)) {
                    a.a(aVar2, this, "canceled");
                }
                this.f3057c.remove(size);
                z = true;
            }
        }
        return z;
    }

    public final void c(a aVar, long j) {
        d.d(aVar, "task");
        synchronized (this.f3059e) {
            if (!this.f3055a) {
                if (d(aVar, j, false)) {
                    this.f3059e.e(this);
                }
            } else if (aVar.f3053d) {
                d.j.getClass();
                if (d.i.isLoggable(Level.FINE)) {
                    a.a(aVar, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                d.j.getClass();
                if (d.i.isLoggable(Level.FINE)) {
                    a.a(aVar, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    public final boolean d(a aVar, long j, boolean z) {
        StringBuilder sb;
        String str;
        d.d(aVar, "task");
        d.d(this, "queue");
        c cVar = aVar.f3050a;
        if (cVar != this) {
            if (cVar == null) {
                aVar.f3050a = this;
            } else {
                throw new IllegalStateException("task is in multiple queues".toString());
            }
        }
        long d2 = this.f3059e.f3067g.d();
        long j2 = d2 + j;
        int indexOf = this.f3057c.indexOf(aVar);
        if (indexOf != -1) {
            if (aVar.f3051b <= j2) {
                d.b bVar = d.j;
                if (d.i.isLoggable(Level.FINE)) {
                    a.a(aVar, this, "already scheduled");
                }
                return false;
            }
            this.f3057c.remove(indexOf);
        }
        aVar.f3051b = j2;
        d.b bVar2 = d.j;
        if (d.i.isLoggable(Level.FINE)) {
            if (z) {
                sb = new StringBuilder();
                str = "run again after ";
            } else {
                sb = new StringBuilder();
                str = "scheduled after ";
            }
            sb.append(str);
            sb.append(a.t(j2 - d2));
            a.a(aVar, this, sb.toString());
        }
        Iterator<a> it = this.f3057c.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (it.next().f3051b - d2 > j) {
                break;
            }
            i++;
        }
        if (i == -1) {
            i = this.f3057c.size();
        }
        this.f3057c.add(i, aVar);
        return i == 0;
    }

    public final void e() {
        byte[] bArr = e.j0.c.f3038a;
        synchronized (this.f3059e) {
            this.f3055a = true;
            if (b()) {
                this.f3059e.e(this);
            }
        }
    }

    public String toString() {
        return this.f3060f;
    }
}
