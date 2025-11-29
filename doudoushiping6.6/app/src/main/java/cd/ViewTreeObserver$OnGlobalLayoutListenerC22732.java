package cd;

import android.support.p022v7.widget.ActivityChooserView;
import android.view.ViewTreeObserver;

/* renamed from: cd.̗̖̗̙̖̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class ViewTreeObserver$OnGlobalLayoutListenerC22732 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: ̗̖̗̗̙̖̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ ActivityChooserView f68827;

    public ViewTreeObserver$OnGlobalLayoutListenerC22732(ActivityChooserView activityChooserView) {
        this.f68827 = activityChooserView;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        if (!this.f68827.̗̙̖̖̗̙()) {
            return;
        }
        if (!this.f68827.isShown()) {
            this.f68827.getListPopupWindow().dismiss();
            return;
        }
        this.f68827.getListPopupWindow().show();
        if (this.f68827.̗̙̗̗̗̗̗ != null) {
            this.f68827.̗̙̗̗̗̗̗.subUiVisibilityChanged(true);
        }
    }
}
