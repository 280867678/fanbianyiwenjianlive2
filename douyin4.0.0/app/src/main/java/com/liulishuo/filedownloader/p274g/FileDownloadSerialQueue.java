package com.liulishuo.filedownloader.p274g;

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
    public static final int f27445a = 0;

    /* renamed from: j */
    private static final int f27446j = 1;

    /* renamed from: b */
    volatile BaseDownloadTask f27447b;

    /* renamed from: e */
    private final Object f27450e = new Object();

    /* renamed from: f */
    private final BlockingQueue<BaseDownloadTask> f27451f = new LinkedBlockingQueue();

    /* renamed from: g */
    private final List<BaseDownloadTask> f27452g = new ArrayList();

    /* renamed from: d */
    volatile boolean f27449d = false;

    /* renamed from: h */
    private final HandlerThread f27453h = new HandlerThread(FileDownloadUtils.m13676l("SerialDownloadManager"));

    /* renamed from: i */
    private final Handler f27454i = new Handler(this.f27453h.getLooper(), new C4824b());

    /* renamed from: c */
    final C4823a f27448c = new C4823a(new WeakReference(this));

    public FileDownloadSerialQueue() {
        this.f27453h.start();
        m13723f();
    }

    /* renamed from: a */
    public void m13730a(BaseDownloadTask aVar) {
        synchronized (this.f27448c) {
            if (this.f27449d) {
                this.f27452g.add(aVar);
                return;
            }
            try {
                this.f27451f.put(aVar);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public void m13731a() {
        synchronized (this.f27448c) {
            if (this.f27449d) {
                FileDownloadLog.m13736d(this, "require pause this queue(remain %d), but it has already been paused", Integer.valueOf(this.f27451f.size()));
                return;
            }
            this.f27449d = true;
            this.f27451f.drainTo(this.f27452g);
            if (this.f27447b != null) {
                this.f27447b.mo13894c(this.f27448c);
                this.f27447b.mo13882i();
            }
        }
    }

    /* renamed from: b */
    public void m13728b() {
        synchronized (this.f27448c) {
            if (!this.f27449d) {
                FileDownloadLog.m13736d(this, "require resume this queue(remain %d), but it is still running", Integer.valueOf(this.f27451f.size()));
                return;
            }
            this.f27449d = false;
            this.f27451f.addAll(this.f27452g);
            this.f27452g.clear();
            if (this.f27447b == null) {
                m13723f();
            } else {
                this.f27447b.mo13900b(this.f27448c);
                this.f27447b.mo13883h();
            }
        }
    }

    /* renamed from: c */
    public int m13726c() {
        if (this.f27447b != null) {
            return this.f27447b.mo13880k();
        }
        return 0;
    }

    /* renamed from: d */
    public int m13725d() {
        return this.f27451f.size() + this.f27452g.size();
    }

    /* renamed from: e */
    public List<BaseDownloadTask> m13724e() {
        ArrayList arrayList;
        synchronized (this.f27448c) {
            if (this.f27447b != null) {
                m13731a();
            }
            arrayList = new ArrayList(this.f27452g);
            this.f27452g.clear();
            this.f27454i.removeMessages(1);
            this.f27453h.interrupt();
            this.f27453h.quit();
        }
        return arrayList;
    }

    /* compiled from: FileDownloadSerialQueue.java */
    /* renamed from: com.liulishuo.filedownloader.g.g$b */
    /* loaded from: classes2.dex */
    private class C4824b implements Handler.Callback {
        private C4824b() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what == 1) {
                try {
                    if (FileDownloadSerialQueue.this.f27449d) {
                        return false;
                    }
                    FileDownloadSerialQueue.this.f27447b = (BaseDownloadTask) FileDownloadSerialQueue.this.f27451f.take();
                    FileDownloadSerialQueue.this.f27447b.mo13900b(FileDownloadSerialQueue.this.f27448c).mo13883h();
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
    public static class C4823a implements BaseDownloadTask.AbstractC4766a {

        /* renamed from: a */
        private final WeakReference<FileDownloadSerialQueue> f27455a;

        C4823a(WeakReference<FileDownloadSerialQueue> weakReference) {
            this.f27455a = weakReference;
        }

        @Override // com.liulishuo.filedownloader.BaseDownloadTask.AbstractC4766a
        /* renamed from: a */
        public synchronized void mo13722a(BaseDownloadTask aVar) {
            aVar.mo13894c(this);
            if (this.f27455a != null) {
                FileDownloadSerialQueue gVar = this.f27455a.get();
                if (gVar != null) {
                    gVar.f27447b = null;
                    if (!gVar.f27449d) {
                        gVar.m13723f();
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m13723f() {
        this.f27454i.sendEmptyMessage(1);
    }
}
