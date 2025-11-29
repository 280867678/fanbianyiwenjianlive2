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
    public interface AbstractC4830b {
        /* renamed from: a */
        void mo13658a();

        /* renamed from: b */
        Object mo13657b();
    }

    /* renamed from: a */
    public void m13663a(final int i, final Notification notification) {
        if (FileDownloader.m13383a().m13347j()) {
            FileDownloader.m13383a().m13381a(i, notification);
        } else {
            m13661a(new AbstractC4830b() { // from class: com.liulishuo.filedownloader.i.1
                @Override // com.liulishuo.filedownloader.FileDownloadLine.AbstractC4830b
                /* renamed from: b */
                public Object mo13657b() {
                    return null;
                }

                @Override // com.liulishuo.filedownloader.FileDownloadLine.AbstractC4830b
                /* renamed from: a */
                public void mo13658a() {
                    FileDownloader.m13383a().m13381a(i, notification);
                }
            });
        }
    }

    /* renamed from: a */
    public long m13664a(final int i) {
        if (FileDownloader.m13383a().m13347j()) {
            return FileDownloader.m13383a().m13356d(i);
        }
        AbstractC4830b bVar = new AbstractC4830b() { // from class: com.liulishuo.filedownloader.i.2

            /* renamed from: c */
            private long f27472c;

            @Override // com.liulishuo.filedownloader.FileDownloadLine.AbstractC4830b
            /* renamed from: a */
            public void mo13658a() {
                this.f27472c = FileDownloader.m13383a().m13356d(i);
            }

            @Override // com.liulishuo.filedownloader.FileDownloadLine.AbstractC4830b
            /* renamed from: b */
            public Object mo13657b() {
                return Long.valueOf(this.f27472c);
            }
        };
        m13661a(bVar);
        return ((Long) bVar.mo13657b()).longValue();
    }

    /* renamed from: b */
    public long m13660b(final int i) {
        if (FileDownloader.m13383a().m13347j()) {
            return FileDownloader.m13383a().m13354e(i);
        }
        AbstractC4830b bVar = new AbstractC4830b() { // from class: com.liulishuo.filedownloader.i.3

            /* renamed from: c */
            private long f27475c;

            @Override // com.liulishuo.filedownloader.FileDownloadLine.AbstractC4830b
            /* renamed from: a */
            public void mo13658a() {
                this.f27475c = FileDownloader.m13383a().m13354e(i);
            }

            @Override // com.liulishuo.filedownloader.FileDownloadLine.AbstractC4830b
            /* renamed from: b */
            public Object mo13657b() {
                return Long.valueOf(this.f27475c);
            }
        };
        m13661a(bVar);
        return ((Long) bVar.mo13657b()).longValue();
    }

    /* renamed from: a */
    public byte m13662a(final int i, final String str) {
        if (FileDownloader.m13383a().m13347j()) {
            return FileDownloader.m13383a().m13362b(i, str);
        }
        if (str != null && new File(str).exists()) {
            return (byte) -3;
        }
        AbstractC4830b bVar = new AbstractC4830b() { // from class: com.liulishuo.filedownloader.i.4

            /* renamed from: d */
            private byte f27479d;

            @Override // com.liulishuo.filedownloader.FileDownloadLine.AbstractC4830b
            /* renamed from: a */
            public void mo13658a() {
                this.f27479d = FileDownloader.m13383a().m13362b(i, str);
            }

            @Override // com.liulishuo.filedownloader.FileDownloadLine.AbstractC4830b
            /* renamed from: b */
            public Object mo13657b() {
                return Byte.valueOf(this.f27479d);
            }
        };
        m13661a(bVar);
        return ((Byte) bVar.mo13657b()).byteValue();
    }

    /* renamed from: a */
    private void m13661a(AbstractC4830b bVar) {
        RunnableC4829a aVar = new RunnableC4829a(bVar);
        synchronized (aVar) {
            FileDownloader.m13383a().m13372a(aVar);
            if (!aVar.m13659a()) {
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
    public static class RunnableC4829a implements Runnable {

        /* renamed from: a */
        private boolean f27480a = false;

        /* renamed from: b */
        private final AbstractC4830b f27481b;

        RunnableC4829a(AbstractC4830b bVar) {
            this.f27481b = bVar;
        }

        /* renamed from: a */
        public boolean m13659a() {
            return this.f27480a;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this) {
                this.f27481b.mo13658a();
                this.f27480a = true;
                notifyAll();
            }
        }
    }
}
