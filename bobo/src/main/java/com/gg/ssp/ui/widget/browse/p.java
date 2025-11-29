package com.gg.ssp.ui.widget.browse;

import android.view.KeyEvent;
import android.view.View;

/* access modifiers changed from: package-private */
/* compiled from: ProgressBarWebView */
public class p implements View.OnKeyListener {
    final /* synthetic */ ProgressBarWebView a;

    p(ProgressBarWebView progressBarWebView) {
        this.a = progressBarWebView;
    }

    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 0 || i != 4 || !this.a.b.canGoBack()) {
            return false;
        }
        this.a.b.goBack();
        this.a.a();
        return true;
    }
}
