package com.gg.ssp.ui.widget.xpopup.core;

import android.app.Activity;
import com.gg.ssp.ui.widget.xpopup.b.b;

/* access modifiers changed from: package-private */
/* compiled from: BasePopupView */
public class d implements Runnable {
    final /* synthetic */ BasePopupView a;

    d(BasePopupView basePopupView) {
        this.a = basePopupView;
    }

    public void run() {
        this.a.d = b.Show;
        this.a.o();
        if (!(this.a.a == null || this.a.a.n == null)) {
            this.a.a.n.c();
        }
        if (com.gg.ssp.ui.widget.xpopup.d.d.a((Activity) this.a.getContext()) > 0 && !(this.a.i)) {
            com.gg.ssp.ui.widget.xpopup.d.d.a(com.gg.ssp.ui.widget.xpopup.d.d.a((Activity) this.a.getContext()), this.a);
        }
    }
}
