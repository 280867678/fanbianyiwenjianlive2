package com.liulishuo.filedownloader;

import android.app.Notification;
import android.os.Looper;
import java.io.File;

/* renamed from: com.liulishuo.filedownloader.i */
/* loaded from: classes2.dex */
public class FileDownloadLine {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FileDownloadLine.java */
    /* renamed from: com.liulishuo.filedownloader.i$b */
    /* loaded from: classes2.dex */
    public interface AbstractC4441b {
        /* renamed from: a */
        void mo11256a();

        /* renamed from: b */
        Object mo11255b();
    }

    /* renamed from: a */
    public void m11261a(final int i, final Notification notification) {
        if (FileDownloader.m10981a().m10945j()) {
            FileDownloader.m10981a().m10979a(i, notification);
        } else {
            m11259a(new AbstractC4441b() { // from class: com.liulishuo.filedownloader.i.1
                @Override // com.liulishuo.filedownloader.FileDownloadLine.AbstractC4441b
                /* renamed from: b */
                public Object mo11255b() {
                    return null;
                }

                @Override // com.liulishuo.filedownloader.FileDownloadLine.AbstractC4441b
                /* renamed from: a */
                public void mo11256a() {
                    FileDownloader.m10981a().m10979a(i, notification);
                }
            });
        }
    }

    /* renamed from: a */
    public long m11262a(final int i) {
        if (FileDownloader.m10981a().m10945j()) {
            return FileDownloader.m10981a().m10954d(i);
        }
        AbstractC4441b bVar = new AbstractC4441b() { // from class: com.liulishuo.filedownloader.i.2

            /* renamed from: c */
            private long f25288c;

            @Override // com.liulishuo.filedownloader.FileDownloadLine.AbstractC4441b
            /* renamed from: a */
            public void mo11256a() {
                this.f25288c = FileDownloader.m10981a().m10954d(i);
            }

            @Override // com.liulishuo.filedownloader.FileDownloadLine.AbstractC4441b
            /* renamed from: b */
            public Object mo11255b() {
                return Long.valueOf(this.f25288c);
            }
        };
        m11259a(bVar);
        return ((Long) bVar.mo11255b()).longValue();
    }

    /* renamed from: b */
    public long m11258b(final int i) {
        if (FileDownloader.m10981a().m10945j()) {
            return FileDownloader.m10981a().m10952e(i);
        }
        AbstractC4441b bVar = new AbstractC4441b() { // from class: com.liulishuo.filedownloader.i.3

            /* renamed from: c */
            private long f25291c;

            @Override // com.liulishuo.filedownloader.FileDownloadLine.AbstractC4441b
            /* renamed from: a */
            public void mo11256a() {
                this.f25291c = FileDownloader.m10981a().m10952e(i);
            }

            @Override // com.liulishuo.filedownloader.FileDownloadLine.AbstractC4441b
            /* renamed from: b */
            public Object mo11255b() {
                return Long.valueOf(this.f25291c);
            }
        };
        m11259a(bVar);
        return ((Long) bVar.mo11255b()).longValue();
    }

    /* renamed from: a */
    public byte m11260a(final int i, final String str) {
        if (FileDownloader.m10981a().m10945j()) {
            return FileDownloader.m10981a().m10960b(i, str);
        }
        if (str != null && new File(str).exists()) {
            return (byte) -3;
        }
        AbstractC4441b bVar = new AbstractC4441b() { // from class: com.liulishuo.filedownloader.i.4

            /* renamed from: d */
            private byte f25295d;

            @Override // com.liulishuo.filedownloader.FileDownloadLine.AbstractC4441b
            /* renamed from: a */
            public void mo11256a() {
                this.f25295d = FileDownloader.m10981a().m10960b(i, str);
            }

            @Override // com.liulishuo.filedownloader.FileDownloadLine.AbstractC4441b
            /* renamed from: b */
            public Object mo11255b() {
                return Byte.valueOf(this.f25295d);
            }
        };
        m11259a(bVar);
        return ((Byte) bVar.mo11255b()).byteValue();
    }

    /* renamed from: a */
    private void m11259a(AbstractC4441b bVar) {
        RunnableC4440a aVar = new RunnableC4440a(bVar);
        synchronized (aVar) {
            FileDownloader.m10981a().m10970a(aVar);
            if (!aVar.m11257a()) {
                if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
                    try {
                        aVar.wait(200000L);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                } else {
                    throw new IllegalThreadStateException("Sorry, FileDownloader can not block the main thread, because the system is also  callbacks ServiceConnection#onServiceConnected method in the main thread.");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FileDownloadLine.java */
    /* renamed from: com.liulishuo.filedownloader.i$a */
    /* loaded from: classes2.dex */
    public static class RunnableC4440a implements Runnable {

        /* renamed from: a */
        private boolean f25296a = false;

        /* renamed from: b */
        private final AbstractC4441b f25297b;

        RunnableC4440a(AbstractC4441b bVar) {
            this.f25297b = bVar;
        }

        /* renamed from: a */
        public boolean m11257a() {
            return this.f25296a;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this) {
                this.f25297b.mo11256a();
                this.f25296a = true;
                notifyAll();
            }
        }
    }
}
