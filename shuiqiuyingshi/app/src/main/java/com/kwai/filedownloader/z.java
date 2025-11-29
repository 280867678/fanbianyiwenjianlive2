package com.kwai.filedownloader;

import com.kwai.filedownloader.a;
import com.kwai.filedownloader.event.DownloadServiceConnectChangedEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public final class z extends e implements v {

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<a.AbstractC0326a> f3962a = new ArrayList<>();

    @Override // com.kwai.filedownloader.e
    public final void a() {
        w d = r.a().d();
        if (com.kwai.filedownloader.e.d.f3885a) {
            com.kwai.filedownloader.e.d.c(this, "The downloader service is connected.", new Object[0]);
        }
        synchronized (this.f3962a) {
            this.f3962a.clear();
            ArrayList arrayList = new ArrayList(d.b());
            for (a.AbstractC0326a abstractC0326a : (List) this.f3962a.clone()) {
                int I = abstractC0326a.I();
                if (d.a(I)) {
                    abstractC0326a.F().a().a();
                    if (!arrayList.contains(Integer.valueOf(I))) {
                        arrayList.add(Integer.valueOf(I));
                    }
                } else {
                    abstractC0326a.N();
                }
            }
            d.a(arrayList);
        }
    }

    @Override // com.kwai.filedownloader.v
    public final boolean a(a.AbstractC0326a abstractC0326a) {
        return !this.f3962a.isEmpty() && this.f3962a.contains(abstractC0326a);
    }

    @Override // com.kwai.filedownloader.e
    public final void b() {
        if (c() != DownloadServiceConnectChangedEvent.ConnectStatus.lost) {
            if (h.a().b() <= 0) {
                return;
            }
            com.kwai.filedownloader.e.d.d(this, "file download service has be unbound but the size of active tasks are not empty %d ", Integer.valueOf(h.a().b()));
            return;
        }
        w d = r.a().d();
        if (com.kwai.filedownloader.e.d.f3885a) {
            com.kwai.filedownloader.e.d.c(this, "lost the connection to the file download service, and current active task size is %d", Integer.valueOf(h.a().b()));
        }
        if (h.a().b() <= 0) {
            return;
        }
        synchronized (this.f3962a) {
            h.a().a(this.f3962a);
            Iterator<a.AbstractC0326a> it = this.f3962a.iterator();
            while (it.hasNext()) {
                it.next().M();
            }
            d.a();
        }
        r.a().b();
    }

    @Override // com.kwai.filedownloader.v
    public final void b(a.AbstractC0326a abstractC0326a) {
        if (!this.f3962a.isEmpty()) {
            synchronized (this.f3962a) {
                this.f3962a.remove(abstractC0326a);
            }
        }
    }

    @Override // com.kwai.filedownloader.v
    public final boolean c(a.AbstractC0326a abstractC0326a) {
        r.a();
        if (!r.c()) {
            synchronized (this.f3962a) {
                r.a();
                if (!r.c()) {
                    if (com.kwai.filedownloader.e.d.f3885a) {
                        com.kwai.filedownloader.e.d.c(this, "Waiting for connecting with the downloader service... %d", Integer.valueOf(abstractC0326a.F().h()));
                    }
                    n.a().a(com.kwai.filedownloader.e.c.a());
                    if (!this.f3962a.contains(abstractC0326a)) {
                        abstractC0326a.M();
                        this.f3962a.add(abstractC0326a);
                    }
                    return true;
                }
            }
        }
        b(abstractC0326a);
        return false;
    }
}
