package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.ITaskHunter;
import com.liulishuo.filedownloader.message.MessageSnapshotFlow;
import com.liulishuo.filedownloader.p250g.FileDownloadExecutors;
import com.liulishuo.filedownloader.p250g.FileDownloadLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.liulishuo.filedownloader.v */
/* loaded from: classes2.dex */
public class FileDownloadTaskLauncher {

    /* renamed from: a */
    private final C4466b f25474a = new C4466b();

    FileDownloadTaskLauncher() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FileDownloadTaskLauncher.java */
    /* renamed from: com.liulishuo.filedownloader.v$a */
    /* loaded from: classes2.dex */
    public static class C4465a {

        /* renamed from: a */
        private static final FileDownloadTaskLauncher f25475a = new FileDownloadTaskLauncher();

        private C4465a() {
        }

        static {
            MessageSnapshotFlow.m11209a().m11207a(new MessageSnapshotGate());
        }
    }

    /* renamed from: a */
    public static FileDownloadTaskLauncher m10994a() {
        return C4465a.f25475a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m10993a(ITaskHunter.AbstractC4384b bVar) {
        this.f25474a.m10987a(bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public synchronized void m10991b() {
        this.f25474a.m10988a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public synchronized void m10990b(ITaskHunter.AbstractC4384b bVar) {
        this.f25474a.m10984b(bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m10992a(FileDownloadListener lVar) {
        this.f25474a.m10986a(lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FileDownloadTaskLauncher.java */
    /* renamed from: com.liulishuo.filedownloader.v$b */
    /* loaded from: classes2.dex */
    public static class C4466b {

        /* renamed from: a */
        private ThreadPoolExecutor f25476a;

        /* renamed from: b */
        private LinkedBlockingQueue<Runnable> f25477b;

        C4466b() {
            m10985b();
        }

        /* renamed from: a */
        public void m10987a(ITaskHunter.AbstractC4384b bVar) {
            this.f25476a.execute(new RunnableC4467c(bVar));
        }

        /* renamed from: b */
        public void m10984b(ITaskHunter.AbstractC4384b bVar) {
            this.f25477b.remove(bVar);
        }

        /* renamed from: a */
        public void m10986a(FileDownloadListener lVar) {
            if (lVar == null) {
                FileDownloadLog.m11334d(this, "want to expire by listener, but the listener provided is null", new Object[0]);
                return;
            }
            ArrayList<Runnable> arrayList = new ArrayList();
            Iterator<Runnable> it = this.f25477b.iterator();
            while (it.hasNext()) {
                Runnable next = it.next();
                RunnableC4467c cVar = (RunnableC4467c) next;
                if (cVar.m10982a(lVar)) {
                    cVar.m10983a();
                    arrayList.add(next);
                }
            }
            if (!arrayList.isEmpty()) {
                if (FileDownloadLog.f25240a) {
                    FileDownloadLog.m11335c(this, "expire %d tasks with listener[%s]", Integer.valueOf(arrayList.size()), lVar);
                }
                for (Runnable runnable : arrayList) {
                    this.f25476a.remove(runnable);
                }
            }
        }

        /* renamed from: a */
        public void m10988a() {
            if (FileDownloadLog.f25240a) {
                FileDownloadLog.m11335c(this, "expire %d tasks", Integer.valueOf(this.f25477b.size()));
            }
            this.f25476a.shutdownNow();
            m10985b();
        }

        /* renamed from: b */
        private void m10985b() {
            this.f25477b = new LinkedBlockingQueue<>();
            this.f25476a = FileDownloadExecutors.m11352a(3, this.f25477b, "LauncherTask");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FileDownloadTaskLauncher.java */
    /* renamed from: com.liulishuo.filedownloader.v$c */
    /* loaded from: classes2.dex */
    public static class RunnableC4467c implements Runnable {

        /* renamed from: a */
        private final ITaskHunter.AbstractC4384b f25478a;

        /* renamed from: b */
        private boolean f25479b = false;

        RunnableC4467c(ITaskHunter.AbstractC4384b bVar) {
            this.f25478a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f25479b) {
                this.f25478a.mo11433r();
            }
        }

        /* renamed from: a */
        public boolean m10982a(FileDownloadListener lVar) {
            ITaskHunter.AbstractC4384b bVar = this.f25478a;
            return bVar != null && bVar.mo11455a(lVar);
        }

        public boolean equals(Object obj) {
            return super.equals(obj) || obj == this.f25478a;
        }

        /* renamed from: a */
        public void m10983a() {
            this.f25479b = true;
        }
    }
}
