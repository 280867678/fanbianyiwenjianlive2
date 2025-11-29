package cd;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cd.̗̗̖̗̖̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class View$OnAttachStateChangeListenerC22801 implements View.OnAttachStateChangeListener {

    /* renamed from: ̗̖̖̗̖̖̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ View$OnKeyListenerC22795 f68989;

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View$OnAttachStateChangeListenerC22801(View$OnKeyListenerC22795 r1) {
        this.f68989 = r1;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        ViewTreeObserver viewTreeObserver3;
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener;
        viewTreeObserver = this.f68989.f68973;
        if (viewTreeObserver != null) {
            viewTreeObserver2 = this.f68989.f68973;
            if (!viewTreeObserver2.isAlive()) {
                this.f68989.f68973 = view.getViewTreeObserver();
            }
            viewTreeObserver3 = this.f68989.f68973;
            onGlobalLayoutListener = this.f68989.f68961;
            viewTreeObserver3.removeGlobalOnLayoutListener(onGlobalLayoutListener);
        }
        view.removeOnAttachStateChangeListener(this);
    }
}
