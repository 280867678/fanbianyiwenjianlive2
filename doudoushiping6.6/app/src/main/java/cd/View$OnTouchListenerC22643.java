package cd;

import android.support.p022v7.widget.ListPopupWindow;
import android.view.MotionEvent;
import android.view.View;

/* renamed from: cd.̖̙̙̗̗̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class View$OnTouchListenerC22643 implements View.OnTouchListener {

    /* renamed from: ̗̗̗̙̙̗̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ ListPopupWindow f68550;

    public View$OnTouchListenerC22643(ListPopupWindow listPopupWindow) {
        this.f68550 = listPopupWindow;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (action == 0 && this.f68550.̗̗̗̖̙̖̗ != null && this.f68550.̗̗̗̖̙̖̗.isShowing() && x >= 0 && x < this.f68550.̗̗̗̖̙̖̗.getWidth() && y >= 0 && y < this.f68550.̗̗̗̖̙̖̗.getHeight()) {
            this.f68550.mHandler.postDelayed(this.f68550.̗̗̗̙̖̙̙, 250L);
            return false;
        } else if (action != 1) {
            return false;
        } else {
            this.f68550.mHandler.removeCallbacks(this.f68550.̗̗̗̙̖̙̙);
            return false;
        }
    }
}
