package com.liulishuo.filedownloader.i0;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.liulishuo.filedownloader.i0.a;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.n0.d;
import com.liulishuo.filedownloader.n0.e;
import com.liulishuo.filedownloader.n0.f;
import com.liulishuo.filedownloader.n0.h;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.LockSupport;

/* compiled from: RemitDatabase.java */
/* loaded from: classes2.dex */
public class c implements com.liulishuo.filedownloader.i0.a {
    private static final int h = 0;

    /* renamed from: c  reason: collision with root package name */
    private Handler f7881c;
    private volatile Thread g;
    private final List<Integer> e = new ArrayList();
    private AtomicInteger f = new AtomicInteger();

    /* renamed from: a  reason: collision with root package name */
    private final com.liulishuo.filedownloader.i0.b f7879a = new com.liulishuo.filedownloader.i0.b();

    /* renamed from: b  reason: collision with root package name */
    private final d f7880b = new d();

    /* renamed from: d  reason: collision with root package name */
    private final long f7882d = f.a().f7974b;

    /* compiled from: RemitDatabase.java */
    /* loaded from: classes2.dex */
    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                if (c.this.g != null) {
                    LockSupport.unpark(c.this.g);
                    c.this.g = null;
                }
                return false;
            }
            try {
                c.this.f.set(i);
                c.this.h(i);
                c.this.e.add(Integer.valueOf(i));
                return false;
            } finally {
                c.this.f.set(0);
                if (c.this.g != null) {
                    LockSupport.unpark(c.this.g);
                    c.this.g = null;
                }
            }
        }
    }

    /* compiled from: RemitDatabase.java */
    /* loaded from: classes2.dex */
    public static class b implements d.c {
        @Override // com.liulishuo.filedownloader.n0.d.c
        public com.liulishuo.filedownloader.i0.a a() {
            return new c();
        }
    }

    public c() {
        HandlerThread handlerThread = new HandlerThread(h.l("RemitHandoverToDB"));
        handlerThread.start();
        this.f7881c = new Handler(handlerThread.getLooper(), new a());
    }

    private void f(int i) {
        this.f7881c.removeMessages(i);
        if (this.f.get() == i) {
            this.g = Thread.currentThread();
            this.f7881c.sendEmptyMessage(0);
            LockSupport.park();
            return;
        }
        h(i);
    }

    private boolean g(int i) {
        return !this.e.contains(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(int i) {
        if (e.f7971a) {
            e.a(this, "sync cache to db %d", Integer.valueOf(i));
        }
        this.f7880b.b(this.f7879a.e(i));
        List<com.liulishuo.filedownloader.model.a> d2 = this.f7879a.d(i);
        this.f7880b.b(i);
        for (com.liulishuo.filedownloader.model.a aVar : d2) {
            this.f7880b.a(aVar);
        }
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void clear() {
        this.f7879a.clear();
        this.f7880b.clear();
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public List<com.liulishuo.filedownloader.model.a> d(int i) {
        return this.f7879a.d(i);
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public FileDownloadModel e(int i) {
        return this.f7879a.e(i);
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public boolean remove(int i) {
        this.f7880b.remove(i);
        return this.f7879a.remove(i);
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void b(int i) {
        this.f7879a.b(i);
        if (!g(i)) {
            this.f7880b.b(i);
        }
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void c(int i) {
        this.f7881c.sendEmptyMessageDelayed(i, this.f7882d);
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void c(int i, long j) {
        this.f7879a.c(i, j);
        if (g(i)) {
            f(i);
        }
        this.f7880b.c(i, j);
        this.e.remove(Integer.valueOf(i));
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void a(com.liulishuo.filedownloader.model.a aVar) {
        this.f7879a.a(aVar);
        if (!g(aVar.c())) {
            this.f7880b.a(aVar);
        }
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void b(int i, long j) {
        this.f7879a.b(i, j);
        if (!g(i)) {
            this.f7880b.b(i, j);
        }
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void a(int i, int i2, long j) {
        this.f7879a.a(i, i2, j);
        if (!g(i)) {
            this.f7880b.a(i, i2, j);
        }
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void b(FileDownloadModel fileDownloadModel) {
        this.f7879a.b(fileDownloadModel);
        if (!g(fileDownloadModel.h())) {
            this.f7880b.b(fileDownloadModel);
        }
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void a(int i, int i2) {
        this.f7879a.a(i, i2);
        if (!g(i)) {
            this.f7880b.a(i, i2);
        }
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void a(FileDownloadModel fileDownloadModel) {
        this.f7879a.a(fileDownloadModel);
        if (!g(fileDownloadModel.h())) {
            this.f7880b.a(fileDownloadModel);
        }
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void a(int i, String str, long j, long j2, int i2) {
        this.f7879a.a(i, str, j, j2, i2);
        if (!g(i)) {
            this.f7880b.a(i, str, j, j2, i2);
        }
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void a(int i, long j, String str, String str2) {
        this.f7879a.a(i, j, str, str2);
        if (!g(i)) {
            this.f7880b.a(i, j, str, str2);
        }
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void a(int i) {
        this.f7879a.a(i);
        if (!g(i)) {
            this.f7880b.a(i);
        }
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void a(int i, Throwable th) {
        this.f7879a.a(i, th);
        if (!g(i)) {
            this.f7880b.a(i, th);
        }
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void a(int i, Throwable th, long j) {
        this.f7879a.a(i, th, j);
        if (g(i)) {
            f(i);
        }
        this.f7880b.a(i, th, j);
        this.e.remove(Integer.valueOf(i));
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public void a(int i, long j) {
        this.f7879a.a(i, j);
        if (g(i)) {
            this.f7881c.removeMessages(i);
            if (this.f.get() == i) {
                this.g = Thread.currentThread();
                this.f7881c.sendEmptyMessage(0);
                LockSupport.park();
                this.f7880b.a(i, j);
            }
        } else {
            this.f7880b.a(i, j);
        }
        this.e.remove(Integer.valueOf(i));
    }

    @Override // com.liulishuo.filedownloader.i0.a
    public a.AbstractC0260a a() {
        d dVar = this.f7880b;
        com.liulishuo.filedownloader.i0.b bVar = this.f7879a;
        return dVar.a(bVar.f7877a, bVar.f7878b);
    }
}
