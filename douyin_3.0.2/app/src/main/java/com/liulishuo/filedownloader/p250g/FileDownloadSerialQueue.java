package com.liulishuo.filedownloader.p250g;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.liulishuo.filedownloader.BaseDownloadTask;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: com.liulishuo.filedownloader.g.g */
/* loaded from: classes2.dex */
public class FileDownloadSerialQueue {

    /* renamed from: a */
    public static final int f25261a = 0;

    /* renamed from: j */
    private static final int f25262j = 1;

    /* renamed from: b */
    volatile BaseDownloadTask f25263b;

    /* renamed from: e */
    private final Object f25266e = new Object();

    /* renamed from: f */
    private final BlockingQueue<BaseDownloadTask> f25267f = new LinkedBlockingQueue();

    /* renamed from: g */
    private final List<BaseDownloadTask> f25268g = new ArrayList();

    /* renamed from: d */
    volatile boolean f25265d = false;

    /* renamed from: h */
    private final HandlerThread f25269h = new HandlerThread(FileDownloadUtils.m11274l("SerialDownloadManager"));

    /* renamed from: i */
    private final Handler f25270i = new Handler(this.f25269h.getLooper(), new C4435b());

    /* renamed from: c */
    final C4434a f25264c = new C4434a(new WeakReference(this));

    public FileDownloadSerialQueue() {
        this.f25269h.start();
        m11321f();
    }

    /* renamed from: a */
    public void m11328a(BaseDownloadTask aVar) {
        synchronized (this.f25264c) {
            if (this.f25265d) {
                this.f25268g.add(aVar);
                return;
            }
            try {
                this.f25267f.put(aVar);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public void m11329a() {
        synchronized (this.f25264c) {
            if (this.f25265d) {
                FileDownloadLog.m11334d(this, "require pause this queue(remain %d), but it has already been paused", Integer.valueOf(this.f25267f.size()));
                return;
            }
            this.f25265d = true;
            this.f25267f.drainTo(this.f25268g);
            if (this.f25263b != null) {
                this.f25263b.mo11492c(this.f25264c);
                this.f25263b.mo11480i();
            }
        }
    }

    /* renamed from: b */
    public void m11326b() {
        synchronized (this.f25264c) {
            if (!this.f25265d) {
                FileDownloadLog.m11334d(this, "require resume this queue(remain %d), but it is still running", Integer.valueOf(this.f25267f.size()));
                return;
            }
            this.f25265d = false;
            this.f25267f.addAll(this.f25268g);
            this.f25268g.clear();
            if (this.f25263b == null) {
                m11321f();
            } else {
                this.f25263b.mo11498b(this.f25264c);
                this.f25263b.mo11481h();
            }
        }
    }

    /* renamed from: c */
    public int m11324c() {
        if (this.f25263b != null) {
            return this.f25263b.mo11478k();
        }
        return 0;
    }

    /* renamed from: d */
    public int m11323d() {
        return this.f25267f.size() + this.f25268g.size();
    }

    /* renamed from: e */
    public List<BaseDownloadTask> m11322e() {
        ArrayList arrayList;
        synchronized (this.f25264c) {
            if (this.f25263b != null) {
                m11329a();
            }
            arrayList = new ArrayList(this.f25268g);
            this.f25268g.clear();
            this.f25270i.removeMessages(1);
            this.f25269h.interrupt();
            this.f25269h.quit();
        }
        return arrayList;
    }

    /* compiled from: FileDownloadSerialQueue.java */
    /* renamed from: com.liulishuo.filedownloader.g.g$b */
    /* loaded from: classes2.dex */
    private class C4435b implements Handler.Callback {
        private C4435b() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what == 1) {
                try {
                    if (FileDownloadSerialQueue.this.f25265d) {
                        return false;
                    }
                    FileDownloadSerialQueue.this.f25263b = (BaseDownloadTask) FileDownloadSerialQueue.this.f25267f.take();
                    FileDownloadSerialQueue.this.f25263b.mo11498b(FileDownloadSerialQueue.this.f25264c).mo11481h();
                } catch (InterruptedException unused) {
                    return false;
                }
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FileDownloadSerialQueue.java */
    /* renamed from: com.liulishuo.filedownloader.g.g$a */
    /* loaded from: classes2.dex */
    public static class C4434a implements BaseDownloadTask.AbstractC4377a {

        /* renamed from: a */
        private final WeakReference<FileDownloadSerialQueue> f25271a;

        C4434a(WeakReference<FileDownloadSerialQueue> weakReference) {
            this.f25271a = weakReference;
        }

        @Override // com.liulishuo.filedownloader.BaseDownloadTask.AbstractC4377a
        /* renamed from: a */
        public synchronized void mo11320a(BaseDownloadTask aVar) {
            aVar.mo11492c(this);
            if (this.f25271a != null) {
                FileDownloadSerialQueue gVar = this.f25271a.get();
                if (gVar != null) {
                    gVar.f25263b = null;
                    if (!gVar.f25265d) {
                        gVar.m11321f();
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m11321f() {
        this.f25270i.sendEmptyMessage(1);
    }
}
