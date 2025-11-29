package com.gg.ssp.net.x.e;

import android.widget.ImageView;
import com.gg.ssp.net.x.a.e;

/* compiled from: ImageManagerImpl */
class l implements Runnable {
    final /* synthetic */ ImageView a;
    final /* synthetic */ String b;
    final /* synthetic */ m c;
    final /* synthetic */ e d;
    final /* synthetic */ k e;

    l(k kVar, ImageView imageView, String str, m mVar, e eVar) {
        this.e = kVar;
        this.a = imageView;
        this.b = str;
        this.c = mVar;
        this.d = eVar;
    }

    public void run() {
        f.a(this.a, this.b, this.c, this.d);
    }
}
