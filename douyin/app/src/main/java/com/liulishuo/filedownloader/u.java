package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.b0;
import com.liulishuo.filedownloader.n0.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FileDownloadTaskLauncher.java */
/* loaded from: classes2.dex */
public class u {

    /* renamed from: a  reason: collision with root package name */
    private final b f8014a = new b();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FileDownloadTaskLauncher.java */
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private static final u f8015a = new u();

        static {
            com.liulishuo.filedownloader.message.c.a().a(new e0());
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FileDownloadTaskLauncher.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private ThreadPoolExecutor f8016a;

        /* renamed from: b  reason: collision with root package name */
        private LinkedBlockingQueue<Runnable> f8017b;

        b() {
            b();
        }

        public void a(b0.b bVar) {
            this.f8016a.execute(new c(bVar));
        }

        public void b(b0.b bVar) {
            this.f8017b.remove(bVar);
        }

        private void b() {
            this.f8017b = new LinkedBlockingQueue<>();
            this.f8016a = com.liulishuo.filedownloader.n0.c.a(3, this.f8017b, "LauncherTask");
        }

        public void a(l lVar) {
            if (lVar == null) {
                e.e(this, "want to expire by listener, but the listener provided is null", new Object[0]);
                return;
            }
            ArrayList<Runnable> arrayList = new ArrayList();
            Iterator<Runnable> it = this.f8017b.iterator();
            while (it.hasNext()) {
                Runnable next = it.next();
                c cVar = (c) next;
                if (cVar.a(lVar)) {
                    cVar.a();
                    arrayList.add(next);
                }
            }
            if (!arrayList.isEmpty()) {
                if (e.f7971a) {
                    e.a(this, "expire %d tasks with listener[%s]", Integer.valueOf(arrayList.size()), lVar);
                }
                for (Runnable runnable : arrayList) {
                    this.f8016a.remove(runnable);
                }
            }
        }

        public void a() {
            if (e.f7971a) {
                e.a(this, "expire %d tasks", Integer.valueOf(this.f8017b.size()));
            }
            this.f8016a.shutdownNow();
            b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FileDownloadTaskLauncher.java */
    /* loaded from: classes2.dex */
    public static class c implements Runnable {
        private final b0.b o0;
        private boolean p0 = false;

        c(b0.b bVar) {
            this.o0 = bVar;
        }

        public boolean a(l lVar) {
            b0.b bVar = this.o0;
            return bVar != null && bVar.a(lVar);
        }

        public boolean equals(Object obj) {
            return super.equals(obj) || obj == this.o0;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.p0) {
                this.o0.start();
            }
        }

        public void a() {
            this.p0 = true;
        }
    }

    u() {
    }

    public static u b() {
        return a.f8015a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void a() {
        this.f8014a.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void b(b0.b bVar) {
        this.f8014a.a(bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void a(b0.b bVar) {
        this.f8014a.b(bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void a(l lVar) {
        this.f8014a.a(lVar);
    }
}
