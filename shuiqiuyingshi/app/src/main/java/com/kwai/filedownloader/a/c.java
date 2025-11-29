package com.kwai.filedownloader.a;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.kwai.filedownloader.a.a;
import com.kwai.filedownloader.e.f;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.LockSupport;

/* loaded from: classes6.dex */
public final class c implements a {
    private Handler c;
    private volatile Thread g;
    private volatile List<Integer> e = new CopyOnWriteArrayList();
    private AtomicInteger f = new AtomicInteger();

    /* renamed from: a  reason: collision with root package name */
    private final b f3828a = new b();

    /* renamed from: b  reason: collision with root package name */
    private final d f3829b = new d();
    private final long d = com.kwai.filedownloader.e.e.a().f3887b;

    public c() {
        HandlerThread handlerThread = new HandlerThread(f.f("RemitHandoverToDB"), 10);
        handlerThread.start();
        this.c = new Handler(handlerThread.getLooper(), new Handler.Callback() { // from class: com.kwai.filedownloader.a.c.1
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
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
                    c.this.g(i);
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
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(int i) {
        this.f3829b.a(this.f3828a.b(i));
        List<com.kwai.filedownloader.c.a> c = this.f3828a.c(i);
        this.f3829b.d(i);
        for (com.kwai.filedownloader.c.a aVar : c) {
            this.f3829b.a(aVar);
        }
    }

    private boolean h(int i) {
        return !this.e.contains(Integer.valueOf(i));
    }

    private void i(int i) {
        this.c.removeMessages(i);
        if (this.f.get() != i) {
            g(i);
            return;
        }
        this.g = Thread.currentThread();
        this.c.sendEmptyMessage(0);
        LockSupport.park();
    }

    @Override // com.kwai.filedownloader.a.a
    public final void a() {
        this.f3828a.a();
        this.f3829b.a();
    }

    @Override // com.kwai.filedownloader.a.a
    public final void a(int i) {
        this.c.sendEmptyMessageDelayed(i, this.d);
    }

    @Override // com.kwai.filedownloader.a.a
    public final void a(int i, int i2) {
        this.f3828a.a(i, i2);
        if (h(i)) {
            return;
        }
        this.f3829b.a(i, i2);
    }

    @Override // com.kwai.filedownloader.a.a
    public final void a(int i, int i2, long j) {
        this.f3828a.a(i, i2, j);
        if (h(i)) {
            return;
        }
        this.f3829b.a(i, i2, j);
    }

    @Override // com.kwai.filedownloader.a.a
    public final void a(int i, long j) {
        this.f3828a.a(i, j);
        if (h(i)) {
            return;
        }
        this.f3829b.a(i, j);
    }

    @Override // com.kwai.filedownloader.a.a
    public final void a(int i, long j, String str, String str2) {
        this.f3828a.a(i, j, str, str2);
        if (h(i)) {
            return;
        }
        this.f3829b.a(i, j, str, str2);
    }

    @Override // com.kwai.filedownloader.a.a
    public final void a(int i, String str, long j, long j2, int i2) {
        this.f3828a.a(i, str, j, j2, i2);
        if (h(i)) {
            return;
        }
        this.f3829b.a(i, str, j, j2, i2);
    }

    @Override // com.kwai.filedownloader.a.a
    public final void a(int i, Throwable th) {
        this.f3828a.a(i, th);
        if (h(i)) {
            return;
        }
        this.f3829b.a(i, th);
    }

    @Override // com.kwai.filedownloader.a.a
    public final void a(int i, Throwable th, long j) {
        this.f3828a.a(i, th, j);
        if (h(i)) {
            i(i);
        }
        this.f3829b.a(i, th, j);
        this.e.remove(Integer.valueOf(i));
    }

    @Override // com.kwai.filedownloader.a.a
    public final void a(com.kwai.filedownloader.c.a aVar) {
        this.f3828a.a(aVar);
        if (h(aVar.a())) {
            return;
        }
        this.f3829b.a(aVar);
    }

    @Override // com.kwai.filedownloader.a.a
    public final void a(com.kwai.filedownloader.c.c cVar) {
        this.f3828a.a(cVar);
        if (h(cVar.a())) {
            return;
        }
        this.f3829b.a(cVar);
    }

    @Override // com.kwai.filedownloader.a.a
    public final a.AbstractC0327a b() {
        return this.f3829b.a(this.f3828a.f3824a, this.f3828a.f3825b);
    }

    @Override // com.kwai.filedownloader.a.a
    public final com.kwai.filedownloader.c.c b(int i) {
        return this.f3828a.b(i);
    }

    @Override // com.kwai.filedownloader.a.a
    public final void b(int i, long j) {
        this.f3828a.b(i, j);
        if (h(i)) {
            this.c.removeMessages(i);
            if (this.f.get() == i) {
                this.g = Thread.currentThread();
                this.c.sendEmptyMessage(0);
                LockSupport.park();
            }
            this.e.remove(Integer.valueOf(i));
        }
        this.f3829b.b(i, j);
        this.e.remove(Integer.valueOf(i));
    }

    @Override // com.kwai.filedownloader.a.a
    public final List<com.kwai.filedownloader.c.a> c(int i) {
        return this.f3828a.c(i);
    }

    @Override // com.kwai.filedownloader.a.a
    public final void c(int i, long j) {
        this.f3828a.c(i, j);
        if (h(i)) {
            i(i);
        }
        this.f3829b.c(i, j);
        this.e.remove(Integer.valueOf(i));
    }

    @Override // com.kwai.filedownloader.a.a
    public final void d(int i) {
        this.f3828a.d(i);
        if (h(i)) {
            return;
        }
        this.f3829b.d(i);
    }

    @Override // com.kwai.filedownloader.a.a
    public final boolean e(int i) {
        this.f3829b.e(i);
        return this.f3828a.e(i);
    }

    @Override // com.kwai.filedownloader.a.a
    public final void f(int i) {
        this.f3828a.f(i);
        if (h(i)) {
            return;
        }
        this.f3829b.f(i);
    }
}
