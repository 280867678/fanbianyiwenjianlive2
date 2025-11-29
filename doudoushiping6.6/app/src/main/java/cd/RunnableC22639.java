package cd;

import android.support.p022v7.widget.ListPopupWindow;

/* renamed from: cd.̖̙̙̗̖̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class RunnableC22639 implements Runnable {

    /* renamed from: ̗̗̗̙̙̗̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ ListPopupWindow f68530;

    public RunnableC22639(ListPopupWindow listPopupWindow) {
        this.f68530 = listPopupWindow;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f68530.clearListSelection();
    }
}
