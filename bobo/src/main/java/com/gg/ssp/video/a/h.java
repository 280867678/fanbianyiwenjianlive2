package com.gg.ssp.video.a;

import android.content.Context;
import com.gg.ssp.video.a.a.a;
import com.gg.ssp.video.a.a.c;
import com.gg.ssp.video.a.a.i;
import com.gg.ssp.video.a.a.j;
import com.gg.ssp.video.a.a.k;
import com.gg.ssp.video.a.b.b;
import com.gg.ssp.video.a.c.d;
import com.tomato.ijk.media.player.IjkMediaMeta;
import java.io.File;

/* compiled from: HttpProxyCacheServer */
public final class h {
    private File a;
    private c b = new i();
    private a c = new k(IjkMediaMeta.AV_CH_STEREO_LEFT);
    private com.gg.ssp.video.a.c.c d;
    private b e = new com.gg.ssp.video.a.b.a();

    public h(Context context) {
        this.d = d.a(context);
        this.a = aa.a(context);
    }

    public h a(int i) {
        this.c = new j(i);
        return this;
    }

    public f a() {
        return new f(b());
    }

    private c b() {
        return new c(this.a, this.b, this.c, this.d, this.e);
    }
}
