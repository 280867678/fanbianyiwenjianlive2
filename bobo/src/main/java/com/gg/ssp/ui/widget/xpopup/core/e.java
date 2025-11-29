package com.gg.ssp.ui.widget.xpopup.core;

import android.app.Activity;
import android.view.View;
import com.gg.ssp.ui.widget.xpopup.b.b;
import com.gg.ssp.ui.widget.xpopup.d.a.a;

/* access modifiers changed from: package-private */
/* compiled from: BasePopupView */
public class e implements Runnable {
    final /* synthetic */ BasePopupView a;

    e(BasePopupView basePopupView) {
        this.a = basePopupView;
    }

    public void run() {
        this.a.n();
        if (!(this.a.a == null || this.a.a.n == null)) {
            this.a.a.n.d();
        }
        if (this.a.e != null) {
            this.a.e.run();
            this.a.e = null;
        }
        this.a.d = b.Dismiss;
        a.a().removeOnNavigationBarListener(this.a);
        if (!BasePopupView.f.isEmpty()) {
            BasePopupView.f.pop();
        }
        if (this.a.a != null && this.a.a.t) {
            if (!BasePopupView.f.isEmpty()) {
                ((BasePopupView) BasePopupView.f.get(BasePopupView.f.size() - 1)).f();
            } else {
                View findViewById = ((Activity) this.a.getContext()).findViewById(16908290);
                findViewById.setFocusable(true);
                findViewById.setFocusableInTouchMode(true);
            }
        }
        if (this.a.a.o != null) {
            this.a.a.o.removeView(this.a);
            com.gg.ssp.ui.widget.xpopup.d.a.a(this.a.a.o, this.a);
        }
    }
}
