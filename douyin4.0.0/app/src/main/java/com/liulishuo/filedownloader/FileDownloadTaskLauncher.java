package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.ITaskHunter;
import com.liulishuo.filedownloader.message.MessageSnapshotFlow;
import com.liulishuo.filedownloader.p274g.FileDownloadExecutors;
import com.liulishuo.filedownloader.p274g.FileDownloadLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.liulishuo.filedownloader.v */
/* loaded from: classes2.dex */
public class FileDownloadTaskLauncher {

    /* renamed from: a */
    private final C4855b f27658a = new C4855b();

    FileDownloadTaskLauncher() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FileDownloadTaskLauncher.java */
    /* renamed from: com.liulishuo.filedownloader.v$a */
    /* loaded from: classes2.dex */
    public static class C4854a {

        /* renamed from: a */
        private static final FileDownloadTaskLauncher f27659a = new FileDownloadTaskLauncher();

        private C4854a() {
        }

        static {
            MessageSnapshotFlow.m13611a().m13609a(new MessageSnapshotGate());
        }
    }

    /* renamed from: a */
    public static FileDownloadTaskLauncher m13396a() {
        return C4854a.f27659a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m13395a(ITaskHunter.AbstractC4773b bVar) {
        this.f27658a.m13389a(bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public synchronized void m13393b() {
        this.f27658a.m13390a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public synchronized void m13392b(ITaskHunter.AbstractC4773b bVar) {
        this.f27658a.m13386b(bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m13394a(FileDownloadListener lVar) {
        this.f27658a.m13388a(lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FileDownloadTaskLauncher.java */
    /* renamed from: com.liulishuo.filedownloader.v$b */
    /* loaded from: classes2.dex */
    public static class C4855b {

        /* renamed from: a */
        private ThreadPoolExecutor f27660a;

        /* renamed from: b */
        private LinkedBlockingQueue<Runnable> f27661b;

        C4855b() {
            m13387b();
        }

        /* renamed from: a */
        public void m13389a(ITaskHunter.AbstractC4773b bVar) {
            this.f27660a.execute(new RunnableC4856c(bVar));
        }

        /* renamed from: b */
        public void m13386b(ITaskHunter.AbstractC4773b bVar) {
            this.f27661b.remove(bVar);
        }

        /* renamed from: a */
        public void m13388a(FileDownloadListener lVar) {
            if (lVar == null) {
                FileDownloadLog.m13736d(this, "want to expire by listener, but the listener provided is null", new Object[0]);
                return;
            }
            ArrayList<Runnable> arrayList = new ArrayList();
            Iterator<Runnable> it = this.f27661b.iterator();
            while (it.hasNext()) {
                Runnable next = it.next();
                RunnableC4856c cVar = (RunnableC4856c) next;
                if (cVar.m13384a(lVar)) {
                    cVar.m13385a();
                    arrayList.add(next);
                }
            }
            if (!arrayList.isEmpty()) {
                if (FileDownloadLog.f27424a) {
                    FileDownloadLog.m13737c(this, "expire %d tasks with listener[%s]", Integer.valueOf(arrayList.size()), lVar);
                }
                for (Runnable runnable : arrayList) {
                    this.f27660a.remove(runnable);
                }
            }
        }

        /* renamed from: a */
        public void m13390a() {
            if (FileDownloadLog.f27424a) {
                FileDownloadLog.m13737c(this, "expire %d tasks", Integer.valueOf(this.f27661b.size()));
            }
            this.f27660a.shutdownNow();
            m13387b();
        }

        /* renamed from: b */
        private void m13387b() {
            this.f27661b = new LinkedBlockingQueue<>();
            this.f27660a = FileDownloadExecutors.m13754a(3, this.f27661b, "LauncherTask");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FileDownloadTaskLauncher.java */
    /* renamed from: com.liulishuo.filedownloader.v$c */
    /* loaded from: classes2.dex */
    public static class RunnableC4856c implements Runnable {

        /* renamed from: a */
        private final ITaskHunter.AbstractC4773b f27662a;

        /* renamed from: b */
        private boolean f27663b = false;

        RunnableC4856c(ITaskHunter.AbstractC4773b bVar) {
            this.f27662a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f27663b) {
                this.f27662a.mo13835r();
            }
        }

        /* renamed from: a */
        public boolean m13384a(FileDownloadListener lVar) {
            ITaskHunter.AbstractC4773b bVar = this.f27662a;
            return bVar != null && bVar.mo13857a(lVar);
        }

        public boolean equals(Object obj) {
            return super.equals(obj) || obj == this.f27662a;
        }

        /* renamed from: a */
        public void m13385a() {
            this.f27663b = true;
        }
    }
}
