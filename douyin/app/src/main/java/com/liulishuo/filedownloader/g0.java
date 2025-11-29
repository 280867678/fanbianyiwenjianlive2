package com.liulishuo.filedownloader;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.SparseArray;
import com.liulishuo.filedownloader.a;
import com.liulishuo.filedownloader.n0.e;
import com.liulishuo.filedownloader.n0.h;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: QueuesHandler.java */
/* loaded from: classes2.dex */
public class g0 implements a0 {

    /* renamed from: b  reason: collision with root package name */
    static final int f7844b = 1;

    /* renamed from: c  reason: collision with root package name */
    static final int f7845c = 2;

    /* renamed from: d  reason: collision with root package name */
    static final int f7846d = 3;

    /* renamed from: a  reason: collision with root package name */
    private final SparseArray<Handler> f7847a = new SparseArray<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: QueuesHandler.java */
    /* loaded from: classes2.dex */
    public static class b implements a.AbstractC0258a {

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<c> f7848a;

        /* renamed from: b  reason: collision with root package name */
        private int f7849b;

        public a.AbstractC0258a a(int i) {
            this.f7849b = i;
            return this;
        }

        private b(WeakReference<c> weakReference) {
            this.f7848a = weakReference;
        }

        @Override // com.liulishuo.filedownloader.a.AbstractC0258a
        public void a(com.liulishuo.filedownloader.a aVar) {
            WeakReference<c> weakReference = this.f7848a;
            if (weakReference != null && weakReference.get() != null) {
                this.f7848a.get().a(this.f7849b);
            }
        }
    }

    /* compiled from: QueuesHandler.java */
    /* loaded from: classes2.dex */
    private class c implements Handler.Callback {
        private Handler o0;
        private List<a.b> p0;
        private int q0 = 0;
        private b r0 = new b(new WeakReference(this));

        c() {
        }

        public void b() {
            a(this.q0);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                if (message.arg1 >= this.p0.size()) {
                    synchronized (g0.this.f7847a) {
                        g0.this.f7847a.remove(this.p0.get(0).s());
                    }
                    Handler handler = this.o0;
                    l lVar = null;
                    if (!(handler == null || handler.getLooper() == null)) {
                        this.o0.getLooper().quit();
                        this.o0 = null;
                        this.p0 = null;
                        this.r0 = null;
                    }
                    if (e.f7971a) {
                        Object[] objArr = new Object[2];
                        List<a.b> list = this.p0;
                        if (!(list == null || list.get(0) == null)) {
                            lVar = this.p0.get(0).T().K();
                        }
                        objArr[0] = lVar;
                        objArr[1] = Integer.valueOf(message.arg1);
                        e.a(c.class, "final serial %s %d", objArr);
                    }
                    return true;
                }
                this.q0 = message.arg1;
                a.b bVar = this.p0.get(this.q0);
                synchronized (bVar.M()) {
                    if (bVar.T().U() == 0 && !k.d().c(bVar)) {
                        bVar.T().a(this.r0.a(this.q0 + 1));
                        bVar.O();
                    }
                    if (e.f7971a) {
                        e.a(c.class, "direct go next by not contains %s %d", bVar, Integer.valueOf(message.arg1));
                    }
                    a(message.arg1 + 1);
                    return true;
                }
            } else if (i == 2) {
                a();
            } else if (i == 3) {
                b();
            }
            return true;
        }

        public void a(Handler handler) {
            this.o0 = handler;
        }

        public void a(List<a.b> list) {
            this.p0 = list;
        }

        public void a() {
            this.p0.get(this.q0).T().b(this.r0);
            this.o0.removeCallbacksAndMessages(null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(int i) {
            Handler handler = this.o0;
            if (handler == null || this.p0 == null) {
                e.e(this, "need go next %d, but params is not ready %s %s", Integer.valueOf(i), this.o0, this.p0);
                return;
            }
            Message obtainMessage = handler.obtainMessage();
            obtainMessage.what = 1;
            obtainMessage.arg1 = i;
            if (e.f7971a) {
                Object[] objArr = new Object[2];
                List<a.b> list = this.p0;
                l lVar = null;
                if (!(list == null || list.get(0) == null)) {
                    lVar = this.p0.get(0).T().K();
                }
                objArr[0] = lVar;
                objArr[1] = Integer.valueOf(obtainMessage.arg1);
                e.a(c.class, "start next %s %s", objArr);
            }
            this.o0.sendMessage(obtainMessage);
        }
    }

    @Override // com.liulishuo.filedownloader.a0
    public boolean b(l lVar) {
        c cVar = new c();
        int hashCode = cVar.hashCode();
        List<a.b> a2 = k.d().a(hashCode, lVar);
        if (a(hashCode, a2, lVar, true)) {
            return false;
        }
        HandlerThread handlerThread = new HandlerThread(h.a("filedownloader serial thread %s-%d", lVar, Integer.valueOf(hashCode)));
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper(), cVar);
        cVar.a(handler);
        cVar.a(a2);
        cVar.a(0);
        synchronized (this.f7847a) {
            this.f7847a.put(hashCode, handler);
        }
        return true;
    }

    @Override // com.liulishuo.filedownloader.a0
    public boolean a(l lVar) {
        int hashCode = lVar.hashCode();
        List<a.b> a2 = k.d().a(hashCode, lVar);
        if (a(hashCode, a2, lVar, false)) {
            return false;
        }
        for (a.b bVar : a2) {
            bVar.O();
        }
        return true;
    }

    @Override // com.liulishuo.filedownloader.a0
    public void a(List<Integer> list) {
        for (Integer num : list) {
            b(this.f7847a.get(num.intValue()));
        }
    }

    @Override // com.liulishuo.filedownloader.a0
    public int a() {
        return this.f7847a.size();
    }

    @Override // com.liulishuo.filedownloader.a0
    public boolean a(int i) {
        return this.f7847a.get(i) != null;
    }

    private boolean a(int i, List<a.b> list, l lVar, boolean z) {
        if (o.b()) {
            o.a().a(list.size(), true, lVar);
        }
        if (e.f7971a) {
            e.d(v.class, "start list attachKey[%d] size[%d] listener[%s] isSerial[%B]", Integer.valueOf(i), Integer.valueOf(list.size()), lVar, Boolean.valueOf(z));
        }
        if (list != null && !list.isEmpty()) {
            return false;
        }
        e.e(v.class, "Tasks with the listener can't start, because can't find any task with the provided listener, maybe tasks instance has been started in the past, so they are all are inUsing, if in this case, you can use [BaseDownloadTask#reuse] to reuse theme first then start again: [%s, %B]", lVar, Boolean.valueOf(z));
        return true;
    }

    @Override // com.liulishuo.filedownloader.a0
    public void b() {
        for (int i = 0; i < this.f7847a.size(); i++) {
            a(this.f7847a.get(this.f7847a.keyAt(i)));
        }
    }

    private void a(Handler handler) {
        handler.sendEmptyMessage(2);
    }

    private void b(Handler handler) {
        handler.sendEmptyMessage(3);
    }
}
