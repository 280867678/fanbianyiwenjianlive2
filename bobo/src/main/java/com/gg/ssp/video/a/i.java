package com.gg.ssp.video.a;

import java.net.Socket;

/* access modifiers changed from: package-private */
/* compiled from: HttpProxyCacheServer */
public final class i implements Runnable {
    final /* synthetic */ f a;
    private final Socket b;

    public i(f fVar, Socket socket) {
        this.a = fVar;
        this.b = socket;
    }

    public void run() {
        this.a.a((f) this.b);
    }
}
