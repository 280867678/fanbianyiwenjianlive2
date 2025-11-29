package com.gg.ssp.ui.widget.xpopup.core;

import android.view.KeyEvent;
import android.view.View;

/* access modifiers changed from: package-private */
/* compiled from: BasePopupView */
public class g implements View.OnKeyListener {
    final /* synthetic */ BasePopupView a;

    g(BasePopupView basePopupView) {
        this.a = basePopupView;
    }

    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (i != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        if (this.a.a.b.booleanValue() && (this.a.a.n == null || !this.a.a.n.e())) {
            this.a.g();
        }
        return true;
    }
}
