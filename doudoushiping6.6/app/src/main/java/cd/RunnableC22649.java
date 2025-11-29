package cd;

import android.support.p019v4.view.ViewCompat;
import android.support.p022v7.widget.ListPopupWindow;

/* renamed from: cd.̖̙̙̗̙̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class RunnableC22649 implements Runnable {

    /* renamed from: ̗̗̗̙̙̗̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ ListPopupWindow f68560;

    public RunnableC22649(ListPopupWindow listPopupWindow) {
        this.f68560 = listPopupWindow;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f68560.̗̗̙̙̗̗̗ != null && ViewCompat.isAttachedToWindow(this.f68560.̗̗̙̙̗̗̗) && this.f68560.̗̗̙̙̗̗̗.getCount() > this.f68560.̗̗̙̙̗̗̗.getChildCount() && this.f68560.̗̗̙̙̗̗̗.getChildCount() <= this.f68560.̗̗̙̗̖̗̗) {
            this.f68560.̗̗̗̖̙̖̗.setInputMethodMode(2);
            this.f68560.show();
        }
    }
}
