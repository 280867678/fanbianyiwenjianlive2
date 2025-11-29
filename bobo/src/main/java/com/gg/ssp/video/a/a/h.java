package com.gg.ssp.video.a.a;

import java.io.File;
import java.util.concurrent.Callable;

/* compiled from: LruDiskUsage */
class h implements Callable<Void> {
    final /* synthetic */ g a;
    private final File b;

    public h(g gVar, File file) {
        this.a = gVar;
        this.b = file;
    }

    /* renamed from: a */
    public Void call() {
        this.a.b((g) this.b);
        return null;
    }
}
