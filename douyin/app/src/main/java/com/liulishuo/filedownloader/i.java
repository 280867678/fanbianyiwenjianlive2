package com.liulishuo.filedownloader;

import android.app.Notification;
import android.os.Looper;
import java.io.File;

/* compiled from: FileDownloadLine.java */
/* loaded from: classes2.dex */
public class i {

    /* compiled from: FileDownloadLine.java */
    /* loaded from: classes2.dex */
    class a implements f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f7864a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Notification f7865b;

        a(int i, Notification notification) {
            this.f7864a = i;
            this.f7865b = notification;
        }

        @Override // com.liulishuo.filedownloader.i.f
        public void a() {
            v.m().a(this.f7864a, this.f7865b);
        }

        @Override // com.liulishuo.filedownloader.i.f
        public Object getValue() {
            return null;
        }
    }

    /* compiled from: FileDownloadLine.java */
    /* loaded from: classes2.dex */
    class b implements f {

        /* renamed from: a  reason: collision with root package name */
        private long f7867a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f7868b;

        b(int i) {
            this.f7868b = i;
        }

        @Override // com.liulishuo.filedownloader.i.f
        public void a() {
            this.f7867a = v.m().a(this.f7868b);
        }

        @Override // com.liulishuo.filedownloader.i.f
        public Object getValue() {
            return Long.valueOf(this.f7867a);
        }
    }

    /* compiled from: FileDownloadLine.java */
    /* loaded from: classes2.dex */
    class c implements f {

        /* renamed from: a  reason: collision with root package name */
        private long f7870a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f7871b;

        c(int i) {
            this.f7871b = i;
        }

        @Override // com.liulishuo.filedownloader.i.f
        public void a() {
            this.f7870a = v.m().c(this.f7871b);
        }

        @Override // com.liulishuo.filedownloader.i.f
        public Object getValue() {
            return Long.valueOf(this.f7870a);
        }
    }

    /* compiled from: FileDownloadLine.java */
    /* loaded from: classes2.dex */
    class d implements f {

        /* renamed from: a  reason: collision with root package name */
        private byte f7873a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f7874b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f7875c;

        d(int i, String str) {
            this.f7874b = i;
            this.f7875c = str;
        }

        @Override // com.liulishuo.filedownloader.i.f
        public void a() {
            this.f7873a = v.m().b(this.f7874b, this.f7875c);
        }

        @Override // com.liulishuo.filedownloader.i.f
        public Object getValue() {
            return Byte.valueOf(this.f7873a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FileDownloadLine.java */
    /* loaded from: classes2.dex */
    public static class e implements Runnable {
        private boolean o0 = false;
        private final f p0;

        e(f fVar) {
            this.p0 = fVar;
        }

        public boolean a() {
            return this.o0;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this) {
                this.p0.a();
                this.o0 = true;
                notifyAll();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FileDownloadLine.java */
    /* loaded from: classes2.dex */
    public interface f {
        void a();

        Object getValue();
    }

    public void a(int i, Notification notification) {
        if (v.m().g()) {
            v.m().a(i, notification);
        } else {
            a(new a(i, notification));
        }
    }

    public long b(int i) {
        if (v.m().g()) {
            return v.m().c(i);
        }
        c cVar = new c(i);
        a(cVar);
        return ((Long) cVar.getValue()).longValue();
    }

    public long a(int i) {
        if (v.m().g()) {
            return v.m().a(i);
        }
        b bVar = new b(i);
        a(bVar);
        return ((Long) bVar.getValue()).longValue();
    }

    public byte a(int i, String str) {
        if (v.m().g()) {
            return v.m().b(i, str);
        }
        if (str != null && new File(str).exists()) {
            return (byte) -3;
        }
        d dVar = new d(i, str);
        a(dVar);
        return ((Byte) dVar.getValue()).byteValue();
    }

    private void a(f fVar) {
        e eVar = new e(fVar);
        synchronized (eVar) {
            v.m().a(eVar);
            if (!eVar.a()) {
                if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
                    try {
                        eVar.wait(200000L);
                    } catch (InterruptedException e2) {
                        e2.printStackTrace();
                    }
                } else {
                    throw new IllegalThreadStateException("Sorry, FileDownloader can not block the main thread, because the system is also  callbacks ServiceConnection#onServiceConnected method in the main thread.");
                }
            }
        }
    }
}
