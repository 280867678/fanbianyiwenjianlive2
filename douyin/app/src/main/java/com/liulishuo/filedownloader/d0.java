package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.a;
import com.liulishuo.filedownloader.event.DownloadServiceConnectChangedEvent;
import com.liulishuo.filedownloader.n0.d;
import com.liulishuo.filedownloader.n0.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: LostServiceConnectedHandler.java */
/* loaded from: classes2.dex */
public class d0 extends f implements z {

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<a.b> f7830b = new ArrayList<>();

    @Override // com.liulishuo.filedownloader.f
    public void a() {
        a0 d2 = v.m().d();
        if (e.f7971a) {
            e.a(this, "The downloader service is connected.", new Object[0]);
        }
        synchronized (this.f7830b) {
            this.f7830b.clear();
            ArrayList arrayList = new ArrayList(d2.a());
            for (a.b bVar : (List) this.f7830b.clone()) {
                int s = bVar.s();
                if (d2.a(s)) {
                    bVar.T().u().a();
                    if (!arrayList.contains(Integer.valueOf(s))) {
                        arrayList.add(Integer.valueOf(s));
                    }
                } else {
                    bVar.o();
                }
            }
            d2.a(arrayList);
        }
    }

    @Override // com.liulishuo.filedownloader.f
    public void b() {
        if (c() == DownloadServiceConnectChangedEvent.ConnectStatus.lost) {
            a0 d2 = v.m().d();
            if (e.f7971a) {
                e.a(this, "lost the connection to the file download service, and current active task size is %d", Integer.valueOf(k.d().c()));
            }
            if (k.d().c() > 0) {
                synchronized (this.f7830b) {
                    k.d().a(this.f7830b);
                    Iterator<a.b> it = this.f7830b.iterator();
                    while (it.hasNext()) {
                        it.next().f();
                    }
                    d2.b();
                }
                try {
                    v.m().a();
                } catch (IllegalStateException unused) {
                    e.e(this, "restart service failed, you may need to restart downloading manually when the app comes back to foreground", new Object[0]);
                }
            }
        } else if (k.d().c() > 0) {
            e.e(this, "file download service has be unbound but the size of active tasks are not empty %d ", Integer.valueOf(k.d().c()));
        }
    }

    @Override // com.liulishuo.filedownloader.z
    public void c(a.b bVar) {
        if (!this.f7830b.isEmpty()) {
            synchronized (this.f7830b) {
                this.f7830b.remove(bVar);
            }
        }
    }

    @Override // com.liulishuo.filedownloader.z
    public boolean a(a.b bVar) {
        return !this.f7830b.isEmpty() && this.f7830b.contains(bVar);
    }

    @Override // com.liulishuo.filedownloader.z
    public boolean b(a.b bVar) {
        if (!v.m().g()) {
            synchronized (this.f7830b) {
                if (!v.m().g()) {
                    if (e.f7971a) {
                        e.a(this, "Waiting for connecting with the downloader service... %d", Integer.valueOf(bVar.T().a()));
                    }
                    FileDownloadServiceProxy.c().b(d.a());
                    if (!this.f7830b.contains(bVar)) {
                        bVar.f();
                        this.f7830b.add(bVar);
                    }
                    return true;
                }
            }
        }
        c(bVar);
        return false;
    }
}
