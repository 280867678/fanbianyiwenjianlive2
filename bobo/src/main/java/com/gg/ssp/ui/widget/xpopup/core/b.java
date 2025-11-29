package com.gg.ssp.ui.widget.xpopup.core;

import com.gg.ssp.ui.widget.xpopup.d.c;
import com.gg.ssp.ui.widget.xpopup.d.d;

/* access modifiers changed from: package-private */
/* compiled from: BasePopupView */
public class b implements c {
    final /* synthetic */ BasePopupView a;

    b(BasePopupView basePopupView) {
        this.a = basePopupView;
    }

    @Override // com.gg.ssp.ui.widget.xpopup.d.c
    public void a(int i) {
        if (i == 0) {
            d.a(this.a);
            this.a.i = false;
            return;
        }
        d.a(i, this.a);
        this.a.i = true;
    }
}
