package com.gg.ssp.net.x.e;

import android.widget.ImageView;
import com.gg.ssp.net.x.a.b.f;
import com.gg.ssp.net.x.a.e;
import com.gg.ssp.net.x.a.g;

/* access modifiers changed from: package-private */
/* compiled from: ImageLoader */
public final class i implements Runnable {
    final /* synthetic */ e a;
    final /* synthetic */ ImageView b;
    final /* synthetic */ m c;
    final /* synthetic */ String d;

    i(e eVar, ImageView imageView, m mVar, String str) {
        this.a = eVar;
        this.b = imageView;
        this.c = mVar;
        this.d = str;
    }

    public void run() {
        try {
            if (this.a instanceof g) {
                ((g) this.a).a();
            }
            if (!(this.b == null || this.c == null)) {
                this.b.setScaleType(this.c.o());
                this.b.setImageDrawable(this.c.c(this.b));
            }
            if (this.a != null) {
                this.a.a((Throwable) new IllegalArgumentException(this.d));
            }
            e eVar = this.a;
            if (eVar != null) {
                try {
                    eVar.c();
                    return;
                } catch (Throwable th) {
                    f.b(th.getMessage(), th);
                    return;
                }
            } else {
                return;
            }
        } catch (Throwable th2) {
            f.b(th2.getMessage(), th2);
        }
        e eVar2 = this.a;
        if (eVar2 != null) {
            eVar2.c();
            return;
        }
        return;
        throw th;
    }
}
