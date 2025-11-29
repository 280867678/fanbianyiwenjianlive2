package com.gg.ssp.ui.widget.xpopup.core;

import android.view.View;
import com.gg.ssp.ui.widget.xpopup.d.a;

/* access modifiers changed from: package-private */
/* compiled from: BasePopupView */
public class h implements Runnable {
    View a;
    boolean b = false;
    final /* synthetic */ BasePopupView c;

    public h(BasePopupView basePopupView, View view) {
        this.c = basePopupView;
        this.a = view;
    }

    public void run() {
        View view = this.a;
        if (view != null && !this.b) {
            this.b = true;
            a.a(view);
        }
    }
}
