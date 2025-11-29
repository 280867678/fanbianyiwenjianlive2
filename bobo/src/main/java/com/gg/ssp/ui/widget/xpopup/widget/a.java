package com.gg.ssp.ui.widget.xpopup.widget;

/* access modifiers changed from: package-private */
/* compiled from: LoadingView */
public class a implements Runnable {
    final /* synthetic */ LoadingView a;

    a(LoadingView loadingView) {
        this.a = loadingView;
    }

    public void run() {
        this.a.c++;
        this.a.invalidate();
    }
}
