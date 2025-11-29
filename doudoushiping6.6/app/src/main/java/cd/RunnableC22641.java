package cd;

import android.support.p022v7.widget.ListPopupWindow;
import android.view.View;

/* renamed from: cd.̖̙̙̗̖̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class RunnableC22641 implements Runnable {

    /* renamed from: ̗̗̗̙̙̗̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ ListPopupWindow f68532;

    public RunnableC22641(ListPopupWindow listPopupWindow) {
        this.f68532 = listPopupWindow;
    }

    @Override // java.lang.Runnable
    public void run() {
        View anchorView = this.f68532.getAnchorView();
        if (anchorView != null && anchorView.getWindowToken() != null) {
            this.f68532.show();
        }
    }
}
