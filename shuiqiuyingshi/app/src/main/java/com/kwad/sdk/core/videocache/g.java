package com.kwad.sdk.core.videocache;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.kwad.sdk.utils.aj;
import java.io.File;
import java.net.Socket;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public final class g {

    /* renamed from: a */
    private final AtomicInteger f3484a = new AtomicInteger(0);

    /* renamed from: b */
    private final String f3485b;
    private volatile e c;
    private final List<b> d;
    private final b e;
    private final c f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static final class a extends Handler implements b {

        /* renamed from: a */
        private final String f3486a;

        /* renamed from: b */
        private final List<b> f3487b;

        public a(String str, List<b> list) {
            super(Looper.getMainLooper());
            this.f3486a = str;
            this.f3487b = list;
        }

        @Override // com.kwad.sdk.core.videocache.b
        public final void a(File file, int i) {
            Message obtainMessage = obtainMessage();
            obtainMessage.arg1 = i;
            obtainMessage.obj = file;
            sendMessage(obtainMessage);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            for (b bVar : this.f3487b) {
                bVar.a((File) message.obj, message.arg1);
            }
        }
    }

    public g(String str, c cVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.d = copyOnWriteArrayList;
        this.f3485b = aj.a(str);
        this.f = (c) aj.a(cVar);
        this.e = new a(str, copyOnWriteArrayList);
    }

    private synchronized void c() {
        this.c = this.c == null ? e() : this.c;
    }

    private synchronized void d() {
        if (this.f3484a.decrementAndGet() <= 0) {
            this.c.a();
            this.c = null;
        }
    }

    private e e() {
        e eVar = new e(new h(this.f3485b, this.f.d, this.f.e), new com.kwad.sdk.core.videocache.kwai.b(this.f.a(this.f3485b), this.f.c));
        eVar.a(this.e);
        return eVar;
    }

    public final void a() {
        this.d.clear();
        e eVar = this.c;
        if (eVar != null) {
            eVar.a((b) null);
            eVar.a();
        }
        this.c = null;
        this.f3484a.set(0);
    }

    public final void a(d dVar, Socket socket) {
        c();
        try {
            this.f3484a.incrementAndGet();
            this.c.a(dVar, socket);
        } finally {
            d();
        }
    }

    public final int b() {
        return this.f3484a.get();
    }
}
