package com.gg.ssp.ui.widget.xpopup.d;

import android.app.Activity;
import android.view.ViewTreeObserver;

/* access modifiers changed from: package-private */
/* compiled from: KeyboardUtils */
public final class b implements ViewTreeObserver.OnGlobalLayoutListener {
    final /* synthetic */ Activity a;

    b(Activity activity) {
        this.a = activity;
    }

    public void onGlobalLayout() {
        int i = a.b(this.a);
        if (a.a != i) {
            for (c cVar : a.c.values()) {
                cVar.a(i);
            }
            a.a = i;
        }
    }
}
