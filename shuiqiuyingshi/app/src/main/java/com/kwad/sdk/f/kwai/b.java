package com.kwad.sdk.f.kwai;

import android.os.SystemClock;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.SocketChannel;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    static int f3614a = 80;

    /* renamed from: b  reason: collision with root package name */
    static int f3615b = 80;

    /* loaded from: classes6.dex */
    static class a extends Thread {

        /* renamed from: b  reason: collision with root package name */
        LinkedList f3617b = new LinkedList();
        volatile boolean c = false;

        /* renamed from: a  reason: collision with root package name */
        Selector f3616a = Selector.open();

        a() {
            setName("Connector");
        }

        private void b() {
            synchronized (this.f3617b) {
                while (this.f3617b.size() > 0) {
                    C0323b c0323b = (C0323b) this.f3617b.removeFirst();
                    c0323b.f3619b.register(this.f3616a, 8, c0323b);
                }
            }
        }

        private void c() {
            Iterator<SelectionKey> it = this.f3616a.selectedKeys().iterator();
            while (it.hasNext()) {
                SelectionKey next = it.next();
                it.remove();
                C0323b c0323b = (C0323b) next.attachment();
                SocketChannel socketChannel = (SocketChannel) next.channel();
                try {
                    if (socketChannel.finishConnect()) {
                        next.cancel();
                        c0323b.e = SystemClock.elapsedRealtime();
                        socketChannel.close();
                    }
                } catch (Throwable th) {
                    socketChannel.close();
                    c0323b.c = th;
                }
            }
        }

        final void a() {
            this.c = true;
            this.f3616a.wakeup();
        }

        final void a(C0323b c0323b) {
            SocketChannel socketChannel;
            try {
                socketChannel = SocketChannel.open();
            } catch (Throwable th) {
                th = th;
                socketChannel = null;
            }
            try {
                socketChannel.configureBlocking(false);
                boolean connect = socketChannel.connect(c0323b.f3618a);
                c0323b.f3619b = socketChannel;
                c0323b.d = SystemClock.elapsedRealtime();
                if (connect) {
                    c0323b.e = c0323b.d;
                    socketChannel.close();
                    return;
                }
                synchronized (this.f3617b) {
                    this.f3617b.add(c0323b);
                }
                this.f3616a.wakeup();
            } catch (Throwable th2) {
                th = th2;
                if (socketChannel != null) {
                    try {
                        socketChannel.close();
                    } catch (IOException unused) {
                    }
                }
                c0323b.c = th;
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            while (true) {
                try {
                    if (this.f3616a.select() > 0) {
                        c();
                    }
                    b();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                if (this.c) {
                    this.f3616a.close();
                    return;
                }
                continue;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.kwad.sdk.f.kwai.b$b  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public static class C0323b {

        /* renamed from: a  reason: collision with root package name */
        InetSocketAddress f3618a;

        /* renamed from: b  reason: collision with root package name */
        SocketChannel f3619b;
        Throwable c;
        long d;
        long e = 0;
        boolean f = false;
        private float g;
        private boolean h;

        C0323b(String str) {
            try {
                this.f3618a = new InetSocketAddress(InetAddress.getByName(str), b.f3615b);
            } catch (Throwable th) {
                this.c = th;
            }
        }

        final void a() {
            String str;
            if (this.e != 0) {
                str = Long.toString(this.e - this.d) + "ms";
                this.g = (float) (this.e - this.d);
                this.h = true;
            } else {
                Throwable th = this.c;
                if (th != null) {
                    str = th.toString();
                    this.h = false;
                } else {
                    this.h = false;
                    str = "Timed out";
                }
            }
            com.kwad.sdk.core.d.b.a("IpDirect_Ping", this.f3618a + " : " + str);
            this.f = true;
        }
    }

    public static c a(String str, long j) {
        a aVar;
        long j2 = j / 5;
        com.kwad.sdk.core.d.b.a("IpDirect_Ping", "ping:" + str);
        c cVar = new c(str);
        try {
            aVar = new a();
        } catch (Throwable th) {
            th.printStackTrace();
            aVar = null;
        }
        if (aVar == null) {
            return cVar;
        }
        aVar.start();
        LinkedList linkedList = new LinkedList();
        for (int i = 0; i < cVar.a(); i++) {
            C0323b c0323b = new C0323b(str);
            linkedList.add(c0323b);
            aVar.a(c0323b);
        }
        try {
            Thread.sleep(j + j2);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        aVar.a();
        try {
            aVar.join();
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
        float f = 0.0f;
        Iterator it = linkedList.iterator();
        boolean z = true;
        while (it.hasNext()) {
            C0323b c0323b2 = (C0323b) it.next();
            c0323b2.a();
            z &= c0323b2.h;
            cVar.a(z);
            f += c0323b2.g;
        }
        com.kwad.sdk.core.d.b.a("IpDirect_Ping", "sum:" + f + "*size:" + linkedList.size());
        cVar.a(f / ((float) linkedList.size()));
        com.kwad.sdk.core.d.b.a("IpDirect_Ping", cVar.toString() + "*" + Thread.currentThread().getName());
        return cVar;
    }
}
