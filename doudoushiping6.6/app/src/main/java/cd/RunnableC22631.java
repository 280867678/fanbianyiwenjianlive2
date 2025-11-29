package cd;

import android.view.ViewParent;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cd.̖̙̙̖̗̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class RunnableC22631 implements Runnable {

    /* renamed from: ̗̗̖̗̖̙̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ AbstractView$OnAttachStateChangeListenerC22632 f68519;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC22631(AbstractView$OnAttachStateChangeListenerC22632 r1) {
        this.f68519 = r1;
    }

    @Override // java.lang.Runnable
    public void run() {
        ViewParent parent = this.f68519.f68524.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
    }
}
