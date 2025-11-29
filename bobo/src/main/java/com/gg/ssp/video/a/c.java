package com.gg.ssp.video.a;

import com.gg.ssp.video.a.a.a;
import com.gg.ssp.video.a.b.b;
import java.io.File;

/* access modifiers changed from: package-private */
/* compiled from: Config */
public class c {
    public final File a;
    public final com.gg.ssp.video.a.a.c b;
    public final a c;
    public final com.gg.ssp.video.a.c.c d;
    public final b e;

    c(File file, com.gg.ssp.video.a.a.c cVar, a aVar, com.gg.ssp.video.a.c.c cVar2, b bVar) {
        this.a = file;
        this.b = cVar;
        this.c = aVar;
        this.d = cVar2;
        this.e = bVar;
    }

    /* access modifiers changed from: package-private */
    public File a(String str) {
        return new File(this.a, this.b.a(str));
    }
}
