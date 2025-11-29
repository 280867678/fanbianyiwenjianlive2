package com.gg.ssp.ui.widget.xpopup.core;

/* access modifiers changed from: package-private */
/* compiled from: BasePopupView */
public class a implements Runnable {
    final /* synthetic */ BasePopupView a;

    a(BasePopupView basePopupView) {
        this.a = basePopupView;
    }

    public void run() {
        this.a.b(false);
        this.a.getPopupContentView().setAlpha(1.0f);
        this.a.q();
        if (this.a.a.n != null) {
            this.a.a.n.b();
        }
        this.a.j();
        this.a.e();
        this.a.f();
    }
}
