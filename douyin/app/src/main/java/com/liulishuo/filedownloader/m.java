package com.liulishuo.filedownloader;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;

/* compiled from: FileDownloadMessageStation.java */
/* loaded from: classes2.dex */
public class m {
    static final int f = 1;
    static final int g = 2;
    public static final int h = 10;
    public static final int i = 5;
    static int j = 10;
    static int k = 5;

    /* renamed from: a  reason: collision with root package name */
    private final Executor f7938a;

    /* renamed from: b  reason: collision with root package name */
    private final Handler f7939b;

    /* renamed from: c  reason: collision with root package name */
    private final LinkedBlockingQueue<x> f7940c;

    /* renamed from: d  reason: collision with root package name */
    private final Object f7941d;
    private final ArrayList<x> e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FileDownloadMessageStation.java */
    /* loaded from: classes2.dex */
    public class a implements Runnable {
        final /* synthetic */ x o0;

        a(x xVar) {
            this.o0 = xVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.o0.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FileDownloadMessageStation.java */
    /* loaded from: classes2.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private static final m f7942a = new m(null);

        private b() {
        }
    }

    /* compiled from: FileDownloadMessageStation.java */
    /* loaded from: classes2.dex */
    private static class c implements Handler.Callback {
        private c() {
        }

        private void a(ArrayList<x> arrayList) {
            Iterator<x> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().e();
            }
            arrayList.clear();
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                ((x) message.obj).e();
            } else if (i == 2) {
                a((ArrayList) message.obj);
                m.a().c();
            }
            return true;
        }

        /* synthetic */ c(a aVar) {
            this();
        }
    }

    /* synthetic */ m(a aVar) {
        this();
    }

    private void b(x xVar) {
        synchronized (this.f7941d) {
            this.f7940c.offer(xVar);
        }
        c();
    }

    private void c(x xVar) {
        Handler handler = this.f7939b;
        handler.sendMessage(handler.obtainMessage(1, xVar));
    }

    private m() {
        this.f7938a = com.liulishuo.filedownloader.n0.c.a(5, "BlockCompleted");
        this.f7941d = new Object();
        this.e = new ArrayList<>();
        this.f7939b = new Handler(Looper.getMainLooper(), new c(null));
        this.f7940c = new LinkedBlockingQueue<>();
    }

    public static m a() {
        return b.f7942a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        int i2;
        synchronized (this.f7941d) {
            if (this.e.isEmpty()) {
                if (!this.f7940c.isEmpty()) {
                    if (!b()) {
                        this.f7940c.drainTo(this.e);
                        i2 = 0;
                    } else {
                        i2 = j;
                        int min = Math.min(this.f7940c.size(), k);
                        for (int i3 = 0; i3 < min; i3++) {
                            this.e.add(this.f7940c.remove());
                        }
                    }
                    Handler handler = this.f7939b;
                    handler.sendMessageDelayed(handler.obtainMessage(2, this.e), i2);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(x xVar) {
        a(xVar, false);
    }

    void a(x xVar, boolean z) {
        if (xVar.a()) {
            xVar.e();
        } else if (xVar.c()) {
            this.f7938a.execute(new a(xVar));
        } else {
            if (!b() && !this.f7940c.isEmpty()) {
                synchronized (this.f7941d) {
                    if (!this.f7940c.isEmpty()) {
                        Iterator<x> it = this.f7940c.iterator();
                        while (it.hasNext()) {
                            c(it.next());
                        }
                    }
                    this.f7940c.clear();
                }
            }
            if (!b() || z) {
                c(xVar);
            } else {
                b(xVar);
            }
        }
    }

    public static boolean b() {
        return j > 0;
    }
}
