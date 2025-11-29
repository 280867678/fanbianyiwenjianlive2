package com.gg.ssp.net.x.e;

import android.widget.ImageView;

/* compiled from: ImageLoader */
class h implements Runnable {
    final /* synthetic */ f a;

    h(f fVar) {
        this.a = fVar;
    }

    public void run() {
        ImageView imageView = (ImageView) this.a.c.get();
        if (imageView != null) {
            f.a(imageView, this.a.a.a, this.a.b, this.a.k);
        } else {
            this.a.c();
        }
    }
}
