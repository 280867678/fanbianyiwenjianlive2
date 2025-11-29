package com.gg.ssp.net.x.e;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.gg.ssp.net.x.a;
import com.gg.ssp.net.x.a.e;
import com.gg.ssp.net.x.b;
import com.gg.ssp.net.x.f.g;

/* compiled from: ImageManagerImpl */
public final class k implements g {
    private static final Object a = new Object();
    private static volatile k b;

    private k() {
    }

    public static void a() {
        if (b == null) {
            synchronized (a) {
                if (b == null) {
                    b = new k();
                }
            }
        }
        b.a(b);
    }

    @Override // com.gg.ssp.net.x.f.g
    public void a(ImageView imageView, String str, m mVar, e<Drawable> eVar) {
        a.c().a(new l(this, imageView, str, mVar, eVar));
    }
}
