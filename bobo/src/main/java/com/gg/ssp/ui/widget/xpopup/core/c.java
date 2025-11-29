package com.gg.ssp.ui.widget.xpopup.core;

import android.view.ViewGroup;
import android.widget.FrameLayout;

/* access modifiers changed from: package-private */
/* compiled from: BasePopupView */
public class c implements Runnable {
    final /* synthetic */ BasePopupView a;

    c(BasePopupView basePopupView) {
        this.a = basePopupView;
    }

    public void run() {
        if (this.a.getParent() != null) {
            ((ViewGroup) this.a.getParent()).removeView(this.a);
        }
        this.a.a.o.addView(this.a, new FrameLayout.LayoutParams(-1, -1));
        this.a.b();
    }
}
