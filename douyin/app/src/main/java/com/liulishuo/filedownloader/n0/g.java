package com.liulishuo.filedownloader.n0;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.liulishuo.filedownloader.a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* compiled from: FileDownloadSerialQueue.java */
/* loaded from: classes2.dex */
public class g {
    private static final int i = 1;
    public static final int j = 0;
    volatile com.liulishuo.filedownloader.a f;

    /* renamed from: a  reason: collision with root package name */
    private final Object f7978a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private final BlockingQueue<com.liulishuo.filedownloader.a> f7979b = new LinkedBlockingQueue();

    /* renamed from: c  reason: collision with root package name */
    private final List<com.liulishuo.filedownloader.a> f7980c = new ArrayList();
    volatile boolean h = false;

    /* renamed from: d  reason: collision with root package name */
    private final HandlerThread f7981d = new HandlerThread(h.l("SerialDownloadManager"));
    private final Handler e = new Handler(this.f7981d.getLooper(), new c());
    final b g = new b(new WeakReference(this));

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FileDownloadSerialQueue.java */
    /* loaded from: classes2.dex */
    public static class b implements a.AbstractC0258a {

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<g> f7982a;

        b(WeakReference<g> weakReference) {
            this.f7982a = weakReference;
        }

        @Override // com.liulishuo.filedownloader.a.AbstractC0258a
        public synchronized void a(com.liulishuo.filedownloader.a aVar) {
            aVar.b(this);
            if (this.f7982a != null) {
                g gVar = this.f7982a.get();
                if (gVar != null) {
                    gVar.f = null;
                    if (!gVar.h) {
                        gVar.f();
                    }
                }
            }
        }
    }

    /* compiled from: FileDownloadSerialQueue.java */
    /* loaded from: classes2.dex */
    private class c implements Handler.Callback {
        private c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what == 1) {
                try {
                    if (g.this.h) {
                        return false;
                    }
                    g.this.f = (com.liulishuo.filedownloader.a) g.this.f7979b.take();
                    g.this.f.a((a.AbstractC0258a) g.this.g).start();
                } catch (InterruptedException unused) {
                    return false;
                }
            }
            return false;
        }
    }

    public g() {
        this.f7981d.start();
        f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        this.e.sendEmptyMessage(1);
    }

    public void c() {
        synchronized (this.g) {
            if (this.h) {
                e.e(this, "require pause this queue(remain %d), but it has already been paused", Integer.valueOf(this.f7979b.size()));
                return;
            }
            this.h = true;
            this.f7979b.drainTo(this.f7980c);
            if (this.f != null) {
                this.f.b(this.g);
                this.f.pause();
            }
        }
    }

    public void d() {
        synchronized (this.g) {
            if (!this.h) {
                e.e(this, "require resume this queue(remain %d), but it is still running", Integer.valueOf(this.f7979b.size()));
                return;
            }
            this.h = false;
            this.f7979b.addAll(this.f7980c);
            this.f7980c.clear();
            if (this.f == null) {
                f();
            } else {
                this.f.a((a.AbstractC0258a) this.g);
                this.f.start();
            }
        }
    }

    public List<com.liulishuo.filedownloader.a> e() {
        ArrayList arrayList;
        synchronized (this.g) {
            if (this.f != null) {
                c();
            }
            arrayList = new ArrayList(this.f7980c);
            this.f7980c.clear();
            this.e.removeMessages(1);
            this.f7981d.interrupt();
            this.f7981d.quit();
        }
        return arrayList;
    }

    public void a(com.liulishuo.filedownloader.a aVar) {
        synchronized (this.g) {
            if (this.h) {
                this.f7980c.add(aVar);
                return;
            }
            try {
                this.f7979b.put(aVar);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public int b() {
        if (this.f != null) {
            return this.f.a();
        }
        return 0;
    }

    public int a() {
        return this.f7979b.size() + this.f7980c.size();
    }
}
