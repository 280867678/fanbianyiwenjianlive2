package com.gg.ssp.net.a;

import com.gg.ssp.net.x.a.d;
import java.io.File;

/* compiled from: DownloadViewHolder */
public abstract class g {
    protected c a;

    public abstract void a();

    public abstract void a(long j, long j2);

    public abstract void a(d dVar);

    public abstract void a(File file);

    public abstract void a(Throwable th);

    public abstract void b();

    public g(c cVar) {
        this.a = cVar;
    }

    public final c c() {
        return this.a;
    }

    public void a(c cVar) {
        this.a = cVar;
    }
}
