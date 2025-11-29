package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.a;
import com.liulishuo.filedownloader.message.MessageSnapshot;
import com.liulishuo.filedownloader.message.d;
import com.liulishuo.filedownloader.n0.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: FileDownloadList.java */
/* loaded from: classes2.dex */
public class k {

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<a.b> f7924a;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FileDownloadList.java */
    /* loaded from: classes2.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private static final k f7925a = new k();

        private b() {
        }
    }

    public static k d() {
        return b.f7925a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int a(int i) {
        int i2;
        synchronized (this.f7924a) {
            Iterator<a.b> it = this.f7924a.iterator();
            i2 = 0;
            while (it.hasNext()) {
                if (it.next().c(i)) {
                    i2++;
                }
            }
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b() {
        return this.f7924a.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int c() {
        return this.f7924a.size();
    }

    private k() {
        this.f7924a = new ArrayList<>();
    }

    public a.b b(int i) {
        synchronized (this.f7924a) {
            Iterator<a.b> it = this.f7924a.iterator();
            while (it.hasNext()) {
                a.b next = it.next();
                if (next.c(i)) {
                    return next;
                }
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<a.b> c(int i) {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f7924a) {
            Iterator<a.b> it = this.f7924a.iterator();
            while (it.hasNext()) {
                a.b next = it.next();
                if (next.c(i) && !next.R()) {
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<a.b> d(int i) {
        byte U;
        ArrayList arrayList = new ArrayList();
        synchronized (this.f7924a) {
            Iterator<a.b> it = this.f7924a.iterator();
            while (it.hasNext()) {
                a.b next = it.next();
                if (next.c(i) && !next.R() && (U = next.T().U()) != 0 && U != 10) {
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<a.b> a(l lVar) {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f7924a) {
            Iterator<a.b> it = this.f7924a.iterator();
            while (it.hasNext()) {
                a.b next = it.next();
                if (next.a(lVar)) {
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(a.b bVar) {
        if (!bVar.L()) {
            synchronized (this.f7924a) {
                if (this.f7924a.contains(bVar)) {
                    e.e(this, "already has %s", bVar);
                } else {
                    bVar.W();
                    this.f7924a.add(bVar);
                    if (e.f7971a) {
                        e.d(this, "add list in all %s %d %d", bVar, Byte.valueOf(bVar.T().U()), Integer.valueOf(this.f7924a.size()));
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean c(a.b bVar) {
        return this.f7924a.isEmpty() || !this.f7924a.contains(bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<a.b> a(int i, l lVar) {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f7924a) {
            Iterator<a.b> it = this.f7924a.iterator();
            while (it.hasNext()) {
                a.b next = it.next();
                if (next.T().K() == lVar && !next.T().y()) {
                    next.d(i);
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a.b[] a() {
        a.b[] bVarArr;
        synchronized (this.f7924a) {
            bVarArr = (a.b[]) this.f7924a.toArray(new a.b[this.f7924a.size()]);
        }
        return bVarArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(List<a.b> list) {
        synchronized (this.f7924a) {
            Iterator<a.b> it = this.f7924a.iterator();
            while (it.hasNext()) {
                a.b next = it.next();
                if (!list.contains(next)) {
                    list.add(next);
                }
            }
            this.f7924a.clear();
        }
    }

    public boolean a(a.b bVar, MessageSnapshot messageSnapshot) {
        boolean remove;
        byte U = messageSnapshot.U();
        synchronized (this.f7924a) {
            remove = this.f7924a.remove(bVar);
            if (remove && this.f7924a.size() == 0 && FileDownloadServiceProxy.c().f()) {
                v.m().a(true);
            }
        }
        if (e.f7971a && this.f7924a.size() == 0) {
            e.d(this, "remove %s left %d %d", bVar, Byte.valueOf(U), Integer.valueOf(this.f7924a.size()));
        }
        if (remove) {
            x m = bVar.v().m();
            if (U == -4) {
                m.g(messageSnapshot);
            } else if (U == -3) {
                m.i(d.a(messageSnapshot));
            } else if (U == -2) {
                m.b(messageSnapshot);
            } else if (U == -1) {
                m.c(messageSnapshot);
            }
        } else {
            e.b(this, "remove error, not exist: %s %d", bVar, Byte.valueOf(U));
        }
        return remove;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(a.b bVar) {
        if (!bVar.T().y()) {
            bVar.I();
        }
        if (bVar.v().m().b()) {
            b(bVar);
        }
    }
}
