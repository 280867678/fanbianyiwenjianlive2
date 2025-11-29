package com.gg.ssp.net.x.e;

import android.graphics.Bitmap;
import java.io.File;

/* access modifiers changed from: package-private */
/* compiled from: ImageDecoder */
public final class e implements Runnable {
    final /* synthetic */ File a;
    final /* synthetic */ m b;
    final /* synthetic */ Bitmap c;

    e(File file, m mVar, Bitmap bitmap) {
        this.a = file;
        this.b = mVar;
        this.c = bitmap;
    }

    public void run() {
        d.a(this.a, this.b, this.c);
    }
}
