package com.kwai.filedownloader;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes6.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    static int f3900a = 10;

    /* renamed from: b  reason: collision with root package name */
    static int f3901b = 5;
    private final Executor c;
    private final Handler d;
    private final LinkedBlockingQueue<t> e;
    private final Object f;
    private final ArrayList<t> g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private static final j f3904a = new j((byte) 0);
    }

    /* loaded from: classes6.dex */
    static class b implements Handler.Callback {
        private b() {
        }

        /* synthetic */ b(byte b2) {
            this();
        }

        private static void a(ArrayList<t> arrayList) {
            Iterator<t> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
            arrayList.clear();
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            if (message.what == 1) {
                ((t) message.obj).b();
            } else if (message.what == 2) {
                a((ArrayList) message.obj);
                j.a().b();
            }
            return true;
        }
    }

    private j() {
        this.c = com.kwai.filedownloader.e.b.a(5, "BlockCompleted");
        this.f = new Object();
        this.g = new ArrayList<>();
        this.d = new Handler(Looper.getMainLooper(), new b((byte) 0));
        this.e = new LinkedBlockingQueue<>();
    }

    /* synthetic */ j(byte b2) {
        this();
    }

    public static j a() {
        return a.f3904a;
    }

    private void a(final t tVar, boolean z) {
        if (tVar.c()) {
            tVar.b();
        } else if (tVar.d()) {
            this.c.execute(new Runnable() { // from class: com.kwai.filedownloader.j.1
                @Override // java.lang.Runnable
                public final void run() {
                    tVar.b();
                }
            });
        } else {
            if (!c() && !this.e.isEmpty()) {
                synchronized (this.f) {
                    if (!this.e.isEmpty()) {
                        Iterator<t> it = this.e.iterator();
                        while (it.hasNext()) {
                            b(it.next());
                        }
                    }
                    this.e.clear();
                }
            }
            if (!c()) {
                b(tVar);
            } else {
                c(tVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        synchronized (this.f) {
            if (!this.g.isEmpty()) {
                return;
            }
            if (this.e.isEmpty()) {
                return;
            }
            int i = 0;
            if (!c()) {
                this.e.drainTo(this.g);
            } else {
                int i2 = f3900a;
                int min = Math.min(this.e.size(), f3901b);
                while (i < min) {
                    this.g.add(this.e.remove());
                    i++;
                }
                i = i2;
            }
            Handler handler = this.d;
            handler.sendMessageDelayed(handler.obtainMessage(2, this.g), i);
        }
    }

    private void b(t tVar) {
        Handler handler = this.d;
        handler.sendMessage(handler.obtainMessage(1, tVar));
    }

    private void c(t tVar) {
        synchronized (this.f) {
            this.e.offer(tVar);
        }
        b();
    }

    private static boolean c() {
        return f3900a > 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(t tVar) {
        a(tVar, false);
    }
}
